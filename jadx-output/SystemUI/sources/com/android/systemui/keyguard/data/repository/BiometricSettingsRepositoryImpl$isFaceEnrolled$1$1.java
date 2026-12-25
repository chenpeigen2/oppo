package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.AuthController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AuthController $authController;
    final /* synthetic */ int $selectedUserId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ AuthController $authController;
        public /* synthetic */ BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1 $callback;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.$authController.removeCallback(this.$callback);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1(AuthController authController, int i, Continuation continuation) {
        super(2, continuation);
        this.$authController = authController;
        this.$selectedUserId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1 biometricSettingsRepositoryImpl$isFaceEnrolled$1$1 = new BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1(this.$authController, this.$selectedUserId, continuation);
        biometricSettingsRepositoryImpl$isFaceEnrolled$1$1.L$0 = obj;
        return biometricSettingsRepositoryImpl$isFaceEnrolled$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 1
            if (r2 == 0) goto L1e
            if (r2 != r3) goto L17
            java.lang.Object r8 = r8.L$1
            com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1 r8 = (com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L84
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1 r9 = new com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1
            com.android.systemui.biometrics.AuthController r2 = r8.$authController
            int r4 = r8.$selectedUserId
            r9.<init>()
            r9.$$this$callbackFlow = r0
            r9.$authController = r2
            r9.$selectedUserId = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.addCallback(r9)
            com.android.systemui.common.coroutine.ChannelExt r2 = com.android.systemui.common.coroutine.ChannelExt.INSTANCE
            com.android.systemui.biometrics.AuthController r4 = r8.$authController
            int r5 = r8.$selectedUserId
            boolean r4 = r4.isFaceAuthEnrolled(r5)
            if (r4 != 0) goto L55
            com.android.systemui.biometrics.AuthController r4 = r8.$authController
            int r5 = r8.$selectedUserId
            java.util.List r6 = r4.mFaceProps
            r7 = 0
            if (r6 != 0) goto L4d
            r4 = r7
            goto L53
        L4d:
            com.android.systemui.biometrics.OplusAuthControllerEx r4 = r4.mOplusAuthController
            boolean r4 = r4.isPalmEnrolled(r5)
        L53:
            if (r4 == 0) goto L56
        L55:
            r7 = r3
        L56:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            java.lang.String r5 = "BiometricsRepositoryImpl"
            java.lang.String r6 = "Initial value of face auth enrollment"
            r2.trySendWithFailureLogging(r0, r4, r5, r6)
            com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$1 r2 = new com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$1
            com.android.systemui.biometrics.AuthController r4 = r8.$authController
            r2.<init>()
            r2.$authController = r4
            r2.$callback = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r4
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$1 = r9
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r2, r8)
            if (r8 != r1) goto L84
            return r1
        L84:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
