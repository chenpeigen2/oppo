package com.coui.appcompat.state;

import android.animation.ArgbEvaluator;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.couiswitch.COUISwitch;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StateEffectAnimator {
    public static final ArgbEvaluator EVALUATOR = new ArgbEvaluator();
    public float mCurrentAnimatedValue;
    public int mCurrentMaskColor;
    public int mEndMaskColor;
    public Drawable mHostDrawable;
    public View mHostView;
    public final AnonymousClass2 mMaskTransition;
    public float mPendingThresholdValue;
    public final AnonymousClass1 mResetEndListener;
    public COUISpringAnimation mSpringAnimation;
    public int mStartMaskColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.state.StateEffectAnimator$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ StateEffectAnimator this$0;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            StateEffectAnimator stateEffectAnimator = this.this$0;
            stateEffectAnimator.animateToProgress(0.0f, true);
            cOUIDynamicAnimation.removeEndListener(stateEffectAnimator.mResetEndListener);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.state.StateEffectAnimator$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 extends FloatPropertyCompat {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((StateEffectAnimator) obj).getProgress();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            ((StateEffectAnimator) obj).setProgress(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface StateEffectAnimatorListener {
    }

    public StateEffectAnimator(Drawable drawable, COUISwitch cOUISwitch, String str, int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mResetEndListener = anonymousClass1;
        this.mCurrentAnimatedValue = 0.0f;
        this.mPendingThresholdValue = Float.MAX_VALUE;
        this.mHostDrawable = drawable;
        this.mHostView = cOUISwitch;
        this.mMaskTransition = new AnonymousClass2(str);
        ensureSpringAnimation();
        this.mStartMaskColor = 0;
        this.mEndMaskColor = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getProgress() {
        return this.mCurrentAnimatedValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgress(float f) {
        this.mCurrentAnimatedValue = f;
        this.mCurrentMaskColor = ((Integer) EVALUATOR.evaluate(f / 10000.0f, Integer.valueOf(this.mStartMaskColor), Integer.valueOf(this.mEndMaskColor))).intValue();
        Drawable drawable = this.mHostDrawable;
        if (drawable != null) {
            drawable.invalidateSelf();
        }
        View view = this.mHostView;
        if (view != null) {
            view.invalidate();
        }
        float f2 = this.mCurrentAnimatedValue;
        if (f2 > this.mPendingThresholdValue) {
            this.mPendingThresholdValue = Float.MAX_VALUE;
            if (f2 >= 10000.0f) {
                this.mSpringAnimation.addEndListener(this.mResetEndListener);
            } else {
                animateToProgress(0.0f, true);
            }
        }
    }

    public final void animateToProgress(float f, boolean z) {
        ensureSpringAnimation();
        this.mSpringAnimation.removeEndListener(this.mResetEndListener);
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimation;
        if (z) {
            cOUISpringAnimation.setStartValue(this.mCurrentAnimatedValue);
            this.mSpringAnimation.animateToFinalPosition(f);
        } else {
            if (cOUISpringAnimation.mRunning) {
                cOUISpringAnimation.animateToFinalPosition(f);
                this.mSpringAnimation.reset();
            }
            setProgress(f);
        }
        this.mPendingThresholdValue = Float.MAX_VALUE;
    }

    public final void ensureSpringAnimation() {
        if (this.mSpringAnimation != null) {
            return;
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.mMaskTransition, this);
        this.mSpringAnimation = cOUISpringAnimation;
        cOUISpringAnimation.setSpring(new COUISpringForce());
    }

    public float getCurrentAnimatedFraction() {
        return this.mCurrentAnimatedValue / 10000.0f;
    }

    public float getCurrentAnimatedValue() {
        return this.mCurrentAnimatedValue;
    }

    public int getCurrentMaskColor() {
        return this.mCurrentMaskColor;
    }

    public void setEndMaskColor(int i) {
        this.mEndMaskColor = i;
    }

    public void setHostDrawable(Drawable drawable) {
        this.mHostDrawable = drawable;
    }

    public void setHostView(View view) {
        this.mHostView = view;
    }

    public void setSpringBounce(float f) {
        ensureSpringAnimation();
        this.mSpringAnimation.getSpring().setBounce(f);
    }

    public void setSpringResponse(float f) {
        ensureSpringAnimation();
        this.mSpringAnimation.getSpring().setResponse(f);
    }

    public void setStartMaskColor(int i) {
        this.mStartMaskColor = i;
    }

    public void setStateEffectAnimatorListener(StateEffectAnimatorListener stateEffectAnimatorListener) {
    }
}
