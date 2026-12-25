package com.android.systemui.lifecycle;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UnlockViewLifecycleOwner$windowFocusListener$1 implements ViewTreeObserver.OnWindowFocusChangeListener {
    public /* synthetic */ UnlockViewLifecycleOwner this$0;

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.this$0.updateState$2();
    }
}
