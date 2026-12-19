package com.crrepa.sdk.sample;

import android.view.*;
import android.widget.TextView;
import androidx.recyclerview.widget.*;
import java.util.List;
import java.util.Objects;

/** Feature list with stable keys across filter changes. */
final class ActionList extends ListAdapter<ActionList.Row,ActionList.Holder> {
    static final class Row {
        final String key, label;
        final Runnable action;
        Row(String key, String label, Runnable action) {
            this.key = key;
            this.label = label;
            this.action = action;
        }
    }

    static final class Holder extends RecyclerView.ViewHolder {
        Holder(TextView view) { super(view); }
    }

    private final RecyclerView view;

    ActionList(Page page) {
        super(new DiffUtil.ItemCallback<Row>() {
            @Override public boolean areItemsTheSame(Row a, Row b) { return a.key.equals(b.key); }
            @Override public boolean areContentsTheSame(Row a, Row b) { return Objects.equals(a.label,b.label); }
        });
        view = new RecyclerView(page.requireContext());
        view.setLayoutManager(new LinearLayoutManager(page.requireContext()));
        view.setAdapter(this);
        view.setItemAnimator(null);
        page.body.addView(view,new android.widget.LinearLayout.LayoutParams(-1,0,1f));
    }

    void show(List<Row> rows) {
        view.setVisibility(rows.isEmpty() ? View.GONE : View.VISIBLE);
        submitList(rows,() -> view.scrollToPosition(0));
    }

    @Override public int getItemViewType(int position) { return getItem(position).action == null ? 0 : 1; }

    @Override public Holder onCreateViewHolder(ViewGroup parent,int type) {
        TextView label = type == 0 ? new TextView(parent.getContext()) :
                new androidx.appcompat.widget.AppCompatButton(parent.getContext(),null,
                        androidx.appcompat.R.attr.borderlessButtonStyle);
        label.setTextSize(type == 0 ? 18 : 16);
        label.setAllCaps(false);
        label.setGravity(Gravity.START|Gravity.CENTER_VERTICAL);
        label.setMinHeight(Math.round(48*parent.getResources().getDisplayMetrics().density));
        label.setLayoutParams(new RecyclerView.LayoutParams(-1,-2));
        if (type == 0) label.setTypeface(null,1);
        return new Holder(label);
    }

    @Override public void onBindViewHolder(Holder holder,int position) {
        Row item = getItem(position);
        ((TextView)holder.itemView).setText(item.label);
        if (item.action != null) holder.itemView.setOnClickListener(v -> item.action.run());
    }
}
