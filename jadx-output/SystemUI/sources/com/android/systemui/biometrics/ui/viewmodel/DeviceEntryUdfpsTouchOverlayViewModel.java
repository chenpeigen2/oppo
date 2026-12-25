package com.android.systemui.biometrics.ui.viewmodel;

import com.android.keyguard.logging.DeviceEntryIconLogger;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.phone.SystemUIDialogManagerExtKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntryUdfpsTouchOverlayViewModel implements UdfpsTouchOverlayViewModel {
    public static final Companion Companion = new Companion();
    private final Flow deviceEntryViewAlphaIsMostlyVisible;
    private final Flow shouldHandleTouches;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceEntryUdfpsTouchOverlayViewModel(DeviceEntryIconViewModel deviceEntryIconViewModel, AlternateBouncerInteractor alternateBouncerInteractor, Lazy lazy, SystemUIDialogManager systemUIDialogManager, Lazy lazy2, DeviceEntryIconLogger deviceEntryIconLogger) {
        Flow deviceEntryViewAlpha = deviceEntryIconViewModel.getDeviceEntryViewAlpha();
        DeviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1 deviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1 = new DeviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1();
        deviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceEntryViewAlpha;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(deviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1);
        this.deviceEntryViewAlphaIsMostlyVisible = flowDistinctUntilChanged;
        this.shouldHandleTouches = FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged, alternateBouncerInteractor.isVisible(), SystemUIDialogManagerExtKt.getHideAffordancesRequest(systemUIDialogManager), deviceEntryIconViewModel.getTransitioningToDozing(), ((SecureLockDeviceInteractor) lazy.get()).getShouldListenForBiometricAuth(), new DeviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1(deviceEntryIconLogger, null)));
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel
    public Flow getShouldHandleTouches() {
        return this.shouldHandleTouches;
    }
}
