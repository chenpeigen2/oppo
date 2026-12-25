package com.android.systemui.statusbar.pipeline.satellite.ui;

import com.android.systemui.statusbar.pipeline.satellite.ui.binder.DeviceBasedSatelliteIconBinder;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarIconView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class DeviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SingleBindableStatusBarIconView f$0;
    public /* synthetic */ DeviceBasedSatelliteViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return DeviceBasedSatelliteIconBinder.INSTANCE.bind(this.f$0, this.f$1);
    }
}
