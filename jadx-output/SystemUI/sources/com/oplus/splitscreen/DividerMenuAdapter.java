package com.oplus.splitscreen;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.coui.appcompat.poplist.PopupListItem;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DividerMenuAdapter extends BaseAdapter {
    public Context mContext;
    public List mItemList;
    public int mPopupListItemMinHeight;
    public int mPopupListItemPaddingVertical;
    public int mPopupListPaddingVertical;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder {
        public ImageView mIcon;
        public TextView mTitle;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mItemList.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.mItemList.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            ViewHolder viewHolder2 = new ViewHolder();
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.split_screen_divider_menu_item, viewGroup, false);
            viewHolder2.mIcon = (ImageView) viewInflate.findViewById(R.id.divider_menu_item_icon);
            viewHolder2.mTitle = (TextView) viewInflate.findViewById(R.id.divider_menu_item_title);
            viewInflate.setTag(viewHolder2);
            viewHolder = viewHolder2;
            view = viewInflate;
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (getCount() == 1) {
            view.setMinimumHeight((this.mPopupListPaddingVertical * 2) + this.mPopupListItemMinHeight);
            int i2 = this.mPopupListItemPaddingVertical;
            int i3 = this.mPopupListPaddingVertical;
            view.setPadding(0, i2 + i3, 0, i2 + i3);
        } else if (i == 0) {
            view.setMinimumHeight(this.mPopupListItemMinHeight + this.mPopupListPaddingVertical);
            int i4 = this.mPopupListItemPaddingVertical;
            view.setPadding(0, this.mPopupListPaddingVertical + i4, 0, i4);
        } else {
            int count = getCount() - 1;
            int i5 = this.mPopupListItemMinHeight;
            if (i == count) {
                view.setMinimumHeight(i5 + this.mPopupListPaddingVertical);
                int i6 = this.mPopupListItemPaddingVertical;
                view.setPadding(0, i6, 0, this.mPopupListPaddingVertical + i6);
            } else {
                view.setMinimumHeight(i5);
                int i7 = this.mPopupListItemPaddingVertical;
                view.setPadding(0, i7, 0, i7);
            }
        }
        boolean zIsEnabled = isEnabled(i);
        view.setEnabled(zIsEnabled);
        ImageView imageView = viewHolder.mIcon;
        imageView.setImageDrawable(this.mContext.getResources().getDrawable(((PopupListItem) this.mItemList.get(i)).getIconId(), null));
        imageView.setAlpha(zIsEnabled ? 1.0f : 0.3f);
        TextView textView = viewHolder.mTitle;
        String title = ((PopupListItem) this.mItemList.get(i)).getTitle();
        textView.setEnabled(zIsEnabled);
        textView.setText(title);
        textView.setAlpha(zIsEnabled ? 1.0f : 0.3f);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return ((PopupListItem) this.mItemList.get(i)).mIsEnable;
    }
}
