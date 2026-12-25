package com.android.systemui.selectiontoolbar.app.ui;

import android.view.View;
import android.view.selectiontoolbar.ToolbarMenuItem;
import android.widget.AdapterView;
import com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$createOverflowPanel$1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ RemoteSelectionToolbar.OverflowPanel $overflowPanel;
    public /* synthetic */ RemoteSelectionToolbar this$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.this$0.callbackWrapper.onMenuItemClicked(((ToolbarMenuItem) this.$overflowPanel.getAdapter().getItem(i)).itemIndex);
    }
}
