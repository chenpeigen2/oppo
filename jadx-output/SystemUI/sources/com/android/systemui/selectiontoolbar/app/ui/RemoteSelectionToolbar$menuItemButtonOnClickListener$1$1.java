package com.android.systemui.selectiontoolbar.app.ui;

import android.service.selectiontoolbar.SelectionToolbarRenderService;
import android.view.View;
import android.view.selectiontoolbar.ToolbarMenuItem;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$menuItemButtonOnClickListener$1$1 implements Runnable {
    public /* synthetic */ SelectionToolbarRenderService.OnPasteActionCallback $onPasteActionCallback;
    public /* synthetic */ View $v;
    public /* synthetic */ RemoteSelectionToolbar this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Object tag = this.$v.getTag();
        if (tag instanceof ToolbarMenuItem) {
            ToolbarMenuItem toolbarMenuItem = (ToolbarMenuItem) tag;
            int i = toolbarMenuItem.itemId;
            if (i == 16908322 || i == 16908337) {
                this.$onPasteActionCallback.onPasteAction(this.this$0.hostUid);
            }
            this.this$0.callbackWrapper.onMenuItemClicked(toolbarMenuItem.itemIndex);
        }
    }
}
