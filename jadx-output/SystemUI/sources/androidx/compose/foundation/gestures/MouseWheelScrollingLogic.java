package androidx.compose.foundation.gestures;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MouseWheelScrollingLogic extends NonTouchScrollingLogic {
    private final Channel channel;
    private final ScrollConfig mouseWheelScrollConfig;
    private Job receivingMouseWheelEventsJob;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MouseWheelScrollDelta {
        public final boolean shouldApplyImmediately;
        public final long timeMillis;
        public final long value;

        public MouseWheelScrollDelta(long j, long j2, boolean z) {
            this.value = j;
            this.timeMillis = j2;
            this.shouldApplyImmediately = z;
        }

        /* renamed from: copy-9KIMszo, reason: not valid java name */
        public final MouseWheelScrollDelta m307copy9KIMszo(long j, long j2, boolean z) {
            return new MouseWheelScrollDelta(j, j2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MouseWheelScrollDelta)) {
                return false;
            }
            MouseWheelScrollDelta mouseWheelScrollDelta = (MouseWheelScrollDelta) obj;
            return Offset.m2831equalsimpl0(this.value, mouseWheelScrollDelta.value) && this.timeMillis == mouseWheelScrollDelta.timeMillis && this.shouldApplyImmediately == mouseWheelScrollDelta.shouldApplyImmediately;
        }

        public final boolean getShouldApplyImmediately() {
            return this.shouldApplyImmediately;
        }

        public final long getTimeMillis() {
            return this.timeMillis;
        }

        /* renamed from: getValue-F1C5BW0, reason: not valid java name */
        public final long m308getValueF1C5BW0() {
            return this.value;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldApplyImmediately) + ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.value) * 31, 31, this.timeMillis);
        }

        public final MouseWheelScrollDelta plus(MouseWheelScrollDelta mouseWheelScrollDelta) {
            return new MouseWheelScrollDelta(Offset.m2835plusMKHz9U(this.value, mouseWheelScrollDelta.value), Math.max(this.timeMillis, mouseWheelScrollDelta.timeMillis), this.shouldApplyImmediately);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MouseWheelScrollDelta(value=");
            sb.append((Object) Offset.m2837toStringimpl(this.value));
            sb.append(", timeMillis=");
            sb.append(this.timeMillis);
            sb.append(", shouldApplyImmediately=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.shouldApplyImmediately, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MouseWheelScrollingLogic.access$dispatchMouseWheelScroll(MouseWheelScrollingLogic.this, null, null, 0.0f, 0.0f, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef<AnimationState> $animationState;
        final /* synthetic */ float $speed;
        final /* synthetic */ Ref$ObjectRef<MouseWheelScrollDelta> $targetScrollDelta;
        final /* synthetic */ Ref$FloatRef $targetValue;
        final /* synthetic */ ScrollingLogic $this_dispatchMouseWheelScroll;
        final /* synthetic */ float $threshold;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ MouseWheelScrollingLogic this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref$FloatRef ref$FloatRef, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, float f, MouseWheelScrollingLogic mouseWheelScrollingLogic, float f2, ScrollingLogic scrollingLogic, Continuation continuation) {
            super(2, continuation);
            this.$targetValue = ref$FloatRef;
            this.$animationState = ref$ObjectRef;
            this.$targetScrollDelta = ref$ObjectRef2;
            this.$threshold = f;
            this.this$0 = mouseWheelScrollingLogic;
            this.$speed = f2;
            this.$this_dispatchMouseWheelScroll = scrollingLogic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$targetValue, this.$animationState, this.$targetScrollDelta, this.$threshold, this.this$0, this.$speed, this.$this_dispatchMouseWheelScroll, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((ScrollingLogic$nestedScrollScope$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x015f  */
        /* JADX WARN: Type inference failed for: r1v13, types: [T, androidx.compose.animation.core.AnimationState] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x015d -> B:38:0x018f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0184 -> B:37:0x0185). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 454
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollingLogic.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingEvents$1, reason: invalid class name and case insensitive filesystem */
    final class C10451 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public C10451(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C10451 c10451 = MouseWheelScrollingLogic.this.new C10451(continuation);
            c10451.L$0 = obj;
            return c10451;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C10451) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
        
            if (androidx.compose.foundation.gestures.MouseWheelScrollingLogic.access$dispatchMouseWheelScroll(r4, r5, r6, r7, r8, r9) != r0) goto L9;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[Catch: all -> 0x0083, TRY_ENTER, TryCatch #1 {all -> 0x0083, blocks: (B:18:0x0033, B:21:0x003f, B:25:0x0051), top: B:41:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x007e -> B:41:0x0033). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L24
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L18
                r9 = r11
            L16:
                r12 = r1
                goto L7e
            L18:
                r0 = move-exception
                r12 = r0
                r9 = r11
                goto L8c
            L1d:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                r11 = 0
                return r11
            L24:
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L18
                goto L51
            L2c:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            L33:
                kotlin.coroutines.CoroutineContext r1 = r12.getCoroutineContext()     // Catch: java.lang.Throwable -> L83
                boolean r1 = kotlinx.coroutines.JobKt.isActive(r1)     // Catch: java.lang.Throwable -> L83
                androidx.compose.foundation.gestures.MouseWheelScrollingLogic r4 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic.this
                if (r1 == 0) goto L86
                kotlinx.coroutines.channels.Channel r1 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic.access$getChannel$p(r4)     // Catch: java.lang.Throwable -> L83
                r11.L$0 = r12     // Catch: java.lang.Throwable -> L83
                r11.label = r3     // Catch: java.lang.Throwable -> L83
                java.lang.Object r1 = r1.receive(r11)     // Catch: java.lang.Throwable -> L83
                if (r1 != r0) goto L4e
                goto L7d
            L4e:
                r10 = r1
                r1 = r12
                r12 = r10
            L51:
                r6 = r12
                androidx.compose.foundation.gestures.MouseWheelScrollingLogic$MouseWheelScrollDelta r6 = (androidx.compose.foundation.gestures.MouseWheelScrollingLogic.MouseWheelScrollDelta) r6     // Catch: java.lang.Throwable -> L83
                androidx.compose.foundation.gestures.MouseWheelScrollingLogic r12 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic.this     // Catch: java.lang.Throwable -> L83
                androidx.compose.ui.unit.Density r12 = r12.getDensity()     // Catch: java.lang.Throwable -> L83
                float r4 = androidx.compose.foundation.gestures.MouseWheelScrollingLogicKt.AnimationThreshold     // Catch: java.lang.Throwable -> L83
                float r7 = r12.mo239toPx0680j_4(r4)     // Catch: java.lang.Throwable -> L83
                androidx.compose.foundation.gestures.MouseWheelScrollingLogic r12 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic.this     // Catch: java.lang.Throwable -> L83
                androidx.compose.ui.unit.Density r12 = r12.getDensity()     // Catch: java.lang.Throwable -> L83
                float r4 = androidx.compose.foundation.gestures.MouseWheelScrollingLogicKt.AnimationSpeed     // Catch: java.lang.Throwable -> L83
                float r8 = r12.mo239toPx0680j_4(r4)     // Catch: java.lang.Throwable -> L83
                androidx.compose.foundation.gestures.MouseWheelScrollingLogic r4 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic.this     // Catch: java.lang.Throwable -> L83
                androidx.compose.foundation.gestures.ScrollingLogic r5 = r4.getScrollingLogic()     // Catch: java.lang.Throwable -> L83
                r11.L$0 = r1     // Catch: java.lang.Throwable -> L83
                r11.label = r2     // Catch: java.lang.Throwable -> L83
                r9 = r11
                java.lang.Object r11 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic.access$dispatchMouseWheelScroll(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L80
                if (r11 != r0) goto L16
            L7d:
                return r0
            L7e:
                r11 = r9
                goto L33
            L80:
                r0 = move-exception
            L81:
                r12 = r0
                goto L8c
            L83:
                r0 = move-exception
                r9 = r11
                goto L81
            L86:
                androidx.compose.foundation.gestures.MouseWheelScrollingLogic.access$setReceivingMouseWheelEventsJob$p(r4)
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L8c:
                androidx.compose.foundation.gestures.MouseWheelScrollingLogic r11 = androidx.compose.foundation.gestures.MouseWheelScrollingLogic.this
                androidx.compose.foundation.gestures.MouseWheelScrollingLogic.access$setReceivingMouseWheelEventsJob$p(r11)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollingLogic.C10451.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public MouseWheelScrollingLogic(ScrollingLogic scrollingLogic, ScrollConfig scrollConfig, Function2 function2, Density density) {
        super(scrollingLogic, function2, density);
        this.mouseWheelScrollConfig = scrollConfig;
        this.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00fa, code lost:
    
        if (r0.invoke(r1, r9) == r10) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, androidx.compose.foundation.gestures.MouseWheelScrollingLogic$MouseWheelScrollDelta] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, androidx.compose.animation.core.AnimationState] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$dispatchMouseWheelScroll(androidx.compose.foundation.gestures.MouseWheelScrollingLogic r16, androidx.compose.foundation.gestures.ScrollingLogic r17, androidx.compose.foundation.gestures.MouseWheelScrollingLogic.MouseWheelScrollDelta r18, float r19, float r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollingLogic.access$dispatchMouseWheelScroll(androidx.compose.foundation.gestures.MouseWheelScrollingLogic, androidx.compose.foundation.gestures.ScrollingLogic, androidx.compose.foundation.gestures.MouseWheelScrollingLogic$MouseWheelScrollDelta, float, float, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r13v4, types: [T, androidx.compose.animation.core.AnimationState] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, androidx.compose.foundation.gestures.MouseWheelScrollingLogic$MouseWheelScrollDelta] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$dispatchMouseWheelScroll$waitNextScrollDelta(androidx.compose.foundation.gestures.MouseWheelScrollingLogic r12, kotlin.jvm.internal.Ref$ObjectRef r13, kotlin.jvm.internal.Ref$FloatRef r14, androidx.compose.foundation.gestures.ScrollingLogic r15, kotlin.jvm.internal.Ref$ObjectRef r16, long r17, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            r0 = r17
            r2 = r19
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1
            if (r3 == 0) goto L17
            r3 = r2
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1 r3 = (androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.label = r4
            goto L1c
        L17:
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1 r3 = new androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 0
            r7 = 0
            r8 = 1
            if (r5 == 0) goto L4d
            if (r5 != r8) goto L47
            java.lang.Object r12 = r3.L$4
            kotlin.jvm.internal.Ref$ObjectRef r12 = (kotlin.jvm.internal.Ref$ObjectRef) r12
            java.lang.Object r13 = r3.L$3
            androidx.compose.foundation.gestures.ScrollingLogic r13 = (androidx.compose.foundation.gestures.ScrollingLogic) r13
            java.lang.Object r0 = r3.L$2
            kotlin.jvm.internal.Ref$FloatRef r0 = (kotlin.jvm.internal.Ref$FloatRef) r0
            java.lang.Object r1 = r3.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r3 = r3.L$0
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic r3 = (androidx.compose.foundation.gestures.MouseWheelScrollingLogic) r3
            kotlin.ResultKt.throwOnFailure(r2)
            r9 = r12
            r6 = r13
            r13 = r1
            r12 = r3
            goto L77
        L47:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r6
        L4d:
            kotlin.ResultKt.throwOnFailure(r2)
            r9 = 0
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 >= 0) goto L5b
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r12
        L5b:
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2 r2 = new androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2
            r2.<init>(r12, r6)
            r3.L$0 = r12
            r3.L$1 = r13
            r3.L$2 = r14
            r3.L$3 = r15
            r9 = r16
            r3.L$4 = r9
            r3.label = r8
            java.lang.Object r2 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r0, r2, r3)
            if (r2 != r4) goto L75
            return r4
        L75:
            r0 = r14
            r6 = r15
        L77:
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic$MouseWheelScrollDelta r2 = (androidx.compose.foundation.gestures.MouseWheelScrollingLogic.MouseWheelScrollDelta) r2
            if (r2 == 0) goto Lb5
            T r1 = r13.element
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic$MouseWheelScrollDelta r1 = (androidx.compose.foundation.gestures.MouseWheelScrollingLogic.MouseWheelScrollDelta) r1
            boolean r1 = r1.getShouldApplyImmediately()
            long r3 = r2.value
            long r10 = r2.timeMillis
            r19 = r1
            r14 = r2
            r15 = r3
            r17 = r10
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic$MouseWheelScrollDelta r1 = r14.m307copy9KIMszo(r15, r17, r19)
            r13.element = r1
            long r3 = r1.m308getValueF1C5BW0()
            long r3 = r6.m322reverseIfNeededMKHz9U(r3)
            float r13 = r6.m326toSingleAxisDeltaFromAnglek4lQ0M(r3)
            r0.element = r13
            r13 = 30
            r1 = 0
            androidx.compose.animation.core.AnimationState r13 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r1, r1, r13)
            r9.element = r13
            r12.trackVelocity(r2)
            float r12 = r0.element
            boolean r12 = androidx.compose.foundation.gestures.MouseWheelScrollingLogicKt.access$isLowScrollingDelta(r12)
            r7 = r12 ^ 1
        Lb5:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollingLogic.access$dispatchMouseWheelScroll$waitNextScrollDelta(androidx.compose.foundation.gestures.MouseWheelScrollingLogic, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$FloatRef, androidx.compose.foundation.gestures.ScrollingLogic, kotlin.jvm.internal.Ref$ObjectRef, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static MouseWheelScrollDelta sumOrNull(Channel channel) {
        MouseWheelScrollingLogic$$ExternalSyntheticLambda1 mouseWheelScrollingLogic$$ExternalSyntheticLambda1 = new MouseWheelScrollingLogic$$ExternalSyntheticLambda1();
        mouseWheelScrollingLogic$$ExternalSyntheticLambda1.f$0 = channel;
        VarHandle.storeStoreFence();
        MouseWheelScrollDelta mouseWheelScrollDeltaPlus = null;
        for (MouseWheelScrollDelta mouseWheelScrollDelta : NonTouchScrollingLogicKt.untilNull(mouseWheelScrollingLogic$$ExternalSyntheticLambda1)) {
            mouseWheelScrollDeltaPlus = mouseWheelScrollDeltaPlus == null ? mouseWheelScrollDelta : mouseWheelScrollDeltaPlus.plus(mouseWheelScrollDelta);
        }
        return mouseWheelScrollDeltaPlus;
    }

    public final float dispatchMouseWheelScroll(ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1, float f) {
        ScrollingLogic scrollingLogic = getScrollingLogic();
        long jM325toOffsettuRUvjQ = scrollingLogic.m325toOffsettuRUvjQ(scrollingLogic.reverseIfNeeded(f));
        int iM3729getUserInputWNlRxjI = NestedScrollSource.Companion.m3729getUserInputWNlRxjI();
        ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
        return scrollingLogic.m324toFloatk4lQ0M(scrollingLogic.m322reverseIfNeededMKHz9U(scrollingLogic2.m321performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM325toOffsettuRUvjQ, iM3729getUserInputWNlRxjI)));
    }

    /* renamed from: onMouseWheel-O0kMr_c, reason: not valid java name */
    public final boolean m305onMouseWheelO0kMr_c(PointerEvent pointerEvent, long j) {
        long jMo249calculateMouseWheelScroll8xgXZGE = this.mouseWheelScrollConfig.mo249calculateMouseWheelScroll8xgXZGE(getDensity(), pointerEvent, j);
        ScrollingLogic scrollingLogic = getScrollingLogic();
        float fM326toSingleAxisDeltaFromAnglek4lQ0M = scrollingLogic.m326toSingleAxisDeltaFromAnglek4lQ0M(scrollingLogic.m322reverseIfNeededMKHz9U(jMo249calculateMouseWheelScroll8xgXZGE));
        if (!(fM326toSingleAxisDeltaFromAnglek4lQ0M == 0.0f ? false : fM326toSingleAxisDeltaFromAnglek4lQ0M > 0.0f ? scrollingLogic.getScrollableState().getCanScrollForward() : scrollingLogic.getScrollableState().getCanScrollBackward())) {
            return this.isScrolling;
        }
        Channel channel = this.channel;
        long uptimeMillis = ((PointerInputChange) CollectionsKt___CollectionsKt.first((List) pointerEvent.getChanges())).getUptimeMillis();
        this.mouseWheelScrollConfig.getClass();
        return !(channel.mo11133trySendJP2dKIU(new MouseWheelScrollDelta(jMo249calculateMouseWheelScroll8xgXZGE, uptimeMillis, this.mouseWheelScrollConfig.isPreciseWheelScroll(pointerEvent))) instanceof ChannelResult.Failed);
    }

    @Override // androidx.compose.foundation.gestures.NonTouchScrollingLogic
    /* renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public void mo306onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        if (pointerEvent.m3745getType7fucELk() == PointerEventType.Companion.m3761getScroll7fucELk()) {
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            for (int i = 0; i < size; i++) {
                if (changes.get(i).isConsumed()) {
                    return;
                }
            }
            if (pointerEventPass == PointerEventPass.Initial && this.isScrolling) {
                m305onMouseWheelO0kMr_c(pointerEvent, j);
                consume$foundation(pointerEvent);
            }
            if (pointerEventPass == PointerEventPass.Main && !this.isScrolling && m305onMouseWheelO0kMr_c(pointerEvent, j)) {
                consume$foundation(pointerEvent);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.NonTouchScrollingLogic
    public void startReceivingEvents(CoroutineScope coroutineScope) {
        if (this.receivingMouseWheelEventsJob == null) {
            this.receivingMouseWheelEventsJob = BuildersKt.launch$default(coroutineScope, null, null, new C10451(null), 3);
        }
    }

    public final void trackVelocity(MouseWheelScrollDelta mouseWheelScrollDelta) {
        getVelocityTracker$foundation().m259addDeltaUv8p0NA(mouseWheelScrollDelta.getTimeMillis(), mouseWheelScrollDelta.m308getValueF1C5BW0());
    }
}
