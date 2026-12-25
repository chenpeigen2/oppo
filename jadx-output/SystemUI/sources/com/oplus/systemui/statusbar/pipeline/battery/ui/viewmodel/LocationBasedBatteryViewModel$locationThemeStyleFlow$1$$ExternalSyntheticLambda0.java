package com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class LocationBasedBatteryViewModel$locationThemeStyleFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LocationBasedBatteryViewModel f$0;
    public /* synthetic */ LocationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.f$0;
        locationBasedBatteryViewModel.configurationController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
