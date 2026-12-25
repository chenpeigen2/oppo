package com.oplus.systemui.qs.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AnimateChangeTextView extends AppCompatTextView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mDoScaleAnima;
    public boolean mFadeChangeAnimationRunning;
    public final ObjectAnimator mFadeInAnimator;
    public final ObjectAnimator mFadeOutAnimator;
    public float mLastTextSize;
    public float mNewSizePx;
    public COUISpringAnimation mScaleAnimation;
    public boolean mSuppressFadeAnimation;
    public boolean mSuppressTextSizeAnimation;

    public AnimateChangeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.mFadeOutAnimator = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        this.mFadeInAnimator = objectAnimatorOfFloat2;
        this.mFadeChangeAnimationRunning = false;
        this.mSuppressFadeAnimation = false;
        this.mSuppressTextSizeAnimation = false;
        this.mLastTextSize = 0.0f;
        this.mDoScaleAnima = false;
        this.mNewSizePx = 0.0f;
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(new COUIEaseInterpolator());
        objectAnimatorOfFloat2.setStartDelay(100L);
        this.mScaleAnimation = getScaleAnimation();
    }

    public static /* synthetic */ void access$001(AnimateChangeTextView animateChangeTextView, CharSequence charSequence) {
        super.setText(charSequence, TextView.BufferType.NORMAL);
    }

    private COUISpringAnimation getScaleAnimation() {
        if (this.mScaleAnimation == null) {
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
            cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.35f));
            cOUISpringAnimation.setMinimumVisibleChange(1.0E-4f);
            AnimateChangeTextView$$ExternalSyntheticLambda0 animateChangeTextView$$ExternalSyntheticLambda0 = new AnimateChangeTextView$$ExternalSyntheticLambda0();
            animateChangeTextView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addUpdateListener(animateChangeTextView$$ExternalSyntheticLambda0);
            AnimateChangeTextView$$ExternalSyntheticLambda1 animateChangeTextView$$ExternalSyntheticLambda1 = new AnimateChangeTextView$$ExternalSyntheticLambda1();
            animateChangeTextView$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            cOUISpringAnimation.addEndListener(animateChangeTextView$$ExternalSyntheticLambda1);
            this.mScaleAnimation = cOUISpringAnimation;
        }
        return this.mScaleAnimation;
    }

    public final void cancelFadeAnimation() {
        LogUtil.i(LogUtil.TAG_QS, "AnimateChangeTextView", "cancelFadeAnimation");
        this.mFadeOutAnimator.cancel();
        this.mFadeInAnimator.cancel();
        this.mFadeChangeAnimationRunning = false;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        this.mScaleAnimation.cancelComplete();
        setScaleX(1.0f);
        setScaleY(1.0f);
        cancelFadeAnimation();
        setAlpha(1.0f);
        super.onDetachedFromWindow();
    }

    public void setSuppressTextSizeAnimation(boolean z) {
        this.mSuppressTextSizeAnimation = z;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        if (this.mSuppressTextSizeAnimation) {
            super.setTextSize(i, f);
            return;
        }
        if (!isAttachedToWindow()) {
            super.setTextSize(i, f);
            return;
        }
        float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
        StringBuilder sbM = NormalizedTouchData$$ExternalSyntheticOutline0.m(f, i, "setTextSize unit=", " size=", " newSizePx=");
        sbM.append(fApplyDimension);
        LogUtil.i(LogUtil.TAG_QS, "AnimateChangeTextView", sbM.toString());
        if (fApplyDimension == 0.0f) {
            super.setTextSize(i, f);
        } else {
            startScaleAnima(fApplyDimension);
        }
    }

    public final void setTextWithAnima(final CharSequence charSequence, float f) {
        if (this.mSuppressFadeAnimation) {
            super.setText(charSequence, TextView.BufferType.NORMAL);
            setAlpha(1.0f);
            return;
        }
        if (this.mFadeChangeAnimationRunning && TextUtils.equals(charSequence, getText())) {
            cancelFadeAnimation();
            super.setText(charSequence, TextView.BufferType.NORMAL);
            setAlpha(1.0f);
            return;
        }
        this.mFadeChangeAnimationRunning = true;
        cancelFadeAnimation();
        final OplusSecondCarrierText oplusSecondCarrierText = (OplusSecondCarrierText) this;
        this.mFadeOutAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.qs.widget.AnimateChangeTextView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                oplusSecondCarrierText.mFadeOutAnimator.removeListener(this);
                oplusSecondCarrierText.mFadeChangeAnimationRunning = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                oplusSecondCarrierText.mFadeOutAnimator.removeListener(this);
                AnimateChangeTextView animateChangeTextView = oplusSecondCarrierText;
                animateChangeTextView.mSuppressFadeAnimation = true;
                try {
                    CharSequence charSequence2 = charSequence;
                    TextView.BufferType bufferType = TextView.BufferType.NORMAL;
                    AnimateChangeTextView.access$001(animateChangeTextView, charSequence2);
                    final AnimateChangeTextView animateChangeTextView2 = oplusSecondCarrierText;
                    animateChangeTextView2.mSuppressFadeAnimation = false;
                    LogUtil.i(LogUtil.TAG_QS, "AnimateChangeTextView", "startFadeInAnima");
                    animateChangeTextView2.mFadeInAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.qs.widget.AnimateChangeTextView.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator2) {
                            AnimateChangeTextView.this.mFadeInAnimator.removeListener(this);
                            AnimateChangeTextView.this.mFadeChangeAnimationRunning = false;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator2) {
                            AnimateChangeTextView.this.mFadeInAnimator.removeListener(this);
                            AnimateChangeTextView animateChangeTextView3 = AnimateChangeTextView.this;
                            animateChangeTextView3.mFadeChangeAnimationRunning = false;
                            animateChangeTextView3.setAlpha(1.0f);
                        }
                    });
                    animateChangeTextView2.mFadeInAnimator.setFloatValues(animateChangeTextView2.getAlpha(), 1.0f);
                    animateChangeTextView2.mFadeInAnimator.start();
                    AnimateChangeTextView animateChangeTextView3 = oplusSecondCarrierText;
                    if (animateChangeTextView3.mDoScaleAnima) {
                        animateChangeTextView3.startScaleAnima(animateChangeTextView3.mNewSizePx);
                    }
                } catch (Throwable th) {
                    oplusSecondCarrierText.mSuppressFadeAnimation = false;
                    throw th;
                }
            }
        });
        this.mDoScaleAnima = f > 0.0f;
        this.mNewSizePx = f;
        StringBuilder sb = new StringBuilder("setTextWithAnima  mNewSizePx=");
        sb.append(this.mNewSizePx);
        sb.append(" mDoScaleAnima=");
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "AnimateChangeTextView", sb, this.mDoScaleAnima);
        this.mFadeOutAnimator.setFloatValues(getAlpha(), 0.0f);
        this.mFadeOutAnimator.start();
    }

    public final void startScaleAnima(float f) {
        LogUtil.i(LogUtil.TAG_QS, "AnimateChangeTextView", "startScaleAnima newPx=" + f);
        this.mScaleAnimation.cancelComplete();
        setScaleX(1.0f);
        setScaleY(1.0f);
        float textSize = this.mLastTextSize;
        if (textSize == 0.0f) {
            textSize = getTextSize();
        }
        this.mLastTextSize = f;
        float f2 = textSize / f;
        if (Float.isNaN(f2) || Float.isInfinite(f2) || Math.abs(f2 - 1.0f) < 0.01f) {
            f2 = -1.0f;
        }
        this.mSuppressTextSizeAnimation = true;
        try {
            super.setTextSize(0, f);
            this.mSuppressTextSizeAnimation = false;
            int width = getWidth();
            int height = getHeight();
            if (width <= 0 || height <= 0 || f2 < 0.0f) {
                return;
            }
            setPivotX(0.0f);
            setPivotY(height / 2.0f);
            setScaleX(f2);
            setScaleY(f2);
            this.mScaleAnimation.setStartValue(f2);
            this.mScaleAnimation.animateToFinalPosition(1.0f);
        } catch (Throwable th) {
            this.mSuppressTextSizeAnimation = false;
            throw th;
        }
    }

    public AnimateChangeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
