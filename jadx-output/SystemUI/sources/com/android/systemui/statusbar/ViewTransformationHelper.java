package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.util.NotificationJankUtils;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ViewTransformationHelper implements TransformableView, TransformState.TransformInfo {
    public ValueAnimator mViewTransformationAnimation;
    public long mCustomAnimationDuration = -1;
    public final ArrayMap mTransformedViews = new ArrayMap();
    public final ArraySet mKeysTransformingToSimilar = new ArraySet();
    public final ArrayMap mCustomTransformations = new ArrayMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class CustomTransformation {
        public boolean customTransformTarget(TransformState transformState, TransformState transformState2) {
            return false;
        }

        public Interpolator getCustomInterpolator(int i, boolean z) {
            return null;
        }

        public boolean initTransformation(TransformState transformState, TransformState transformState2) {
            return false;
        }

        public abstract boolean transformFrom(TransformState transformState, TransformableView transformableView, float f);

        public abstract boolean transformTo(TransformState transformState, TransformableView transformableView, float f);
    }

    /* renamed from: -$$Nest$mabortTransformations, reason: not valid java name */
    public static void m6710$$Nest$mabortTransformations(ViewTransformationHelper viewTransformationHelper) {
        Iterator it = viewTransformationHelper.mTransformedViews.keySet().iterator();
        while (it.hasNext()) {
            TransformState currentState = viewTransformationHelper.getCurrentState(((Integer) it.next()).intValue());
            if (currentState != null) {
                View view = currentState.mTransformedView;
                if (view != null) {
                    TransformState.setClippingDeactivated(view, false);
                }
                currentState.abortTransformation();
                currentState.recycle();
            }
        }
    }

    public final void addTransformedView(View view) {
        int id = view.getId();
        if (id != -1) {
            addTransformedView(id, view);
        } else {
            Path$$ExternalSyntheticBUOutline0.m("View argument does not have a valid id");
        }
    }

    public final void addViewTransformingToSimilar(View view) {
        int id = view.getId();
        if (id == -1) {
            Path$$ExternalSyntheticBUOutline0.m("View argument does not have a valid id");
        } else {
            addTransformedView(id, view);
            this.mKeysTransformingToSimilar.add(Integer.valueOf(id));
        }
    }

    public ArraySet<View> getAllTransformingViews() {
        return new ArraySet<>(this.mTransformedViews.values());
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public TransformState getCurrentState(int i) {
        View view = (View) this.mTransformedViews.get(Integer.valueOf(i));
        if (view == null || view.getVisibility() == 8) {
            return null;
        }
        TransformState transformStateCreateFrom = TransformState.createFrom(view, this);
        if (this.mKeysTransformingToSimilar.contains(Integer.valueOf(i))) {
            transformStateCreateFrom.setIsSameAsAnyView(true);
        }
        return transformStateCreateFrom;
    }

    public void resetTransformedView(View view) {
        TransformState transformStateCreateFrom = TransformState.createFrom(view, this);
        transformStateCreateFrom.setVisible(true, true);
        transformStateCreateFrom.recycle();
    }

    public void setCustomAnimationDuration(long j) {
        this.mCustomAnimationDuration = j;
    }

    public final void setCustomTransformation(CustomTransformation customTransformation, int i) {
        this.mCustomTransformations.put(Integer.valueOf(i), customTransformation);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void setVisible(boolean z) {
        ValueAnimator valueAnimator = this.mViewTransformationAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Iterator it = this.mTransformedViews.keySet().iterator();
        while (it.hasNext()) {
            TransformState currentState = getCurrentState(((Integer) it.next()).intValue());
            if (currentState != null) {
                currentState.setVisible(z, false);
                currentState.recycle();
            }
        }
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final void transformFrom(TransformableView transformableView) {
        ValueAnimator valueAnimator = this.mViewTransformationAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mViewTransformationAnimation = valueAnimatorOfFloat;
        ViewTransformationHelper$$ExternalSyntheticLambda0 viewTransformationHelper$$ExternalSyntheticLambda0 = new ViewTransformationHelper$$ExternalSyntheticLambda0(1);
        viewTransformationHelper$$ExternalSyntheticLambda0.f$0 = this;
        viewTransformationHelper$$ExternalSyntheticLambda0.f$1 = transformableView;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(viewTransformationHelper$$ExternalSyntheticLambda0);
        this.mViewTransformationAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.ViewTransformationHelper.2
            public boolean mCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                boolean z = this.mCancelled;
                ViewTransformationHelper viewTransformationHelper = ViewTransformationHelper.this;
                if (z) {
                    ViewTransformationHelper.m6710$$Nest$mabortTransformations(viewTransformationHelper);
                } else {
                    viewTransformationHelper.setVisible(true);
                }
                NotificationJankUtils.gfxExpandEnd((Context) DependencyEx.sDependency.getDependency(Context.class));
            }
        });
        this.mViewTransformationAnimation.setInterpolator(Interpolators.LINEAR);
        long j = this.mCustomAnimationDuration;
        if (j == -1) {
            j = 360;
        }
        this.mViewTransformationAnimation.setDuration(j);
        this.mViewTransformationAnimation.start();
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final void transformTo(TransformableView transformableView, final Runnable runnable) {
        ValueAnimator valueAnimator = this.mViewTransformationAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mViewTransformationAnimation = valueAnimatorOfFloat;
        ViewTransformationHelper$$ExternalSyntheticLambda0 viewTransformationHelper$$ExternalSyntheticLambda0 = new ViewTransformationHelper$$ExternalSyntheticLambda0(0);
        viewTransformationHelper$$ExternalSyntheticLambda0.f$0 = this;
        viewTransformationHelper$$ExternalSyntheticLambda0.f$1 = transformableView;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(viewTransformationHelper$$ExternalSyntheticLambda0);
        this.mViewTransformationAnimation.setInterpolator(Interpolators.LINEAR);
        long j = this.mCustomAnimationDuration;
        if (j == -1) {
            j = 360;
        }
        this.mViewTransformationAnimation.setDuration(j);
        this.mViewTransformationAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.ViewTransformationHelper.1
            public boolean mCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (this.mCancelled) {
                    ViewTransformationHelper.m6710$$Nest$mabortTransformations(ViewTransformationHelper.this);
                    return;
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                ViewTransformationHelper.this.setVisible(false);
                ViewTransformationHelper.this.mViewTransformationAnimation = null;
            }
        });
        this.mViewTransformationAnimation.start();
    }

    public final void addTransformedView(int i, View view) {
        this.mTransformedViews.put(Integer.valueOf(i), view);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final void transformFrom(TransformableView transformableView, float f) {
        for (Integer num : this.mTransformedViews.keySet()) {
            TransformState currentState = getCurrentState(num.intValue());
            if (currentState != null) {
                CustomTransformation customTransformation = (CustomTransformation) this.mCustomTransformations.get(num);
                if (customTransformation != null && customTransformation.transformFrom(currentState, transformableView, f)) {
                    currentState.recycle();
                } else {
                    TransformState currentState2 = transformableView.getCurrentState(num.intValue());
                    if (currentState2 != null) {
                        currentState.transformViewFrom(currentState2, f);
                        currentState2.recycle();
                    } else {
                        currentState.appear(transformableView, f);
                    }
                    currentState.recycle();
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public final void transformTo(TransformableView transformableView, float f) {
        for (Integer num : this.mTransformedViews.keySet()) {
            TransformState currentState = getCurrentState(num.intValue());
            if (currentState != null) {
                CustomTransformation customTransformation = (CustomTransformation) this.mCustomTransformations.get(num);
                if (customTransformation != null && customTransformation.transformTo(currentState, transformableView, f)) {
                    currentState.recycle();
                } else {
                    TransformState currentState2 = transformableView.getCurrentState(num.intValue());
                    if (currentState2 != null) {
                        currentState.transformViewTo(currentState2, f);
                        currentState2.recycle();
                    } else {
                        currentState.disappear(transformableView, f);
                    }
                    currentState.recycle();
                }
            }
        }
    }
}
