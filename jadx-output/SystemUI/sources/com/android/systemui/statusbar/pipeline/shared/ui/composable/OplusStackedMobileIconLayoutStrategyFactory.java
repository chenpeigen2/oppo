package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusStackedMobileIconLayoutStrategyFactory {
    private final Lazy cachedStrategy$delegate;

    public OplusStackedMobileIconLayoutStrategyFactory() {
        OplusStackedMobileIconLayoutStrategyFactory$$ExternalSyntheticLambda0 oplusStackedMobileIconLayoutStrategyFactory$$ExternalSyntheticLambda0 = new OplusStackedMobileIconLayoutStrategyFactory$$ExternalSyntheticLambda0();
        oplusStackedMobileIconLayoutStrategyFactory$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.cachedStrategy$delegate = LazyKt__LazyJVMKt.lazy(oplusStackedMobileIconLayoutStrategyFactory$$ExternalSyntheticLambda0);
    }

    private final OplusStackedMobileIconLayoutStrategy getCachedStrategy() {
        return (OplusStackedMobileIconLayoutStrategy) this.cachedStrategy$delegate.getValue();
    }

    public final OplusStackedMobileIconLayoutStrategy getStrategy() {
        return getCachedStrategy();
    }
}
