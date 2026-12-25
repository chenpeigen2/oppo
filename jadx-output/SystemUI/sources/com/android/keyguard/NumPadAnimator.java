package com.android.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;
import com.android.systemui.bouncer.ui.BouncerColors;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NumPadAnimator {
    public final NumPadAnimatable mAnimatable;
    public final GradientDrawable mBackground;
    public ValueAnimator mContractAnimator;
    public AnimatorSet mContractAnimatorSet;
    public final TextView mDigitTextView;
    public ValueAnimator mDisableAnimator;
    public ValueAnimator mEnableAnimator;
    public float mEndRadius;
    public ValueAnimator mExpandAnimator;
    public AnimatorSet mExpandAnimatorSet;
    public final HardwareLayerResetListener mHardwareLayerResetListener = new HardwareLayerResetListener();
    public int mHeight;
    public final Drawable mImageButton;
    public int mNormalBackgroundColor;
    public int mPressedBackgroundColor;
    public float mStartRadius;
    public int mTextColorPressed;
    public int mTextColorPrimary;
    public int mWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HardwareLayerResetListener extends AnimatorListenerAdapter {
        public HardwareLayerResetListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            TextView textView = NumPadAnimator.this.mDigitTextView;
            if (textView == null || textView.getLayerType() == 0) {
                return;
            }
            NumPadAnimator.this.mDigitTextView.setLayerType(0, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            TextView textView = NumPadAnimator.this.mDigitTextView;
            if (textView == null || textView.getLayerType() == 0) {
                return;
            }
            NumPadAnimator.this.mDigitTextView.setLayerType(0, null);
        }
    }

    public NumPadAnimator(Context context, Drawable drawable, TextView textView, Drawable drawable2, NumPadAnimatable numPadAnimatable) {
        this.mBackground = (GradientDrawable) drawable;
        this.mDigitTextView = textView;
        this.mImageButton = drawable2;
        this.mAnimatable = numPadAnimatable;
        reloadColors(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnabledAlpha(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = 1.0f - fFloatValue;
        this.mAnimatable.setAlpha((0.38f * f) + fFloatValue, (f * 0.18f) + fFloatValue);
    }

    public final void onLayout(int i, int i2) {
        boolean z = i2 != this.mHeight;
        this.mWidth = i;
        this.mHeight = i2;
        float f = i2;
        float f2 = f / 2.0f;
        this.mStartRadius = f2;
        float f3 = f / 4.0f;
        this.mEndRadius = f3;
        this.mExpandAnimator.setFloatValues(f2, f3);
        this.mContractAnimator.setFloatValues(this.mEndRadius, this.mStartRadius);
        if (z) {
            this.mBackground.setCornerRadius(this.mStartRadius);
        }
    }

    public final void reloadColors(Context context) {
        int i = 0;
        int i2 = 1;
        boolean z = this.mImageButton == null;
        this.mNormalBackgroundColor = z ? BouncerColors.pinDigitBg(context) : BouncerColors.pinActionBg(context);
        this.mPressedBackgroundColor = context.getColor(PinBouncerConstants.Color.bgPressed);
        this.mTextColorPressed = context.getColor(PinBouncerConstants.Color.digitPressed);
        this.mBackground.setColor(this.mNormalBackgroundColor);
        this.mTextColorPrimary = context.getColor(z ? PinBouncerConstants.Color.digit : PinBouncerConstants.Color.action);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mExpandAnimator = valueAnimatorOfFloat;
        long j = PinBouncerConstants.Animation.expansionDuration;
        valueAnimatorOfFloat.setDuration(j);
        ValueAnimator valueAnimator = this.mExpandAnimator;
        Interpolator interpolator = PinBouncerConstants.Animation.expansionInterpolator;
        valueAnimator.setInterpolator(interpolator);
        ValueAnimator valueAnimator2 = this.mExpandAnimator;
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda0 = new NumPadAnimator$$ExternalSyntheticLambda0(i);
        numPadAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda0);
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.mNormalBackgroundColor), Integer.valueOf(this.mPressedBackgroundColor));
        long j2 = PinBouncerConstants.Animation.expansionColorDuration;
        valueAnimatorOfObject.setDuration(j2);
        valueAnimatorOfObject.setInterpolator(interpolator);
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda02 = new NumPadAnimator$$ExternalSyntheticLambda0(i2);
        numPadAnimator$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda02);
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.mTextColorPrimary), Integer.valueOf(this.mTextColorPressed));
        valueAnimatorOfObject2.setInterpolator(interpolator);
        valueAnimatorOfObject2.setDuration(j2);
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda03 = new NumPadAnimator$$ExternalSyntheticLambda0(2);
        numPadAnimator$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject2.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda03);
        arrayList.add(this.mExpandAnimator);
        arrayList.add(valueAnimatorOfObject);
        arrayList.add(valueAnimatorOfObject2);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.35f);
        valueAnimatorOfFloat2.setInterpolator(interpolator);
        valueAnimatorOfFloat2.setDuration(j);
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda04 = new NumPadAnimator$$ExternalSyntheticLambda0(3);
        numPadAnimator$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda04);
        arrayList.add(valueAnimatorOfFloat2);
        AnimatorSet animatorSet = new AnimatorSet();
        this.mExpandAnimatorSet = animatorSet;
        animatorSet.playTogether(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mContractAnimator = valueAnimatorOfFloat3;
        long j3 = PinBouncerConstants.Animation.contractionStartDelay;
        valueAnimatorOfFloat3.setStartDelay(j3);
        ValueAnimator valueAnimator3 = this.mContractAnimator;
        long j4 = PinBouncerConstants.Animation.contractionDuration;
        valueAnimator3.setDuration(j4);
        ValueAnimator valueAnimator4 = this.mContractAnimator;
        Interpolator interpolator2 = PinBouncerConstants.Animation.contractionRadiusInterpolator;
        valueAnimator4.setInterpolator(interpolator2);
        ValueAnimator valueAnimator5 = this.mContractAnimator;
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda05 = new NumPadAnimator$$ExternalSyntheticLambda0(4);
        numPadAnimator$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator5.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda05);
        ValueAnimator valueAnimatorOfObject3 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.mPressedBackgroundColor), Integer.valueOf(this.mNormalBackgroundColor));
        Interpolator interpolator3 = PinBouncerConstants.Animation.contractionColorInterpolator;
        valueAnimatorOfObject3.setInterpolator(interpolator3);
        valueAnimatorOfObject3.setStartDelay(j3);
        valueAnimatorOfObject3.setDuration(j4);
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda06 = new NumPadAnimator$$ExternalSyntheticLambda0(5);
        numPadAnimator$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject3.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda06);
        ValueAnimator valueAnimatorOfObject4 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.mTextColorPressed), Integer.valueOf(this.mTextColorPrimary));
        valueAnimatorOfObject4.setInterpolator(interpolator3);
        valueAnimatorOfObject4.setStartDelay(j3);
        valueAnimatorOfObject4.setDuration(j4);
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda07 = new NumPadAnimator$$ExternalSyntheticLambda0(6);
        numPadAnimator$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject4.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda07);
        arrayList2.add(this.mContractAnimator);
        arrayList2.add(valueAnimatorOfObject3);
        arrayList2.add(valueAnimatorOfObject4);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.35f, 1.0f);
        valueAnimatorOfFloat4.setInterpolator(interpolator2);
        valueAnimatorOfFloat4.setDuration(j4);
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda08 = new NumPadAnimator$$ExternalSyntheticLambda0(7);
        numPadAnimator$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat4.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda08);
        arrayList2.add(valueAnimatorOfFloat4);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.mContractAnimatorSet = animatorSet2;
        animatorSet2.playTogether(arrayList2);
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mEnableAnimator = valueAnimatorOfFloat5;
        valueAnimatorOfFloat5.setInterpolator(PinBouncerConstants.Animation.enableInterpolator);
        ValueAnimator valueAnimator6 = this.mEnableAnimator;
        int i3 = 8;
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda09 = new NumPadAnimator$$ExternalSyntheticLambda0(i3);
        numPadAnimator$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator6.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda09);
        ValueAnimator valueAnimator7 = this.mEnableAnimator;
        HardwareLayerResetListener hardwareLayerResetListener = this.mHardwareLayerResetListener;
        valueAnimator7.addListener(hardwareLayerResetListener);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mDisableAnimator = valueAnimatorOfFloat6;
        valueAnimatorOfFloat6.setInterpolator(PinBouncerConstants.Animation.disableInterpolator);
        ValueAnimator valueAnimator8 = this.mDisableAnimator;
        NumPadAnimator$$ExternalSyntheticLambda0 numPadAnimator$$ExternalSyntheticLambda010 = new NumPadAnimator$$ExternalSyntheticLambda0(i3);
        numPadAnimator$$ExternalSyntheticLambda010.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator8.addUpdateListener(numPadAnimator$$ExternalSyntheticLambda010);
        this.mDisableAnimator.addListener(hardwareLayerResetListener);
    }

    public final void setProgress(float f, boolean z) {
        GradientDrawable gradientDrawable = this.mBackground;
        float f2 = this.mEndRadius;
        gradientDrawable.setCornerRadius(((this.mStartRadius - f2) * f) + f2);
        int i = this.mHeight;
        int i2 = (i - ((int) (((i * 0.3d) * f) + (i * 0.7f)))) / 2;
        this.mBackground.setBounds(0, i2, this.mWidth, i - i2);
        this.mAnimatable.setAlpha((z ? 1.0f : 0.38f) * f, f * (z ? 1.0f : 0.18f));
    }
}
