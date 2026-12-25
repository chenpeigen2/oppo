package com.android.keyguard;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.android.keyguard.NumPadAnimator;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;
import com.android.systemui.bouncer.ui.BouncerColors;
import com.android.systemui.util.ColorUtilKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class NumPadButton extends AlphaOptimizedImageButton implements NumPadAnimationListener, NumPadAnimatable {
    public NumPadAnimator mAnimator;
    public int mDefaultDrawable;
    public int mDrawableForTransparentMode;
    public boolean mIsTransparentMode;
    public int mOrientation;

    public NumPadButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDrawableForTransparentMode = 0;
        this.mDefaultDrawable = 0;
        attributeSet.getStyleAttribute();
        setupAnimator();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        this.mOrientation = configuration.orientation;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setTextEntryKey(true);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            numPadAnimator.onLayout(i5, i6);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        if (this.mAnimator == null || this.mOrientation == 2) {
            measuredWidth = (int) (measuredWidth * 0.66f);
        }
        setMeasuredDimension(getMeasuredWidth(), measuredWidth);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        NumPadAnimator numPadAnimator;
        if (!isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            NumPadAnimator numPadAnimator2 = this.mAnimator;
            if (numPadAnimator2 != null) {
                numPadAnimator2.mExpandAnimatorSet.cancel();
                numPadAnimator2.mContractAnimatorSet.cancel();
                numPadAnimator2.mExpandAnimatorSet.start();
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && (numPadAnimator = this.mAnimator) != null) {
            numPadAnimator.mExpandAnimatorSet.cancel();
            numPadAnimator.mContractAnimatorSet.cancel();
            numPadAnimator.mContractAnimatorSet.start();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void reloadColors() {
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            numPadAnimator.reloadColors(getContext());
        }
        reloadIconTintWithAlpha(isEnabled() ? 1.0f : 0.38f);
    }

    public final void reloadIconTintWithAlpha(float f) {
        getDrawable().mutate().setTint(ColorUtilKt.getColorWithAlpha(f, getContext().getColor(this.mIsTransparentMode ? PinBouncerConstants.Color.actionWithAutoConfirm : PinBouncerConstants.Color.action)));
    }

    @Override // com.android.keyguard.NumPadAnimatable
    public final void setAlpha(float f, float f2) {
        reloadIconTintWithAlpha(f);
        getBackground().mutate().setAlpha((int) (255.0f * f2));
    }

    public void setDefaultDrawable(int i) {
        this.mDefaultDrawable = i;
        setImageResource(i);
    }

    public void setDrawableForTransparentMode(int i) {
        this.mDrawableForTransparentMode = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            NumPadAnimator.HardwareLayerResetListener hardwareLayerResetListener = numPadAnimator.mHardwareLayerResetListener;
            ValueAnimator valueAnimator = numPadAnimator.mEnableAnimator;
            if (z) {
                valueAnimator.cancel();
                numPadAnimator.mDisableAnimator.cancel();
                TextView textView = NumPadAnimator.this.mDigitTextView;
                if (textView != null && textView.getLayerType() != 2) {
                    NumPadAnimator.this.mDigitTextView.setLayerType(2, null);
                }
                numPadAnimator.mEnableAnimator.start();
                return;
            }
            valueAnimator.cancel();
            numPadAnimator.mDisableAnimator.cancel();
            TextView textView2 = NumPadAnimator.this.mDigitTextView;
            if (textView2 != null && textView2.getLayerType() != 2) {
                NumPadAnimator.this.mDigitTextView.setLayerType(2, null);
            }
            numPadAnimator.mDisableAnimator.start();
        }
    }

    @Override // com.android.keyguard.NumPadAnimationListener
    public void setProgress(float f) {
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            numPadAnimator.setProgress(f, isEnabled());
        }
    }

    public void setTransparentMode(boolean z) {
        if (this.mIsTransparentMode == z) {
            return;
        }
        this.mIsTransparentMode = z;
        if (z) {
            int i = this.mDrawableForTransparentMode;
            if (i != 0) {
                setImageResource(i);
            }
            setBackgroundColor(getResources().getColor(R.color.transparent));
        } else {
            int i2 = this.mDefaultDrawable;
            if (i2 != 0) {
                setImageResource(i2);
            }
            Drawable drawable = getContext().getDrawable(com.android.systemui.R.drawable.num_pad_key_background);
            if (drawable != null) {
                drawable.setTint(BouncerColors.pinActionBg(getContext()));
            }
            setBackground(drawable);
        }
        setupAnimator();
        reloadColors();
        requestLayout();
    }

    public final void setupAnimator() {
        Drawable background = getBackground();
        if (background instanceof GradientDrawable) {
            this.mAnimator = new NumPadAnimator(getContext(), background.mutate(), null, getDrawable(), this);
        } else {
            this.mAnimator = null;
        }
    }
}
