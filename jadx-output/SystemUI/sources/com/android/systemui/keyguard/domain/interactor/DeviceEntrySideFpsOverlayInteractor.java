package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntrySideFpsOverlayInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DeviceEntrySideFpsOverlayInteractor";
    private final Context context;
    private final Flow isBiometricAuthRequestedForSecureLockDevice;
    private final Flow isBouncerOverlayActive;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final PrimaryBouncerInteractor primaryBouncerInteractor;
    private final SceneInteractor sceneInteractor;
    private final Flow showIndicatorForAlternateBouncer;
    private final Flow showIndicatorForDeviceEntry;
    private final Flow showIndicatorForPrimaryBouncer;
    private final Flow showIndicatorForSecureLockDeviceBiometricAuth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceEntrySideFpsOverlayInteractor(Context context, DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, SceneInteractor sceneInteractor, PrimaryBouncerInteractor primaryBouncerInteractor, SecureLockDeviceInteractor secureLockDeviceInteractor, AlternateBouncerInteractor alternateBouncerInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.context = context;
        this.sceneInteractor = sceneInteractor;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        Flow flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
        this.isBouncerOverlayActive = flowFlowOf;
        StateFlow requiresStrongBiometricAuthForSecureLockDevice = secureLockDeviceInteractor.getRequiresStrongBiometricAuthForSecureLockDevice();
        this.isBiometricAuthRequestedForSecureLockDevice = requiresStrongBiometricAuthForSecureLockDevice;
        DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2 deviceEntrySideFpsOverlayInteractor$special$$inlined$map$2 = new DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2(0);
        deviceEntrySideFpsOverlayInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = requiresStrongBiometricAuthForSecureLockDevice;
        deviceEntrySideFpsOverlayInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowOnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(deviceEntrySideFpsOverlayInteractor$special$$inlined$map$2), new DeviceEntrySideFpsOverlayInteractor$showIndicatorForSecureLockDeviceBiometricAuth$2(2, null));
        this.showIndicatorForSecureLockDeviceBiometricAuth = flowOnEach;
        StateFlow stateFlowIsShowing = primaryBouncerInteractor.isShowing();
        Flow startingToHide = primaryBouncerInteractor.getStartingToHide();
        Flow flowFilterNotNull = FlowKt.filterNotNull(primaryBouncerInteractor.getStartingDisappearAnimation());
        Flow shouldUpdateIndicatorVisibility = deviceEntryFingerprintAuthRepository.getShouldUpdateIndicatorVisibility();
        DeviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1 deviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1 = new DeviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1();
        deviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = shouldUpdateIndicatorVisibility;
        VarHandle.storeStoreFence();
        Flow flowMerge = FlowKt.merge(stateFlowIsShowing, startingToHide, flowFilterNotNull, flowFlowOf, deviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1);
        DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2 deviceEntrySideFpsOverlayInteractor$special$$inlined$map$22 = new DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2(1);
        deviceEntrySideFpsOverlayInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = flowMerge;
        deviceEntrySideFpsOverlayInteractor$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowOnEach2 = FlowKt.onEach(deviceEntrySideFpsOverlayInteractor$special$$inlined$map$22, new DeviceEntrySideFpsOverlayInteractor$showIndicatorForPrimaryBouncer$3(2, null));
        this.showIndicatorForPrimaryBouncer = flowOnEach2;
        Flow flowOnEach3 = FlowKt.onEach(alternateBouncerInteractor.isVisible(), new DeviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1(2, null));
        this.showIndicatorForAlternateBouncer = flowOnEach3;
        this.showIndicatorForDeviceEntry = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(flowOnEach2, flowOnEach3, flowOnEach, new DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$1(4, null))), new DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2(2, null));
    }

    public static final boolean access$isBouncerActive(DeviceEntrySideFpsOverlayInteractor deviceEntrySideFpsOverlayInteractor) {
        return deviceEntrySideFpsOverlayInteractor.primaryBouncerInteractor.isBouncerShowing() && !deviceEntrySideFpsOverlayInteractor.primaryBouncerInteractor.isAnimatingAway();
    }

    public final Flow getShowIndicatorForDeviceEntry() {
        return this.showIndicatorForDeviceEntry;
    }

    public final Flow getShowIndicatorForSecureLockDeviceBiometricAuth() {
        return this.showIndicatorForSecureLockDeviceBiometricAuth;
    }
}
