package com.oplus.systemui.keyguard.oneshot;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OneShotObserver$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OneShotObserver f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.isPictorialAutoPlayOn = ((Integer) obj).intValue() == 1;
        return Unit.INSTANCE;
    }
}
