package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardIndication;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.android.systemui.shared.shadow.DoubleShadowTextView;
import com.android.systemui.statusbar.KeyguardIndicationController$$ExternalSyntheticLambda9;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.ChangeTextSizeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.TextShadowUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardIndicationTextView extends DoubleShadowTextView implements ColorChangeCallback {
    public boolean mAnimationsEnabled;
    public int mCurrTextColor;
    public boolean mIsLight;
    public KeyguardIndication mKeyguardIndicationInfo;
    public Animator mLastAnimator;
    public CharSequence mMessage;
    public static final int KEYUARD_BOTTOM_TEXT_COLOR_LIGHT = Color.parseColor("#E6FFFFFF");
    public static final int KEYUARD_BOTTOM_TEXT_COLOR_DARK = Color.parseColor("#E6000000");
    public static final int sStyleId = R.style.TextAppearance_Keyguard_BottomArea;
    public static final int sStyleWithDoubleShadowTextId = R.style.TextAppearance_Keyguard_BottomArea_DoubleShadow;
    public static final int sButtonStyleId = R.style.TextAppearance_Keyguard_BottomArea_Button;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardIndicationTextView$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object val$onAnimationEndCallback;

        public /* synthetic */ AnonymousClass1(Object obj, int i) {
            this.$r8$classId = i;
            this.val$onAnimationEndCallback = obj;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 2:
                    super.onAnimationCancel(animator);
                    ((KeyguardIndicationTextView) this.val$onAnimationEndCallback).setTranslationY(0.0f);
                    ((KeyguardIndicationTextView) this.val$onAnimationEndCallback).setAlpha(1.0f);
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    super.onAnimationEnd(animator);
                    Runnable runnable = (Runnable) this.val$onAnimationEndCallback;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                    break;
                case 1:
                    super.onAnimationEnd(animator);
                    Runnable runnable2 = (Runnable) this.val$onAnimationEndCallback;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                    break;
                default:
                    super.onAnimationEnd(animator);
                    break;
            }
        }
    }

    public KeyguardIndicationTextView(Context context) {
        super(context);
        this.mCurrTextColor = KEYUARD_BOTTOM_TEXT_COLOR_LIGHT;
        this.mIsLight = false;
        this.mAnimationsEnabled = true;
    }

    private long getFadeInDelay() {
        return !this.mAnimationsEnabled ? 0L : 166L;
    }

    private long getFadeInDuration() {
        return !this.mAnimationsEnabled ? 0L : 833L;
    }

    private long getFadeOutDuration() {
        return !this.mAnimationsEnabled ? 0L : 216L;
    }

    private AnimatorSet getInAnimator() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<KeyguardIndicationTextView, Float>) View.ALPHA, 1.0f);
        objectAnimatorOfFloat.setStartDelay(getFadeInDelay());
        objectAnimatorOfFloat.setDuration(getFadeInDuration());
        objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<KeyguardIndicationTextView, Float>) View.TRANSLATION_Y, getYTranslationPixels(), 0.0f);
        objectAnimatorOfFloat2.setDuration(getYTranslateDuration());
        objectAnimatorOfFloat2.setInterpolator(Interpolators.EMPHASIZED);
        objectAnimatorOfFloat2.addListener(new AnonymousClass1(this, 2));
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
        return animatorSet;
    }

    private long getYTranslateDuration() {
        return !this.mAnimationsEnabled ? 0L : 1000L;
    }

    private int getYTranslationPixels() {
        return ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.keyguard_indication_y_translation);
    }

    public CharSequence getMessage() {
        return this.mMessage;
    }

    public final AnimatorSet getOutAnimator(Animator animator) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<KeyguardIndicationTextView, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(getFadeOutDuration());
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.5f, 1.0f));
        final ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<KeyguardIndicationTextView, Float>) View.TRANSLATION_Y, 0.0f, -getYTranslationPixels());
        objectAnimatorOfFloat2.setDuration(getYTranslateDuration());
        objectAnimatorOfFloat2.setInterpolator(Interpolators.EMPHASIZED);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.KeyguardIndicationTextView.3
            public boolean mCancelled = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                super.onAnimationCancel(animator2);
                this.mCancelled = true;
                KeyguardIndicationTextView.this.setAlpha(0.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                super.onAnimationEnd(animator2);
                if (!this.mCancelled) {
                    KeyguardIndicationTextView keyguardIndicationTextView = KeyguardIndicationTextView.this;
                    int i = KeyguardIndicationTextView.KEYUARD_BOTTOM_TEXT_COLOR_LIGHT;
                    keyguardIndicationTextView.setNextIndication();
                }
                objectAnimatorOfFloat2.end();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        if (animator == null) {
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            return animatorSet;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(objectAnimatorOfFloat, animator);
        animatorSet.playTogether(animatorSet2, objectAnimatorOfFloat2);
        return animatorSet;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().addColorChangeCallback(this);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        this.mIsLight = z;
        if (z) {
            this.mCurrTextColor = KEYUARD_BOTTOM_TEXT_COLOR_DARK;
        } else {
            this.mCurrTextColor = KEYUARD_BOTTOM_TEXT_COLOR_LIGHT;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardIndicationTextView", "onColorChanged: mCurrTextColor=" + Integer.toHexString(this.mCurrTextColor));
        }
        setNextIndication();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().removeColorChangeCallback(this);
    }

    @VisibleForTesting
    public void setAnimationsEnabled(boolean z) {
        this.mAnimationsEnabled = z;
    }

    public final void setNextIndication() {
        boolean forceAssertiveAccessibilityLiveRegion;
        KeyguardIndication keyguardIndication = this.mKeyguardIndicationInfo;
        if (keyguardIndication != null) {
            if (keyguardIndication.getBackground() != null) {
                setTextAppearance(sButtonStyleId);
            } else if (ColorUtils.calculateLuminance(this.mKeyguardIndicationInfo.getTextColor().getDefaultColor()) > 0.5d) {
                setTextAppearance(sStyleWithDoubleShadowTextId);
            } else {
                setTextAppearance(sStyleId);
            }
            if (this.mKeyguardIndicationInfo.getNeedResetMinHeight()) {
                setMinHeight(0);
            }
            setBackground(this.mKeyguardIndicationInfo.getBackground());
            setTextColor(this.mCurrTextColor);
            TextShadowUtils.setInverseColorTextShadow(this, this.mIsLight);
            setOnClickListener(this.mKeyguardIndicationInfo.getClickListener());
            setClickable(this.mKeyguardIndicationInfo.getClickListener() != null);
            Drawable icon = this.mKeyguardIndicationInfo.getIcon();
            if (icon != null) {
                icon.setTint(getCurrentTextColor());
                if (icon instanceof AnimatedVectorDrawable) {
                    ((AnimatedVectorDrawable) icon).start();
                }
            }
            setCompoundDrawablesRelativeWithIntrinsicBounds(icon, (Drawable) null, (Drawable) null, (Drawable) null);
            forceAssertiveAccessibilityLiveRegion = this.mKeyguardIndicationInfo.getForceAssertiveAccessibilityLiveRegion();
        } else {
            forceAssertiveAccessibilityLiveRegion = false;
        }
        if (!forceAssertiveAccessibilityLiveRegion) {
            setAccessibilityLiveRegion(0);
        }
        setText(this.mMessage);
        if (forceAssertiveAccessibilityLiveRegion) {
            setAccessibilityLiveRegion(2);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, ChangeTextSizeUtil.getG3FontSize(f, getResources().getConfiguration().fontScale));
    }

    public final void switchIndication(CharSequence charSequence, KeyguardIndication keyguardIndication, KeyguardIndicationController$$ExternalSyntheticLambda9 keyguardIndicationController$$ExternalSyntheticLambda9) {
        this.mMessage = charSequence;
        this.mKeyguardIndicationInfo = keyguardIndication;
        int i = 0;
        int i2 = 1;
        boolean z = (keyguardIndication == null || keyguardIndication.getIcon() == null) ? false : true;
        AnimatorSet animatorSet = new AnimatorSet();
        if (!TextUtils.isEmpty(this.mMessage) || z) {
            AnimatorSet inAnimator = getInAnimator();
            inAnimator.addListener(new AnonymousClass1(keyguardIndicationController$$ExternalSyntheticLambda9, i));
            animatorSet = getOutAnimator(inAnimator);
        } else {
            AnimatorSet outAnimator = getOutAnimator(null);
            outAnimator.addListener(new AnonymousClass1(keyguardIndicationController$$ExternalSyntheticLambda9, i2));
            animatorSet.play(outAnimator);
        }
        Animator animator = this.mLastAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.mLastAnimator = animatorSet;
        animatorSet.start();
    }

    public KeyguardIndicationTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrTextColor = KEYUARD_BOTTOM_TEXT_COLOR_LIGHT;
        this.mIsLight = false;
        this.mAnimationsEnabled = true;
    }

    public KeyguardIndicationTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCurrTextColor = KEYUARD_BOTTOM_TEXT_COLOR_LIGHT;
        this.mIsLight = false;
        this.mAnimationsEnabled = true;
    }

    public KeyguardIndicationTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mCurrTextColor = KEYUARD_BOTTOM_TEXT_COLOR_LIGHT;
        this.mIsLight = false;
        this.mAnimationsEnabled = true;
    }
}
