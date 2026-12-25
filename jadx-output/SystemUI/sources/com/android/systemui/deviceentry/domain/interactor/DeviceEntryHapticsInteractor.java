package com.android.systemui.deviceentry.domain.interactor;

import com.android.keyguard.logging.BiometricUnlockLogger;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyevent.domain.interactor.KeyEventInteractor;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryHapticsInteractor extends FlowDumperImpl {
    private final Flow lastPowerButtonWakeup;
    private final BiometricUnlockLogger logger;
    private final Flow playErrorHaptic;
    private final Flow playErrorHapticForBiometricFailure;
    private final Flow playSuccessHapticOnDeviceEntry;
    private final Flow playSuccessHapticOnDeviceEntryFromBiometricSource;
    private final Flow playSuccessHapticOnDeviceEntryFromDeviceEntryIcon;
    private final Flow powerButtonDown;
    private final Flow powerButtonSideFpsEnrolled;
    public final long recentPowerButtonPressThresholdMs;
    private final SystemClock systemClock;

    public DeviceEntryHapticsInteractor(BiometricSettingsRepository biometricSettingsRepository, DeviceEntryBiometricAuthInteractor deviceEntryBiometricAuthInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, DeviceEntrySourceInteractor deviceEntrySourceInteractor, FingerprintPropertyRepository fingerprintPropertyRepository, KeyEventInteractor keyEventInteractor, BiometricUnlockLogger biometricUnlockLogger, PowerInteractor powerInteractor, KeyguardInteractor keyguardInteractor, SystemClock systemClock, DumpManager dumpManager) {
        super(dumpManager, null);
        this.logger = biometricUnlockLogger;
        this.systemClock = systemClock;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combineTransform(fingerprintPropertyRepository.getSensorType(), biometricSettingsRepository.isFingerprintEnrolledAndEnabled(), new DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1(4, null)));
        this.powerButtonSideFpsEnrolled = flowDistinctUntilChanged;
        Flow flowIsPowerButtonDown = keyEventInteractor.isPowerButtonDown();
        this.powerButtonDown = flowIsPowerButtonDown;
        StateFlow detailedWakefulness = powerInteractor.getDetailedWakefulness();
        int i = 1;
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$2 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(i);
        deviceEntryHapticsInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = detailedWakefulness;
        VarHandle.storeStoreFence();
        int i2 = 0;
        DeviceEntryHapticsInteractor$special$$inlined$map$1 deviceEntryHapticsInteractor$special$$inlined$map$1 = new DeviceEntryHapticsInteractor$special$$inlined$map$1(i2);
        deviceEntryHapticsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$map$2;
        deviceEntryHapticsInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(deviceEntryHapticsInteractor$special$$inlined$map$1, new DeviceEntryHapticsInteractor$lastPowerButtonWakeup$3(this, null));
        this.lastPowerButtonWakeup = flowOnStart;
        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(deviceEntrySourceInteractor.getDeviceEntryFromBiometricSource(), FlowKt.combine(flowDistinctUntilChanged, flowIsPowerButtonDown, flowOnStart, DeviceEntryHapticsInteractor$playSuccessHapticOnDeviceEntryFromBiometricSource$3.INSTANCE));
        DeviceEntryHapticsInteractor$special$$inlined$filter$2 deviceEntryHapticsInteractor$special$$inlined$filter$2 = new DeviceEntryHapticsInteractor$special$$inlined$filter$2(i2);
        deviceEntryHapticsInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = flowSample;
        deviceEntryHapticsInteractor$special$$inlined$filter$2.this$0 = this;
        VarHandle.storeStoreFence();
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$22 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(i2);
        deviceEntryHapticsInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$filter$2;
        VarHandle.storeStoreFence();
        this.playSuccessHapticOnDeviceEntryFromBiometricSource = deviceEntryHapticsInteractor$special$$inlined$map$22;
        MutableSharedFlow attemptEnterDeviceFromDeviceEntryIcon = deviceEntrySourceInteractor.getAttemptEnterDeviceFromDeviceEntryIcon();
        DeviceEntryHapticsInteractor$special$$inlined$map$1 deviceEntryHapticsInteractor$special$$inlined$map$12 = new DeviceEntryHapticsInteractor$special$$inlined$map$1(i);
        deviceEntryHapticsInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = attemptEnterDeviceFromDeviceEntryIcon;
        deviceEntryHapticsInteractor$special$$inlined$map$12.this$0 = keyguardInteractor;
        VarHandle.storeStoreFence();
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$23 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(2);
        deviceEntryHapticsInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$24 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(3);
        deviceEntryHapticsInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$map$23;
        VarHandle.storeStoreFence();
        this.playSuccessHapticOnDeviceEntryFromDeviceEntryIcon = deviceEntryHapticsInteractor$special$$inlined$map$24;
        this.playSuccessHapticOnDeviceEntry = dumpWhileCollecting(FlowKt.merge(deviceEntryHapticsInteractor$special$$inlined$map$22, deviceEntryHapticsInteractor$special$$inlined$map$24), "playSuccessHaptic");
        Flow flowMerge = FlowKt.merge(deviceEntryFingerprintAuthInteractor.getFingerprintFailure(), deviceEntryBiometricAuthInteractor.getFaceOnlyFaceFailure());
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$25 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(4);
        deviceEntryHapticsInteractor$special$$inlined$map$25.$this_unsafeTransform$inlined = flowMerge;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting = dumpWhileCollecting(deviceEntryHapticsInteractor$special$$inlined$map$25, "playErrorHapticForBiometricFailure");
        this.playErrorHapticForBiometricFailure = flowDumpWhileCollecting;
        Flow flowSample2 = com.android.systemui.util.kotlin.FlowKt.sample(flowDumpWhileCollecting, FlowKt.combine(flowDistinctUntilChanged, flowIsPowerButtonDown, DeviceEntryHapticsInteractor$playErrorHaptic$3.INSTANCE));
        DeviceEntryHapticsInteractor$special$$inlined$filter$2 deviceEntryHapticsInteractor$special$$inlined$filter$22 = new DeviceEntryHapticsInteractor$special$$inlined$filter$2(i);
        deviceEntryHapticsInteractor$special$$inlined$filter$22.$this_unsafeTransform$inlined = flowSample2;
        deviceEntryHapticsInteractor$special$$inlined$filter$22.this$0 = this;
        VarHandle.storeStoreFence();
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$26 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(5);
        deviceEntryHapticsInteractor$special$$inlined$map$26.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$filter$22;
        VarHandle.storeStoreFence();
        this.playErrorHaptic = dumpWhileCollecting(deviceEntryHapticsInteractor$special$$inlined$map$26, "playErrorHaptic");
        this.recentPowerButtonPressThresholdMs = 400L;
    }

    public final Flow getPlayErrorHaptic() {
        return this.playErrorHaptic;
    }

    public final Flow getPlaySuccessHapticOnDeviceEntry() {
        return this.playSuccessHapticOnDeviceEntry;
    }
}
