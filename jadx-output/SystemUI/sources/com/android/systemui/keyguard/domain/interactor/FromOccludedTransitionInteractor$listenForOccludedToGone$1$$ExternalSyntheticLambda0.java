package com.android.systemui.keyguard.domain.interactor;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class FromOccludedTransitionInteractor$listenForOccludedToGone$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FromOccludedTransitionInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf((((Boolean) obj).booleanValue() || ((Boolean) this.f$0.getKeyguardInteractor().isKeyguardShowing().getValue()).booleanValue()) ? false : true);
    }
}
