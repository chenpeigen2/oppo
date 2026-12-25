package com.oplus.systemui.notification.mediapanel.aon;

import com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController;
import com.oplusos.systemui.aod.mediapanel.AodMediaController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class AodMediaAonNewController$delayDetectForExpand$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $delay;
    final /* synthetic */ String $reason;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AodMediaAonNewController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$delayDetectForExpand$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ AodMediaAonNewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AodMediaAonNewController aodMediaAonNewController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = aodMediaAonNewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
            AodMediaController aodMediaController = this.this$0.aodMediaController;
            if (aodMediaController == null) {
                return null;
            }
            aodMediaController.resetOperateTimeout(1, false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$delayDetectForExpand$2$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ AodMediaAonNewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AodMediaAonNewController aodMediaAonNewController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = aodMediaAonNewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AodMediaController aodMediaController = this.this$0.aodMediaController;
            if (aodMediaController == null) {
                return null;
            }
            aodMediaController.resetOperateTimeout(1, false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$delayDetectForExpand$2$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ AtomicBoolean $hasGaze;
        final /* synthetic */ String $reason;
        int label;
        final /* synthetic */ AodMediaAonNewController this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$delayDetectForExpand$2$3$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ AtomicBoolean $hasGaze;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                if (((AodMediaAonNewController.GazeState) obj) == AodMediaAonNewController.GazeState.Gazing) {
                    this.$hasGaze.compareAndSet(false, true);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AodMediaAonNewController aodMediaAonNewController, String str, AtomicBoolean atomicBoolean, Continuation continuation) {
            super(2, continuation);
            this.$reason = str;
            this.this$0 = aodMediaAonNewController;
            this.$hasGaze = atomicBoolean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, this.$reason, this.$hasGaze, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusNotificationLogger.logAodMediaPanel("AodMediaAonNewController", "delayDetectForExpand, gazeStateFlow, reason=" + this.$reason);
                Flow gazeStateFlow = this.this$0.aonGazeDetector.getGazeStateFlow();
                AtomicBoolean atomicBoolean = this.$hasGaze;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$hasGaze = atomicBoolean;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (gazeStateFlow.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$delayDetectForExpand$2$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ AtomicBoolean $hasGaze;
        final /* synthetic */ String $reason;
        int label;
        final /* synthetic */ AodMediaAonNewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AodMediaAonNewController aodMediaAonNewController, String str, AtomicBoolean atomicBoolean, Continuation continuation) {
            super(2, continuation);
            this.this$0 = aodMediaAonNewController;
            this.$hasGaze = atomicBoolean;
            this.$reason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.this$0, this.$reason, this.$hasGaze, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.stopAon$1("delayDetectForExpand", false);
            boolean z = this.$hasGaze.get();
            String str = this.$reason;
            if (z) {
                OplusNotificationLogger.logAodMediaPanelNormal("AodMediaAonNewController", "delayDetectForExpand, has gaze, keep expand, delay and recheck, reason=" + str);
                AodMediaController aodMediaController = this.this$0.aodMediaController;
                if (aodMediaController != null) {
                    aodMediaController.resetOperateTimeout(1, true);
                }
            } else {
                OplusNotificationLogger.logAodMediaPanelNormal("AodMediaAonNewController", "delayDetectForExpand, no gaze, goto capsule, reason=" + str);
                AodMediaController aodMediaController2 = this.this$0.aodMediaController;
                if (aodMediaController2 != null) {
                    aodMediaController2.updateAodMediaMode(1, "delayDetectForExpand-noGaze, reason=" + this.$reason);
                }
                AodMediaController aodMediaController3 = this.this$0.aodMediaController;
                if (aodMediaController3 != null) {
                    aodMediaController3.setMediaPanelExpandedState(0, "delayDetectForExpand-noGaze, reason=" + this.$reason);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodMediaAonNewController$delayDetectForExpand$2(long j, String str, AodMediaAonNewController aodMediaAonNewController, Continuation continuation) {
        super(2, continuation);
        this.$delay = j;
        this.$reason = str;
        this.this$0 = aodMediaAonNewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AodMediaAonNewController$delayDetectForExpand$2 aodMediaAonNewController$delayDetectForExpand$2 = new AodMediaAonNewController$delayDetectForExpand$2(this.$delay, this.$reason, this.this$0, continuation);
        aodMediaAonNewController$delayDetectForExpand$2.L$0 = obj;
        return aodMediaAonNewController$delayDetectForExpand$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodMediaAonNewController$delayDetectForExpand$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ff, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r14, r3, r13) != r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0 A[PHI: r2
  0x00e0: PHI (r2v5 java.util.concurrent.atomic.AtomicBoolean) = (r2v4 java.util.concurrent.atomic.AtomicBoolean), (r2v7 java.util.concurrent.atomic.AtomicBoolean) binds: [B:30:0x00dd, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.aon.AodMediaAonNewController$delayDetectForExpand$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
