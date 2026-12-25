package com.android.compose.animation.scene;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.mechanics.UserActionGesture;
import com.android.compose.animation.scene.mechanics.UserActionGestureFlag;
import com.android.mechanics.MotionValue;
import com.android.mechanics.MutableDragOffsetGestureContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SwipeAnimation {
    private final MutableState _currentContent$delegate;
    public TransitionState.Transition contentTransition;
    private final DecayAnimationSpec decayAnimationSpec;
    private final Function1 distance;
    private final ContentKey fromContent;
    private final MutableDragOffsetGestureContext gestureContext;
    private final MotionValue gestureTransformation;
    public boolean isReversed;
    public final boolean isUpOrLeft;
    private final MutableSceneTransitionLayoutStateImpl layoutState;
    private final MutableState offsetAnimation$delegate;
    private final CompletableDeferred offsetAnimationRunnable;
    public final boolean requiresFullDistanceSwipe;
    private final ContentKey toContent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.SwipeAnimation$animateOffset$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function1 {
        final /* synthetic */ Animatable $animatable;
        final /* synthetic */ Function1 $awaitFling;
        final /* synthetic */ float $initialVelocity;
        final /* synthetic */ AnimationSpec $spec;
        final /* synthetic */ float $targetOffset;
        final /* synthetic */ CompletableDeferred $velocityConsumed;
        float F$0;
        Object L$0;
        int label;
        final /* synthetic */ SwipeAnimation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Animatable animatable, float f, float f2, SwipeAnimation swipeAnimation, AnimationSpec animationSpec, CompletableDeferred completableDeferred, Function1 function1, Continuation continuation) {
            super(1, continuation);
            this.$animatable = animatable;
            this.$targetOffset = f;
            this.$initialVelocity = f2;
            this.this$0 = swipeAnimation;
            this.$spec = animationSpec;
            this.$velocityConsumed = completableDeferred;
            this.$awaitFling = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass3(this.$animatable, this.$targetOffset, this.$initialVelocity, this.this$0, this.$spec, this.$velocityConsumed, this.$awaitFling, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
        
            if (r1.invoke(r8) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L16
                java.lang.Object r9 = r9.L$0
                androidx.compose.animation.core.AnimationResult r9 = (androidx.compose.animation.core.AnimationResult) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L82
            L16:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L1d:
                kotlin.ResultKt.throwOnFailure(r10)
                r8 = r9
                goto L4f
            L22:
                kotlin.ResultKt.throwOnFailure(r10)
                r10 = r3
                androidx.compose.animation.core.Animatable r3 = r9.$animatable
                float r4 = r9.$targetOffset
                float r5 = r9.$initialVelocity
                com.android.compose.animation.scene.SwipeAnimation r1 = r9.this$0
                androidx.compose.animation.core.DecayAnimationSpec r6 = com.android.compose.animation.scene.SwipeAnimation.access$getDecayAnimationSpec$p(r1)
                androidx.compose.animation.core.AnimationSpec r1 = r9.$spec
                if (r1 != 0) goto L44
                com.android.compose.animation.scene.SwipeAnimation r1 = r9.this$0
                com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r1 = com.android.compose.animation.scene.SwipeAnimation.access$getLayoutState$p(r1)
                androidx.compose.material3.MotionScheme r1 = r1.getMotionScheme()
                androidx.compose.animation.core.FiniteAnimationSpec r1 = r1.slowSpatialSpec()
            L44:
                r7 = r1
                r9.label = r10
                r8 = r9
                java.lang.Object r10 = com.android.compose.gesture.ScrollOffsetTargetAnimationKt.animateToScrollOffsetTarget(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L4f
                goto L81
            L4f:
                androidx.compose.animation.core.AnimationResult r10 = (androidx.compose.animation.core.AnimationResult) r10
                float r9 = r8.$initialVelocity
                androidx.compose.animation.core.AnimationState r1 = r10.getEndState()
                java.lang.Object r1 = r1.getVelocity()
                java.lang.Number r1 = (java.lang.Number) r1
                float r1 = r1.floatValue()
                float r9 = r9 - r1
                kotlinx.coroutines.CompletableDeferred r1 = r8.$velocityConsumed
                java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)
                kotlinx.coroutines.CompletableDeferredImpl r1 = (kotlinx.coroutines.CompletableDeferredImpl) r1
                r1.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r3)
                kotlin.jvm.functions.Function1 r1 = r8.$awaitFling
                if (r1 == 0) goto L82
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r8.L$0 = r10
                r8.F$0 = r9
                r8.label = r2
                java.lang.Object r9 = r1.invoke(r8)
                if (r9 != r0) goto L82
            L81:
                return r0
            L82:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SwipeAnimation.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.SwipeAnimation$freezeAndAnimateToCurrentState$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SwipeAnimation.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SwipeAnimation swipeAnimation = SwipeAnimation.this;
                ContentKey currentContent = swipeAnimation.getCurrentContent();
                this.label = 1;
                if (SwipeAnimation.animateOffset$default(swipeAnimation, 0.0f, currentContent, null, null, this, 12) == coroutine_suspended) {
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
    /* renamed from: com.android.compose.animation.scene.SwipeAnimation$run$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SwipeAnimation.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x008c, code lost:
        
            if (r8.invoke(r7) == r1) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L2e
                if (r2 == r4) goto L26
                if (r2 != r3) goto L20
                java.lang.Object r0 = r7.L$2
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                java.lang.Object r7 = r7.L$1
                kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L8f
            L20:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r5
            L26:
                java.lang.Object r2 = r7.L$1
                kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L6b
            L2e:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.compose.animation.scene.SwipeAnimation r8 = com.android.compose.animation.scene.SwipeAnimation.this
                com.android.compose.animation.scene.content.state.TransitionState$Transition r2 = r8.getContentTransition()
                com.android.compose.animation.scene.TransformationSpecImpl r2 = r2.getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
                boolean r2 = r2.isReversed
                r8.isReversed = r2
                com.android.compose.animation.scene.SwipeAnimation r8 = com.android.compose.animation.scene.SwipeAnimation.this
                com.android.mechanics.MotionValue r8 = com.android.compose.animation.scene.SwipeAnimation.access$getGestureTransformation$p(r8)
                if (r8 == 0) goto L53
                com.android.compose.animation.scene.SwipeAnimation$run$2$transformationJob$1$1 r2 = new com.android.compose.animation.scene.SwipeAnimation$run$2$transformationJob$1$1
                r2.<init>(r8, r5)
                r8 = 3
                kotlinx.coroutines.Job r8 = kotlinx.coroutines.BuildersKt.launch$default(r0, r5, r5, r2, r8)
                r2 = r8
                goto L54
            L53:
                r2 = r5
            L54:
                com.android.compose.animation.scene.SwipeAnimation r8 = com.android.compose.animation.scene.SwipeAnimation.this
                kotlinx.coroutines.CompletableDeferred r8 = com.android.compose.animation.scene.SwipeAnimation.access$getOffsetAnimationRunnable$p(r8)
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r6
                r7.L$1 = r2
                r7.label = r4
                java.lang.Object r8 = r8.await(r7)
                if (r8 != r1) goto L6b
                goto L8e
            L6b:
                kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                if (r2 == 0) goto L74
                kotlinx.coroutines.Job$Key r4 = kotlinx.coroutines.Job.Key
                r2.cancel(r5)
            L74:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r7.L$1 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$2 = r0
                r7.label = r3
                java.lang.Object r7 = r8.invoke(r7)
                if (r7 != r1) goto L8f
            L8e:
                return r1
            L8f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SwipeAnimation.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public SwipeAnimation(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, ContentKey contentKey, ContentKey contentKey2, boolean z, boolean z2, Function1 function1, MutableDragOffsetGestureContext mutableDragOffsetGestureContext, DecayAnimationSpec decayAnimationSpec, Density density, float f) {
        this.layoutState = mutableSceneTransitionLayoutStateImpl;
        this.fromContent = contentKey;
        this.toContent = contentKey2;
        this.isUpOrLeft = z;
        this.requiresFullDistanceSwipe = z2;
        this.distance = function1;
        this.gestureContext = mutableDragOffsetGestureContext;
        this.decayAnimationSpec = decayAnimationSpec;
        density.mo239toPx0680j_4(Dp.m4514constructorimpl(56.0f));
        density.mo239toPx0680j_4(f);
        UserActionGestureFlag.INSTANCE.getClass();
        this.gestureTransformation = null;
        this._currentContent$delegate = SnapshotStateKt.mutableStateOf(contentKey, SnapshotStateKt.structuralEqualityPolicy());
        this.offsetAnimation$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.offsetAnimationRunnable = CompletableDeferredKt.CompletableDeferred((Job) null);
    }

    public static /* synthetic */ Object animateOffset$default(SwipeAnimation swipeAnimation, float f, ContentKey contentKey, AnimationSpec animationSpec, Function1 function1, Continuation continuation, int i) {
        if ((i & 4) != 0) {
            animationSpec = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        return swipeAnimation.animateOffset(f, contentKey, animationSpec, function1, continuation);
    }

    private final Animatable getOffsetAnimation() {
        return (Animatable) this.offsetAnimation$delegate.getValue();
    }

    private final ContentKey get_currentContent() {
        return (ContentKey) this._currentContent$delegate.getValue();
    }

    private final void setOffsetAnimation(Animatable animatable) {
        this.offsetAnimation$delegate.setValue(animatable);
    }

    private final void set_currentContent(ContentKey contentKey) {
        this._currentContent$delegate.setValue(contentKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object animateOffset(float r11, com.android.compose.animation.scene.ContentKey r12, androidx.compose.animation.core.AnimationSpec r13, kotlin.jvm.functions.Function1 r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SwipeAnimation.animateOffset(float, com.android.compose.animation.scene.ContentKey, androidx.compose.animation.core.AnimationSpec, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ContentKey contentByDirection(float f) {
        if (f == 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Protection$$ExternalSyntheticOutline0.m(f, "Cannot find a content in this direction: "));
            return null;
        }
        boolean z = this.isUpOrLeft;
        return ((!z || f >= 0.0f) && (z || f <= 0.0f)) ? this.fromContent : this.toContent;
    }

    public final float distance() {
        return ((Number) this.distance.invoke(this)).floatValue();
    }

    public final void freezeAndAnimateToCurrentState() {
        if (isAnimatingOffset()) {
            return;
        }
        BuildersKt.launch$default(getContentTransition().getCoroutineScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(null), 1);
    }

    public final TransitionState.Transition getContentTransition() {
        TransitionState.Transition transition = this.contentTransition;
        if (transition != null) {
            return transition;
        }
        return null;
    }

    public final ContentKey getCurrentContent() {
        return get_currentContent();
    }

    public final float getEffectiveDragOffset() {
        MotionValue motionValue = this.gestureTransformation;
        if (motionValue == null) {
            return this.gestureContext.getDragOffset();
        }
        distance();
        float output = motionValue.getOutput();
        if (this.isReversed) {
            output = Math.abs(distance()) - output;
        }
        return this.isUpOrLeft ? -output : output;
    }

    public final ContentKey getFromContent() {
        return this.fromContent;
    }

    public final MutableDragOffsetGestureContext getGestureContext() {
        return this.gestureContext;
    }

    public final float getPreviewProgress() {
        Animatable offsetAnimation;
        float effectiveDragOffset = (!isInPreviewStage() || (offsetAnimation = getOffsetAnimation()) == null) ? getEffectiveDragOffset() : ((Number) offsetAnimation.getValue()).floatValue();
        float fDistance = distance();
        if (fDistance == 0.0f) {
            return 0.0f;
        }
        return effectiveDragOffset / fDistance;
    }

    public final float getPreviewProgressVelocity() {
        return 0.0f;
    }

    public final float getProgress() {
        Animatable offsetAnimation = getOffsetAnimation();
        float fFloatValue = isInPreviewStage() ? 0.0f : offsetAnimation != null ? ((Number) offsetAnimation.getValue()).floatValue() : getEffectiveDragOffset();
        float fDistance = distance();
        if (fDistance == 0.0f) {
            return 0.0f;
        }
        return fFloatValue / fDistance;
    }

    public final float getProgressVelocity() {
        Animatable offsetAnimation = getOffsetAnimation();
        if (offsetAnimation == null) {
            return 0.0f;
        }
        float fDistance = distance();
        if (fDistance == 0.0f) {
            return 0.0f;
        }
        return ((Number) offsetAnimation.getVelocity()).floatValue() / Math.abs(fDistance);
    }

    public final boolean getRequiresFullDistanceSwipe() {
        return this.requiresFullDistanceSwipe;
    }

    public final ContentKey getToContent() {
        return this.toContent;
    }

    public final boolean isAnimatingOffset() {
        return getOffsetAnimation() != null;
    }

    public final boolean isInPreviewStage() {
        return getContentTransition().getPreviewTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() != null && Intrinsics.areEqual(getCurrentContent(), this.fromContent);
    }

    public final Boolean isUserActionGestureCommitted() {
        MotionValue motionValue = this.gestureTransformation;
        if (motionValue != null) {
            return (Boolean) motionValue.get(UserActionGesture.Companion.getShouldCommit());
        }
        return null;
    }

    public final boolean isUserInputOngoing() {
        return getOffsetAnimation() == null;
    }

    public final Object run(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void setContentTransition(TransitionState.Transition transition) {
        this.contentTransition = transition;
    }

    public final void setCurrentContent(ContentKey contentKey) {
        if (isAnimatingOffset()) {
            Path$$ExternalSyntheticBUOutline0.m$1("currentContent can not be changed once we are animating the offset");
        } else {
            set_currentContent(contentKey);
        }
    }
}
