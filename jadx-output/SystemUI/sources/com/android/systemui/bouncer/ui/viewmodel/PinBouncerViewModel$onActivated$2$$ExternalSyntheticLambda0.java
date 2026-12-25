package com.android.systemui.bouncer.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerViewModel$onActivated$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PinBouncerViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.simBouncerInteractor.resetSimPukUserInput();
        return Unit.INSTANCE;
    }
}
