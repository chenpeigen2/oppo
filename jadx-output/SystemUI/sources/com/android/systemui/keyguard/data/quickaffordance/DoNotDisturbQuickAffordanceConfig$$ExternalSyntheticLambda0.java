package com.android.systemui.keyguard.data.quickaffordance;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DoNotDisturbQuickAffordanceConfig f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DoNotDisturbQuickAffordanceConfig doNotDisturbQuickAffordanceConfig = this.f$0;
        return FlowKt.stateIn(doNotDisturbQuickAffordanceConfig.interactor.isZenAvailable(), doNotDisturbQuickAffordanceConfig.backgroundScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }
}
