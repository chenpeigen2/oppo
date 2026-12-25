package com.android.keyguard;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.KeyguardInputView;
import com.android.settingslib.animation.DisappearAnimationUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class KeyguardPINView extends KeyguardPinBasedInputView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mAlreadyUsingSplitBouncer;
    public final ValueAnimator mAppearAnimator;
    public View mBouncerMessageArea;
    public ConstraintLayout mContainerConstraintLayout;
    public MotionLayout mContainerMotionLayout;
    public final DisappearAnimationUtils mDisappearAnimationUtils;
    public final DisappearAnimationUtils mDisappearAnimationUtilsLocked;
    public final int mDisappearYTranslation;
    public boolean mIsSmallLockScreenLandscapeEnabled;
    public int mLastDevicePosture;
    public View[][] mViews;
    public final int mYTrans;
    public final int mYTransOffset;

    public KeyguardPINView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAppearAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mAlreadyUsingSplitBouncer = false;
        this.mIsSmallLockScreenLandscapeEnabled = false;
        this.mLastDevicePosture = 0;
        this.mDisappearAnimationUtils = new DisappearAnimationUtils(context, 125L, 0.6f, 0.45f, AnimationUtils.loadInterpolator(((RelativeLayout) this).mContext, R.interpolator.fast_out_linear_in));
        this.mDisappearAnimationUtilsLocked = new DisappearAnimationUtils(context, 187L, 0.6f, 0.45f, AnimationUtils.loadInterpolator(((RelativeLayout) this).mContext, R.interpolator.fast_out_linear_in));
        this.mDisappearYTranslation = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.disappear_y_translation);
        this.mYTrans = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.pin_view_trans_y_entry);
        this.mYTransOffset = getResources().getDimensionPixelSize(com.android.systemui.R.dimen.pin_view_trans_y_entry_offset);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public int getPasswordTextViewId() {
        return com.android.systemui.R.id.pinEntry;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final int getWrongPasswordStringId(boolean z) {
        return z ? com.android.systemui.R.string.kg_primary_auth_duplicate_guess_pin : com.android.systemui.R.string.kg_wrong_pin;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        updateMargins();
    }

    public final void onDevicePostureChanged(int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (this.mLastDevicePosture == i) {
            return;
        }
        this.mLastDevicePosture = i;
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            boolean z = i == 1 && getResources().getConfiguration().orientation == 2 && getResources().getBoolean(com.android.systemui.R.bool.update_bouncer_constraints);
            if (this.mAlreadyUsingSplitBouncer != z) {
                updateConstraints(z);
            }
        }
        updateMargins();
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputView, com.android.keyguard.KeyguardAbsKeyInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mBouncerMessageArea = findViewById(com.android.systemui.R.id.bouncer_message_area);
        this.mViews = new View[][]{new View[]{findViewById(com.android.systemui.R.id.row0), null, null}, new View[]{findViewById(com.android.systemui.R.id.key1), findViewById(com.android.systemui.R.id.key2), findViewById(com.android.systemui.R.id.key3)}, new View[]{findViewById(com.android.systemui.R.id.key4), findViewById(com.android.systemui.R.id.key5), findViewById(com.android.systemui.R.id.key6)}, new View[]{findViewById(com.android.systemui.R.id.key7), findViewById(com.android.systemui.R.id.key8), findViewById(com.android.systemui.R.id.key9)}, new View[]{findViewById(com.android.systemui.R.id.delete_button), findViewById(com.android.systemui.R.id.key0), findViewById(com.android.systemui.R.id.key_enter)}, new View[]{null, this.mEcaView, null}};
    }

    public void setIsLockScreenLandscapeEnabled(boolean z) {
        this.mIsSmallLockScreenLandscapeEnabled = z;
        if (z) {
            this.mContainerMotionLayout = (MotionLayout) findViewById(com.android.systemui.R.id.pin_container);
        } else {
            this.mContainerConstraintLayout = (ConstraintLayout) findViewById(com.android.systemui.R.id.pin_container);
        }
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final void startAppearAnimation() {
        setAlpha(1.0f);
        setTranslationY(0.0f);
        if (this.mAppearAnimator.isRunning()) {
            this.mAppearAnimator.cancel();
        }
        this.mAppearAnimator.setDuration(650L);
        ValueAnimator valueAnimator = this.mAppearAnimator;
        KeyguardPINView$$ExternalSyntheticLambda1 keyguardPINView$$ExternalSyntheticLambda1 = new KeyguardPINView$$ExternalSyntheticLambda1();
        keyguardPINView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(keyguardPINView$$ExternalSyntheticLambda1);
        this.mAppearAnimator.addListener(new KeyguardInputView.AnonymousClass1(19));
        this.mAppearAnimator.start();
    }

    @Override // com.android.keyguard.KeyguardInputView
    public final void updateConstraints(boolean z) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            this.mAlreadyUsingSplitBouncer = z;
            if (z) {
                this.mContainerMotionLayout.jumpToState(com.android.systemui.R.id.split_constraints);
                this.mContainerMotionLayout.setMaxWidth(Integer.MAX_VALUE);
                return;
            }
            if (this.mLastDevicePosture == 2 && ((RelativeLayout) this).mContext.getResources().getConfiguration().orientation == 1) {
                this.mContainerMotionLayout.jumpToState(com.android.systemui.R.id.half_folded_single_constraints);
            } else {
                this.mContainerMotionLayout.jumpToState(com.android.systemui.R.id.single_constraints);
            }
            this.mContainerMotionLayout.setMaxWidth(getResources().getDimensionPixelSize(com.android.systemui.R.dimen.keyguard_security_width));
        }
    }

    public final void updateMargins() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        int dimensionPixelSize = ((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.num_pad_entry_row_margin_bottom);
        int dimensionPixelSize2 = ((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.num_pad_key_margin_end);
        String string = ((RelativeLayout) this).mContext.getResources().getString(com.android.systemui.R.string.num_pad_key_ratio);
        for (int i = 1; i < 5; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                View view = this.mViews[i][i2];
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
                layoutParams.dimensionRatio = string;
                if (i != 4) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = dimensionPixelSize;
                }
                if (i2 != 2) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = dimensionPixelSize2;
                }
                view.setLayoutParams(layoutParams);
            }
        }
        if (this.mIsSmallLockScreenLandscapeEnabled) {
            if (this.mAlreadyUsingSplitBouncer) {
                return;
            }
            int i3 = (this.mLastDevicePosture == 2 && ((RelativeLayout) this).mContext.getResources().getConfiguration().orientation == 1) ? com.android.systemui.R.id.half_folded_single_constraints : com.android.systemui.R.id.single_constraints;
            if (this.mContainerMotionLayout.getCurrentState() != i3) {
                this.mContainerMotionLayout.transitionToState(i3);
                return;
            }
            return;
        }
        float f = ((RelativeLayout) this).mContext.getResources().getFloat(com.android.systemui.R.dimen.half_opened_bouncer_height_ratio);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.mContainerConstraintLayout);
        if (this.mLastDevicePosture != 2) {
            f = 0.0f;
        }
        constraintSet.setGuidelinePercent(com.android.systemui.R.id.pin_pad_top_guideline, f);
        constraintSet.applyTo(this.mContainerConstraintLayout);
    }

    public KeyguardPINView(Context context) {
        this(context, null);
    }
}
