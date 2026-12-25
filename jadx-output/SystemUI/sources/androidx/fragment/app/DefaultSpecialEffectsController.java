package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.activity.BackEventCompat;
import androidx.collection.ArrayMap;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.FragmentTransitionImpl;
import androidx.fragment.app.SpecialEffectsController;
import com.android.systemui.R;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationEffect extends SpecialEffectsController.Effect {
        private final AnimationInfo animationInfo;

        public AnimationEffect(AnimationInfo animationInfo) {
            this.animationInfo = animationInfo;
        }

        public final AnimationInfo getAnimationInfo() {
            return this.animationInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onCancel(ViewGroup viewGroup) {
            SpecialEffectsController.Operation operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            view.clearAnimation();
            viewGroup.endViewTransition(view);
            this.animationInfo.getOperation().completeEffect(this);
            if (FragmentManager.isLoggingEnabled(2)) {
                operation.toString();
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onCommit(ViewGroup viewGroup) throws Resources.NotFoundException {
            if (this.animationInfo.isVisibilityUnchanged()) {
                this.animationInfo.getOperation().completeEffect(this);
                return;
            }
            Context context = viewGroup.getContext();
            SpecialEffectsController.Operation operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            AnimationInfo animationInfo = this.animationInfo;
            context.getClass();
            FragmentAnim.AnimationOrAnimator animation = animationInfo.getAnimation(context);
            if (animation == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
            Animation animation2 = animation.animation;
            if (animation2 == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
            if (operation.getFinalState() != SpecialEffectsController.Operation.State.REMOVED) {
                view.startAnimation(animation2);
                this.animationInfo.getOperation().completeEffect(this);
                return;
            }
            viewGroup.startViewTransition(view);
            FragmentAnim.EndViewTransitionAnimation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(false);
            endViewTransitionAnimation.mAnimating = true;
            endViewTransitionAnimation.mParent = viewGroup;
            endViewTransitionAnimation.mChild = view;
            endViewTransitionAnimation.addAnimation(animation2);
            viewGroup.post(endViewTransitionAnimation);
            VarHandle.storeStoreFence();
            DefaultSpecialEffectsController$AnimationEffect$onCommit$1 defaultSpecialEffectsController$AnimationEffect$onCommit$1 = new DefaultSpecialEffectsController$AnimationEffect$onCommit$1();
            defaultSpecialEffectsController$AnimationEffect$onCommit$1.$operation = operation;
            defaultSpecialEffectsController$AnimationEffect$onCommit$1.$container = viewGroup;
            defaultSpecialEffectsController$AnimationEffect$onCommit$1.$viewToAnimate = view;
            defaultSpecialEffectsController$AnimationEffect$onCommit$1.this$0 = this;
            VarHandle.storeStoreFence();
            endViewTransitionAnimation.setAnimationListener(defaultSpecialEffectsController$AnimationEffect$onCommit$1);
            view.startAnimation(endViewTransitionAnimation);
            if (FragmentManager.isLoggingEnabled(2)) {
                operation.toString();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationInfo extends SpecialEffectsInfo {
        private FragmentAnim.AnimationOrAnimator animation;
        public boolean isAnimLoaded;
        public final boolean isPop;

        public AnimationInfo(SpecialEffectsController.Operation operation, boolean z) {
            super(operation);
            this.isPop = z;
        }

        public final FragmentAnim.AnimationOrAnimator getAnimation(Context context) throws Resources.NotFoundException {
            Animation animationLoadAnimation;
            FragmentAnim.AnimationOrAnimator animationOrAnimator;
            if (this.isAnimLoaded) {
                return this.animation;
            }
            Fragment fragment = getOperation().getFragment();
            boolean z = getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE;
            int nextTransition = fragment.getNextTransition();
            int popEnterAnim = this.isPop ? z ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z ? fragment.getEnterAnim() : fragment.getExitAnim();
            fragment.setAnimations(0, 0, 0, 0);
            ViewGroup viewGroup = fragment.mContainer;
            FragmentAnim.AnimationOrAnimator animationOrAnimator2 = null;
            if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                fragment.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
            }
            ViewGroup viewGroup2 = fragment.mContainer;
            if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
                Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z, popEnterAnim);
                if (animationOnCreateAnimation != null) {
                    animationOrAnimator2 = new FragmentAnim.AnimationOrAnimator(animationOnCreateAnimation);
                } else {
                    Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z, popEnterAnim);
                    if (animatorOnCreateAnimator != null) {
                        animationOrAnimator2 = new FragmentAnim.AnimationOrAnimator(animatorOnCreateAnimator);
                    } else {
                        if (popEnterAnim == 0 && nextTransition != 0) {
                            popEnterAnim = nextTransition != 4097 ? nextTransition != 8194 ? nextTransition != 8197 ? nextTransition != 4099 ? nextTransition != 4100 ? -1 : z ? FragmentAnim.toActivityTransitResId(android.R.attr.activityOpenEnterAnimation, context) : FragmentAnim.toActivityTransitResId(android.R.attr.activityOpenExitAnimation, context) : z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z ? FragmentAnim.toActivityTransitResId(android.R.attr.activityCloseEnterAnimation, context) : FragmentAnim.toActivityTransitResId(android.R.attr.activityCloseExitAnimation, context) : z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                        }
                        if (popEnterAnim != 0) {
                            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                            if (zEquals) {
                                try {
                                    animationLoadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                                } catch (Resources.NotFoundException e) {
                                    throw e;
                                } catch (RuntimeException unused) {
                                }
                                if (animationLoadAnimation != null) {
                                    animationOrAnimator = new FragmentAnim.AnimationOrAnimator(animationLoadAnimation);
                                    animationOrAnimator2 = animationOrAnimator;
                                }
                            } else {
                                try {
                                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                                    if (animatorLoadAnimator != null) {
                                        animationOrAnimator = new FragmentAnim.AnimationOrAnimator(animatorLoadAnimator);
                                        animationOrAnimator2 = animationOrAnimator;
                                    }
                                } catch (RuntimeException e2) {
                                    if (zEquals) {
                                        throw e2;
                                    }
                                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, popEnterAnim);
                                    if (animationLoadAnimation2 != null) {
                                        animationOrAnimator2 = new FragmentAnim.AnimationOrAnimator(animationLoadAnimation2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.animation = animationOrAnimator2;
            this.isAnimLoaded = true;
            return animationOrAnimator2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatorEffect extends SpecialEffectsController.Effect {
        private AnimatorSet animator;
        private final AnimationInfo animatorInfo;

        public AnimatorEffect(AnimationInfo animationInfo) {
            this.animatorInfo = animationInfo;
        }

        public final AnimatorSet getAnimator() {
            return this.animator;
        }

        public final AnimationInfo getAnimatorInfo() {
            return this.animatorInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onCancel(ViewGroup viewGroup) {
            AnimatorSet animatorSet = this.animator;
            AnimationInfo animationInfo = this.animatorInfo;
            if (animatorSet == null) {
                animationInfo.getOperation().completeEffect(this);
                return;
            }
            SpecialEffectsController.Operation operation = animationInfo.getOperation();
            if (operation.isSeeking) {
                Api26Impl.INSTANCE.reverse(animatorSet);
            } else {
                animatorSet.end();
            }
            if (FragmentManager.isLoggingEnabled(2)) {
                operation.toString();
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onCommit(ViewGroup viewGroup) {
            SpecialEffectsController.Operation operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().completeEffect(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(operation);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onProgress(BackEventCompat backEventCompat, ViewGroup viewGroup) {
            SpecialEffectsController.Operation operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().completeEffect(this);
                return;
            }
            if (operation.getFragment().mTransitioning) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    operation.toString();
                }
                long j = Api24Impl.INSTANCE.totalDuration(animatorSet);
                long progress = (long) (backEventCompat.getProgress() * j);
                if (progress == 0) {
                    progress = 1;
                }
                if (progress == j) {
                    progress = j - 1;
                }
                if (FragmentManager.isLoggingEnabled(2)) {
                    animatorSet.toString();
                    operation.toString();
                }
                Api26Impl.INSTANCE.setCurrentPlayTime(animatorSet, progress);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onStart(final ViewGroup viewGroup) throws Resources.NotFoundException {
            final AnimatorEffect animatorEffect;
            if (this.animatorInfo.isVisibilityUnchanged()) {
                return;
            }
            Context context = viewGroup.getContext();
            AnimationInfo animationInfo = this.animatorInfo;
            context.getClass();
            FragmentAnim.AnimationOrAnimator animation = animationInfo.getAnimation(context);
            this.animator = animation != null ? animation.animator : null;
            final SpecialEffectsController.Operation operation = this.animatorInfo.getOperation();
            Fragment fragment = operation.getFragment();
            final boolean z = operation.getFinalState() == SpecialEffectsController.Operation.State.GONE;
            final View view = fragment.mView;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet = this.animator;
            if (animatorSet != null) {
                animatorEffect = this;
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$AnimatorEffect$onStart$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        viewGroup.endViewTransition(view);
                        if (z || operation.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                            SpecialEffectsController.Operation.State finalState = operation.getFinalState();
                            View view2 = view;
                            view2.getClass();
                            finalState.applyState(view2, viewGroup);
                        }
                        animatorEffect.getAnimatorInfo().getOperation().completeEffect(animatorEffect);
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Objects.toString(operation);
                        }
                    }
                });
            } else {
                animatorEffect = this;
            }
            AnimatorSet animatorSet2 = animatorEffect.animator;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        public final void setAnimator(AnimatorSet animatorSet) {
            this.animator = animatorSet;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Api24Impl {
        public static final Api24Impl INSTANCE = new Api24Impl();

        public final long totalDuration(AnimatorSet animatorSet) {
            return animatorSet.getTotalDuration();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Api26Impl {
        public static final Api26Impl INSTANCE = new Api26Impl();

        public final void reverse(AnimatorSet animatorSet) {
            animatorSet.reverse();
        }

        public final void setCurrentPlayTime(AnimatorSet animatorSet, long j) {
            animatorSet.setCurrentPlayTime(j);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class SpecialEffectsInfo {
        private final SpecialEffectsController.Operation operation;

        public SpecialEffectsInfo(SpecialEffectsController.Operation operation) {
            this.operation = operation;
        }

        public final SpecialEffectsController.Operation getOperation() {
            return this.operation;
        }

        public final boolean isVisibilityUnchanged() {
            View view = this.operation.getFragment().mView;
            SpecialEffectsController.Operation.State stateAsOperationState = view != null ? SpecialEffectsController.Operation.State.Companion.asOperationState(view) : null;
            SpecialEffectsController.Operation.State finalState = this.operation.getFinalState();
            if (stateAsOperationState == finalState) {
                return true;
            }
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            return (stateAsOperationState == state || finalState == state) ? false : true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransitionEffect extends SpecialEffectsController.Effect {
        private Object controller;
        private final ArrayList<String> enteringNames;
        private final ArrayList<String> exitingNames;
        private final SpecialEffectsController.Operation firstOut;
        private final ArrayMap firstOutViews;
        public final boolean isPop;
        private final SpecialEffectsController.Operation lastIn;
        private final ArrayMap lastInViews;
        public boolean noControllerReturned;
        private final ArrayList<View> sharedElementFirstOutViews;
        private final ArrayList<View> sharedElementLastInViews;
        private final ArrayMap sharedElementNameMapping;
        private final Object sharedElementTransition;
        private final FragmentTransitionImpl transitionImpl;
        private final List<TransitionInfo> transitionInfos;
        private final CancellationSignal transitionSignal = new CancellationSignal();

        public static Unit $r8$lambda$AE6IQj9MX5xjhc0C2JWB76k4I48(ViewGroup viewGroup, TransitionEffect transitionEffect, Object obj) {
            List<TransitionInfo> list = transitionEffect.transitionInfos;
            int i = 1;
            if ((list instanceof Collection) && list.isEmpty()) {
                FragmentTransitionImpl fragmentTransitionImpl = transitionEffect.transitionImpl;
                Object obj2 = transitionEffect.controller;
                obj2.getClass();
                DefaultSpecialEffectsController$$ExternalSyntheticLambda0 defaultSpecialEffectsController$$ExternalSyntheticLambda0 = new DefaultSpecialEffectsController$$ExternalSyntheticLambda0(i);
                defaultSpecialEffectsController$$ExternalSyntheticLambda0.f$0 = transitionEffect;
                defaultSpecialEffectsController$$ExternalSyntheticLambda0.f$1 = viewGroup;
                VarHandle.storeStoreFence();
                fragmentTransitionImpl.animateToStart(obj2, defaultSpecialEffectsController$$ExternalSyntheticLambda0);
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!((TransitionInfo) it.next()).getOperation().isSeeking) {
                        CancellationSignal cancellationSignal = new CancellationSignal();
                        FragmentTransitionImpl fragmentTransitionImpl2 = transitionEffect.transitionImpl;
                        Fragment fragment = transitionEffect.transitionInfos.get(0).getOperation().getFragment();
                        DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0(i);
                        defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0.f$0 = transitionEffect;
                        VarHandle.storeStoreFence();
                        fragmentTransitionImpl2.setListenerForTransitionEnd(fragment, obj, cancellationSignal, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0);
                        cancellationSignal.cancel();
                        break;
                    }
                }
                FragmentTransitionImpl fragmentTransitionImpl3 = transitionEffect.transitionImpl;
                Object obj22 = transitionEffect.controller;
                obj22.getClass();
                DefaultSpecialEffectsController$$ExternalSyntheticLambda0 defaultSpecialEffectsController$$ExternalSyntheticLambda02 = new DefaultSpecialEffectsController$$ExternalSyntheticLambda0(i);
                defaultSpecialEffectsController$$ExternalSyntheticLambda02.f$0 = transitionEffect;
                defaultSpecialEffectsController$$ExternalSyntheticLambda02.f$1 = viewGroup;
                VarHandle.storeStoreFence();
                fragmentTransitionImpl3.animateToStart(obj22, defaultSpecialEffectsController$$ExternalSyntheticLambda02);
            }
            return Unit.INSTANCE;
        }

        public static void $r8$lambda$HPxq89ZUOmP2o9Mjwkc4dlAxsRo(TransitionEffect transitionEffect) {
            Iterator<T> it = transitionEffect.transitionInfos.iterator();
            while (it.hasNext()) {
                ((TransitionInfo) it.next()).getOperation().completeEffect(transitionEffect);
            }
        }

        public static void $r8$lambda$XPsaHG5wamIliPOtNgnt00dmKPs(TransitionEffect transitionEffect, ViewGroup viewGroup) {
            Iterator<T> it = transitionEffect.transitionInfos.iterator();
            while (it.hasNext()) {
                SpecialEffectsController.Operation operation = ((TransitionInfo) it.next()).getOperation();
                View view = operation.getFragment().getView();
                if (view != null) {
                    operation.getFinalState().applyState(view, viewGroup);
                }
            }
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4] */
        public static Unit $r8$lambda$qnUxet1oHyNM6F6HQCSG_D4LKuE(TransitionEffect transitionEffect, ViewGroup viewGroup, Object obj, Ref$ObjectRef ref$ObjectRef) {
            Object objControlDelayedTransition = transitionEffect.transitionImpl.controlDelayedTransition(viewGroup, obj);
            transitionEffect.controller = objControlDelayedTransition;
            int i = 1;
            if (objControlDelayedTransition == null) {
                transitionEffect.noControllerReturned = true;
                return Unit.INSTANCE;
            }
            ?? defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4(i);
            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4.f$0 = transitionEffect;
            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4.f$2 = obj;
            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4.f$1 = viewGroup;
            VarHandle.storeStoreFence();
            ref$ObjectRef.element = defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4;
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(transitionEffect.firstOut);
                Objects.toString(transitionEffect.lastIn);
            }
            return Unit.INSTANCE;
        }

        /* renamed from: $r8$lambda$yS8-si9lqG-zND4BzkLvMUfJw8U, reason: not valid java name */
        public static Unit m4633$r8$lambda$yS8si9lqGzND4BzkLvMUfJw8U(ViewGroup viewGroup, TransitionEffect transitionEffect, Object obj) {
            transitionEffect.transitionImpl.beginDelayedTransition(viewGroup, obj);
            return Unit.INSTANCE;
        }

        public TransitionEffect(List<TransitionInfo> list, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, FragmentTransitionImpl fragmentTransitionImpl, Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayMap arrayMap, ArrayList<String> arrayList3, ArrayList<String> arrayList4, ArrayMap arrayMap2, ArrayMap arrayMap3, boolean z) {
            this.transitionInfos = list;
            this.firstOut = operation;
            this.lastIn = operation2;
            this.transitionImpl = fragmentTransitionImpl;
            this.sharedElementTransition = obj;
            this.sharedElementFirstOutViews = arrayList;
            this.sharedElementLastInViews = arrayList2;
            this.sharedElementNameMapping = arrayMap;
            this.enteringNames = arrayList3;
            this.exitingNames = arrayList4;
            this.firstOutViews = arrayMap2;
            this.lastInViews = arrayMap3;
            this.isPop = z;
        }

        public static void captureTransitioningViews(View view, ArrayList arrayList) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int i = ViewGroupCompat.$r8$clinit;
            if (viewGroup.isTransitionGroup()) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    captureTransitioningViews(childAt, arrayList);
                }
            }
        }

        public static /* synthetic */ void getTransitionSignal$annotations() {
        }

        public final Pair createMergedTransition(ViewGroup viewGroup, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
            Object obj;
            ArrayList arrayList;
            SpecialEffectsController.Operation operation3 = operation;
            SpecialEffectsController.Operation operation4 = operation2;
            View view = new View(viewGroup.getContext());
            Rect rect = new Rect();
            Iterator<TransitionInfo> it = this.transitionInfos.iterator();
            int i = 0;
            boolean z = false;
            View view2 = null;
            while (true) {
                int i2 = 2;
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().hasSharedElementTransition() && operation4 != null && operation3 != null && !this.sharedElementNameMapping.isEmpty() && this.sharedElementTransition != null) {
                    FragmentTransition.callSharedElementStartEnd(operation3.getFragment(), operation4.getFragment(), this.isPop, this.firstOutViews, true);
                    DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5(i);
                    defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5.f$0 = operation3;
                    defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5.f$1 = operation4;
                    defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5.f$2 = this;
                    VarHandle.storeStoreFence();
                    OneShotPreDrawListener.add(viewGroup, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5);
                    this.sharedElementFirstOutViews.addAll(this.firstOutViews.values());
                    if (!this.exitingNames.isEmpty()) {
                        view2 = (View) this.firstOutViews.get(this.exitingNames.get(0));
                        this.transitionImpl.setEpicenter(view2, this.sharedElementTransition);
                    }
                    this.sharedElementLastInViews.addAll(this.lastInViews.values());
                    if (!this.enteringNames.isEmpty()) {
                        View view3 = (View) this.lastInViews.get(this.enteringNames.get(0));
                        if (view3 != null) {
                            FragmentTransitionImpl fragmentTransitionImpl = this.transitionImpl;
                            DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda52 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5(i2);
                            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda52.f$0 = fragmentTransitionImpl;
                            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda52.f$1 = view3;
                            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda52.f$2 = rect;
                            VarHandle.storeStoreFence();
                            OneShotPreDrawListener.add(viewGroup, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda52);
                            z = true;
                        }
                    }
                    this.transitionImpl.setSharedElementTargets(this.sharedElementTransition, view, this.sharedElementFirstOutViews);
                    FragmentTransitionImpl fragmentTransitionImpl2 = this.transitionImpl;
                    Object obj2 = this.sharedElementTransition;
                    fragmentTransitionImpl2.scheduleRemoveTargets(obj2, null, null, obj2, this.sharedElementLastInViews);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<TransitionInfo> it2 = this.transitionInfos.iterator();
            Object objMergeTransitionsTogether = null;
            Object objMergeTransitionsTogether2 = null;
            while (it2.hasNext()) {
                TransitionInfo next = it2.next();
                SpecialEffectsController.Operation operation5 = next.getOperation();
                Object objCloneTransition = this.transitionImpl.cloneTransition(next.getTransition());
                if (objCloneTransition != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<TransitionInfo> it3 = it2;
                    captureTransitioningViews(operation5.getFragment().mView, arrayList3);
                    if (this.sharedElementTransition != null && (operation5 == operation4 || operation5 == operation3)) {
                        if (operation5 == operation4) {
                            arrayList3.removeAll(CollectionsKt___CollectionsKt.toSet(this.sharedElementFirstOutViews));
                        } else {
                            arrayList3.removeAll(CollectionsKt___CollectionsKt.toSet(this.sharedElementLastInViews));
                        }
                    }
                    boolean zIsEmpty = arrayList3.isEmpty();
                    FragmentTransitionImpl fragmentTransitionImpl3 = this.transitionImpl;
                    if (zIsEmpty) {
                        fragmentTransitionImpl3.addTarget(view, objCloneTransition);
                        obj = objCloneTransition;
                        arrayList = arrayList3;
                    } else {
                        fragmentTransitionImpl3.addTargets(arrayList3, objCloneTransition);
                        this.transitionImpl.scheduleRemoveTargets(objCloneTransition, objCloneTransition, arrayList3, null, null);
                        obj = objCloneTransition;
                        arrayList = arrayList3;
                        if (operation5.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                            operation5.setAwaitingContainerChanges(false);
                            ArrayList arrayList4 = new ArrayList(arrayList);
                            arrayList4.remove(operation5.getFragment().mView);
                            this.transitionImpl.scheduleHideFragmentView(obj, operation5.getFragment().mView, arrayList4);
                            DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0(2);
                            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0.f$0 = arrayList;
                            VarHandle.storeStoreFence();
                            OneShotPreDrawListener.add(viewGroup, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0);
                        }
                    }
                    if (operation5.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList2.addAll(arrayList);
                        if (z) {
                            this.transitionImpl.setEpicenter(obj, rect);
                        }
                        if (FragmentManager.isLoggingEnabled(2)) {
                            obj.toString();
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj3 = arrayList.get(i3);
                                i3++;
                                Objects.toString((View) obj3);
                            }
                        }
                    } else {
                        this.transitionImpl.setEpicenter(view2, obj);
                        if (FragmentManager.isLoggingEnabled(2)) {
                            obj.toString();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                Object obj4 = arrayList.get(i4);
                                i4++;
                                Objects.toString((View) obj4);
                            }
                        }
                    }
                    boolean z2 = next.isOverlapAllowed;
                    FragmentTransitionImpl fragmentTransitionImpl4 = this.transitionImpl;
                    if (z2) {
                        objMergeTransitionsTogether = fragmentTransitionImpl4.mergeTransitionsTogether(objMergeTransitionsTogether, obj);
                    } else {
                        objMergeTransitionsTogether2 = fragmentTransitionImpl4.mergeTransitionsTogether(objMergeTransitionsTogether2, obj);
                    }
                    operation3 = operation;
                    operation4 = operation2;
                    it2 = it3;
                } else {
                    operation3 = operation;
                    operation4 = operation2;
                }
            }
            Object objMergeTransitionsInSequence = this.transitionImpl.mergeTransitionsInSequence(objMergeTransitionsTogether, objMergeTransitionsTogether2, this.sharedElementTransition);
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(objMergeTransitionsInSequence);
                viewGroup.toString();
            }
            return new Pair(arrayList2, objMergeTransitionsInSequence);
        }

        public final Object getController() {
            return this.controller;
        }

        public final ArrayList<String> getEnteringNames() {
            return this.enteringNames;
        }

        public final ArrayList<String> getExitingNames() {
            return this.exitingNames;
        }

        public final SpecialEffectsController.Operation getFirstOut() {
            return this.firstOut;
        }

        public final ArrayMap getFirstOutViews() {
            return this.firstOutViews;
        }

        public final SpecialEffectsController.Operation getLastIn() {
            return this.lastIn;
        }

        public final ArrayMap getLastInViews() {
            return this.lastInViews;
        }

        public final boolean getNoControllerReturned() {
            return this.noControllerReturned;
        }

        public final ArrayList<View> getSharedElementFirstOutViews() {
            return this.sharedElementFirstOutViews;
        }

        public final ArrayList<View> getSharedElementLastInViews() {
            return this.sharedElementLastInViews;
        }

        public final ArrayMap getSharedElementNameMapping() {
            return this.sharedElementNameMapping;
        }

        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        public final FragmentTransitionImpl getTransitionImpl() {
            return this.transitionImpl;
        }

        public final List<TransitionInfo> getTransitionInfos() {
            return this.transitionInfos;
        }

        public final CancellationSignal getTransitionSignal() {
            return this.transitionSignal;
        }

        public final boolean getTransitioning() {
            List<TransitionInfo> list = this.transitionInfos;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((TransitionInfo) it.next()).getOperation().getFragment().mTransitioning) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final boolean isSeekingSupported() {
            if (!this.transitionImpl.isSeekingSupported()) {
                return false;
            }
            List<TransitionInfo> list = this.transitionInfos;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (TransitionInfo transitionInfo : list) {
                    if (transitionInfo.getTransition() == null || !this.transitionImpl.isSeekingSupported(transitionInfo.getTransition())) {
                        return false;
                    }
                }
            }
            Object obj = this.sharedElementTransition;
            return obj == null || this.transitionImpl.isSeekingSupported(obj);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onCancel(ViewGroup viewGroup) {
            this.transitionSignal.cancel();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onCommit(ViewGroup viewGroup) {
            int i = 0;
            if (!viewGroup.isLaidOut() || this.noControllerReturned) {
                for (TransitionInfo transitionInfo : this.transitionInfos) {
                    SpecialEffectsController.Operation operation = transitionInfo.getOperation();
                    if (FragmentManager.isLoggingEnabled(2)) {
                        if (this.noControllerReturned) {
                            Objects.toString(operation);
                        } else {
                            viewGroup.toString();
                            Objects.toString(operation);
                        }
                    }
                    transitionInfo.getOperation().completeEffect(this);
                }
                this.noControllerReturned = false;
                return;
            }
            Object obj = this.controller;
            if (obj != null) {
                this.transitionImpl.animateToEnd(obj);
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(this.firstOut);
                    Objects.toString(this.lastIn);
                    return;
                }
                return;
            }
            Pair pairCreateMergedTransition = createMergedTransition(viewGroup, this.lastIn, this.firstOut);
            ArrayList arrayList = (ArrayList) pairCreateMergedTransition.component1();
            Object objComponent2 = pairCreateMergedTransition.component2();
            List<TransitionInfo> list = this.transitionInfos;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((TransitionInfo) it.next()).getOperation());
            }
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) obj2;
                FragmentTransitionImpl fragmentTransitionImpl = this.transitionImpl;
                Fragment fragment = operation2.getFragment();
                CancellationSignal cancellationSignal = this.transitionSignal;
                DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1(1);
                defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1.f$0 = operation2;
                defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1.f$1 = this;
                VarHandle.storeStoreFence();
                fragmentTransitionImpl.setListenerForTransitionEnd(fragment, objComponent2, cancellationSignal, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1);
            }
            DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4(i);
            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4.f$0 = this;
            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4.f$1 = viewGroup;
            defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4.f$2 = objComponent2;
            VarHandle.storeStoreFence();
            runTransition(arrayList, viewGroup, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4);
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(this.firstOut);
                Objects.toString(this.lastIn);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onProgress(BackEventCompat backEventCompat, ViewGroup viewGroup) {
            Object obj = this.controller;
            if (obj != null) {
                this.transitionImpl.setCurrentPlayTime(obj, backEventCompat.getProgress());
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public void onStart(ViewGroup viewGroup) {
            if (!viewGroup.isLaidOut()) {
                Iterator<T> it = this.transitionInfos.iterator();
                while (it.hasNext()) {
                    SpecialEffectsController.Operation operation = ((TransitionInfo) it.next()).getOperation();
                    if (FragmentManager.isLoggingEnabled(2)) {
                        viewGroup.toString();
                        Objects.toString(operation);
                    }
                }
                return;
            }
            if (getTransitioning() && this.sharedElementTransition != null && !isSeekingSupported()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.sharedElementTransition + " between " + this.firstOut + " and " + this.lastIn + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (isSeekingSupported() && getTransitioning()) {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                Pair pairCreateMergedTransition = createMergedTransition(viewGroup, this.lastIn, this.firstOut);
                ArrayList arrayList = (ArrayList) pairCreateMergedTransition.component1();
                Object objComponent2 = pairCreateMergedTransition.component2();
                List<TransitionInfo> list = this.transitionInfos;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((TransitionInfo) it2.next()).getOperation());
                }
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) obj;
                    DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0(i);
                    defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
                    VarHandle.storeStoreFence();
                    FragmentTransitionImpl fragmentTransitionImpl = this.transitionImpl;
                    operation2.getFragment();
                    CancellationSignal cancellationSignal = this.transitionSignal;
                    DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1(i);
                    defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1.f$0 = operation2;
                    defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1.f$1 = this;
                    VarHandle.storeStoreFence();
                    fragmentTransitionImpl.setListenerForTransitionEnd(objComponent2, cancellationSignal, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1);
                }
                DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2();
                defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2.f$0 = this;
                defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2.f$1 = viewGroup;
                defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2.f$2 = objComponent2;
                defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2.f$3 = ref$ObjectRef;
                VarHandle.storeStoreFence();
                runTransition(arrayList, viewGroup, defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2);
            }
        }

        public final void runTransition(ArrayList arrayList, ViewGroup viewGroup, Function0 function0) {
            FragmentTransition.setViewVisibility(arrayList, 4);
            FragmentTransitionImpl fragmentTransitionImpl = this.transitionImpl;
            ArrayList<View> arrayList2 = this.sharedElementLastInViews;
            fragmentTransitionImpl.getClass();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                View view = arrayList2.get(i);
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                arrayList3.add(view.getTransitionName());
                view.setTransitionName(null);
            }
            if (FragmentManager.isLoggingEnabled(2)) {
                ArrayList<View> arrayList4 = this.sharedElementFirstOutViews;
                int size2 = arrayList4.size();
                int i2 = 0;
                while (i2 < size2) {
                    View view2 = arrayList4.get(i2);
                    i2++;
                    View view3 = view2;
                    Objects.toString(view3);
                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                    view3.getTransitionName();
                }
                ArrayList<View> arrayList5 = this.sharedElementLastInViews;
                int size3 = arrayList5.size();
                int i3 = 0;
                while (i3 < size3) {
                    View view4 = arrayList5.get(i3);
                    i3++;
                    View view5 = view4;
                    Objects.toString(view5);
                    WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                    view5.getTransitionName();
                }
            }
            function0.invoke();
            FragmentTransitionImpl fragmentTransitionImpl2 = this.transitionImpl;
            ArrayList<View> arrayList6 = this.sharedElementFirstOutViews;
            ArrayList<View> arrayList7 = this.sharedElementLastInViews;
            ArrayMap arrayMap = this.sharedElementNameMapping;
            fragmentTransitionImpl2.getClass();
            int size4 = arrayList7.size();
            ArrayList arrayList8 = new ArrayList();
            for (int i4 = 0; i4 < size4; i4++) {
                View view6 = arrayList6.get(i4);
                WeakHashMap weakHashMap4 = ViewCompat.sViewPropertyAnimatorMap;
                String transitionName = view6.getTransitionName();
                arrayList8.add(transitionName);
                if (transitionName != null) {
                    view6.setTransitionName(null);
                    String str = (String) arrayMap.get(transitionName);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size4) {
                            break;
                        }
                        if (str.equals(arrayList3.get(i5))) {
                            arrayList7.get(i5).setTransitionName(transitionName);
                            break;
                        }
                        i5++;
                    }
                }
            }
            FragmentTransitionImpl.AnonymousClass1 anonymousClass1 = new FragmentTransitionImpl.AnonymousClass1();
            anonymousClass1.val$numSharedElements = size4;
            anonymousClass1.val$sharedElementsIn = arrayList7;
            anonymousClass1.val$inNames = arrayList3;
            anonymousClass1.val$sharedElementsOut = arrayList6;
            anonymousClass1.val$outNames = arrayList8;
            VarHandle.storeStoreFence();
            OneShotPreDrawListener.add(viewGroup, anonymousClass1);
            FragmentTransition.setViewVisibility(arrayList, 0);
            this.transitionImpl.swapSharedElementTargets(this.sharedElementTransition, this.sharedElementFirstOutViews, this.sharedElementLastInViews);
        }

        public final void setController(Object obj) {
            this.controller = obj;
        }

        public final void setNoControllerReturned(boolean z) {
            this.noControllerReturned = z;
        }
    }

    public DefaultSpecialEffectsController(ViewGroup viewGroup) {
        super(viewGroup);
    }

    public static void findNamedViews(ArrayMap arrayMap, View view) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            arrayMap.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    findNamedViews(arrayMap, childAt);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0393 A[LOOP:17: B:111:0x0391->B:112:0x0393, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8, types: [int] */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v8, types: [androidx.fragment.app.SpecialEffectsController$Operation] */
    @Override // androidx.fragment.app.SpecialEffectsController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void collectEffects(java.util.List<? extends androidx.fragment.app.SpecialEffectsController.Operation> r25, boolean r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController.collectEffects(java.util.List, boolean):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransitionInfo extends SpecialEffectsInfo {
        public final boolean isOverlapAllowed;
        private final Object sharedElementTransition;
        private final Object transition;

        public TransitionInfo(SpecialEffectsController.Operation operation, boolean z, boolean z2) {
            super(operation);
            SpecialEffectsController.Operation.State finalState = operation.getFinalState();
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            this.transition = finalState == state ? z ? operation.getFragment().getReenterTransition() : operation.getFragment().getEnterTransition() : z ? operation.getFragment().getReturnTransition() : operation.getFragment().getExitTransition();
            this.isOverlapAllowed = operation.getFinalState() == state ? z ? operation.getFragment().getAllowReturnTransitionOverlap() : operation.getFragment().getAllowEnterTransitionOverlap() : true;
            this.sharedElementTransition = z2 ? z ? operation.getFragment().getSharedElementReturnTransition() : operation.getFragment().getSharedElementEnterTransition() : null;
        }

        public final FragmentTransitionImpl getHandlingImpl() {
            FragmentTransitionImpl handlingImpl = getHandlingImpl(this.transition);
            FragmentTransitionImpl handlingImpl2 = getHandlingImpl(this.sharedElementTransition);
            if (handlingImpl == null || handlingImpl2 == null || handlingImpl == handlingImpl2) {
                return handlingImpl == null ? handlingImpl2 : handlingImpl;
            }
            StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
            sb.append(getOperation().getFragment());
            sb.append(" returned Transition ");
            sb.append(this.transition);
            Object obj = this.sharedElementTransition;
            sb.append(" which uses a different Transition  type than its shared element transition ");
            sb.append(obj);
            throw new IllegalArgumentException(sb.toString().toString());
        }

        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        public final Object getTransition() {
            return this.transition;
        }

        public final boolean hasSharedElementTransition() {
            return this.sharedElementTransition != null;
        }

        public final FragmentTransitionImpl getHandlingImpl(Object obj) {
            if (obj == null) {
                return null;
            }
            FragmentTransitionImpl fragmentTransitionImpl = FragmentTransition.PLATFORM_IMPL;
            if (fragmentTransitionImpl != null && fragmentTransitionImpl.canHandle(obj)) {
                return fragmentTransitionImpl;
            }
            FragmentTransitionImpl fragmentTransitionImpl2 = FragmentTransition.SUPPORT_IMPL;
            if (fragmentTransitionImpl2 != null && fragmentTransitionImpl2.canHandle(obj)) {
                return fragmentTransitionImpl2;
            }
            StringBuilder sb = new StringBuilder("Transition ");
            sb.append(obj);
            Internal$$ExternalSyntheticBUOutline0.m(sb, " for fragment ", getOperation().getFragment(), " is not a valid framework Transition or AndroidX Transition");
            return null;
        }
    }
}
