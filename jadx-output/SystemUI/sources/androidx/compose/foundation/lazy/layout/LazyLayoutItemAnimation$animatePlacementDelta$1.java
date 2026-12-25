package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.FiniteAnimationSpec;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class LazyLayoutItemAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ FiniteAnimationSpec $spec;
    final /* synthetic */ long $totalDelta;
    Object L$0;
    int label;
    final /* synthetic */ LazyLayoutItemAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemAnimation$animatePlacementDelta$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutItemAnimation;
        this.$spec = finiteAnimationSpec;
        this.$totalDelta = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutItemAnimation$animatePlacementDelta$1(this.this$0, this.$spec, this.$totalDelta, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutItemAnimation$animatePlacementDelta$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r12, r5, r6, null, r8, r9, 4) != r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> Lb3
            r9 = r11
            goto La9
        L15:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r2
        L1b:
            java.lang.Object r1 = r11.L$0
            androidx.compose.animation.core.FiniteAnimationSpec r1 = (androidx.compose.animation.core.FiniteAnimationSpec) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> Lb3
            goto L62
        L23:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r12 = r11.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.animation.core.Animatable r12 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(r12)     // Catch: java.util.concurrent.CancellationException -> Lb3
            boolean r12 = r12.isRunning()     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.animation.core.FiniteAnimationSpec r1 = r11.$spec
            if (r12 == 0) goto L3f
            boolean r12 = r1 instanceof androidx.compose.animation.core.SpringSpec     // Catch: java.util.concurrent.CancellationException -> Lb3
            if (r12 == 0) goto L3b
            androidx.compose.animation.core.SpringSpec r1 = (androidx.compose.animation.core.SpringSpec) r1     // Catch: java.util.concurrent.CancellationException -> Lb3
            goto L3f
        L3b:
            androidx.compose.animation.core.SpringSpec r1 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimationKt.access$getInterruptionSpec$p()     // Catch: java.util.concurrent.CancellationException -> Lb3
        L3f:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r12 = r11.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.animation.core.Animatable r12 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(r12)     // Catch: java.util.concurrent.CancellationException -> Lb3
            boolean r12 = r12.isRunning()     // Catch: java.util.concurrent.CancellationException -> Lb3
            if (r12 != 0) goto L6b
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r12 = r11.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.animation.core.Animatable r12 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(r12)     // Catch: java.util.concurrent.CancellationException -> Lb3
            long r5 = r11.$totalDelta     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.ui.unit.IntOffset r5 = androidx.compose.ui.unit.IntOffset.m4547boximpl(r5)     // Catch: java.util.concurrent.CancellationException -> Lb3
            r11.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> Lb3
            r11.label = r4     // Catch: java.util.concurrent.CancellationException -> Lb3
            java.lang.Object r12 = r12.snapTo(r5, r11)     // Catch: java.util.concurrent.CancellationException -> Lb3
            if (r12 != r0) goto L62
            goto La8
        L62:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r12 = r11.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            kotlin.jvm.functions.Function0 r12 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getOnLayerPropertyChanged$p(r12)     // Catch: java.util.concurrent.CancellationException -> Lb3
            r12.invoke()     // Catch: java.util.concurrent.CancellationException -> Lb3
        L6b:
            r6 = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r12 = r11.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.animation.core.Animatable r12 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(r12)     // Catch: java.util.concurrent.CancellationException -> Lb3
            java.lang.Object r12 = r12.getValue()     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.ui.unit.IntOffset r12 = (androidx.compose.ui.unit.IntOffset) r12     // Catch: java.util.concurrent.CancellationException -> Lb3
            long r4 = r12.packedValue     // Catch: java.util.concurrent.CancellationException -> Lb3
            long r7 = r11.$totalDelta     // Catch: java.util.concurrent.CancellationException -> Lb3
            long r4 = androidx.compose.ui.unit.IntOffset.m4550minusqkQi6aY(r4, r7)     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r12 = r11.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.animation.core.Animatable r12 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getPlacementDeltaAnimation$p(r12)     // Catch: java.util.concurrent.CancellationException -> Lb3
            r7 = r4
            androidx.compose.ui.unit.IntOffset r5 = androidx.compose.ui.unit.IntOffset.m4547boximpl(r7)     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r1 = r11.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            r9 = r7
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1$$ExternalSyntheticLambda0 r8 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1$$ExternalSyntheticLambda0     // Catch: java.util.concurrent.CancellationException -> Lb3
            r8.<init>()     // Catch: java.util.concurrent.CancellationException -> Lb3
            r8.f$0 = r1     // Catch: java.util.concurrent.CancellationException -> Lb3
            r8.f$1 = r9     // Catch: java.util.concurrent.CancellationException -> Lb3
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.util.concurrent.CancellationException -> Lb3
            r11.L$0 = r2     // Catch: java.util.concurrent.CancellationException -> Lb3
            r11.label = r3     // Catch: java.util.concurrent.CancellationException -> Lb3
            r7 = 0
            r10 = 4
            r9 = r11
            r4 = r12
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> Lb3
            if (r11 != r0) goto La9
        La8:
            return r0
        La9:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r11 = r9.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$setPlacementAnimationInProgress(r11)     // Catch: java.util.concurrent.CancellationException -> Lb3
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r11 = r9.this$0     // Catch: java.util.concurrent.CancellationException -> Lb3
            r12 = 0
            r11.isRunningMovingAwayAnimation = r12     // Catch: java.util.concurrent.CancellationException -> Lb3
        Lb3:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
