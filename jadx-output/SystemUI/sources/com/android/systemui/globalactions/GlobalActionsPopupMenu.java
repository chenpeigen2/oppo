package com.android.systemui.globalactions;

import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListPopupWindow;
import android.widget.ListView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GlobalActionsPopupMenu extends ListPopupWindow {
    public ListAdapter mAdapter;
    public Context mContext;
    public int mGlobalActionsSidePadding;
    public int mMaximumWidthThresholdDp;
    public int mMenuVerticalPadding;
    public AdapterView.OnItemLongClickListener mOnItemLongClickListener;

    @Override // android.widget.ListPopupWindow
    public void setAdapter(@Nullable ListAdapter listAdapter) {
        this.mAdapter = listAdapter;
        super.setAdapter(listAdapter);
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.mOnItemLongClickListener = onItemLongClickListener;
    }

    @Override // android.widget.ListPopupWindow
    public final void show() {
        super.show();
        if (this.mOnItemLongClickListener != null) {
            getListView().setOnItemLongClickListener(this.mOnItemLongClickListener);
        }
        ListView listView = getListView();
        this.mContext.getResources();
        setVerticalOffset((-getAnchorView().getHeight()) / 2);
        if (this.mAdapter == null) {
            return;
        }
        int i = Resources.getSystem().getDisplayMetrics().widthPixels;
        float f = i / Resources.getSystem().getDisplayMetrics().density;
        double d = i;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (0.9d * d), Integer.MIN_VALUE);
        int iMax = 0;
        for (int i2 = 0; i2 < this.mAdapter.getCount(); i2++) {
            View view = this.mAdapter.getView(i2, null, listView);
            view.measure(iMakeMeasureSpec, 0);
            iMax = Math.max(view.getMeasuredWidth(), iMax);
        }
        if (f < this.mMaximumWidthThresholdDp) {
            iMax = Math.max(iMax, (int) (d * 0.5d));
        }
        int i3 = this.mMenuVerticalPadding;
        listView.setPadding(0, i3, 0, i3);
        setWidth(iMax);
        if (getAnchorView().getLayoutDirection() == 0) {
            setHorizontalOffset((getAnchorView().getWidth() - this.mGlobalActionsSidePadding) - iMax);
        } else {
            setHorizontalOffset(this.mGlobalActionsSidePadding);
        }
        super.show();
    }
}
