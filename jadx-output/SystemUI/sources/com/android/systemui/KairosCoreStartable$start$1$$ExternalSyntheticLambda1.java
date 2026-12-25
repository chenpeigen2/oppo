package com.android.systemui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KairosCoreStartable$start$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ KairosCoreStartable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CompletableDeferred completableDeferred = this.f$0.started;
        Unit unit = Unit.INSTANCE;
        ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
        return unit;
    }
}
