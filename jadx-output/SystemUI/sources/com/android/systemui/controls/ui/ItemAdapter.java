package com.android.systemui.controls.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ItemAdapter extends ArrayAdapter {
    private final LayoutInflater layoutInflater;
    public final int resource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder {
        private final ImageView iconView;
        private final TextView titleView;

        public ViewHolder(View view) {
            this.titleView = (TextView) view.requireViewById(R.id.controls_spinner_item);
            this.iconView = (ImageView) view.requireViewById(R.id.app_icon);
        }

        public final ImageView getIconView() {
            return this.iconView;
        }

        public final TextView getTitleView() {
            return this.titleView;
        }
    }

    public ItemAdapter(Context context, int i) {
        super(context, i);
        this.resource = i;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        layoutInflaterFrom.getClass();
        this.layoutInflater = layoutInflaterFrom;
    }

    public final int getResource() {
        return this.resource;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        Object item = getItem(i);
        item.getClass();
        SelectionItem selectionItem = (SelectionItem) item;
        if (view == null) {
            view = this.layoutInflater.inflate(this.resource, viewGroup, false);
        }
        Object tag = view.getTag();
        ViewHolder viewHolder = tag instanceof ViewHolder ? (ViewHolder) tag : null;
        if (viewHolder == null) {
            viewHolder = new ViewHolder(view);
            view.setTag(viewHolder);
        }
        viewHolder.getTitleView().setText(selectionItem.getTitle());
        viewHolder.getIconView().setImageDrawable(selectionItem.getIcon());
        return view;
    }
}
