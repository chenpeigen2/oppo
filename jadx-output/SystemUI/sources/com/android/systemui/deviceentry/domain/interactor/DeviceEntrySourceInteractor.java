package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntrySourceInteractor extends FlowDumperImpl {
    private final MutableSharedFlow _attemptEnterDeviceFromDeviceEntryIcon;
    private final MutableSharedFlow attemptEnterDeviceFromDeviceEntryIcon;
    private final Flow deviceEntryFromBiometricSource;

    public DeviceEntrySourceInteractor(KeyguardInteractor keyguardInteractor, DumpManager dumpManager) {
        super(dumpManager, null);
        StateFlow biometricUnlockState = keyguardInteractor.getBiometricUnlockState();
        DeviceEntrySourceInteractor$special$$inlined$map$1 deviceEntrySourceInteractor$special$$inlined$map$1 = new DeviceEntrySourceInteractor$special$$inlined$map$1(1);
        deviceEntrySourceInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = biometricUnlockState;
        VarHandle.storeStoreFence();
        DeviceEntrySourceInteractor$special$$inlined$map$1 deviceEntrySourceInteractor$special$$inlined$map$12 = new DeviceEntrySourceInteractor$special$$inlined$map$1(0);
        deviceEntrySourceInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = deviceEntrySourceInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.deviceEntryFromBiometricSource = dumpWhileCollecting(FlowKt.filterNotNull(deviceEntrySourceInteractor$special$$inlined$map$12), "deviceEntryFromBiometricSource");
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._attemptEnterDeviceFromDeviceEntryIcon = mutableSharedFlowMutableSharedFlow$default;
        this.attemptEnterDeviceFromDeviceEntryIcon = mutableSharedFlowMutableSharedFlow$default;
    }

    public static /* synthetic */ void getDeviceEntryFromBiometricSource$annotations() {
    }

    public final Object attemptEnterDeviceFromDeviceEntryIcon(Continuation continuation) {
        MutableSharedFlow mutableSharedFlow = this._attemptEnterDeviceFromDeviceEntryIcon;
        Unit unit = Unit.INSTANCE;
        Object objEmit = mutableSharedFlow.emit(unit, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : unit;
    }

    public final MutableSharedFlow getAttemptEnterDeviceFromDeviceEntryIcon() {
        return this.attemptEnterDeviceFromDeviceEntryIcon;
    }

    public final Flow getDeviceEntryFromBiometricSource() {
        return this.deviceEntryFromBiometricSource;
    }
}
