package com.android.systemui.statusbar.pipeline.battery.data.repository;

import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BatteryRepositoryImpl$batteryState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BatteryRepositoryImpl f$0;
    public /* synthetic */ BatteryRepositoryImpl$batteryState$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BatteryRepositoryImpl batteryRepositoryImpl = this.f$0;
        ((BatteryControllerImpl) batteryRepositoryImpl.controller).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
