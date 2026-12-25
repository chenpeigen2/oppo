package com.android.systemui.lifecycle;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UnlockViewLifecycleOwner$windowVisibleListener$1 implements ViewTreeObserver.OnWindowVisibilityChangeListener {
    public /* synthetic */ UnlockViewLifecycleOwner this$0;

    @Override // android.view.ViewTreeObserver.OnWindowVisibilityChangeListener
    public final void onWindowVisibilityChanged(int i) {
        this.this$0.updateState$2();
    }
}
