package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import com.android.mechanics.MutableDragOffsetGestureContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class PredictiveBackHandlerKt$animateProgress$2$collectionJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SwipeAnimation $animation;
    final /* synthetic */ AnimationSpec $cancelSpec;
    final /* synthetic */ AnimationSpec $commitSpec;
    final /* synthetic */ Flow $progress;
    final /* synthetic */ MutableSceneTransitionLayoutStateImpl $state;
    Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$collectionJob$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SwipeAnimation $animation;
        /* synthetic */ float F$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SwipeAnimation swipeAnimation, Continuation continuation) {
            super(2, continuation);
            this.$animation = swipeAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$animation, continuation);
            anonymousClass1.F$0 = ((Number) obj).floatValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f = this.F$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            MutableDragOffsetGestureContext gestureContext = this.$animation.getGestureContext();
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (f > 1.0f) {
                f = 1.0f;
            }
            gestureContext.setDragOffset(f);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PredictiveBackHandlerKt$animateProgress$2$collectionJob$1(Flow flow, SwipeAnimation swipeAnimation, AnimationSpec animationSpec, AnimationSpec animationSpec2, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, Continuation continuation) {
        super(2, continuation);
        this.$progress = flow;
        this.$animation = swipeAnimation;
        this.$commitSpec = animationSpec;
        this.$cancelSpec = animationSpec2;
        this.$state = mutableSceneTransitionLayoutStateImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PredictiveBackHandlerKt$animateProgress$2$collectionJob$1(this.$progress, this.$animation, this.$commitSpec, this.$cancelSpec, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PredictiveBackHandlerKt$animateProgress$2$collectionJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (com.android.compose.animation.scene.PredictiveBackHandlerKt.access$animateProgress$animateOffset(r8, r1, r4, r5, r7) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (com.android.compose.animation.scene.PredictiveBackHandlerKt.access$animateProgress$animateOffset(r1, r3, r4, r5, r7) != r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L26
            if (r1 == r3) goto L20
            if (r1 != r2) goto L19
            java.lang.Object r7 = r7.L$0
            java.util.concurrent.CancellationException r7 = (java.util.concurrent.CancellationException) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6c
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L20:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L24
            goto L6c
        L24:
            r8 = move-exception
            goto L53
        L26:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L24
            goto L40
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.Flow r8 = r7.$progress     // Catch: java.util.concurrent.CancellationException -> L24
            com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$collectionJob$1$1 r1 = new com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$collectionJob$1$1     // Catch: java.util.concurrent.CancellationException -> L24
            com.android.compose.animation.scene.SwipeAnimation r5 = r7.$animation     // Catch: java.util.concurrent.CancellationException -> L24
            r6 = 0
            r1.<init>(r5, r6)     // Catch: java.util.concurrent.CancellationException -> L24
            r7.label = r4     // Catch: java.util.concurrent.CancellationException -> L24
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.collectLatest(r8, r1, r7)     // Catch: java.util.concurrent.CancellationException -> L24
            if (r8 != r0) goto L40
            goto L6b
        L40:
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r8 = r7.$state     // Catch: java.util.concurrent.CancellationException -> L24
            com.android.compose.animation.scene.SwipeAnimation r1 = r7.$animation     // Catch: java.util.concurrent.CancellationException -> L24
            com.android.compose.animation.scene.ContentKey r4 = r1.getToContent()     // Catch: java.util.concurrent.CancellationException -> L24
            androidx.compose.animation.core.AnimationSpec r5 = r7.$commitSpec     // Catch: java.util.concurrent.CancellationException -> L24
            r7.label = r3     // Catch: java.util.concurrent.CancellationException -> L24
            java.lang.Object r7 = com.android.compose.animation.scene.PredictiveBackHandlerKt.access$animateProgress$animateOffset(r8, r1, r4, r5, r7)     // Catch: java.util.concurrent.CancellationException -> L24
            if (r7 != r0) goto L6c
            goto L6b
        L53:
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r1 = r7.$state
            com.android.compose.animation.scene.SwipeAnimation r3 = r7.$animation
            com.android.compose.animation.scene.ContentKey r4 = r3.getFromContent()
            androidx.compose.animation.core.AnimationSpec r5 = r7.$cancelSpec
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r7 = com.android.compose.animation.scene.PredictiveBackHandlerKt.access$animateProgress$animateOffset(r1, r3, r4, r5, r7)
            if (r7 != r0) goto L6c
        L6b:
            return r0
        L6c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$collectionJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
