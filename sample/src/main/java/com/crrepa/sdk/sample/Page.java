package com.crrepa.sdk.sample;

import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.*;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.crrepa.sdk.sample.databinding.FragmentPageBinding;
import java.util.Locale;

abstract class Page extends Fragment {
    DeviceSession session;
    LinearLayout body;

    @Override public View onCreateView(LayoutInflater inflater, ViewGroup parent, Bundle state) {
        session = new ViewModelProvider(requireActivity()).get(DeviceSession.class);
        return createContent(inflater,parent);
    }

    View createContent(LayoutInflater inflater, ViewGroup parent) {
        FragmentPageBinding binding = FragmentPageBinding.inflate(inflater,parent,false);
        body = binding.body;
        return binding.getRoot();
    }

    @Override public void onViewCreated(View view, Bundle state) {
        build();
        session.changes.observe(getViewLifecycleOwner(), ignored -> refresh());
        refresh();
    }

    abstract void build();
    void refresh() {}
    void show(int tab, Feature feature) { ((MainActivity) requireActivity()).show(tab,feature); }
    void toast(int label) { Toast.makeText(requireContext(),label,Toast.LENGTH_LONG).show(); }
    int dp(int n) { return Math.round(n*getResources().getDisplayMetrics().density); }

    LinearLayout box(LinearLayout parent, boolean card) {
        LinearLayout v = new LinearLayout(requireContext());
        v.setOrientation(LinearLayout.VERTICAL);
        if (card) {
            v.setBackgroundResource(R.drawable.panel);
            v.setPadding(dp(14),dp(10),dp(14),dp(10));
        }
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1,-2);
        params.bottomMargin = dp(10);
        parent.addView(v,params);
        return v;
    }

    TextView text(LinearLayout parent, String value, int size) {
        TextView v = new TextView(requireContext());
        v.setText(value);
        v.setTextSize(size);
        if (size >= 18) v.setTextColor(androidx.core.content.ContextCompat.getColor(requireContext(),R.color.ink));
        v.setPadding(0,dp(6),0,dp(6));
        if (size >= 18) v.setTypeface(null,1);
        if (size == 18) v.setTextColor(ContextCompat.getColor(requireContext(),R.color.accent));
        parent.addView(v,-1,-2);
        return v;
    }

    Button action(LinearLayout parent, int label, Runnable run) {
        Button button = new androidx.appcompat.widget.AppCompatButton(requireContext(),null,
                androidx.appcompat.R.attr.borderlessButtonStyle);
        button.setText(label);
        button.setAllCaps(false);
        button.setTextSize(16);
        button.setMinHeight(dp(48));
        button.setOnClickListener(v -> run.run());
        parent.addView(button,-1,-2);
        return button;
    }

    void primary(Button button) {
        android.graphics.drawable.GradientDrawable bg = new android.graphics.drawable.GradientDrawable();
        bg.setColor(0xff205ed6);
        bg.setCornerRadius(dp(12));
        button.setBackground(new android.graphics.drawable.RippleDrawable(
                android.content.res.ColorStateList.valueOf(0x44ffffff),bg,null));
        button.setTextColor(android.graphics.Color.WHITE);
        button.setTypeface(null,1);
        button.setMinimumHeight(dp(48));
    }

    EditText input(LinearLayout parent,int label,int type) {
        EditText field = new EditText(requireContext());
        field.setHint(label);
        field.setSingleLine();
        field.setInputType(type);
        field.setMinHeight(dp(48));
        parent.addView(field,-1,-2);
        return field;
    }

    void onSearchChanged() { refresh(); }

    EditText search(int hint) {
        EditText field = input(body,hint,InputType.TYPE_CLASS_TEXT);
        field.setId(R.id.page_search);
        field.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int a,int b,int c) {}
            public void onTextChanged(CharSequence s,int a,int b,int c) {}
            public void afterTextChanged(Editable s) { onSearchChanged(); }
        });
        return field;
    }

    boolean matches(EditText field,String value) {
        return value.toLowerCase(Locale.ROOT).contains(field.getText().toString().trim().toLowerCase(Locale.ROOT));
    }

    String display(Object result) {
        if (result instanceof DeviceSession.Label) return getString(((DeviceSession.Label)result).id);
        if (result instanceof Boolean) return getString((boolean)result ? R.string.on : R.string.off);
        return result == null ? "—" : result.toString();
    }
}
