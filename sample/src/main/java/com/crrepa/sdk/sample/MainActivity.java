package com.crrepa.sdk.sample;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.*;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.*;
import androidx.lifecycle.ViewModelProvider;
import com.crrepa.sdk.sample.databinding.ActivityWatchBinding;

public class MainActivity extends AppCompatActivity {
    private DeviceSession session;
    private ActivityWatchBinding binding;

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        com.crrepa.ble.log.BleLog.isPrint = false;
        session = new ViewModelProvider(this).get(DeviceSession.class);
        binding = ActivityWatchBinding.inflate(getLayoutInflater());
        WindowCompat.setDecorFitsSystemWindows(getWindow(),false);
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(),(view,insets) -> {
            androidx.core.graphics.Insets bar = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
            view.setPadding(bar.left,bar.top,bar.right,bar.bottom);
            return insets;
        });
        setContentView(binding.getRoot());
        binding.brand.setText(getString(R.string.brand, BuildConfig.VERSION_NAME));
        binding.options.setOnClickListener(v -> options());
        binding.device.setOnClickListener(v -> show(0,null));
        binding.features.setOnClickListener(v -> show(1,null));
        binding.logs.setOnClickListener(v -> show(2,null));
        getOnBackPressedDispatcher().addCallback(this,new OnBackPressedCallback(true) {
            @Override public void handleOnBackPressed() {
                if (session.detail != null) show(1,null);
                else if (session.tab != 0) show(0,null);
                else if (session.locked() && session.stalled()) moveTaskToBack(true);
                else if (session.locked()) Toast.makeText(MainActivity.this,R.string.leave,Toast.LENGTH_LONG).show();
                else finish();
            }
        });
        if (saved != null) {
            session.tab = saved.getInt("tab");
            session.detail = (Feature) saved.getSerializable("feature");
        }
        if (saved == null) show(0,null);
        else highlight();
    }

    @Override protected void onSaveInstanceState(Bundle state) {
        state.putInt("tab",session.tab);
        state.putSerializable("feature",session.detail);
        super.onSaveInstanceState(state);
    }

    void show(int tab, Feature detail) {
        session.tab = tab;
        session.detail = detail;
        highlight();
        getSupportFragmentManager().beginTransaction().replace(R.id.host,
                detail != null ? new ExampleFragment() : tab == 0 ? new DeviceFragment()
                : tab == 1 ? new CatalogFragment() : new LogFragment()).commitNow();
    }

    private void highlight() {
        Button[] buttons = {binding.device,binding.features,binding.logs};
        for (int i=0;i<buttons.length;i++) {
            buttons[i].setSelected(i == session.tab);
            buttons[i].setAlpha(i == session.tab ? 1f : .68f);
            buttons[i].setTypeface(null,i == session.tab ? 1 : 0);
        }
    }

    private void options() {
        String[] choices = {getString(R.string.language_en),getString(R.string.language_zh),getString(R.string.system),
                getString(R.string.light),getString(R.string.dark)};
        new AlertDialog.Builder(this).setTitle(R.string.options).setItems(choices,(dialog,i) -> {
            if (i <= 2) AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(
                    i == 0 ? "en" : i == 1 ? "zh-CN" : ""));
            if (i >= 2) AppCompatDelegate.setDefaultNightMode(i == 2 ? AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                    : i == 3 ? AppCompatDelegate.MODE_NIGHT_NO : AppCompatDelegate.MODE_NIGHT_YES);
        }).show();
    }
}
