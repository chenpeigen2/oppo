package com.android.wm.shell.bubbles.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.SystemProperties;
import android.util.FloatProperty;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PhysicsAnimationLayout extends FrameLayout {
    static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    protected PhysicsAnimationController mController;
    protected final HashMap<DynamicAnimation.ViewProperty, Runnable> mEndActionCoveredForProperty;
    protected final HashMap<DynamicAnimation.ViewProperty, Runnable> mEndActionForProperty;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class AllAnimationsForPropertyFinishedEndListener implements DynamicAnimation.OnAnimationEndListener {
        private DynamicAnimation.ViewProperty mProperty;

        public AllAnimationsForPropertyFinishedEndListener(DynamicAnimation.ViewProperty viewProperty) {
            this.mProperty = viewProperty;
        }

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            Runnable runnable;
            Runnable runnable2;
            if (PhysicsAnimationLayout.this.arePropertiesAnimating(this.mProperty)) {
                return;
            }
            if (PhysicsAnimationLayout.this.mEndActionForProperty.containsKey(this.mProperty) && (runnable2 = PhysicsAnimationLayout.this.mEndActionForProperty.get(this.mProperty)) != null) {
                runnable2.run();
            }
            if (PhysicsAnimationLayout.this.mEndActionCoveredForProperty.isEmpty() || !PhysicsAnimationLayout.this.mEndActionCoveredForProperty.containsKey(this.mProperty) || (runnable = PhysicsAnimationLayout.this.mEndActionCoveredForProperty.get(this.mProperty)) == null) {
                return;
            }
            runnable.run();
        }
    }

    public PhysicsAnimationLayout(Context context) {
        super(context);
        this.mEndActionForProperty = new HashMap<>();
        this.mEndActionCoveredForProperty = new HashMap<>();
    }

    private void addViewInternal(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        if (getChildCount() != 0 && i > getChildCount()) {
            BubbleLog.e("addViewInternal: illegal parameters, index=%d with count=%d", Integer.valueOf(i), Integer.valueOf(getChildCount()));
            return;
        }
        super.addView(view, i, layoutParams);
        PhysicsAnimationController physicsAnimationController = this.mController;
        if (physicsAnimationController == null || z) {
            return;
        }
        Iterator<DynamicAnimation.ViewProperty> it = physicsAnimationController.getAnimatedProperties().iterator();
        while (it.hasNext()) {
            setUpAnimationForChild(it.next(), view);
        }
        this.mController.onChildAdded(view, i);
    }

    public static String getReadablePropertyName(DynamicAnimation.ViewProperty viewProperty) {
        return viewProperty.equals(DynamicAnimation.TRANSLATION_X) ? "TRANSLATION_X" : viewProperty.equals(DynamicAnimation.TRANSLATION_Y) ? "TRANSLATION_Y" : viewProperty.equals(DynamicAnimation.TRANSLATION_Z) ? "TRANSLATION_Z" : viewProperty.equals(DynamicAnimation.SCALE_X) ? "SCALE_X" : viewProperty.equals(DynamicAnimation.SCALE_Y) ? "SCALE_Y" : viewProperty.equals(DynamicAnimation.ALPHA) ? "ALPHA" : "Unknown animation property.";
    }

    private SpringAnimation getSpringAnimationAtIndex(DynamicAnimation.ViewProperty viewProperty, int i) {
        return getSpringAnimationFromView(viewProperty, getChildAt(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SpringAnimation getSpringAnimationFromView(DynamicAnimation.ViewProperty viewProperty, View view) {
        if (view == null) {
            return null;
        }
        return (SpringAnimation) view.getTag(getTagIdForProperty(viewProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTagIdForProperty(DynamicAnimation.ViewProperty viewProperty) {
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_X)) {
            return R.id.translation_x_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_Y)) {
            return R.id.translation_y_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_Z)) {
            return R.id.translation_z_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.SCALE_X)) {
            return R.id.scale_x_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.SCALE_Y)) {
            return R.id.scale_y_dynamicanimation_tag;
        }
        if (viewProperty.equals(DynamicAnimation.ALPHA)) {
            return R.id.alpha_dynamicanimation_tag;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ObjectAnimator getTargetAnimatorFromView(View view) {
        if (view == null) {
            return null;
        }
        return (ObjectAnimator) view.getTag(R.id.target_animator_tag);
    }

    private ViewPropertyAnimator getViewPropertyAnimatorFromView(View view) {
        if (view == null) {
            return null;
        }
        return (ViewPropertyAnimator) view.getTag(R.id.reorder_animator_tag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeView$0(View view) {
        cancelAnimationsOnView(view);
        removeTransientView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpAnimationForChild$1(View view, DynamicAnimation.ViewProperty viewProperty, DynamicAnimation dynamicAnimation, float f, float f2) {
        SpringAnimation springAnimationAtIndex;
        int iIndexOfChild = indexOfChild(view);
        int nextAnimationInChain = this.mController.getNextAnimationInChain(viewProperty, iIndexOfChild);
        if (nextAnimationInChain == -1 || iIndexOfChild < 0) {
            return;
        }
        float offsetForChainedPropertyAnimation = this.mController.getOffsetForChainedPropertyAnimation(viewProperty, nextAnimationInChain);
        if (nextAnimationInChain >= getChildCount() || (springAnimationAtIndex = getSpringAnimationAtIndex(viewProperty, nextAnimationInChain)) == null) {
            return;
        }
        springAnimationAtIndex.animateToFinalPosition(f + offsetForChainedPropertyAnimation);
    }

    private void setUpAnimationForChild(DynamicAnimation.ViewProperty viewProperty, View view) {
        SpringAnimation springAnimation = new SpringAnimation(viewProperty, view);
        PhysicsAnimationLayout$$ExternalSyntheticLambda1 physicsAnimationLayout$$ExternalSyntheticLambda1 = new PhysicsAnimationLayout$$ExternalSyntheticLambda1();
        physicsAnimationLayout$$ExternalSyntheticLambda1.f$0 = this;
        physicsAnimationLayout$$ExternalSyntheticLambda1.f$1 = view;
        physicsAnimationLayout$$ExternalSyntheticLambda1.f$2 = viewProperty;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(physicsAnimationLayout$$ExternalSyntheticLambda1);
        springAnimation.setSpring(this.mController.getSpringForce(viewProperty, view));
        springAnimation.addEndListener(new AllAnimationsForPropertyFinishedEndListener(viewProperty));
        view.setTag(getTagIdForProperty(viewProperty), springAnimation);
    }

    private void setUpAnimationsForProperty(DynamicAnimation.ViewProperty viewProperty) {
        for (int i = 0; i < getChildCount(); i++) {
            setUpAnimationForChild(viewProperty, getChildAt(i));
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (DEBUG) {
            BubbleLog.d("addView index=%d , count1=&d, child1=%s", Integer.valueOf(i), Integer.valueOf(getChildCount()), view);
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            BubbleLog.e("remove child from parent before add.");
            viewGroup.removeView(view);
        }
        addViewInternal(view, i, layoutParams, false);
    }

    public boolean arePropertiesAnimating(DynamicAnimation.ViewProperty... viewPropertyArr) {
        for (int i = 0; i < getChildCount(); i++) {
            if (arePropertiesAnimatingOnView(getChildAt(i), viewPropertyArr)) {
                return true;
            }
        }
        return false;
    }

    public boolean arePropertiesAnimatingOnView(View view, DynamicAnimation.ViewProperty... viewPropertyArr) {
        ObjectAnimator targetAnimatorFromView = getTargetAnimatorFromView(view);
        for (DynamicAnimation.ViewProperty viewProperty : viewPropertyArr) {
            SpringAnimation springAnimationFromView = getSpringAnimationFromView(viewProperty, view);
            if (springAnimationFromView != null && springAnimationFromView.mRunning) {
                return true;
            }
            if ((viewProperty.equals(DynamicAnimation.TRANSLATION_X) || viewProperty.equals(DynamicAnimation.TRANSLATION_Y) || viewProperty.equals(DynamicAnimation.TRANSLATION_Z)) && targetAnimatorFromView != null && targetAnimatorFromView.isRunning()) {
                return true;
            }
        }
        return false;
    }

    public void cancelAllAnimations() {
        PhysicsAnimationController physicsAnimationController = this.mController;
        if (physicsAnimationController == null) {
            return;
        }
        cancelAllAnimationsOfProperties((DynamicAnimation.ViewProperty[]) physicsAnimationController.getAnimatedProperties().toArray(new DynamicAnimation.ViewProperty[0]));
    }

    public void cancelAllAnimationsOfProperties(DynamicAnimation.ViewProperty... viewPropertyArr) {
        if (this.mController == null) {
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            for (DynamicAnimation.ViewProperty viewProperty : viewPropertyArr) {
                SpringAnimation springAnimationAtIndex = getSpringAnimationAtIndex(viewProperty, i);
                if (springAnimationAtIndex != null) {
                    springAnimationAtIndex.cancel();
                }
            }
            ViewPropertyAnimator viewPropertyAnimatorFromView = getViewPropertyAnimatorFromView(getChildAt(i));
            if (viewPropertyAnimatorFromView != null) {
                viewPropertyAnimatorFromView.cancel();
            }
        }
    }

    public void cancelAnimationsOnView(View view) {
        ObjectAnimator targetAnimatorFromView = getTargetAnimatorFromView(view);
        if (targetAnimatorFromView != null) {
            targetAnimatorFromView.cancel();
        }
        Iterator<DynamicAnimation.ViewProperty> it = this.mController.getAnimatedProperties().iterator();
        while (it.hasNext()) {
            SpringAnimation springAnimationFromView = getSpringAnimationFromView(it.next(), view);
            if (springAnimationFromView != null) {
                springAnimationFromView.cancel();
            }
        }
    }

    public boolean isActiveController(PhysicsAnimationController physicsAnimationController) {
        return this.mController == physicsAnimationController;
    }

    public boolean isFirstChildXLeftOfCenter(float f) {
        return getChildCount() > 0 && f + ((float) (getChildAt(0).getWidth() / 2)) < ((float) (getWidth() / 2));
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mController == null) {
            super.removeView(view);
            return;
        }
        int iIndexOfChild = indexOfChild(view);
        super.removeView(view);
        addTransientView(view, iIndexOfChild);
        if (DEBUG) {
            BubbleLog.d("removeView index=%d, count2=%d, view2=%s", Integer.valueOf(iIndexOfChild), Integer.valueOf(getChildCount()), view);
        }
        PhysicsAnimationController physicsAnimationController = this.mController;
        PhysicsAnimationLayout$$ExternalSyntheticLambda0 physicsAnimationLayout$$ExternalSyntheticLambda0 = new PhysicsAnimationLayout$$ExternalSyntheticLambda0();
        physicsAnimationLayout$$ExternalSyntheticLambda0.f$0 = this;
        physicsAnimationLayout$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        physicsAnimationController.onChildRemoved(view, iIndexOfChild, physicsAnimationLayout$$ExternalSyntheticLambda0);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        removeView(getChildAt(i));
    }

    public void removeViewNoAnimation(View view) {
        super.removeView(view);
        removeTransientView(view);
        cancelAnimationsOnView(view);
        view.setTag(R.id.physics_animator_tag, null);
    }

    public void reorderView(View view, int i) {
        int iIndexOfChild;
        if (view == null || (iIndexOfChild = indexOfChild(view)) == i) {
            return;
        }
        super.removeView(view);
        if (view.getParent() != null) {
            super.removeTransientView(view);
        }
        if (DEBUG) {
            BubbleLog.d("removeView index=%d, count3=%d, view3=%s", Integer.valueOf(i), Integer.valueOf(getChildCount()), view);
        }
        addViewInternal(view, i, view.getLayoutParams(), true);
        PhysicsAnimationController physicsAnimationController = this.mController;
        if (physicsAnimationController != null) {
            physicsAnimationController.onChildReordered(view, iIndexOfChild, i);
        }
    }

    public void setActiveController(PhysicsAnimationController physicsAnimationController) {
        cancelAllAnimations();
        this.mEndActionForProperty.clear();
        this.mEndActionCoveredForProperty.clear();
        this.mController = physicsAnimationController;
        physicsAnimationController.setLayout(this);
        Iterator<DynamicAnimation.ViewProperty> it = this.mController.getAnimatedProperties().iterator();
        while (it.hasNext()) {
            setUpAnimationsForProperty(it.next());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class PhysicsPropertyAnimator {
        private PhysicsAnimationController mAssociatedController;
        private ObjectAnimator mPathAnimator;
        private Runnable[] mPositionEndActions;
        private View mView;
        private float mDefaultStartVelocity = -3.4028235E38f;
        private long mStartDelay = 0;
        private float mDampingRatio = -1.0f;
        private float mStiffness = -1.0f;
        private Map<DynamicAnimation.ViewProperty, Runnable[]> mEndActionsForProperty = new HashMap();
        private Map<DynamicAnimation.ViewProperty, Float> mPositionStartVelocities = new HashMap();
        private Map<DynamicAnimation.ViewProperty, Float> mAnimatedProperties = new HashMap();
        private Map<DynamicAnimation.ViewProperty, Float> mInitialPropertyValues = new HashMap();
        private PointF mCurrentPointOnPath = new PointF();
        private final FloatProperty<PhysicsPropertyAnimator> mCurrentPointOnPathXProperty = new FloatProperty<PhysicsPropertyAnimator>("PathX") { // from class: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsPropertyAnimator.1
            @Override // android.util.Property
            public Float get(PhysicsPropertyAnimator physicsPropertyAnimator) {
                return Float.valueOf(PhysicsPropertyAnimator.this.mCurrentPointOnPath.x);
            }

            @Override // android.util.FloatProperty
            public void setValue(PhysicsPropertyAnimator physicsPropertyAnimator, float f) {
                PhysicsPropertyAnimator.this.mCurrentPointOnPath.x = f;
            }
        };
        private final FloatProperty<PhysicsPropertyAnimator> mCurrentPointOnPathYProperty = new FloatProperty<PhysicsPropertyAnimator>("PathY") { // from class: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsPropertyAnimator.2
            @Override // android.util.Property
            public Float get(PhysicsPropertyAnimator physicsPropertyAnimator) {
                return Float.valueOf(PhysicsPropertyAnimator.this.mCurrentPointOnPath.y);
            }

            @Override // android.util.FloatProperty
            public void setValue(PhysicsPropertyAnimator physicsPropertyAnimator, float f) {
                PhysicsPropertyAnimator.this.mCurrentPointOnPath.y = f;
            }
        };

        public PhysicsPropertyAnimator(View view) {
            this.mView = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAnimator() {
            this.mInitialPropertyValues.clear();
            this.mAnimatedProperties.clear();
            this.mPositionStartVelocities.clear();
            this.mDefaultStartVelocity = -3.4028235E38f;
            this.mStartDelay = 0L;
            this.mStiffness = -1.0f;
            this.mDampingRatio = -1.0f;
            this.mEndActionsForProperty.clear();
            this.mPathAnimator = null;
            this.mPositionEndActions = null;
        }

        private void clearTranslationValues() {
            Map<DynamicAnimation.ViewProperty, Float> map = this.mAnimatedProperties;
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
            map.remove(anonymousClass1);
            Map<DynamicAnimation.ViewProperty, Float> map2 = this.mAnimatedProperties;
            DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_Y;
            map2.remove(anonymousClass12);
            Map<DynamicAnimation.ViewProperty, Float> map3 = this.mAnimatedProperties;
            DynamicAnimation.AnonymousClass1 anonymousClass13 = DynamicAnimation.TRANSLATION_Z;
            map3.remove(anonymousClass13);
            this.mInitialPropertyValues.remove(anonymousClass1);
            this.mInitialPropertyValues.remove(anonymousClass12);
            this.mInitialPropertyValues.remove(anonymousClass13);
            PhysicsAnimationLayout.this.mEndActionForProperty.remove(anonymousClass1);
            PhysicsAnimationLayout.this.mEndActionForProperty.remove(anonymousClass12);
            PhysicsAnimationLayout.this.mEndActionForProperty.remove(anonymousClass13);
            PhysicsAnimationLayout.this.mEndActionCoveredForProperty.remove(anonymousClass1);
            PhysicsAnimationLayout.this.mEndActionCoveredForProperty.remove(anonymousClass12);
            PhysicsAnimationLayout.this.mEndActionCoveredForProperty.remove(anonymousClass13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$animateValueForChild$2(SpringForce springForce, float f, float f2, float f3, SpringAnimation springAnimation, float f4) {
            springForce.setStiffness(f);
            springForce.setDampingRatio(f2);
            if (f3 > -3.4028235E38f) {
                springAnimation.setStartVelocity(f3);
            }
            springForce.setFinalPosition(f4);
            springAnimation.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$start$0(Runnable[] runnableArr) {
            for (Runnable runnable : runnableArr) {
                runnable.run();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$start$1(SpringAnimation springAnimation, SpringAnimation springAnimation2, SpringAnimation springAnimation3) {
            if (springAnimation.mRunning || springAnimation2.mRunning || springAnimation3.mRunning) {
                return;
            }
            Runnable[] runnableArr = this.mPositionEndActions;
            if (runnableArr != null) {
                for (Runnable runnable : runnableArr) {
                    runnable.run();
                }
            }
            this.mPositionEndActions = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startPathAnimation$3() {
            updateValueForChild(DynamicAnimation.TRANSLATION_X, this.mView, this.mCurrentPointOnPath.x);
            updateValueForChild(DynamicAnimation.TRANSLATION_Y, this.mView, this.mCurrentPointOnPath.y);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAssociatedController(PhysicsAnimationController physicsAnimationController) {
            this.mAssociatedController = physicsAnimationController;
        }

        private void updateValueForChild(DynamicAnimation.ViewProperty viewProperty, View view, float f) {
            SpringAnimation springAnimation;
            SpringForce spring;
            if (view == null || (springAnimation = (SpringAnimation) view.getTag(PhysicsAnimationLayout.this.getTagIdForProperty(viewProperty))) == null || (spring = springAnimation.getSpring()) == null) {
                return;
            }
            spring.setFinalPosition(f);
            springAnimation.start();
        }

        public PhysicsPropertyAnimator alpha(float f, float f2, Runnable... runnableArr) {
            this.mInitialPropertyValues.put(DynamicAnimation.ALPHA, Float.valueOf(f));
            return alpha(f2, runnableArr);
        }

        public void animateValueForChild(DynamicAnimation.ViewProperty viewProperty, View view, float f, float f2, long j, float f3, float f4, final Runnable... runnableArr) {
            SpringAnimation springAnimation;
            if (view == null || (springAnimation = (SpringAnimation) view.getTag(PhysicsAnimationLayout.this.getTagIdForProperty(viewProperty))) == null) {
                return;
            }
            if (runnableArr != null) {
                springAnimation.addEndListener(new OneTimeEndListener(this) { // from class: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsPropertyAnimator.4
                    @Override // com.android.wm.shell.bubbles.animation.OneTimeEndListener, androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                    public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f5, float f6) {
                        super.onAnimationEnd(dynamicAnimation, z, f5, f6);
                        for (Runnable runnable : runnableArr) {
                            runnable.run();
                        }
                    }
                });
            }
            SpringForce spring = springAnimation.getSpring();
            if (spring == null) {
                return;
            }
            PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0();
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.f$0 = spring;
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.f$1 = f3;
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.f$2 = f4;
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.f$3 = f2;
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.f$4 = springAnimation;
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.f$5 = f;
            VarHandle.storeStoreFence();
            if (j > 0) {
                PhysicsAnimationLayout.this.postDelayed(physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0, j);
            } else {
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda0.run();
            }
        }

        public PhysicsPropertyAnimator followAnimatedTargetAlongPath(Path path, int i, TimeInterpolator timeInterpolator, final Runnable... runnableArr) {
            ObjectAnimator objectAnimator = this.mPathAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.mCurrentPointOnPathXProperty, this.mCurrentPointOnPathYProperty, path);
            this.mPathAnimator = objectAnimatorOfFloat;
            if (runnableArr != null) {
                objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsPropertyAnimator.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        for (Runnable runnable : runnableArr) {
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                    }
                });
            }
            this.mPathAnimator.setDuration(i);
            this.mPathAnimator.setInterpolator(timeInterpolator);
            clearTranslationValues();
            return this;
        }

        public Set<DynamicAnimation.ViewProperty> getAnimatedProperties() {
            HashSet hashSet = new HashSet(this.mAnimatedProperties.keySet());
            if (this.mPathAnimator != null) {
                hashSet.add(DynamicAnimation.TRANSLATION_X);
                hashSet.add(DynamicAnimation.TRANSLATION_Y);
                hashSet.add(DynamicAnimation.TRANSLATION_Z);
            }
            return hashSet;
        }

        public PhysicsPropertyAnimator position(float f, float f2, float f3, Runnable... runnableArr) {
            this.mPositionEndActions = runnableArr;
            translationX(f, new Runnable[0]);
            translationY(f2, new Runnable[0]);
            return translationZ(f3, new Runnable[0]);
        }

        public PhysicsPropertyAnimator property(DynamicAnimation.ViewProperty viewProperty, float f, Runnable... runnableArr) {
            this.mAnimatedProperties.put(viewProperty, Float.valueOf(f));
            this.mEndActionsForProperty.put(viewProperty, runnableArr);
            return this;
        }

        public PhysicsPropertyAnimator scaleX(float f, float f2, Runnable... runnableArr) {
            this.mInitialPropertyValues.put(DynamicAnimation.SCALE_X, Float.valueOf(f));
            return scaleX(f2, runnableArr);
        }

        public PhysicsPropertyAnimator scaleY(float f, float f2, Runnable... runnableArr) {
            this.mInitialPropertyValues.put(DynamicAnimation.SCALE_Y, Float.valueOf(f));
            return scaleY(f2, runnableArr);
        }

        public void start(Runnable... runnableArr) {
            PhysicsPropertyAnimator physicsPropertyAnimator = this;
            if (!PhysicsAnimationLayout.this.isActiveController(physicsPropertyAnimator.mAssociatedController)) {
                BubbleLog.w("Only the active animation controller is allowed to start animations. Use PhysicsAnimationLayout#setActiveController to set the active animation controller.");
                return;
            }
            Set<DynamicAnimation.ViewProperty> animatedProperties = physicsPropertyAnimator.getAnimatedProperties();
            int i = 0;
            if (runnableArr != null && runnableArr.length > 0) {
                DynamicAnimation.ViewProperty[] viewPropertyArr = (DynamicAnimation.ViewProperty[]) animatedProperties.toArray(new DynamicAnimation.ViewProperty[0]);
                PhysicsAnimationController physicsAnimationController = physicsPropertyAnimator.mAssociatedController;
                PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3(i);
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3.f$0 = runnableArr;
                VarHandle.storeStoreFence();
                physicsAnimationController.setEndActionForMultipleProperties(physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3, viewPropertyArr);
            }
            Runnable[] runnableArr2 = physicsPropertyAnimator.mPositionEndActions;
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_Z;
            DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_Y;
            DynamicAnimation.AnonymousClass1 anonymousClass13 = DynamicAnimation.TRANSLATION_X;
            if (runnableArr2 != null) {
                SpringAnimation springAnimationFromView = PhysicsAnimationLayout.this.getSpringAnimationFromView(anonymousClass13, physicsPropertyAnimator.mView);
                SpringAnimation springAnimationFromView2 = PhysicsAnimationLayout.this.getSpringAnimationFromView(anonymousClass12, physicsPropertyAnimator.mView);
                SpringAnimation springAnimationFromView3 = PhysicsAnimationLayout.this.getSpringAnimationFromView(anonymousClass1, physicsPropertyAnimator.mView);
                PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4();
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4.f$0 = physicsPropertyAnimator;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4.f$1 = springAnimationFromView;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4.f$2 = springAnimationFromView2;
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4.f$3 = springAnimationFromView3;
                VarHandle.storeStoreFence();
                physicsPropertyAnimator.mEndActionsForProperty.put(anonymousClass13, new Runnable[]{physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4});
                physicsPropertyAnimator.mEndActionsForProperty.put(anonymousClass12, new Runnable[]{physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4});
                physicsPropertyAnimator.mEndActionsForProperty.put(anonymousClass1, new Runnable[]{physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda4});
            }
            if (physicsPropertyAnimator.mPathAnimator != null) {
                physicsPropertyAnimator.startPathAnimation();
            }
            for (DynamicAnimation.ViewProperty viewProperty : animatedProperties) {
                boolean z = viewProperty.equals(anonymousClass13) || viewProperty.equals(anonymousClass12) || viewProperty.equals(anonymousClass1);
                if (physicsPropertyAnimator.mPathAnimator != null && z) {
                    return;
                }
                if (physicsPropertyAnimator.mInitialPropertyValues.containsKey(viewProperty)) {
                    viewProperty.setValue(physicsPropertyAnimator.mView, physicsPropertyAnimator.mInitialPropertyValues.get(viewProperty).floatValue());
                }
                SpringForce springForce = PhysicsAnimationLayout.this.mController.getSpringForce(viewProperty, physicsPropertyAnimator.mView);
                View view = physicsPropertyAnimator.mView;
                float fFloatValue = physicsPropertyAnimator.mAnimatedProperties.get(viewProperty).floatValue();
                float fFloatValue2 = physicsPropertyAnimator.mPositionStartVelocities.getOrDefault(viewProperty, Float.valueOf(physicsPropertyAnimator.mDefaultStartVelocity)).floatValue();
                long j = physicsPropertyAnimator.mStartDelay;
                float stiffness = physicsPropertyAnimator.mStiffness;
                if (stiffness < 0.0f) {
                    stiffness = springForce.getStiffness();
                }
                float dampingRatio = physicsPropertyAnimator.mDampingRatio;
                if (dampingRatio < 0.0f) {
                    dampingRatio = springForce.getDampingRatio();
                }
                physicsPropertyAnimator.animateValueForChild(viewProperty, view, fFloatValue, fFloatValue2, j, stiffness, dampingRatio, physicsPropertyAnimator.mEndActionsForProperty.get(viewProperty));
                physicsPropertyAnimator = this;
            }
            clearAnimator();
        }

        public void startPathAnimation() {
            final SpringForce springForce = PhysicsAnimationLayout.this.mController.getSpringForce(DynamicAnimation.TRANSLATION_X, this.mView);
            final SpringForce springForce2 = PhysicsAnimationLayout.this.mController.getSpringForce(DynamicAnimation.TRANSLATION_Y, this.mView);
            long j = this.mStartDelay;
            if (j > 0) {
                this.mPathAnimator.setStartDelay(j);
            }
            final PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3(2);
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            ObjectAnimator objectAnimator = this.mPathAnimator;
            PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2();
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2.f$0 = physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            objectAnimator.addUpdateListener(physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda2);
            this.mPathAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsPropertyAnimator.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3.run();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    PhysicsPropertyAnimator physicsPropertyAnimator = PhysicsPropertyAnimator.this;
                    physicsPropertyAnimator.animateValueForChild(DynamicAnimation.TRANSLATION_X, physicsPropertyAnimator.mView, PhysicsPropertyAnimator.this.mCurrentPointOnPath.x, PhysicsPropertyAnimator.this.mDefaultStartVelocity, 0L, PhysicsPropertyAnimator.this.mStiffness >= 0.0f ? PhysicsPropertyAnimator.this.mStiffness : springForce.getStiffness(), PhysicsPropertyAnimator.this.mDampingRatio >= 0.0f ? PhysicsPropertyAnimator.this.mDampingRatio : springForce.getDampingRatio(), new Runnable[0]);
                    PhysicsPropertyAnimator physicsPropertyAnimator2 = PhysicsPropertyAnimator.this;
                    physicsPropertyAnimator2.animateValueForChild(DynamicAnimation.TRANSLATION_Y, physicsPropertyAnimator2.mView, PhysicsPropertyAnimator.this.mCurrentPointOnPath.y, PhysicsPropertyAnimator.this.mDefaultStartVelocity, 0L, PhysicsPropertyAnimator.this.mStiffness >= 0.0f ? PhysicsPropertyAnimator.this.mStiffness : springForce2.getStiffness(), PhysicsPropertyAnimator.this.mDampingRatio >= 0.0f ? PhysicsPropertyAnimator.this.mDampingRatio : springForce2.getDampingRatio(), new Runnable[0]);
                }
            });
            ObjectAnimator targetAnimatorFromView = PhysicsAnimationLayout.this.getTargetAnimatorFromView(this.mView);
            if (targetAnimatorFromView != null) {
                targetAnimatorFromView.cancel();
            }
            this.mView.setTag(R.id.target_animator_tag, this.mPathAnimator);
            this.mPathAnimator.start();
        }

        public PhysicsPropertyAnimator translationX(float f, float f2, Runnable... runnableArr) {
            this.mInitialPropertyValues.put(DynamicAnimation.TRANSLATION_X, Float.valueOf(f));
            return translationX(f2, runnableArr);
        }

        public PhysicsPropertyAnimator translationY(float f, float f2, Runnable... runnableArr) {
            this.mInitialPropertyValues.put(DynamicAnimation.TRANSLATION_Y, Float.valueOf(f));
            return translationY(f2, runnableArr);
        }

        public PhysicsPropertyAnimator translationZ(float f, Runnable... runnableArr) {
            this.mPathAnimator = null;
            return property(DynamicAnimation.TRANSLATION_Z, f, runnableArr);
        }

        public PhysicsPropertyAnimator withDampingRatio(float f) {
            this.mDampingRatio = f;
            return this;
        }

        public PhysicsPropertyAnimator withPositionStartVelocities(float f, float f2) {
            this.mPositionStartVelocities.put(DynamicAnimation.TRANSLATION_X, Float.valueOf(f));
            this.mPositionStartVelocities.put(DynamicAnimation.TRANSLATION_Y, Float.valueOf(f2));
            return this;
        }

        public PhysicsPropertyAnimator withStartDelay(long j) {
            this.mStartDelay = j;
            return this;
        }

        public PhysicsPropertyAnimator withStartVelocity(float f) {
            this.mDefaultStartVelocity = f;
            return this;
        }

        public PhysicsPropertyAnimator withStiffness(float f) {
            this.mStiffness = f;
            return this;
        }

        public PhysicsPropertyAnimator alpha(float f, Runnable... runnableArr) {
            return property(DynamicAnimation.ALPHA, f, runnableArr);
        }

        public PhysicsPropertyAnimator scaleX(float f, Runnable... runnableArr) {
            return property(DynamicAnimation.SCALE_X, f, runnableArr);
        }

        public PhysicsPropertyAnimator scaleY(float f, Runnable... runnableArr) {
            return property(DynamicAnimation.SCALE_Y, f, runnableArr);
        }

        public PhysicsPropertyAnimator translationX(float f, Runnable... runnableArr) {
            this.mPathAnimator = null;
            return property(DynamicAnimation.TRANSLATION_X, f, runnableArr);
        }

        public PhysicsPropertyAnimator translationY(float f, Runnable... runnableArr) {
            this.mPathAnimator = null;
            return property(DynamicAnimation.TRANSLATION_Y, f, runnableArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class PhysicsAnimationController {
        protected static final int NONE = -1;
        protected PhysicsAnimationLayout mLayout;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        interface ChildAnimationConfigurator {
            void configureAnimationForChildAtIndex(int i, PhysicsPropertyAnimator physicsPropertyAnimator);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        interface MultiAnimationStarter {
            void startAll(Runnable... runnableArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$animationsForChildrenFromIndex$0(Runnable[] runnableArr) {
            for (Runnable runnable : runnableArr) {
                runnable.run();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$animationsForChildrenFromIndex$1(Set set, List list, Runnable[] runnableArr) {
            PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3 physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3 = new PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3(1);
            physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3.f$0 = runnableArr;
            VarHandle.storeStoreFence();
            if (this.mLayout.getChildCount() == 0) {
                physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3.run();
                return;
            }
            if (runnableArr != null) {
                setEndActionForMultipleProperties(physicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3, (DynamicAnimation.ViewProperty[]) set.toArray(new DynamicAnimation.ViewProperty[0]));
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((PhysicsPropertyAnimator) it.next()).start(new Runnable[0]);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setEndActionForMultipleProperties$2(DynamicAnimation.ViewProperty[] viewPropertyArr, Runnable runnable) {
            if (this.mLayout.arePropertiesAnimating(viewPropertyArr)) {
                return;
            }
            runnable.run();
            for (DynamicAnimation.ViewProperty viewProperty : viewPropertyArr) {
                if (this.mLayout.mEndActionForProperty.get(viewProperty) != null) {
                    removeEndActionForProperty(viewProperty);
                } else if (this.mLayout.mEndActionCoveredForProperty.get(viewProperty) != null) {
                    this.mLayout.mEndActionCoveredForProperty.remove(viewProperty);
                }
            }
        }

        public PhysicsPropertyAnimator animationForChild(View view) {
            PhysicsPropertyAnimator physicsPropertyAnimator = (PhysicsPropertyAnimator) view.getTag(R.id.physics_animator_tag);
            if (physicsPropertyAnimator == null) {
                PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
                Objects.requireNonNull(physicsAnimationLayout);
                physicsPropertyAnimator = physicsAnimationLayout.new PhysicsPropertyAnimator(view);
                view.setTag(R.id.physics_animator_tag, physicsPropertyAnimator);
            }
            physicsPropertyAnimator.clearAnimator();
            physicsPropertyAnimator.setAssociatedController(this);
            return physicsPropertyAnimator;
        }

        public PhysicsPropertyAnimator animationForChildAtIndex(int i) {
            return animationForChild(this.mLayout.getChildAt(i));
        }

        public MultiAnimationStarter animationsForChildrenFromIndex(int i, boolean z, ChildAnimationConfigurator childAnimationConfigurator) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            while (i < this.mLayout.getChildCount()) {
                PhysicsPropertyAnimator physicsPropertyAnimatorAlpha = z ? animationForChildAtIndex(i).alpha(0.0f, new Runnable[0]) : animationForChildAtIndex(i);
                childAnimationConfigurator.configureAnimationForChildAtIndex(i, physicsPropertyAnimatorAlpha);
                hashSet.addAll(physicsPropertyAnimatorAlpha.getAnimatedProperties());
                arrayList.add(physicsPropertyAnimatorAlpha);
                i++;
            }
            PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2 physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2 = new PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2();
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2.f$0 = this;
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2.f$1 = hashSet;
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2.f$2 = arrayList;
            VarHandle.storeStoreFence();
            return physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2;
        }

        public abstract Set<DynamicAnimation.ViewProperty> getAnimatedProperties();

        public PhysicsAnimationLayout getLayout() {
            return this.mLayout;
        }

        public abstract int getNextAnimationInChain(DynamicAnimation.ViewProperty viewProperty, int i);

        public abstract float getOffsetForChainedPropertyAnimation(DynamicAnimation.ViewProperty viewProperty, int i);

        public abstract SpringForce getSpringForce(DynamicAnimation.ViewProperty viewProperty, View view);

        public boolean isActiveController() {
            PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
            return physicsAnimationLayout != null && this == physicsAnimationLayout.mController;
        }

        public abstract void onActiveControllerForLayout(PhysicsAnimationLayout physicsAnimationLayout);

        public abstract void onChildAdded(View view, int i);

        public abstract void onChildRemoved(View view, int i, Runnable runnable);

        public abstract void onChildReordered(View view, int i, int i2);

        public void removeEndActionForProperty(DynamicAnimation.ViewProperty viewProperty) {
            this.mLayout.mEndActionForProperty.remove(viewProperty);
        }

        public void setEndActionForMultipleProperties(Runnable runnable, DynamicAnimation.ViewProperty... viewPropertyArr) {
            PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda1 physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda1 = new PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda1();
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda1.f$0 = this;
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda1.f$1 = viewPropertyArr;
            physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda1.f$2 = runnable;
            VarHandle.storeStoreFence();
            for (DynamicAnimation.ViewProperty viewProperty : viewPropertyArr) {
                setEndActionForProperty(physicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda1, viewProperty);
            }
        }

        public void setEndActionForProperty(Runnable runnable, DynamicAnimation.ViewProperty viewProperty) {
            Runnable runnable2 = this.mLayout.mEndActionForProperty.get(viewProperty);
            PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
            if (runnable2 == null) {
                physicsAnimationLayout.mEndActionForProperty.put(viewProperty, runnable);
            } else {
                physicsAnimationLayout.mEndActionCoveredForProperty.put(viewProperty, runnable);
            }
        }

        public void setLayout(PhysicsAnimationLayout physicsAnimationLayout) {
            this.mLayout = physicsAnimationLayout;
            onActiveControllerForLayout(physicsAnimationLayout);
        }

        public MultiAnimationStarter animationsForChildrenFromIndex(int i, ChildAnimationConfigurator childAnimationConfigurator) {
            return animationsForChildrenFromIndex(i, false, childAnimationConfigurator);
        }
    }
}
