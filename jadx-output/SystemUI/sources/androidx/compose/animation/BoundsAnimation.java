package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BoundsAnimation {
    private final MutableState animation$delegate;
    private FiniteAnimationSpec animationSpec = BoundsAnimationKt.DefaultBoundsAnimation;
    private final MutableState animationState$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableState boundsTransform$delegate;
    private final Function0 momentumOffset;
    private final Transition transition;
    private final SharedTransitionScope transitionScope;

    public BoundsAnimation(SharedTransitionScope sharedTransitionScope, Transition transition, Transition.DeferredAnimation deferredAnimation, BoundsTransform boundsTransform, Function0 function0) {
        this.transitionScope = sharedTransitionScope;
        this.transition = transition;
        this.momentumOffset = function0;
        this.animation$delegate = SnapshotStateKt.mutableStateOf(deferredAnimation, SnapshotStateKt.structuralEqualityPolicy());
        this.boundsTransform$delegate = SnapshotStateKt.mutableStateOf(boundsTransform, SnapshotStateKt.structuralEqualityPolicy());
    }

    private final BoundsTransform getBoundsTransform() {
        return (BoundsTransform) this.boundsTransform$delegate.getValue();
    }

    private final void setAnimation(Transition.DeferredAnimation deferredAnimation) {
        this.animation$delegate.setValue(deferredAnimation);
    }

    private final void setBoundsTransform(BoundsTransform boundsTransform) {
        this.boundsTransform$delegate.setValue(boundsTransform);
    }

    public final void animate(final Rect rect, final Rect rect2, BoundsTransform boundsTransform) {
        if (((SharedTransitionScopeImpl) this.transitionScope).isTransitionActive()) {
            if (getAnimationState() == null) {
                if (boundsTransform == null) {
                    boundsTransform = getBoundsTransform();
                }
                this.animationSpec = boundsTransform.createAnimationSpec(rect, rect2);
            }
            setAnimationState(getAnimation().animate(new Function1() { // from class: androidx.compose.animation.BoundsAnimation.animate.1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BoundsAnimation.this.getAnimationSpec();
                }
            }, new Function1() { // from class: androidx.compose.animation.BoundsAnimation.animate.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((Boolean) obj).booleanValue() == ((Boolean) BoundsAnimation.this.getTransition().getTargetState()).booleanValue() ? rect2 : rect;
                }
            }));
        }
    }

    public final Transition.DeferredAnimation getAnimation() {
        return (Transition.DeferredAnimation) this.animation$delegate.getValue();
    }

    public final FiniteAnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    public final State getAnimationState() {
        return (State) this.animationState$delegate.getValue();
    }

    public final Function0 getMomentumOffset() {
        return this.momentumOffset;
    }

    public final boolean getTarget() {
        return ((Boolean) this.transition.getTargetState()).booleanValue();
    }

    public final Transition getTransition() {
        return this.transition;
    }

    public final SharedTransitionScope getTransitionScope() {
        return this.transitionScope;
    }

    public final Rect getValue() {
        State animationState;
        Rect rect;
        if (!((SharedTransitionScopeImpl) this.transitionScope).isTransitionActive() || (animationState = getAnimationState()) == null || (rect = (Rect) animationState.getValue()) == null) {
            return null;
        }
        long j = ((Offset) this.momentumOffset.invoke()).packedValue;
        return !Offset.m2831equalsimpl0(j, Offset.Companion.m2843getZeroF1C5BW0()) ? rect.m2858translatek4lQ0M(j) : rect;
    }

    public final boolean isRunning() {
        Transition parentTransition = this.transition;
        while (parentTransition.getParentTransition() != null) {
            parentTransition = parentTransition.getParentTransition();
            parentTransition.getClass();
        }
        return !Intrinsics.areEqual(parentTransition.getCurrentState(), parentTransition.getTargetState());
    }

    public final void setAnimationSpec(FiniteAnimationSpec finiteAnimationSpec) {
        this.animationSpec = finiteAnimationSpec;
    }

    public final void setAnimationState(State state) {
        this.animationState$delegate.setValue(state);
    }

    public final void updateAnimation(Transition.DeferredAnimation deferredAnimation, BoundsTransform boundsTransform) {
        if (!Intrinsics.areEqual(getAnimation(), deferredAnimation)) {
            setAnimation(deferredAnimation);
            setAnimationState(null);
            this.animationSpec = BoundsAnimationKt.DefaultBoundsAnimation;
        }
        setBoundsTransform(boundsTransform);
    }
}
