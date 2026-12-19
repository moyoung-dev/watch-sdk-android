package com.crrepa.sdk.sample;

import android.net.Uri;
import android.os.Bundle;
import com.crrepa.ble.conn.bean.*;
import com.crrepa.ble.conn.type.CRPReplyAppType;
import com.crrepa.ble.conn.type.CRPMessagingAppMessageType;
import com.crrepa.sdk.sample.examples.AiExample;
import android.provider.OpenableColumns;
import android.database.Cursor;
import android.text.InputType;
import android.widget.*;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import com.crrepa.sdk.sample.examples.Example;
import java.util.*;
import static com.crrepa.sdk.sample.Feature.*;

public final class ExampleFragment extends Page {
    private Feature f;
    private final List<EditText> fields = new ArrayList<>();
    private Spinner choices;
    private Button run, write, stop, pick;
    private TextView state, result, events, file;
    private Uri uri;
    private String suffix;
    private final ActivityResultLauncher<String[]> picker = registerForActivityResult(
            new ActivityResultContracts.OpenDocument(), value -> {
                if (value == null) return;
                uri = null;
                file.setText(R.string.file_error);
                try (Cursor cursor = requireContext().getContentResolver().query(value,
                        new String[]{OpenableColumns.DISPLAY_NAME},null,null,null)) {
                    if (cursor != null && cursor.moveToFirst()) {
                        String name = cursor.getString(0);
                        if (name != null && name.matches(".+\\.[a-zA-Z0-9]{1,10}")) {
                            suffix = name.substring(name.lastIndexOf('.'));
                            file.setText(name);
                            uri = value;
                        }
                    }
                } catch (RuntimeException denied) { toast(R.string.file_error); }
                refresh();
            });

    private void select(LinearLayout panel,String... labels) {
        choices = new Spinner(requireContext());
        choices.setAdapter(new ArrayAdapter<>(requireContext(),android.R.layout.simple_spinner_dropdown_item,labels));
        panel.addView(choices,-1,dp(52));
    }

    private void number(LinearLayout panel,int label) {
        fields.add(input(panel,label,InputType.TYPE_CLASS_NUMBER));
    }

    @Override void build() {
        f = session.detail;
        action(body,R.string.back,() -> show(1,null)).setText("‹  "+getString(R.string.features));
        text(body,getString(f.title),26);
        state = text(body,"",16);
        LinearLayout panel = box(body,true);
        switch (f) {
            case PROFILE:
                number(panel,R.string.weight);
                number(panel,R.string.height);
                number(panel,R.string.age);
                select(panel,getString(R.string.male),getString(R.string.female));
                break;
            case PAIR:
                text(panel,getString(R.string.pair_hint),15);
                fields.add(input(panel,R.string.key,InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_PASSWORD));
                break;
            case SMS:
                text(panel,getString(R.string.sms_hint),15);
                fields.add(input(panel,R.string.sms,InputType.TYPE_CLASS_TEXT));
                number(panel,R.string.version);
                select(panel,"MCU · "+getString(R.string.normal),"MCU · "+getString(R.string.small),
                        "HS · "+getString(R.string.normal),"HS · "+getString(R.string.small));
                break;
            case GOAL: number(panel,R.string.goal); break;
            case UNITS: select(panel,getString(R.string.metric),getString(R.string.imperial)); break;
            case CLOCK: select(panel,"12 h","24 h"); break;
            case WRIST: case SEDENTARY: select(panel,getString(R.string.off),getString(R.string.on)); break;
            case HEART: case OXYGEN: case PRESSURE: case TEMP: break;
            case HRV: case STRESS: text(panel,getString(R.string.today),16); break;
            case GALLERY: text(panel,getString(R.string.gallery_hint),15); break;
            case ALARMS:
                select(panel,getString(R.string.alarm_old),getString(R.string.alarm_new));
                number(panel,R.string.alarm_id);
                number(panel,R.string.alarm_hour);
                number(panel,R.string.alarm_min);
                break;
            case CUSTOM: case REPLY: case MESSAGING:
                text(panel,getString(R.string.msg_hint),15);
                number(panel,f == CUSTOM ? R.string.msg_id : R.string.app_id);
                fields.add(input(panel,R.string.msg_name,InputType.TYPE_CLASS_TEXT));
                fields.add(input(panel,R.string.msg_body,InputType.TYPE_CLASS_TEXT));
                break;
            case TRAINING: case GPS: text(panel,getString(R.string.count),16); break;
            case AI: case REPORT: case INTENT: case MAP: case WORLD:
                text(panel,getString(R.string.support),16); break;
            case TIME: text(panel,getString(R.string.time_hint),16); break;
            case OTA:
                text(panel,getString(R.string.ota_hint),16);
                action(panel,R.string.f_firmware,() -> show(1,FIRMWARE));
                break;
            default: break;
        }
        run = action(panel,f.method.startsWith("query")?R.string.read:R.string.run,() -> submit(false));
        primary(run);
        if (f.configurable()) write = action(panel,R.string.write,() -> submit(true));
        if (f == ALARMS) choices.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent,View view,int pos,long id) { refresh(); }
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        if (f.transfer()) {
            text(panel,getString(R.string.file_hint),15);
            if (f == OTA) select(panel,getString(R.string.platform),"Nordic","Goodix");
            if (f == FACE) select(panel,getString(R.string.platform),"Default","SiFli","JieLi","HiSilicon");
            file = text(panel,"",15);
            pick = action(panel,R.string.pick,() -> picker.launch(new String[]{f == GALLERY?"image/*":"*/*"}));
            write = action(panel,f == OTA ? R.string.upgrade : R.string.transfer,() -> {
                int index = choices == null ? 0 : choices.getSelectedItemPosition()-1;
                if (index < 0) { toast(R.string.platform); return; }
                confirm(() -> session.transfer(f,uri,suffix,index));
            });
        }
        stop = action(panel,f.transfer()?R.string.cancel_task:R.string.stop,session::stop);
        text(panel,getString(R.string.result),18);
        result = text(panel,"",18);
        result.setTextIsSelectable(true);
        LinearLayout api = box(body,true);
        text(api,getString(R.string.guide)+"  §"+f.chapter,18);
        text(api,"examples/"+f.example.getClass().getSimpleName()+".java"+(f.transfer()?"\nexamples/TransferExample.java":"")+"\nDeviceSession.java",14);
        text(api,f.method+"()"+(f.callback.equals("-")?"":"  →  "+f.callback+"()")
                +(f == ALARMS ? "\nqueryAllNewAlarm() → onNewAlarmList()" : "")
                +(f.secondary.isEmpty()?"":"\n"+f.secondary+"()"),15).setTextIsSelectable(true);
        text(api,getString(R.string.recent),18);
        events = text(api,"",13);
    }

    @Override public void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putInt("session",session.connectionId());
        if (choices != null) state.putInt("choice",choices.getSelectedItemPosition());
        if (f != PAIR && f != SMS && !f.message())
            for (int i=0;i<fields.size();i++) state.putString("input"+i,fields.get(i).getText().toString());
        if (uri != null) {
            state.putString("uri",uri.toString());
            state.putString("name",file.getText().toString());
            state.putString("suffix",suffix);
        }
    }

    @Override public void onViewStateRestored(Bundle state) {
        super.onViewStateRestored(state);
        if (state == null || state.getInt("session",-1) != session.connectionId()) return;
        if (choices != null) choices.setSelection(state.getInt("choice"));
        for (int i=0;i<fields.size();i++) fields.get(i).setText(state.getString("input"+i,""));
        if (file != null && state.containsKey("uri")) {
            uri = Uri.parse(state.getString("uri"));
            suffix = state.getString("suffix");
            file.setText(state.getString("name"));
        }
        refresh();
    }

    private String support(boolean flag) { return getString(flag ? R.string.yes : R.string.no); }

    private String describe(Object value) {
        if (value instanceof AiExample.Capabilities) {
            AiExample.Capabilities a = (AiExample.Capabilities)value;
            return getString(R.string.ai_result,a.provider,a.models,support(a.chat),support(a.streaming));
        }
        if (value instanceof CRPGalleryInfo) {
            CRPGalleryInfo g = (CRPGalleryInfo)value;
            return getString(R.string.gallery_result,g.getWidth(),g.getHeight(),g.getPhotoCount(),g.getMaxPhotoCount());
        }
        if (value instanceof CRPCustomMessageConfigInfo) {
            CRPCustomMessageConfigInfo c = (CRPCustomMessageConfigInfo)value;
            return getString(R.string.msg_slots)+" "+c.getTotalCount()+" · "+c.getIconWidth()+" px\n"
                    +getString(R.string.msg_limits,c.getTitleMaxLen(),c.getContentMaxLen());
        }
        if (value instanceof CRPMessagingAppConfigInfo) {
            CRPMessagingAppConfigInfo c = (CRPMessagingAppConfigInfo)value;
            return getString(R.string.msg_apps)+" "+c.getSupportedAppTypes()+"\n"
                    +getString(R.string.msg_text)+" "+support((c.getTypeMask() & CRPMessagingAppMessageType.CAPABILITY_TEXT)!=0)
                    +"\n"+getString(R.string.msg_limits,c.getMaxContactNameBytes(),c.getMaxMessageBytes());
        }
        if (value instanceof CRPReplyAppConfigInfo) {
            CRPReplyAppConfigInfo c = (CRPReplyAppConfigInfo)value;
            if (!c.isSupported() || c.getSupportAppList() == null) return support(false);
            StringBuilder apps = new StringBuilder(getString(R.string.msg_apps));
            for (CRPReplyAppType app : c.getSupportAppList())
                if (app != null) apps.append(" ").append(app.getValue()).append(" · ").append(app);
            return apps+"\n"+getString(R.string.msg_limits,c.getContactNameMaxLength(),c.getReceiveMsgLength());
        }
        if (value instanceof Integer) {
            if (f == FACE) return getString(R.string.face_type)+" · "+value;
            if (f == WORLD) return getString(R.string.world_max)+" · "+value;
            if (f == INTENT) return getString(R.string.intent_mask)+" · "+String.format(Locale.ROOT,"0x%02X",value);
            if (f == GOAL) return value+" "+getString(R.string.step_unit);
            if (f == ALARMS || f == TRAINING || f == GPS || f == CONTACTS) return getString(R.string.count)+" · "+value;
        }
        return display(value);
    }

    private void confirm(Runnable action) {
        int sessionId = session.connectionId();
        new AlertDialog.Builder(requireContext()).setTitle(R.string.confirm).setMessage(R.string.check)
                .setNegativeButton(android.R.string.cancel,null)
                .setPositiveButton(R.string.apply,(d,i) -> {
                    if (session.connectionId() == sessionId && session.canRun(f)) action.run();
                    else toast(R.string.disconnected);
                }).show();
    }

    private void submit(boolean setting) {
        String[] values = new String[fields.size()];
        for (int i=0;i<values.length;i++) values[i] = fields.get(i).getText().toString().trim();
        Example.Input p = new Example.Input(choices==null?0:choices.getSelectedItemPosition(),setting,values);
        try {
            if (f == PROFILE && (p.number(0)>255 || p.number(1)>255 || p.number(2)>120)) throw new IllegalArgumentException();
            if (f == SMS && (values[0].isEmpty() || p.number(1)>9999)) throw new IllegalArgumentException();
            if (f == GOAL && setting) p.number(0);
            if (f == PAIR) p.key();
        } catch (IllegalArgumentException e) { toast(R.string.invalid); return; }
        if (setting || f == PAIR || f == SMS || f == PROFILE) confirm(() -> session.run(f,p));
        else session.run(f,p);
    }

    @Override void refresh() {
        boolean available = session.canRun(f);
        state.setText(getString(session.state)+(available?"":session.current!=null?
                " · "+getString(session.current.title):session.connected() && f != FACE?" · "+getString(R.string.blocked):""));
        run.setEnabled(available);
        run.setAlpha(available?1f:.5f);
        if (write != null) write.setEnabled(f.transfer() ? uri != null && session.canUpload(f) : available
                && (!f.message() || session.results.get(f) != null && !(session.results.get(f) instanceof DeviceSession.Label))
                && (f != ALARMS || choices.getSelectedItemPosition() == 1));
        stop.setEnabled(!session.stopping() || session.stalled());
        if (pick != null) pick.setEnabled(available);
        stop.setVisibility(session.current==f && (f.measure() || session.locked())?View.VISIBLE:View.GONE);
        Object value = session.results.get(f);
        if (f == BATTERY && value instanceof Integer && (int)value <= 255)
            result.setText((int)value > 100 ? getString(R.string.charging) : value+"%");
        else if (f == REPORT && value instanceof Boolean) result.setText((boolean)value?R.string.yes:R.string.no);
        else result.setText(describe(value));
        StringBuilder lines = new StringBuilder();
        for (String line : session.log) {
            if (line.contains(f.method) || line.contains("  "+f.name()+" ") ||
                    (!f.callback.equals("-") && line.endsWith(" "+f.name()+" "+f.callback)) ||
                    (!f.secondary.isEmpty() && line.contains(f.secondary)))
                lines.append(line).append('\n');
            if (lines.length()>240) break;
        }
        events.setText(lines);
    }
}
