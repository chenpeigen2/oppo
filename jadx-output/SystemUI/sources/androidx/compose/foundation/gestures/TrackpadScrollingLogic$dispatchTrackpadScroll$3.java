package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.TrackpadScrollingLogic;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TrackpadScrollingLogic$dispatchTrackpadScroll$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<TrackpadScrollingLogic.TrackpadScrollDelta> $targetScrollDelta;
    final /* synthetic */ ScrollingLogic $this_dispatchTrackpadScroll;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TrackpadScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackpadScrollingLogic$dispatchTrackpadScroll$3(TrackpadScrollingLogic trackpadScrollingLogic, ScrollingLogic scrollingLogic, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = trackpadScrollingLogic;
        this.$this_dispatchTrackpadScroll = scrollingLogic;
        this.$targetScrollDelta = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TrackpadScrollingLogic$dispatchTrackpadScroll$3 trackpadScrollingLogic$dispatchTrackpadScroll$3 = new TrackpadScrollingLogic$dispatchTrackpadScroll$3(this.this$0, this.$this_dispatchTrackpadScroll, this.$targetScrollDelta, continuation);
        trackpadScrollingLogic$dispatchTrackpadScroll$3.L$0 = obj;
        return trackpadScrollingLogic$dispatchTrackpadScroll$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackpadScrollingLogic$dispatchTrackpadScroll$3) create((ScrollingLogic$nestedScrollScope$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d4  */
    /* JADX WARN: Type inference failed for: r7v16, types: [T, androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0073 -> B:14:0x0076). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1e
            if (r1 != r2) goto L17
            java.lang.Object r1 = r6.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r3 = r6.L$0
            androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1 r3 = (androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1) r3
            kotlin.ResultKt.throwOnFailure(r7)
            goto L76
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1 r7 = (androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1) r7
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r1 = r6.this$0
            androidx.compose.foundation.gestures.ScrollingLogic r3 = r6.$this_dispatchTrackpadScroll
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r4 = r6.$targetScrollDelta
            T r4 = r4.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r4 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r4
            long r4 = r4.m333getValueF1C5BW0()
            long r4 = r3.m322reverseIfNeededMKHz9U(r4)
            float r3 = r3.m326toSingleAxisDeltaFromAnglek4lQ0M(r4)
            androidx.compose.foundation.gestures.ScrollingLogic r1 = r1.getScrollingLogic()
            float r3 = r1.reverseIfNeeded(r3)
            long r3 = r1.m325toOffsettuRUvjQ(r3)
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r5 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r5 = r5.m3729getUserInputWNlRxjI()
            long r3 = r7.m328scrollByWithOverscrollOzD1aCk(r5, r3)
            long r3 = r1.m322reverseIfNeededMKHz9U(r3)
            r1.m324toFloatk4lQ0M(r3)
            r3 = r7
        L59:
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r1 = r6.$targetScrollDelta
            T r7 = r1.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r7 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r7
            boolean r7 = r7.isEnd
            if (r7 != 0) goto Ld4
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r7 = r6.this$0
            kotlinx.coroutines.channels.Channel r7 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$getChannel$p(r7)
            r6.L$0 = r3
            r6.L$1 = r1
            r6.label = r2
            java.lang.Object r7 = androidx.compose.foundation.gestures.NonTouchScrollingLogicKt.busyReceive(r7, r6)
            if (r7 != r0) goto L76
            return r0
        L76:
            r1.element = r7
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r7 = r6.this$0
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r1 = r6.$targetScrollDelta
            T r1 = r1.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r1 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r1
            r7.trackVelocity(r1)
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r7 = r6.this$0
            kotlinx.coroutines.channels.Channel r7 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$getChannel$p(r7)
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r7 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.sumOrNull(r7)
            if (r7 == 0) goto La0
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r1 = r6.this$0
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r4 = r6.$targetScrollDelta
            r1.trackVelocity(r7)
            T r1 = r4.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r1 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r1
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r7 = r1.plus(r7)
            r4.element = r7
        La0:
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r7 = r6.this$0
            androidx.compose.foundation.gestures.ScrollingLogic r1 = r6.$this_dispatchTrackpadScroll
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r4 = r6.$targetScrollDelta
            T r4 = r4.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r4 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r4
            long r4 = r4.m333getValueF1C5BW0()
            long r4 = r1.m322reverseIfNeededMKHz9U(r4)
            float r1 = r1.m326toSingleAxisDeltaFromAnglek4lQ0M(r4)
            androidx.compose.foundation.gestures.ScrollingLogic r7 = r7.getScrollingLogic()
            float r1 = r7.reverseIfNeeded(r1)
            long r4 = r7.m325toOffsettuRUvjQ(r1)
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r1 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r1 = r1.m3729getUserInputWNlRxjI()
            long r4 = r3.m328scrollByWithOverscrollOzD1aCk(r1, r4)
            long r4 = r7.m322reverseIfNeededMKHz9U(r4)
            r7.m324toFloatk4lQ0M(r4)
            goto L59
        Ld4:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
