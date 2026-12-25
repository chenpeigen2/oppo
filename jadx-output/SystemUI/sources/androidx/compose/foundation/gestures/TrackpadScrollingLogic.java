package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TrackpadScrollingLogic extends NonTouchScrollingLogic {
    private final Channel channel;
    private Job receivingPanEventsJob;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TrackpadScrollDelta {
        public final boolean isEnd;
        public final long timeMillis;
        public final long value;

        public TrackpadScrollDelta(long j, long j2, boolean z) {
            this.value = j;
            this.timeMillis = j2;
            this.isEnd = z;
        }

        public final long getTimeMillis() {
            return this.timeMillis;
        }

        /* renamed from: getValue-F1C5BW0, reason: not valid java name */
        public final long m333getValueF1C5BW0() {
            return this.value;
        }

        public final TrackpadScrollDelta plus(TrackpadScrollDelta trackpadScrollDelta) {
            return new TrackpadScrollDelta(Offset.m2835plusMKHz9U(this.value, trackpadScrollDelta.value), Math.max(this.timeMillis, trackpadScrollDelta.timeMillis), this.isEnd || trackpadScrollDelta.isEnd);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.TrackpadScrollingLogic$startReceivingEvents$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = TrackpadScrollingLogic.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0070 -> B:17:0x0037). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L30
                if (r1 == r3) goto L20
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L18
                r9 = r1
                goto L37
            L18:
                r9 = move-exception
                goto L78
            L1a:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r4
            L20:
                java.lang.Object r1 = r8.L$2
                androidx.compose.foundation.gestures.ScrollingLogic r1 = (androidx.compose.foundation.gestures.ScrollingLogic) r1
                java.lang.Object r5 = r8.L$1
                androidx.compose.foundation.gestures.TrackpadScrollingLogic r5 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic) r5
                java.lang.Object r6 = r8.L$0
                kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L18
                goto L5f
            L30:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            L37:
                kotlin.coroutines.CoroutineContext r1 = r9.getCoroutineContext()     // Catch: java.lang.Throwable -> L18
                boolean r1 = kotlinx.coroutines.JobKt.isActive(r1)     // Catch: java.lang.Throwable -> L18
                androidx.compose.foundation.gestures.TrackpadScrollingLogic r5 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.this
                if (r1 == 0) goto L72
                androidx.compose.foundation.gestures.ScrollingLogic r1 = r5.getScrollingLogic()     // Catch: java.lang.Throwable -> L18
                androidx.compose.foundation.gestures.TrackpadScrollingLogic r6 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.this     // Catch: java.lang.Throwable -> L18
                kotlinx.coroutines.channels.Channel r6 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$getChannel$p(r6)     // Catch: java.lang.Throwable -> L18
                r8.L$0 = r9     // Catch: java.lang.Throwable -> L18
                r8.L$1 = r5     // Catch: java.lang.Throwable -> L18
                r8.L$2 = r1     // Catch: java.lang.Throwable -> L18
                r8.label = r3     // Catch: java.lang.Throwable -> L18
                java.lang.Object r6 = r6.receive(r8)     // Catch: java.lang.Throwable -> L18
                if (r6 != r0) goto L5c
                goto L6f
            L5c:
                r7 = r6
                r6 = r9
                r9 = r7
            L5f:
                androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r9 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r9     // Catch: java.lang.Throwable -> L18
                r8.L$0 = r6     // Catch: java.lang.Throwable -> L18
                r8.L$1 = r4     // Catch: java.lang.Throwable -> L18
                r8.L$2 = r4     // Catch: java.lang.Throwable -> L18
                r8.label = r2     // Catch: java.lang.Throwable -> L18
                java.lang.Object r9 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$dispatchTrackpadScroll(r5, r1, r9, r8)     // Catch: java.lang.Throwable -> L18
                if (r9 != r0) goto L70
            L6f:
                return r0
            L70:
                r9 = r6
                goto L37
            L72:
                androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$setReceivingPanEventsJob$p(r5)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L78:
                androidx.compose.foundation.gestures.TrackpadScrollingLogic r8 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.this
                androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$setReceivingPanEventsJob$p(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TrackpadScrollingLogic.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public TrackpadScrollingLogic(ScrollingLogic scrollingLogic, Function2 function2, Density density) {
        super(scrollingLogic, function2, density);
        this.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
    
        if (r7.invoke(r6, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$dispatchTrackpadScroll(androidx.compose.foundation.gestures.TrackpadScrollingLogic r6, androidx.compose.foundation.gestures.ScrollingLogic r7, androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$1
            if (r0 == 0) goto L16
            r0 = r9
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$1 r0 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$1 r0 = new androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$1
            r0.<init>(r6, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7f
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L66
        L3a:
            kotlin.jvm.internal.Ref$ObjectRef r9 = androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(r9)
            r9.element = r8
            r6.trackVelocity(r8)
            kotlinx.coroutines.channels.Channel r8 = r6.channel
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r8 = sumOrNull(r8)
            if (r8 == 0) goto L58
            r6.trackVelocity(r8)
            T r2 = r9.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r2 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r2
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r8 = r2.plus(r8)
            r9.element = r8
        L58:
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$3 r8 = new androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$3
            r8.<init>(r6, r7, r9, r3)
            r0.label = r5
            java.lang.Object r7 = r6.userScroll$foundation(r8, r0)
            if (r7 != r1) goto L66
            goto L7e
        L66:
            kotlin.jvm.functions.Function2 r7 = r6.getOnScrollStopped()
            androidx.compose.foundation.gestures.DifferentialVelocityTracker r6 = r6.getVelocityTracker$foundation()
            long r8 = r6.m260calculateVelocity9UxMQ8M()
            androidx.compose.ui.unit.Velocity r6 = androidx.compose.ui.unit.Velocity.m4600boximpl(r8)
            r0.label = r4
            java.lang.Object r6 = r7.invoke(r6, r0)
            if (r6 != r1) goto L7f
        L7e:
            return r1
        L7f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$dispatchTrackpadScroll(androidx.compose.foundation.gestures.TrackpadScrollingLogic, androidx.compose.foundation.gestures.ScrollingLogic, androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static TrackpadScrollDelta sumOrNull(Channel channel) {
        TrackpadScrollingLogic$$ExternalSyntheticLambda0 trackpadScrollingLogic$$ExternalSyntheticLambda0 = new TrackpadScrollingLogic$$ExternalSyntheticLambda0();
        trackpadScrollingLogic$$ExternalSyntheticLambda0.f$0 = channel;
        VarHandle.storeStoreFence();
        TrackpadScrollDelta trackpadScrollDeltaPlus = null;
        for (TrackpadScrollDelta trackpadScrollDelta : NonTouchScrollingLogicKt.untilNull(trackpadScrollingLogic$$ExternalSyntheticLambda0)) {
            trackpadScrollDeltaPlus = trackpadScrollDeltaPlus == null ? trackpadScrollDelta : trackpadScrollDeltaPlus.plus(trackpadScrollDelta);
        }
        return trackpadScrollDeltaPlus;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onPan(androidx.compose.ui.input.pointer.PointerEvent r21) {
        /*
            r20 = this;
            r0 = r20
            java.util.List r1 = r21.getChanges()
            java.lang.Object r1 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r1)
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto La9
            java.util.List r4 = r1.getHistorical()
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r6 = r3
            r7 = r6
        L1d:
            r8 = 0
            r9 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            if (r6 >= r5) goto L64
            java.lang.Object r11 = r4.get(r6)
            androidx.compose.ui.input.pointer.HistoricalChange r11 = (androidx.compose.ui.input.pointer.HistoricalChange) r11
            long r12 = r11.m3734getPanOffsetF1C5BW0()
            long r9 = r9 ^ r12
            androidx.compose.foundation.gestures.ScrollingLogic r12 = r0.getScrollingLogic()
            long r13 = r12.m322reverseIfNeededMKHz9U(r9)
            float r12 = r12.m326toSingleAxisDeltaFromAnglek4lQ0M(r13)
            int r8 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r8 != 0) goto L42
            r8 = r2
            goto L43
        L42:
            r8 = r3
        L43:
            if (r8 != 0) goto L61
            kotlinx.coroutines.channels.Channel r8 = r0.channel
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r14 = new androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta
            long r17 = r11.getUptimeMillis()
            r19 = 0
            r15 = r9
            r14.<init>(r15, r17, r19)
            java.lang.Object r8 = r8.mo11133trySendJP2dKIU(r14)
            boolean r8 = r8 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
            if (r8 == 0) goto L60
            if (r7 == 0) goto L5e
            goto L60
        L5e:
            r7 = r3
            goto L61
        L60:
            r7 = r2
        L61:
            int r6 = r6 + 1
            goto L1d
        L64:
            long r4 = r1.m3775getPanOffsetF1C5BW0()
            long r12 = r4 ^ r9
            int r4 = r21.m3745getType7fucELk()
            androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
            int r5 = r5.m3753getPanEnd7fucELk()
            if (r4 != r5) goto L79
            r16 = r2
            goto L7b
        L79:
            r16 = r3
        L7b:
            androidx.compose.foundation.gestures.ScrollingLogic r4 = r0.getScrollingLogic()
            long r5 = r4.m322reverseIfNeededMKHz9U(r12)
            float r4 = r4.m326toSingleAxisDeltaFromAnglek4lQ0M(r5)
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L8d
            r4 = r2
            goto L8e
        L8d:
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            if (r16 == 0) goto Laa
        L92:
            kotlinx.coroutines.channels.Channel r4 = r0.channel
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r11 = new androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta
            long r14 = r1.getUptimeMillis()
            r11.<init>(r12, r14, r16)
            java.lang.Object r1 = r4.mo11133trySendJP2dKIU(r11)
            boolean r1 = r1 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
            if (r1 == 0) goto La7
            if (r7 == 0) goto La9
        La7:
            r7 = r2
            goto Laa
        La9:
            r7 = r3
        Laa:
            if (r7 != 0) goto Lb2
            boolean r0 = r0.isScrolling
            if (r0 == 0) goto Lb1
            goto Lb2
        Lb1:
            return r3
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TrackpadScrollingLogic.onPan(androidx.compose.ui.input.pointer.PointerEvent):boolean");
    }

    @Override // androidx.compose.foundation.gestures.NonTouchScrollingLogic
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo306onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        int iM3745getType7fucELk = pointerEvent.m3745getType7fucELk();
        PointerEventType.Companion companion = PointerEventType.Companion;
        if (iM3745getType7fucELk == companion.m3755getPanStart7fucELk() || pointerEvent.m3745getType7fucELk() == companion.m3754getPanMove7fucELk() || pointerEvent.m3745getType7fucELk() == companion.m3753getPanEnd7fucELk()) {
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            for (int i = 0; i < size; i++) {
                if (changes.get(i).isConsumed()) {
                    return;
                }
            }
            if (pointerEventPass == PointerEventPass.Initial && this.isScrolling) {
                onPan(pointerEvent);
                consume$foundation(pointerEvent);
            }
            if (pointerEventPass == PointerEventPass.Main && !this.isScrolling && onPan(pointerEvent)) {
                consume$foundation(pointerEvent);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.NonTouchScrollingLogic
    public void startReceivingEvents(CoroutineScope coroutineScope) {
        if (this.receivingPanEventsJob == null) {
            this.receivingPanEventsJob = BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
        }
    }

    public final void trackVelocity(TrackpadScrollDelta trackpadScrollDelta) {
        getVelocityTracker$foundation().m259addDeltaUv8p0NA(trackpadScrollDelta.getTimeMillis(), trackpadScrollDelta.m333getValueF1C5BW0());
    }
}
