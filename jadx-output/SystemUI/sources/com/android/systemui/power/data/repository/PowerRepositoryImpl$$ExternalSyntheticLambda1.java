package com.android.systemui.power.data.repository;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PowerRepositoryImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ PowerRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return FlowKt.asSharedFlow(this.f$0.get_wakefulnessEvents());
    }
}
