package com.android.systemui.statusbar.pipeline.satellite.ui;

import android.content.Context;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarIconView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DeviceBasedSatelliteBindableIcon$initializer$1 implements ModernStatusBarViewCreator {
    public /* synthetic */ DeviceBasedSatelliteViewModel $viewModel;
    public /* synthetic */ DeviceBasedSatelliteBindableIcon this$0;

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator
    public final ModernStatusBarView createAndBind(Context context) {
        SingleBindableStatusBarIconView singleBindableStatusBarIconViewCreateView = SingleBindableStatusBarIconView.Companion.createView(context);
        DeviceBasedSatelliteBindableIcon deviceBasedSatelliteBindableIcon = this.this$0;
        DeviceBasedSatelliteViewModel deviceBasedSatelliteViewModel = this.$viewModel;
        String slot = deviceBasedSatelliteBindableIcon.getSlot();
        DeviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0 deviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0();
        deviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$0 = singleBindableStatusBarIconViewCreateView;
        deviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$1 = deviceBasedSatelliteViewModel;
        VarHandle.storeStoreFence();
        singleBindableStatusBarIconViewCreateView.initView(slot, deviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0);
        return singleBindableStatusBarIconViewCreateView;
    }
}
