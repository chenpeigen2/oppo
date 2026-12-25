package com.android.systemui.statusbar.pipeline.satellite.data;

import com.android.systemui.demomode.DemoMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DeviceBasedSatelliteRepositorySwitcher$isDemoMode$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DeviceBasedSatelliteRepositorySwitcher f$0;
    public /* synthetic */ DeviceBasedSatelliteRepositorySwitcher$isDemoMode$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DeviceBasedSatelliteRepositorySwitcher deviceBasedSatelliteRepositorySwitcher = this.f$0;
        deviceBasedSatelliteRepositorySwitcher.demoModeController.removeCallback((DemoMode) this.f$1);
        return Unit.INSTANCE;
    }
}
