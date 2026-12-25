package com.android.systemui.keyguard.ui.binder;

import android.window.OnBackInvokedCallback;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1 implements OnBackInvokedCallback {
    public /* synthetic */ AlternateBouncerViewBinder this$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        ((AlternateBouncerDependencies) this.this$0.alternateBouncerDependencies.get()).getViewModel().onBackRequested();
    }
}
