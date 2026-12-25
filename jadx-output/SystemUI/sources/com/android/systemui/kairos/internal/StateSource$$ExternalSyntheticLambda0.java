package com.android.systemui.kairos.internal;

import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class StateSource$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StateSource f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StateSource stateSource = this.f$0;
        return TuplesKt.to(stateSource._current.getValue(), Long.valueOf(stateSource.writeEpoch));
    }
}
