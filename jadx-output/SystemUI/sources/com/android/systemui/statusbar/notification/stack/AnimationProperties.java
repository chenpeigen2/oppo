package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.ArrayMap;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class AnimationProperties {
    public long delay;
    public long duration;
    public Consumer mAnimationCancelAction;
    public Consumer mAnimationEndAction;
    public ArrayMap mInterpolatorMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.AnimationProperties$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimationFilter {
        @Override // com.android.systemui.statusbar.notification.stack.AnimationFilter
        public final boolean shouldAnimateProperty(Property property) {
            return true;
        }
    }

    public DynamicAnimation.OnAnimationEndListener getAnimationEndListener(Property property) {
        Consumer consumer = this.mAnimationEndAction;
        if (consumer == null && this.mAnimationCancelAction == null) {
            return null;
        }
        Consumer consumer2 = this.mAnimationCancelAction;
        AnimationProperties$$ExternalSyntheticLambda1 animationProperties$$ExternalSyntheticLambda1 = new AnimationProperties$$ExternalSyntheticLambda1();
        animationProperties$$ExternalSyntheticLambda1.f$0 = consumer2;
        animationProperties$$ExternalSyntheticLambda1.f$1 = property;
        animationProperties$$ExternalSyntheticLambda1.f$2 = consumer;
        VarHandle.storeStoreFence();
        return animationProperties$$ExternalSyntheticLambda1;
    }

    public AnimationFilter getAnimationFilter() {
        return new AnonymousClass1();
    }

    public AnimatorListenerAdapter getAnimationFinishListener(final Property property) {
        final Consumer consumer = this.mAnimationEndAction;
        if (consumer == null && this.mAnimationCancelAction == null) {
            return null;
        }
        final Consumer consumer2 = this.mAnimationCancelAction;
        return new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.stack.AnimationProperties.2
            public boolean mCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mCancelled = true;
                Consumer consumer3 = consumer2;
                if (consumer3 != null) {
                    consumer3.accept(property);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Consumer consumer3;
                if (this.mCancelled || (consumer3 = consumer) == null) {
                    return;
                }
                consumer3.accept(property);
            }
        };
    }

    public Consumer getAnimationStartListener() {
        return null;
    }

    public COUIDynamicAnimation.OnAnimationEndListener getCouiAnimationEndListener(Property property) {
        Consumer consumer = this.mAnimationEndAction;
        if (consumer == null && this.mAnimationCancelAction == null) {
            return null;
        }
        Consumer consumer2 = this.mAnimationCancelAction;
        AnimationProperties$$ExternalSyntheticLambda0 animationProperties$$ExternalSyntheticLambda0 = new AnimationProperties$$ExternalSyntheticLambda0();
        animationProperties$$ExternalSyntheticLambda0.f$0 = consumer2;
        animationProperties$$ExternalSyntheticLambda0.f$1 = property;
        animationProperties$$ExternalSyntheticLambda0.f$2 = consumer;
        VarHandle.storeStoreFence();
        return animationProperties$$ExternalSyntheticLambda0;
    }

    public Consumer getCouiAnimationStartListener() {
        return null;
    }

    public final Interpolator getCustomInterpolator(Property property) {
        ArrayMap arrayMap = this.mInterpolatorMap;
        if (arrayMap != null) {
            return (Interpolator) arrayMap.get(property);
        }
        return null;
    }

    public final void removeCustomInterpolator(Property property) {
        ArrayMap arrayMap = this.mInterpolatorMap;
        if (arrayMap != null) {
            arrayMap.remove(property);
        }
    }

    public AnimationProperties setAnimationCancelAction(Consumer<Property> consumer) {
        this.mAnimationCancelAction = consumer;
        return this;
    }

    public AnimationProperties setAnimationEndAction(Consumer<Property> consumer) {
        this.mAnimationEndAction = consumer;
        return this;
    }

    public final void setCustomInterpolator(Property property, Interpolator interpolator) {
        if (this.mInterpolatorMap == null) {
            this.mInterpolatorMap = new ArrayMap();
        }
        this.mInterpolatorMap.put(property, interpolator);
    }

    public AnimationProperties setDelay(long j) {
        this.delay = j;
        return this;
    }

    public AnimationProperties setDuration(long j) {
        this.duration = j;
        return this;
    }

    public boolean wasAdded(View view) {
        return false;
    }
}
