package com.oplus.systemui.biometrics.ui.binder;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusCredentialPasswordViewBinder$bind$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OnBackInvokedDispatcher f$0;
    public /* synthetic */ OnBackInvokedCallback f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.unregisterOnBackInvokedCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
