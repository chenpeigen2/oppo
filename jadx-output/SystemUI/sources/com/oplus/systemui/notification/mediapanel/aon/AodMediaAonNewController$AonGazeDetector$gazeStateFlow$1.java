package com.oplus.systemui.notification.mediapanel.aon;

import com.oplus.systemui.aon.IAonController;
import com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController;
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
/* loaded from: classes8.dex */
final class AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AodMediaAonNewController.AonGazeDetector this$0;
    final /* synthetic */ AodMediaAonNewController this$1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ IAonController.EventCallback $aonFaceGazeCallback;
        int label;
        final /* synthetic */ AodMediaAonNewController.AonGazeDetector this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AodMediaAonNewController.AonGazeDetector aonGazeDetector, IAonController.EventCallback eventCallback, Continuation continuation) {
            super(2, continuation);
            this.this$0 = aonGazeDetector;
            this.$aonFaceGazeCallback = eventCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$aonFaceGazeCallback, continuation);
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
            this.this$0.aonFaceGazeController.startAon(this.$aonFaceGazeCallback, 100L, "flow-collect");
            if (!this.this$0.currentAonGazeCallback.compareAndSet(null, this.$aonFaceGazeCallback)) {
                this.this$0.stopAon("start new gaze");
                this.this$0.currentAonGazeCallback.set(this.$aonFaceGazeCallback);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1(AodMediaAonNewController.AonGazeDetector aonGazeDetector, AodMediaAonNewController aodMediaAonNewController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aonGazeDetector;
        this.this$1 = aodMediaAonNewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1 aodMediaAonNewController$AonGazeDetector$gazeStateFlow$1 = new AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1(this.this$0, this.this$1, continuation);
        aodMediaAonNewController$AonGazeDetector$gazeStateFlow$1.L$0 = obj;
        return aodMediaAonNewController$AonGazeDetector$gazeStateFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0094, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r10, r9) == r1) goto L16;
     */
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
            if (r2 == 0) goto L32
            if (r2 == r5) goto L26
            if (r2 != r4) goto L20
            java.lang.Object r0 = r9.L$2
            com.oplus.systemui.aon.IAonController$EventCallback r0 = (com.oplus.systemui.aon.IAonController.EventCallback) r0
            java.lang.Object r9 = r9.L$1
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref$LongRef) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L97
        L20:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L26:
            java.lang.Object r2 = r9.L$2
            com.oplus.systemui.aon.IAonController$EventCallback r2 = (com.oplus.systemui.aon.IAonController.EventCallback) r2
            java.lang.Object r3 = r9.L$1
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref$LongRef) r3
            kotlin.ResultKt.throwOnFailure(r10)
            goto L77
        L32:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.internal.Ref$LongRef r10 = new kotlin.jvm.internal.Ref$LongRef
            r10.<init>()
            long r6 = java.lang.System.currentTimeMillis()
            r10.element = r6
            com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1$aonFaceGazeCallback$1 r2 = new com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1$aonFaceGazeCallback$1
            com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector r6 = r9.this$0
            com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController r7 = r9.this$1
            r2.<init>()
            r2.this$0 = r6
            r2.$$this$callbackFlow = r0
            r2.$startTime = r10
            r2.this$1 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1$1 r7 = new com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1$1
            com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector r8 = r9.this$0
            r7.<init>(r8, r2, r3)
            r9.L$0 = r0
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$1 = r3
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$2 = r3
            r9.label = r5
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r9)
            if (r3 != r1) goto L76
            goto L96
        L76:
            r3 = r10
        L77:
            com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$$ExternalSyntheticLambda1 r10 = new com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$$ExternalSyntheticLambda1
            r10.<init>(r5)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r5
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r9.L$1 = r3
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r9.L$2 = r2
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r10, r9)
            if (r9 != r1) goto L97
        L96:
            return r1
        L97:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$AonGazeDetector$gazeStateFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
