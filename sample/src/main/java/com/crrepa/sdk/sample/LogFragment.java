package com.crrepa.sdk.sample;

import android.content.*;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public final class LogFragment extends Page {
    private EditText search;
    private Spinner scope;
    private ArrayAdapter<String> entries;
    private String[] types;

    @Override void build() {
        text(body,getString(R.string.logs),26);
        text(body,getString(R.string.history),14);
        search = search(R.string.search);
        scope = new Spinner(requireContext());
        types = new String[]{getString(R.string.all),"USER","API","CALLBACK","STATE","PROGRESS","RESULT","WARNING","ERROR"};
        scope.setAdapter(new ArrayAdapter<>(requireContext(),android.R.layout.simple_spinner_dropdown_item,types));
        body.addView(scope,-1,dp(48));
        scope.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> a,View v,int pos,long id) { refresh(); }
            public void onNothingSelected(AdapterView<?> a) {}
        });
        action(body,R.string.export,() -> {
            StringBuilder output = new StringBuilder();
            for (int i=0;i<entries.getCount();i++) output.append(entries.getItem(i)).append('\n');
            startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND).setType("text/plain")
                    .putExtra(Intent.EXTRA_TEXT,output.toString()),getString(R.string.export)));
        });
        action(body,R.string.clear,() -> { session.log.clear(); refresh(); });
        ListView list = new ListView(requireContext());
        entries = new ArrayAdapter<>(requireContext(),android.R.layout.simple_list_item_1,new ArrayList<>());
        list.setAdapter(entries);
        list.setNestedScrollingEnabled(true);
        body.addView(list,-1,dp(450));
        list.setOnItemClickListener((p,v,i,id) -> {
            ClipboardManager manager = (ClipboardManager)requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
            manager.setPrimaryClip(ClipData.newPlainText("SDK",entries.getItem(i)));
            toast(R.string.copied);
        });
    }

    @Override void refresh() {
        entries.setNotifyOnChange(false);
        entries.clear();
        int index = scope.getSelectedItemPosition();
        for (String line : session.log)
            if ((index <= 0 || line.contains("  "+types[index]+"  ")) && matches(search,line)) entries.add(line);
        entries.notifyDataSetChanged();
    }
}
