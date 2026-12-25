package com.android.systemui.statusbar.pipeline.airplane.data.repository.impl;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AirplaneModeRepositoryImpl$isAirplaneMode$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AirplaneModeRepositoryImpl$isAirplaneMode$1$observer$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AirplaneModeRepositoryImpl$isAirplaneMode$1$observer$1 airplaneModeRepositoryImpl$isAirplaneMode$1$observer$1 = this.f$0;
        Log.i("AirplaneModeRepositoryImpl", "awaitClose");
        airplaneModeRepositoryImpl$isAirplaneMode$1$observer$1.setListening(false);
        return Unit.INSTANCE;
    }
}
