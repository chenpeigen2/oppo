package com.android.systemui.biometrics.data.repository;

import android.hardware.fingerprint.FingerprintManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FingerprintPropertyRepositoryImpl$props$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FingerprintPropertyRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FingerprintPropertyRepositoryImpl$props$1$callback$1 $callback;
        int label;
        final /* synthetic */ FingerprintPropertyRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, FingerprintPropertyRepositoryImpl$props$1$callback$1 fingerprintPropertyRepositoryImpl$props$1$callback$1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fingerprintPropertyRepositoryImpl;
            this.$callback = fingerprintPropertyRepositoryImpl$props$1$callback$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FingerprintManager fingerprintManager = this.this$0.fingerprintManager;
            if (fingerprintManager == null) {
                return null;
            }
            fingerprintManager.addAuthenticatorsRegisteredCallback(this.$callback);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FingerprintPropertyRepositoryImpl$props$1(FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fingerprintPropertyRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FingerprintPropertyRepositoryImpl$props$1 fingerprintPropertyRepositoryImpl$props$1 = new FingerprintPropertyRepositoryImpl$props$1(this.this$0, continuation);
        fingerprintPropertyRepositoryImpl$props$1.L$0 = obj;
        return fingerprintPropertyRepositoryImpl$props$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FingerprintPropertyRepositoryImpl$props$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r9, r8) == r1) goto L15;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1, java.lang.Object] */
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
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            java.lang.Object r8 = r8.L$1
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1 r8 = (com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6a
        L1a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L21:
            java.lang.Object r2 = r8.L$1
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1 r2 = (com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L50
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1 r2 = new com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$callback$1
            r2.<init>()
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl r9 = r8.this$0
            kotlinx.coroutines.CoroutineDispatcher r9 = com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl.access$getBackgroundDispatcher$p(r9)
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$1 r5 = new com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$1
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl r6 = r8.this$0
            r7 = 0
            r5.<init>(r6, r2, r7)
            r8.L$0 = r0
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r8.L$1 = r6
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r5, r8)
            if (r9 != r1) goto L50
            goto L69
        L50:
            com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$$ExternalSyntheticLambda0 r9 = new com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1$$ExternalSyntheticLambda0
            r9.<init>()
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r4
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r8.L$1 = r2
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r9, r8)
            if (r8 != r1) goto L6a
        L69:
            return r1
        L6a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl$props$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
