package com.android.systemui.util.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AnimatedValueKt$toAnimatedValueFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CompletableDeferred f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CompletableDeferred completableDeferred = this.f$0;
        Unit unit = Unit.INSTANCE;
        ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
        return unit;
    }
}
