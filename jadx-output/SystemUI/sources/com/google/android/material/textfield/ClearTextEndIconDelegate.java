package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ClearTextEndIconDelegate extends EndIconDelegate {
    public int animationFadeDuration;
    public TimeInterpolator animationFadeInterpolator;
    public int animationScaleDuration;
    public TimeInterpolator animationScaleInterpolator;
    public EditText editText;
    public AnimatorSet iconInAnim;
    public ValueAnimator iconOutAnim;
    public ClearTextEndIconDelegate$$ExternalSyntheticLambda1 onFocusChangeListener;
    public ClearTextEndIconDelegate$$ExternalSyntheticLambda0 onIconClickListener;

    private ValueAnimator getScaleAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.animationScaleInterpolator);
        valueAnimatorOfFloat.setDuration(this.animationScaleDuration);
        ClearTextEndIconDelegate$$ExternalSyntheticLambda2 clearTextEndIconDelegate$$ExternalSyntheticLambda2 = new ClearTextEndIconDelegate$$ExternalSyntheticLambda2(1);
        clearTextEndIconDelegate$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(clearTextEndIconDelegate$$ExternalSyntheticLambda2);
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void afterEditTextChanged() {
        if (this.endLayout.getSuffixText() != null) {
            return;
        }
        animateIcon(shouldBeVisible());
    }

    public final void animateIcon(boolean z) {
        boolean z2 = this.endLayout.isEndIconVisible() == z;
        if (z && !this.iconInAnim.isRunning()) {
            this.iconOutAnim.cancel();
            this.iconInAnim.start();
            if (z2) {
                this.iconInAnim.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.iconInAnim.cancel();
        this.iconOutAnim.start();
        if (z2) {
            this.iconOutAnim.end();
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public int getIconContentDescriptionResId() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public int getIconDrawableResId() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public View.OnFocusChangeListener getOnEditTextFocusChangeListener() {
        return this.onFocusChangeListener;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public View.OnClickListener getOnIconClickListener() {
        return this.onIconClickListener;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public View.OnFocusChangeListener getOnIconViewFocusChangeListener() {
        return this.onFocusChangeListener;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void onEditTextAttached(EditText editText) {
        this.editText = editText;
        this.textInputLayout.setEndIconVisible(shouldBeVisible());
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void onSuffixVisibilityChanged(boolean z) {
        if (this.endLayout.getSuffixText() == null) {
            return;
        }
        animateIcon(z);
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void setUp() {
        ValueAnimator scaleAnimator = getScaleAnimator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.animationFadeInterpolator);
        int i = this.animationFadeDuration;
        valueAnimatorOfFloat.setDuration(i);
        final int i2 = 0;
        ClearTextEndIconDelegate$$ExternalSyntheticLambda2 clearTextEndIconDelegate$$ExternalSyntheticLambda2 = new ClearTextEndIconDelegate$$ExternalSyntheticLambda2(i2);
        clearTextEndIconDelegate$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(clearTextEndIconDelegate$$ExternalSyntheticLambda2);
        AnimatorSet animatorSet = new AnimatorSet();
        this.iconInAnim = animatorSet;
        final int i3 = 1;
        animatorSet.playTogether(scaleAnimator, valueAnimatorOfFloat);
        this.iconInAnim.addListener(new AnimatorListenerAdapter(this) { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.1
            public final /* synthetic */ ClearTextEndIconDelegate this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                switch (i2) {
                    case 1:
                        this.this$0.endLayout.setEndIconVisible(false);
                        break;
                    default:
                        super.onAnimationEnd(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i2) {
                    case 0:
                        this.this$0.endLayout.setEndIconVisible(true);
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(this.animationFadeInterpolator);
        valueAnimatorOfFloat2.setDuration(i);
        ClearTextEndIconDelegate$$ExternalSyntheticLambda2 clearTextEndIconDelegate$$ExternalSyntheticLambda22 = new ClearTextEndIconDelegate$$ExternalSyntheticLambda2(i2);
        clearTextEndIconDelegate$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(clearTextEndIconDelegate$$ExternalSyntheticLambda22);
        this.iconOutAnim = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter(this) { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.1
            public final /* synthetic */ ClearTextEndIconDelegate this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                switch (i3) {
                    case 1:
                        this.this$0.endLayout.setEndIconVisible(false);
                        break;
                    default:
                        super.onAnimationEnd(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i3) {
                    case 0:
                        this.this$0.endLayout.setEndIconVisible(true);
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
    }

    public final boolean shouldBeVisible() {
        EditText editText = this.editText;
        if (editText != null) {
            return (editText.hasFocus() || this.endIconView.hasFocus()) && this.editText.getText().length() > 0;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void tearDown() {
        EditText editText = this.editText;
        if (editText != null) {
            ClearTextEndIconDelegate$$ExternalSyntheticLambda3 clearTextEndIconDelegate$$ExternalSyntheticLambda3 = new ClearTextEndIconDelegate$$ExternalSyntheticLambda3();
            clearTextEndIconDelegate$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            editText.post(clearTextEndIconDelegate$$ExternalSyntheticLambda3);
        }
    }
}
