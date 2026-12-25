package com.android.systemui.statusbar.pipeline.battery.data.repository;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        return BatteryCallbackState.copy$default((BatteryCallbackState) obj, Integer.valueOf(i), this.f$1, false, false, false, 124);
    }
}
