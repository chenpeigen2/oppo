package com.android.systemui.controls.management;

import android.window.OnBackInvokedCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsEditingActivity$mOnBackInvokedCallback$1 implements OnBackInvokedCallback {
    public /* synthetic */ ControlsEditingActivity this$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.this$0.animateExitAndFinish();
    }
}
