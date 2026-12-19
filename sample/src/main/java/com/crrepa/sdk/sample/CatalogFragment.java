package com.crrepa.sdk.sample;

import android.view.*;
import android.widget.*;
import java.util.*;

public final class CatalogFragment extends Page {
    private EditText search;
    private ActionList list;
    private String lastSearch;
    private Spinner groups;
    private int lastGroup;
    private static final int[] LABELS = {R.string.group5,R.string.group6,R.string.group7,
            R.string.group8,R.string.group9,R.string.group10};

    @Override View createContent(LayoutInflater inflater, ViewGroup parent) {
        body = new LinearLayout(requireContext());
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(16),dp(8),dp(16),0);
        return body;
    }

    @Override void build() {
        groups = new Spinner(requireContext());
        groups.setId(R.id.feature_group);
        List<String> labels = new ArrayList<>();
        labels.add(getString(R.string.all_groups));
        for (int label : LABELS) labels.add(getString(label));
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),android.R.layout.simple_spinner_item,labels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        groups.setAdapter(adapter);
        body.addView(groups,-1,dp(48));
        search = search(R.string.search);
        lastSearch = null;
        list = new ActionList(this);
        groups.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent,View view,int position,long id) { refresh(); }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    @Override void refresh() {
        String query = search.getText().toString();
        int group = groups.getSelectedItemPosition();
        if (query.equals(lastSearch) && group == lastGroup) return;
        lastGroup = group;
        lastSearch = query;
        List<ActionList.Row> rows = new ArrayList<>();
        int chapter = 0;
        for (Feature f : Feature.values()) {
            if (group > 0 && f.chapter != group+4) continue;
            if (!matches(search,f.zh+" "+f.en+" "+getString(f.title)+" "+f.method+" "+f.callback+" "+f.secondary
                    +" "+f.keywords+" "+f.example.getClass().getSimpleName())) continue;
            if (chapter != f.chapter) {
                chapter = f.chapter;
                rows.add(new ActionList.Row("#"+chapter,chapter+"   "+getString(LABELS[chapter-5]),null));
            }
            rows.add(new ActionList.Row(f.name(),getString(f.title)+"   ›",() -> show(1,f)));
        }
        if (chapter == 0) rows.add(new ActionList.Row("empty",getString(R.string.none),null));
        list.show(rows);
    }
}
