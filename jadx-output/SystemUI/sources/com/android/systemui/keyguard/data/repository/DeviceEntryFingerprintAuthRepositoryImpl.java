package com.android.systemui.keyguard.data.repository;

import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl implements DeviceEntryFingerprintAuthRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "DeviceEntryFingerprintAuthRepositoryImpl";
    private final AuthController authController;
    private final StateFlow isEngaged;
    private final Lazy isLockedOut$delegate;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final CoroutineDispatcher mainDispatcher;
    private final Flow shouldUpdateIndicatorVisibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepositoryImpl$isRunning$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DeviceEntryFingerprintAuthRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1 deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1 = new DeviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1();
                deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DeviceEntryFingerprintAuthRepositoryImpl.this.getKeyguardUpdateMonitor().registerCallback(deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1);
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(DeviceEntryFingerprintAuthRepositoryImpl.this.getKeyguardUpdateMonitor().isFingerprintDetectionRunning()), DeviceEntryFingerprintAuthRepositoryImpl.TAG, "Initial fingerprint running state");
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl = DeviceEntryFingerprintAuthRepositoryImpl.this;
                DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 = new DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0(5);
                deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$1 = deviceEntryFingerprintAuthRepositoryImpl;
                deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$0 = deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public DeviceEntryFingerprintAuthRepositoryImpl(AuthController authController, KeyguardUpdateMonitor keyguardUpdateMonitor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.authController = authController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mainDispatcher = coroutineDispatcher;
        int i = 0;
        DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 = new DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0(i);
        deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$0 = coroutineScope;
        deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.isLockedOut$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0);
        Flow authenticationStatus = getAuthenticationStatus();
        DeviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1 deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1 = new DeviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1(i);
        deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = authenticationStatus;
        VarHandle.storeStoreFence();
        Flow flowFilterNotNull = FlowKt.filterNotNull(deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1);
        DeviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1 deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$12 = new DeviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1(1);
        deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowFilterNotNull;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isEngaged = FlowKt.stateIn(deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.FALSE);
        this.shouldUpdateIndicatorVisibility = FlowKt.shareIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BiometricType getFpSensorType() {
        if (this.authController.isUdfpsSupported()) {
            return BiometricType.UNDER_DISPLAY_FINGERPRINT;
        }
        if (this.authController.isSfpsSupported()) {
            return BiometricType.SIDE_FINGERPRINT;
        }
        List list = this.authController.mFpProps;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((FingerprintSensorPropertiesInternal) it.next()).sensorType == 1) {
                    return BiometricType.REAR_FINGERPRINT;
                }
            }
        }
        List list2 = this.authController.mFpProps;
        if (list2 == null) {
            return null;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (((FingerprintSensorPropertiesInternal) it2.next()).sensorType == 0) {
                return BiometricType.OTHER_FINGERPRINT;
            }
        }
        return null;
    }

    public final AuthController getAuthController() {
        return this.authController;
    }

    @Override // com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository
    public Flow getAuthenticationStatus() {
        return FlowKt.buffer$default(4, 2, FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryFingerprintAuthRepositoryImpl$authenticationStatus$1(this, null)), this.mainDispatcher));
    }

    @Override // com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository
    public Flow getAvailableFpSensorType() {
        return this.authController.mAllFingerprintAuthenticatorsRegistered ? FlowKt.flowOf(getFpSensorType()) : FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryFingerprintAuthRepositoryImpl$availableFpSensorType$1(this, null));
    }

    public final KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return this.keyguardUpdateMonitor;
    }

    @Override // com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository
    public Flow getShouldUpdateIndicatorVisibility() {
        return this.shouldUpdateIndicatorVisibility;
    }

    @Override // com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository
    public StateFlow isEngaged() {
        return this.isEngaged;
    }

    @Override // com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository
    public StateFlow isLockedOut() {
        return (StateFlow) this.isLockedOut$delegate.getValue();
    }

    @Override // com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository
    public Flow isRunning() {
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), this.mainDispatcher);
    }
}
