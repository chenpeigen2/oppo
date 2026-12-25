package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.AuthController;
import com.android.systemui.common.coroutine.ChannelExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AuthController $authController;
    final /* synthetic */ int $currentUserId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ AuthController $authController;
        public /* synthetic */ BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1 $callback;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.$authController.removeCallback(this.$callback);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1(AuthController authController, int i, Continuation continuation) {
        super(2, continuation);
        this.$authController = authController;
        this.$currentUserId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1 biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1 = new BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1(this.$authController, this.$currentUserId, continuation);
        biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1.L$0 = obj;
        return biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = this.$currentUserId;
            BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1 biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1 = new BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1();
            biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1.$currentUserId = i2;
            biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$authController.addCallback(biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(this.$authController.isFingerprintEnrolled(this.$currentUserId)), "BiometricsRepositoryImpl", "Initial value of fingerprint enrollment");
            AuthController authController = this.$authController;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$authController = authController;
            anonymousClass1.$callback = biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutine_suspended) {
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
