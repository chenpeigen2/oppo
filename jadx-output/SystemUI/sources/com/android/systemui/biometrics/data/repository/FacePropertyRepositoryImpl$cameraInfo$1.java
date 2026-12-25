package com.android.systemui.biometrics.data.repository;

import java.util.concurrent.Executor;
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
final class FacePropertyRepositoryImpl$cameraInfo$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Executor $mainExecutor;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FacePropertyRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FacePropertyRepositoryImpl$cameraInfo$1$callback$1 $callback;
        final /* synthetic */ Executor $mainExecutor;
        int label;
        final /* synthetic */ FacePropertyRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FacePropertyRepositoryImpl facePropertyRepositoryImpl, Executor executor, FacePropertyRepositoryImpl$cameraInfo$1$callback$1 facePropertyRepositoryImpl$cameraInfo$1$callback$1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = facePropertyRepositoryImpl;
            this.$mainExecutor = executor;
            this.$callback = facePropertyRepositoryImpl$cameraInfo$1$callback$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$mainExecutor, this.$callback, continuation);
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
            this.this$0.cameraManager.registerAvailabilityCallback(this.$mainExecutor, this.$callback);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacePropertyRepositoryImpl$cameraInfo$1(FacePropertyRepositoryImpl facePropertyRepositoryImpl, Executor executor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = facePropertyRepositoryImpl;
        this.$mainExecutor = executor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FacePropertyRepositoryImpl$cameraInfo$1 facePropertyRepositoryImpl$cameraInfo$1 = new FacePropertyRepositoryImpl$cameraInfo$1(this.this$0, this.$mainExecutor, continuation);
        facePropertyRepositoryImpl$cameraInfo$1.L$0 = obj;
        return facePropertyRepositoryImpl$cameraInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FacePropertyRepositoryImpl$cameraInfo$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006f, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r3, r9) == r1) goto L15;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L29
            if (r2 == r5) goto L21
            if (r2 != r4) goto L1b
            java.lang.Object r9 = r9.L$1
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1 r9 = (com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L72
        L1b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L21:
            java.lang.Object r2 = r9.L$1
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1 r2 = (com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4f
        L29:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1 r2 = new com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl r10 = r9.this$0
            r2.<init>()
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl r10 = r9.this$0
            kotlinx.coroutines.CoroutineDispatcher r10 = com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl.access$getBackgroundDispatcher$p(r10)
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$1 r6 = new com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$1
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl r7 = r9.this$0
            java.util.concurrent.Executor r8 = r9.$mainExecutor
            r6.<init>(r7, r8, r2, r3)
            r9.L$0 = r0
            r9.L$1 = r2
            r9.label = r5
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r6, r9)
            if (r10 != r1) goto L4f
            goto L71
        L4f:
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl r10 = r9.this$0
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0 r3 = new com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r10
            r3.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$1 = r10
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r3, r9)
            if (r9 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
