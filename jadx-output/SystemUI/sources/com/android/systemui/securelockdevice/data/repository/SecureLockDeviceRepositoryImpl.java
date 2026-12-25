package com.android.systemui.securelockdevice.data.repository;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SecureLockDeviceRepositoryImpl implements SecureLockDeviceRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SecureLockDeviceRepositoryImpl";
    private final Flow isSecureLockDeviceEnabled;
    private final Flow requiresPrimaryAuthForSecureLockDevice;
    private final Flow requiresStrongBiometricAuthForSecureLockDevice;
    private final MutableStateFlow suppressBouncerMessageUpdates = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AuthenticationPolicyManager $authenticationPolicyManager;
        final /* synthetic */ Executor $backgroundExecutor;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AuthenticationPolicyManager authenticationPolicyManager, Executor executor, Continuation continuation) {
            super(2, continuation);
            this.$authenticationPolicyManager = authenticationPolicyManager;
            this.$backgroundExecutor = executor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$authenticationPolicyManager, this.$backgroundExecutor, continuation);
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
                SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0 = new SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0();
                secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0.f$0 = producerScope;
                VarHandle.storeStoreFence();
                SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 = new SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1();
                secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1.$updateSecureLockDeviceEnabledState = secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0.invoke(Boxing.boxBoolean(false));
                AuthenticationPolicyManager authenticationPolicyManager = this.$authenticationPolicyManager;
                if (authenticationPolicyManager != null) {
                    authenticationPolicyManager.registerSecureLockDeviceStatusListener(this.$backgroundExecutor, secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1);
                }
                AuthenticationPolicyManager authenticationPolicyManager2 = this.$authenticationPolicyManager;
                SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1 = new SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1();
                secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1.f$0 = authenticationPolicyManager2;
                secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1.f$1 = secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0);
                this.L$2 = SpillingKt.nullOutSpilledVariable(secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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

    public SecureLockDeviceRepositoryImpl(Executor executor, AuthenticationPolicyManager authenticationPolicyManager, BiometricSettingsRepository biometricSettingsRepository) {
        this.isSecureLockDeviceEnabled = FlowKt.callbackFlow(new AnonymousClass1(authenticationPolicyManager, executor, null));
        this.requiresPrimaryAuthForSecureLockDevice = biometricSettingsRepository.getRequiresPrimaryAuthForSecureLockDevice();
        this.requiresStrongBiometricAuthForSecureLockDevice = biometricSettingsRepository.getRequiresStrongBiometricAuthForSecureLockDevice();
    }

    @Override // com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepository
    public Flow getRequiresPrimaryAuthForSecureLockDevice() {
        return this.requiresPrimaryAuthForSecureLockDevice;
    }

    @Override // com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepository
    public Flow getRequiresStrongBiometricAuthForSecureLockDevice() {
        return this.requiresStrongBiometricAuthForSecureLockDevice;
    }

    @Override // com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepository
    public MutableStateFlow getSuppressBouncerMessageUpdates() {
        return this.suppressBouncerMessageUpdates;
    }

    @Override // com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepository
    public Flow isSecureLockDeviceEnabled() {
        return this.isSecureLockDeviceEnabled;
    }
}
