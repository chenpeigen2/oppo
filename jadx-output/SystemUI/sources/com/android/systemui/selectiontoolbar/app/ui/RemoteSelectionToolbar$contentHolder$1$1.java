package com.android.systemui.selectiontoolbar.app.ui;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$contentHolder$1$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ RemoteSelectionToolbar this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().removeOnComputeInternalInsetsListener(this.this$0.insetsComputer);
        view.getViewTreeObserver().addOnComputeInternalInsetsListener(this.this$0.insetsComputer);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnComputeInternalInsetsListener(this.this$0.insetsComputer);
    }
}
