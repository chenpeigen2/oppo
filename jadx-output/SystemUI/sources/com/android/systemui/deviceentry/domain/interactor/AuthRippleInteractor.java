package com.android.systemui.deviceentry.domain.interactor;

import android.graphics.PointF;
import android.hardware.biometrics.BiometricSourceType;
import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.biometrics.domain.interactor.PeripheralFpsInteractor;
import com.android.systemui.biometrics.domain.interactor.SideFpsSensorInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthRippleInteractor {
    private final MutableStateFlow _adbCommandCustomSensorLocation;
    private MutableStateFlow _adbCommandRippleSource;
    private MutableStateFlow _showAdbCommandRipple;
    private final Flow adbCommandRipple;
    private final CoroutineScope backgroundScope;
    private final StateFlow dwellRipplePhase;
    private final Flow faceSensorOrigin;
    private final Channel rippleEvents;
    private final StateFlow sensorOrigin;
    private final Flow sfpsSensorLocation;
    private final Flow showUnlockRipple;
    private final Flow showUnlockRippleFromBiometricUnlock;
    private final Flow showUnlockRippleFromDeviceEntryIcon;
    private final Flow successfulEntryFromDeviceEntryIcon;
    private final StateFlow udfpsLocation;
    private final StateFlow udfpsRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AuthRippleEvent {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class FadeOut implements AuthRippleEvent {
            public static final FadeOut INSTANCE = new FadeOut();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof FadeOut);
            }

            public final int hashCode() {
                return -1410332763;
            }

            public String toString() {
                return "FadeOut";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class PlayUnlockRipple implements AuthRippleEvent {
            public static final PlayUnlockRipple INSTANCE = new PlayUnlockRipple();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof PlayUnlockRipple);
            }

            public final int hashCode() {
                return 2109962453;
            }

            public String toString() {
                return "PlayUnlockRipple";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PulseOut implements AuthRippleEvent {
            public static final PulseOut INSTANCE = new PulseOut();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof PulseOut);
            }

            public final int hashCode() {
                return 290377442;
            }

            public String toString() {
                return "PulseOut";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Reset implements AuthRippleEvent {
            public static final Reset INSTANCE = new Reset();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Reset);
            }

            public final int hashCode() {
                return 1949410946;
            }

            public String toString() {
                return "Reset";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Retract implements AuthRippleEvent {
            public static final Retract INSTANCE = new Retract();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Retract);
            }

            public final int hashCode() {
                return 779473780;
            }

            public String toString() {
                return "Retract";
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DwellRipplePhase {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DwellRipplePhase[] $VALUES;
        public static final DwellRipplePhase FADE_OUT;
        public static final DwellRipplePhase IDLE;
        public static final DwellRipplePhase PULSE_OUT;
        public static final DwellRipplePhase RETRACT;

        static {
            DwellRipplePhase dwellRipplePhase = new DwellRipplePhase("IDLE", 0);
            IDLE = dwellRipplePhase;
            DwellRipplePhase dwellRipplePhase2 = new DwellRipplePhase("PULSE_OUT", 1);
            PULSE_OUT = dwellRipplePhase2;
            DwellRipplePhase dwellRipplePhase3 = new DwellRipplePhase("FADE_OUT", 2);
            FADE_OUT = dwellRipplePhase3;
            DwellRipplePhase dwellRipplePhase4 = new DwellRipplePhase("RETRACT", 3);
            RETRACT = dwellRipplePhase4;
            DwellRipplePhase[] dwellRipplePhaseArr = {dwellRipplePhase, dwellRipplePhase2, dwellRipplePhase3, dwellRipplePhase4};
            $VALUES = dwellRipplePhaseArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dwellRipplePhaseArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DwellRipplePhase valueOf(String str) {
            return (DwellRipplePhase) Enum.valueOf(DwellRipplePhase.class, str);
        }

        public static DwellRipplePhase[] values() {
            return (DwellRipplePhase[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricUnlockSource.values().length];
            try {
                BiometricUnlockSource.Companion companion = BiometricUnlockSource.Companion;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BiometricUnlockSource.Companion companion2 = BiometricUnlockSource.Companion;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AuthRippleInteractor(DeviceEntrySourceInteractor deviceEntrySourceInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardInteractor keyguardInteractor, SideFpsSensorInteractor sideFpsSensorInteractor, FacePropertyRepository facePropertyRepository, PeripheralFpsInteractor peripheralFpsInteractor, CoroutineScope coroutineScope) {
        this.backgroundScope = coroutineScope;
        MutableSharedFlow attemptEnterDeviceFromDeviceEntryIcon = deviceEntrySourceInteractor.getAttemptEnterDeviceFromDeviceEntryIcon();
        int i = 0;
        AuthRippleInteractor$special$$inlined$map$1 authRippleInteractor$special$$inlined$map$1 = new AuthRippleInteractor$special$$inlined$map$1(i);
        authRippleInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = attemptEnterDeviceFromDeviceEntryIcon;
        authRippleInteractor$special$$inlined$map$1.$keyguardInteractor$inlined = keyguardInteractor;
        VarHandle.storeStoreFence();
        int i2 = 1;
        AuthRippleInteractor$special$$inlined$map$2 authRippleInteractor$special$$inlined$map$2 = new AuthRippleInteractor$special$$inlined$map$2(i2);
        authRippleInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = authRippleInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        AuthRippleInteractor$special$$inlined$map$2 authRippleInteractor$special$$inlined$map$22 = new AuthRippleInteractor$special$$inlined$map$2(i);
        authRippleInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = authRippleInteractor$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.successfulEntryFromDeviceEntryIcon = authRippleInteractor$special$$inlined$map$22;
        Flow flowTransformLatest = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsSupported(), new AuthRippleInteractor$special$$inlined$flatMapLatest$1(null, this));
        this.showUnlockRippleFromDeviceEntryIcon = flowTransformLatest;
        Flow deviceEntryFromBiometricSource = deviceEntrySourceInteractor.getDeviceEntryFromBiometricSource();
        this.showUnlockRippleFromBiometricUnlock = deviceEntryFromBiometricSource;
        Flow flowFilterNotNull = FlowKt.filterNotNull(sideFpsSensorInteractor.getSensorLocation());
        AuthRippleInteractor$special$$inlined$map$3 authRippleInteractor$special$$inlined$map$3 = new AuthRippleInteractor$special$$inlined$map$3(i);
        authRippleInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flowFilterNotNull;
        VarHandle.storeStoreFence();
        this.sfpsSensorLocation = authRippleInteractor$special$$inlined$map$3;
        Flow flowFilterNotNull2 = FlowKt.filterNotNull(facePropertyRepository.getSensorLocation());
        AuthRippleInteractor$special$$inlined$map$3 authRippleInteractor$special$$inlined$map$32 = new AuthRippleInteractor$special$$inlined$map$3(4);
        authRippleInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = flowFilterNotNull2;
        VarHandle.storeStoreFence();
        this.faceSensorOrigin = authRippleInteractor$special$$inlined$map$32;
        Channel channelChannel$default = ChannelKt.Channel$default(-1, 6, null);
        this.rippleEvents = channelChannel$default;
        this._adbCommandCustomSensorLocation = StateFlowKt.MutableStateFlow(null);
        this._adbCommandRippleSource = StateFlowKt.MutableStateFlow(null);
        this._showAdbCommandRipple = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        Flow flowFilterNotNull3 = FlowKt.filterNotNull(deviceEntryUdfpsInteractor.getUdfpsLocation());
        AuthRippleInteractor$special$$inlined$map$3 authRippleInteractor$special$$inlined$map$33 = new AuthRippleInteractor$special$$inlined$map$3(5);
        authRippleInteractor$special$$inlined$map$33.$this_unsafeTransform$inlined = flowFilterNotNull3;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.udfpsLocation = FlowKt.stateIn(authRippleInteractor$special$$inlined$map$33, coroutineScope, companion.getEagerly(), new PointF());
        Flow flowFilterNotNull4 = FlowKt.filterNotNull(deviceEntryUdfpsInteractor.getUdfpsLocation());
        AuthRippleInteractor$special$$inlined$map$3 authRippleInteractor$special$$inlined$map$34 = new AuthRippleInteractor$special$$inlined$map$3(6);
        authRippleInteractor$special$$inlined$map$34.$this_unsafeTransform$inlined = flowFilterNotNull4;
        VarHandle.storeStoreFence();
        this.udfpsRadius = FlowKt.stateIn(authRippleInteractor$special$$inlined$map$34, coroutineScope, companion.getEagerly(), Float.valueOf(0.0f));
        MutableStateFlow mutableStateFlow = this._showAdbCommandRipple;
        int i3 = 2;
        AuthRippleInteractor$special$$inlined$map$3 authRippleInteractor$special$$inlined$map$35 = new AuthRippleInteractor$special$$inlined$map$3(i3);
        authRippleInteractor$special$$inlined$map$35.$this_unsafeTransform$inlined = mutableStateFlow;
        VarHandle.storeStoreFence();
        Flow flowCombine = FlowKt.combine(authRippleInteractor$special$$inlined$map$35, this._adbCommandRippleSource, AuthRippleInteractor$adbCommandRipple$4.INSTANCE);
        AuthRippleInteractor$special$$inlined$map$3 authRippleInteractor$special$$inlined$map$36 = new AuthRippleInteractor$special$$inlined$map$3(7);
        authRippleInteractor$special$$inlined$map$36.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.adbCommandRipple = authRippleInteractor$special$$inlined$map$36;
        Flow flowMerge = FlowKt.merge(flowTransformLatest, deviceEntryFromBiometricSource, authRippleInteractor$special$$inlined$map$36);
        AuthRippleInteractor$special$$inlined$map$1 authRippleInteractor$special$$inlined$map$12 = new AuthRippleInteractor$special$$inlined$map$1(i2);
        authRippleInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowMerge;
        authRippleInteractor$special$$inlined$map$12.$keyguardInteractor$inlined = this;
        VarHandle.storeStoreFence();
        this.showUnlockRipple = authRippleInteractor$special$$inlined$map$12;
        this.sensorOrigin = FlowKt.stateIn(FlowKt.filterNotNull(FlowKt.transformLatest(authRippleInteractor$special$$inlined$map$12, new AuthRippleInteractor$special$$inlined$flatMapLatest$2(null, deviceEntryUdfpsInteractor, peripheralFpsInteractor, this))), coroutineScope, companion.getEagerly(), new PointF());
        Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(channelChannel$default);
        Flow flowIsKeyguardVisible = keyguardInteractor.isKeyguardVisible();
        AuthRippleInteractor$special$$inlined$map$3 authRippleInteractor$special$$inlined$map$37 = new AuthRippleInteractor$special$$inlined$map$3(3);
        authRippleInteractor$special$$inlined$map$37.$this_unsafeTransform$inlined = flowIsKeyguardVisible;
        VarHandle.storeStoreFence();
        AuthRippleInteractor$special$$inlined$map$2 authRippleInteractor$special$$inlined$map$23 = new AuthRippleInteractor$special$$inlined$map$2(i3);
        authRippleInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = authRippleInteractor$special$$inlined$map$37;
        VarHandle.storeStoreFence();
        Flow flowMerge2 = FlowKt.merge(flowReceiveAsFlow, authRippleInteractor$special$$inlined$map$23);
        DwellRipplePhase dwellRipplePhase = DwellRipplePhase.IDLE;
        this.dwellRipplePhase = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.scan(flowMerge2, dwellRipplePhase, new AuthRippleInteractor$dwellRipplePhase$3(3, null))), coroutineScope, companion.getEagerly(), dwellRipplePhase);
    }

    public static /* synthetic */ void getSensorOrigin$annotations() {
    }

    private static /* synthetic */ void getShowUnlockRippleFromDeviceEntryIcon$annotations() {
    }

    public final StateFlow getDwellRipplePhase() {
        return this.dwellRipplePhase;
    }

    public final StateFlow getSensorOrigin() {
        return this.sensorOrigin;
    }

    public final Flow getShowUnlockRipple() {
        return this.showUnlockRipple;
    }

    public final StateFlow getUdfpsLocation() {
        return this.udfpsLocation;
    }

    public final StateFlow getUdfpsRadius() {
        return this.udfpsRadius;
    }

    public final void resetAdbTriggeredRipple() {
        this._showAdbCommandRipple.setValue(Boolean.FALSE);
    }

    public final void sendAdbCommand(BiometricSourceType biometricSourceType) {
        this._showAdbCommandRipple.setValue(Boolean.TRUE);
        this._adbCommandRippleSource.setValue(BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
    }

    public final void sendAuthRippleEvent(AuthRippleEvent authRippleEvent) {
        this.rippleEvents.mo11133trySendJP2dKIU(authRippleEvent);
    }

    public final void setSensorLocation(PointF pointF) {
        this._adbCommandCustomSensorLocation.setValue(pointF);
    }
}
