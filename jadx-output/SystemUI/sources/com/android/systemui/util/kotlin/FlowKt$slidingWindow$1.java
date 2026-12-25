package com.android.systemui.util.kotlin;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class FlowKt$slidingWindow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SystemClock $clock;
    final /* synthetic */ Flow $this_slidingWindow;
    final /* synthetic */ long $windowDuration;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProducerScope $$this$channelFlow;
        final /* synthetic */ ArrayDeque $buffer;
        final /* synthetic */ Mutex $bufferMutex;
        final /* synthetic */ SystemClock $clock;
        final /* synthetic */ Flow $this_slidingWindow;
        final /* synthetic */ long $windowDuration;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ ProducerScope $$this$channelFlow;
            public /* synthetic */ CoroutineScope $$this$coroutineScope;
            public /* synthetic */ ArrayDeque $buffer;
            public /* synthetic */ Mutex $bufferMutex;
            public /* synthetic */ SystemClock $clock;
            public /* synthetic */ Ref$ObjectRef $windowAdvancementJob;
            public /* synthetic */ long $windowDuration;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C06092 extends SuspendLambda implements Function2 {
                final /* synthetic */ ProducerScope $$this$channelFlow;
                final /* synthetic */ ArrayDeque $buffer;
                final /* synthetic */ Mutex $bufferMutex;
                final /* synthetic */ SystemClock $clock;
                final /* synthetic */ long $windowDuration;
                int I$0;
                int I$1;
                int I$2;
                long J$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C06092(Mutex mutex, ArrayDeque arrayDeque, SystemClock systemClock, long j, ProducerScope producerScope, Continuation continuation) {
                    super(2, continuation);
                    this.$bufferMutex = mutex;
                    this.$buffer = arrayDeque;
                    this.$clock = systemClock;
                    this.$windowDuration = j;
                    this.$$this$channelFlow = producerScope;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C06092(this.$bufferMutex, this.$buffer, this.$clock, this.$windowDuration, this.$$this$channelFlow, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C06092) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code restructure failed: missing block: B:51:0x019c, code lost:
                
                    if (r4.send(r7, r18) == r1) goto L52;
                 */
                /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0099 A[Catch: all -> 0x01b2, TRY_LEAVE, TryCatch #0 {all -> 0x01b2, blocks: (B:22:0x0091, B:25:0x0099), top: B:61:0x0091 }] */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00dc  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x0119  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x015a A[Catch: all -> 0x0155, TryCatch #1 {all -> 0x0155, blocks: (B:37:0x011c, B:38:0x012e, B:40:0x0134, B:42:0x014e, B:46:0x015a, B:47:0x0169, B:49:0x016f, B:50:0x017d), top: B:63:0x011c }] */
                /* JADX WARN: Removed duplicated region for block: B:54:0x01a1  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x0091 A[EXC_TOP_SPLITTER, PHI: r2 r5 r7 r8 r9 r11 r12
  0x0091: PHI (r2v5 com.android.systemui.util.time.SystemClock) = (r2v18 com.android.systemui.util.time.SystemClock), (r2v21 com.android.systemui.util.time.SystemClock) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r5v3 int) = (r5v4 int), (r5v0 int) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r7v8 int) = (r7v9 int), (r7v0 int) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r8v10 kotlin.time.Duration) = (r8v12 kotlin.time.Duration), (r8v0 kotlin.time.Duration) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r9v6 long) = (r9v9 long), (r9v10 long) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r11v6 kotlin.collections.ArrayDeque) = (r11v7 kotlin.collections.ArrayDeque), (r11v10 kotlin.collections.ArrayDeque) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r12v2 kotlinx.coroutines.sync.Mutex) = (r12v3 kotlinx.coroutines.sync.Mutex), (r12v5 kotlinx.coroutines.sync.Mutex) binds: [B:20:0x008d, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x019c -> B:53:0x019f). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01a1 -> B:53:0x019f). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 440
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1.AnonymousClass2.AnonymousClass1.C06092.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlinx.coroutines.Job] */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 324
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.FlowKt$slidingWindow$1.AnonymousClass2.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Flow flow, SystemClock systemClock, Mutex mutex, ArrayDeque arrayDeque, long j, ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.$this_slidingWindow = flow;
            this.$clock = systemClock;
            this.$bufferMutex = mutex;
            this.$buffer = arrayDeque;
            this.$windowDuration = j;
            this.$$this$channelFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_slidingWindow, this.$clock, this.$bufferMutex, this.$buffer, this.$windowDuration, this.$$this$channelFlow, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                Flow flow = this.$this_slidingWindow;
                SystemClock systemClock = this.$clock;
                Mutex mutex = this.$bufferMutex;
                ArrayDeque arrayDeque = this.$buffer;
                long j = this.$windowDuration;
                ProducerScope producerScope = this.$$this$channelFlow;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$windowAdvancementJob = ref$ObjectRefM;
                anonymousClass1.$clock = systemClock;
                anonymousClass1.$bufferMutex = mutex;
                anonymousClass1.$$this$coroutineScope = coroutineScope;
                anonymousClass1.$buffer = arrayDeque;
                anonymousClass1.$windowDuration = j;
                anonymousClass1.$$this$channelFlow = producerScope;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                this.label = 1;
                if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt$slidingWindow$1(long j, SystemClock systemClock, Continuation continuation, Flow flow) {
        super(2, continuation);
        this.$windowDuration = j;
        this.$this_slidingWindow = flow;
        this.$clock = systemClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt$slidingWindow$1 flowKt$slidingWindow$1 = new FlowKt$slidingWindow$1(this.$windowDuration, this.$clock, continuation, this.$this_slidingWindow);
        flowKt$slidingWindow$1.L$0 = obj;
        return flowKt$slidingWindow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlowKt$slidingWindow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Duration.m11092isPositiveimpl(this.$windowDuration)) {
                Path$$ExternalSyntheticBUOutline0.m("Window duration must be positive");
                return null;
            }
            Mutex Mutex = MutexKt.Mutex(false);
            ArrayDeque arrayDeque = new ArrayDeque();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_slidingWindow, this.$clock, Mutex, arrayDeque, this.$windowDuration, producerScope, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(Mutex);
            this.L$2 = SpillingKt.nullOutSpilledVariable(arrayDeque);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass2, this) == coroutine_suspended) {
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
