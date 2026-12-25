package com.android.systemui.selectiontoolbar.app.ui;

import android.util.Size;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$insetsComputer$1 implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public /* synthetic */ RemoteSelectionToolbar this$0;

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        int height;
        int width;
        internalInsetsInfo.contentInsets.setEmpty();
        internalInsetsInfo.visibleInsets.setEmpty();
        Size size = this.this$0.mainPanelSize;
        if (size == null) {
            return;
        }
        RemoteSelectionToolbar remoteSelectionToolbar = this.this$0;
        if (!remoteSelectionToolbar.isOverflowOpen || remoteSelectionToolbar.overflowPanelSize == null) {
            int width2 = size.getWidth();
            height = size.getHeight();
            width = width2;
        } else {
            Size size2 = this.this$0.overflowPanelSize;
            size2.getClass();
            width = size2.getWidth();
            Size size3 = this.this$0.overflowPanelSize;
            size3.getClass();
            height = size3.getHeight();
        }
        int x = (int) this.this$0.contentContainer.getX();
        int y = (int) this.this$0.contentContainer.getY();
        internalInsetsInfo.touchableRegion.set(x, y, width + x, height + y);
        internalInsetsInfo.setTouchableInsets(3);
    }
}
