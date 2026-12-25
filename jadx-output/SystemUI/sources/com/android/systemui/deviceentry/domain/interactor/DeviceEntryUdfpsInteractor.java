package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DeviceEntryUdfpsInteractor {
    private final FingerprintPropertyInteractor fingerprintPropertyInteractor;
    private final Flow isListeningForUdfps;
    private final Flow isUdfpsEnrolledAndEnabled;
    private final StateFlow isUdfpsSupported;
    private final Flow udfpsLocation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor$isUdfpsEnrolledAndEnabled$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public DeviceEntryUdfpsInteractor(FingerprintPropertyInteractor fingerprintPropertyInteractor, DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, BiometricSettingsRepository biometricSettingsRepository) {
        this.fingerprintPropertyInteractor = fingerprintPropertyInteractor;
        StateFlow stateFlowIsUdfps = fingerprintPropertyInteractor.isUdfps();
        this.isUdfpsSupported = stateFlowIsUdfps;
        this.isUdfpsEnrolledAndEnabled = FlowKt.combine(stateFlowIsUdfps, biometricSettingsRepository.isFingerprintEnrolledAndEnabled(), new AnonymousClass1(3, null));
        this.isListeningForUdfps = FlowKt.transformLatest(stateFlowIsUdfps, new DeviceEntryUdfpsInteractor$special$$inlined$flatMapLatest$1(null, deviceEntryFingerprintAuthRepository));
        this.udfpsLocation = FlowKt.transformLatest(stateFlowIsUdfps, new DeviceEntryUdfpsInteractor$special$$inlined$flatMapLatest$2(null, this));
    }

    public final float getScaleFactor() {
        return this.fingerprintPropertyInteractor.getScaleFactor();
    }

    public final Flow getUdfpsLocation() {
        return this.udfpsLocation;
    }

    public final Flow isListeningForUdfps() {
        return this.isListeningForUdfps;
    }

    public final Flow isUdfpsEnrolledAndEnabled() {
        return this.isUdfpsEnrolledAndEnabled;
    }

    public final StateFlow isUdfpsSupported() {
        return this.isUdfpsSupported;
    }
}
