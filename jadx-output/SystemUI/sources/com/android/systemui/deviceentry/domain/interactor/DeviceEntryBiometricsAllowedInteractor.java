package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryBiometricsAllowedInteractor {
    private final CoroutineScope applicationScope;
    private final Flow isFaceCurrentlyAllowedOnBouncer;
    private final StateFlow isFaceLockedOut;
    private final StateFlow isFingerprintAuthCurrentlyAllowed;
    private final StateFlow isFingerprintCurrentlyAllowedOnBouncer;
    private final StateFlow isFingerprintLockedOut;
    private final StateFlow isStrongFaceAuth;
    private final StateFlow isStrongFaceAuthLockedOut;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor$isFaceCurrentlyAllowedOnBouncer$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function6 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        /* synthetic */ boolean Z$3;
        /* synthetic */ boolean Z$4;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
            boolean zBooleanValue5 = ((Boolean) obj5).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((Continuation) obj6);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            anonymousClass1.Z$3 = zBooleanValue4;
            anonymousClass1.Z$4 = zBooleanValue5;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            boolean z4 = this.Z$3;
            boolean z5 = this.Z$4;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z6 = false;
            if (!z4 ? !(z || !z2 || z3) : !(z || !z2 || !z5)) {
                z6 = true;
            }
            return Boxing.boxBoolean(z6);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor$isFingerprintAuthCurrentlyAllowed$1, reason: invalid class name and case insensitive filesystem */
    final class C13161 extends SuspendLambda implements Function6 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        /* synthetic */ boolean Z$3;
        /* synthetic */ boolean Z$4;
        int label;

        public C13161(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
            boolean zBooleanValue5 = ((Boolean) obj5).booleanValue();
            C13161 c13161 = new C13161((Continuation) obj6);
            c13161.Z$0 = zBooleanValue;
            c13161.Z$1 = zBooleanValue2;
            c13161.Z$2 = zBooleanValue3;
            c13161.Z$3 = zBooleanValue4;
            c13161.Z$4 = zBooleanValue5;
            return c13161.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            boolean z4 = this.Z$3;
            boolean z5 = this.Z$4;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z6 = false;
            if (!z4 ? !(z || !z2 || z3) : !(z || !z2 || !z5)) {
                z6 = true;
            }
            return Boxing.boxBoolean(z6);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor$isFingerprintCurrentlyAllowedOnBouncer$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C13171 extends AdaptedFunctionReference implements Function4 {
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            ((DeviceEntryBiometricsAllowedInteractor) this.receiver).getClass();
            if (!zBooleanValue) {
                zBooleanValue3 = !zBooleanValue2 && zBooleanValue3;
            }
            return Boxing.boxBoolean(zBooleanValue3);
        }
    }

    public DeviceEntryBiometricsAllowedInteractor(CoroutineScope coroutineScope, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, FacePropertyRepository facePropertyRepository, Lazy lazy) {
        this.applicationScope = coroutineScope;
        StateFlow stateFlowIsLockedOut = deviceEntryFaceAuthInteractor.isLockedOut();
        this.isFaceLockedOut = stateFlowIsLockedOut;
        StateFlow sensorInfo = facePropertyRepository.getSensorInfo();
        DeviceEntryBiometricsAllowedInteractor$special$$inlined$map$1 deviceEntryBiometricsAllowedInteractor$special$$inlined$map$1 = new DeviceEntryBiometricsAllowedInteractor$special$$inlined$map$1();
        deviceEntryBiometricsAllowedInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = sensorInfo;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) facePropertyRepository.getSensorInfo().getValue();
        StateFlow stateFlowStateIn = FlowKt.stateIn(deviceEntryBiometricsAllowedInteractor$special$$inlined$map$1, coroutineScope, sharingStartedWhileSubscribed$default, Boolean.valueOf((faceSensorInfo != null ? faceSensorInfo.getStrength() : null) == SensorStrength.STRONG));
        this.isStrongFaceAuth = stateFlowStateIn;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn, stateFlowIsLockedOut, new DeviceEntryBiometricsAllowedInteractor$isStrongFaceAuthLockedOut$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((Boolean) stateFlowStateIn.getValue()).booleanValue() && ((Boolean) stateFlowIsLockedOut.getValue()).booleanValue()));
        this.isStrongFaceAuthLockedOut = stateFlowStateIn2;
        StateFlow stateFlowIsLockedOut2 = deviceEntryFingerprintAuthInteractor.isLockedOut();
        this.isFingerprintLockedOut = stateFlowIsLockedOut2;
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(FlowKt.combine(stateFlowIsLockedOut2, deviceEntryBiometricSettingsInteractor.getFingerprintAuthCurrentlyAllowed(), stateFlowStateIn2, ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled(), ((SecureLockDeviceInteractor) lazy.get()).getShouldListenForBiometricAuth(), new C13161(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf((((Boolean) stateFlowIsLockedOut2.getValue()).booleanValue() || ((Boolean) stateFlowStateIn2.getValue()).booleanValue() || !((Boolean) deviceEntryBiometricSettingsInteractor.getFingerprintAuthCurrentlyAllowed().getValue()).booleanValue()) ? false : true));
        this.isFingerprintAuthCurrentlyAllowed = stateFlowStateIn3;
        Flow flowCombine = FlowKt.combine(((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled(), deviceEntryFingerprintAuthInteractor.isSensorUnderDisplay(), stateFlowStateIn3, new C13171(4, this, DeviceEntryBiometricsAllowedInteractor.class, "getIsFingerprintCurrentlyAllowedOnBouncer", "getIsFingerprintCurrentlyAllowedOnBouncer(ZZZ)Z", 4));
        SharingStarted sharingStartedWhileSubscribed$default2 = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        boolean zBooleanValue = ((Boolean) ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled().getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) deviceEntryFingerprintAuthInteractor.isSensorUnderDisplay().getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) stateFlowStateIn3.getValue()).booleanValue();
        this.isFingerprintCurrentlyAllowedOnBouncer = FlowKt.stateIn(flowCombine, coroutineScope, sharingStartedWhileSubscribed$default2, Boolean.valueOf(zBooleanValue ? zBooleanValue3 : !zBooleanValue2 && zBooleanValue3));
        this.isFaceCurrentlyAllowedOnBouncer = FlowKt.combine(stateFlowIsLockedOut, deviceEntryBiometricSettingsInteractor.getFaceAuthCurrentlyAllowed(), stateFlowStateIn2, ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled(), ((SecureLockDeviceInteractor) lazy.get()).getShouldListenForBiometricAuth(), new AnonymousClass1(null));
    }

    public final Flow isFaceCurrentlyAllowedOnBouncer() {
        return this.isFaceCurrentlyAllowedOnBouncer;
    }

    public final StateFlow isFaceLockedOut() {
        return this.isFaceLockedOut;
    }

    public final StateFlow isFingerprintAuthCurrentlyAllowed() {
        return this.isFingerprintAuthCurrentlyAllowed;
    }

    public final StateFlow isFingerprintCurrentlyAllowedOnBouncer() {
        return this.isFingerprintCurrentlyAllowedOnBouncer;
    }

    public final StateFlow isFingerprintLockedOut() {
        return this.isFingerprintLockedOut;
    }

    public final StateFlow isStrongFaceAuth() {
        return this.isStrongFaceAuth;
    }
}
