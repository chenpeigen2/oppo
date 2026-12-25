package com.android.keyguard;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.hardware.input.InputManager;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.domain.interactor.KeyguardKeyboardInteractor;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.wrapper.LockPatternCheckerWrapper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KeyguardPinBasedInputViewController extends KeyguardAbsKeyInputViewController implements InputManager.InputDeviceListener {
    public final KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 mActionButtonTouchListener;
    public final FalsingCollector mFalsingCollector;
    public final KeyguardKeyboardInteractor mKeyguardKeyboardInteractor;
    public final KeyguardPinBasedInputViewController$$ExternalSyntheticLambda6 mOnKeyListener;
    public final PasswordTextView mPasswordEntry;

    public KeyguardPinBasedInputViewController(KeyguardPinBasedInputView keyguardPinBasedInputView, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityModel.SecurityMode securityMode, LockPatternUtils lockPatternUtils, KeyguardSecurityCallback keyguardSecurityCallback, KeyguardMessageAreaController.Factory factory, LatencyTracker latencyTracker, EmergencyButtonController emergencyButtonController, FalsingCollector falsingCollector, SelectedUserInteractor selectedUserInteractor, KeyguardKeyboardInteractor keyguardKeyboardInteractor, BouncerHapticPlayer bouncerHapticPlayer, UserActivityNotifier userActivityNotifier, LockPatternCheckerWrapper lockPatternCheckerWrapper, Optional optional) {
        super(keyguardPinBasedInputView, keyguardUpdateMonitor, securityMode, lockPatternUtils, keyguardSecurityCallback, factory, latencyTracker, falsingCollector, emergencyButtonController, selectedUserInteractor, bouncerHapticPlayer, userActivityNotifier, lockPatternCheckerWrapper, optional);
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda6 keyguardPinBasedInputViewController$$ExternalSyntheticLambda6 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda6();
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnKeyListener = keyguardPinBasedInputViewController$$ExternalSyntheticLambda6;
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 keyguardPinBasedInputViewController$$ExternalSyntheticLambda0 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0(1);
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mActionButtonTouchListener = keyguardPinBasedInputViewController$$ExternalSyntheticLambda0;
        this.mFalsingCollector = falsingCollector;
        this.mKeyguardKeyboardInteractor = keyguardKeyboardInteractor;
        this.mPasswordEntry = (PasswordTextView) keyguardPinBasedInputView.findViewById(keyguardPinBasedInputView.getPasswordTextViewId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyboardBasedFocusOutline(boolean z) throws Resources.NotFoundException {
        Drawable background = this.mPasswordEntry.getBackground();
        if (background instanceof StateListDrawable) {
            Drawable stateDrawable = ((StateListDrawable) background).getStateDrawable(0);
            if (stateDrawable instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) stateDrawable;
                int color = getResources().getColor(R.color.bouncer_password_focus_color);
                if (z) {
                    gradientDrawable.setStroke((int) TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics()), color);
                } else {
                    gradientDrawable.setStroke(0, color);
                }
            }
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return R.string.keyguard_enter_your_pin;
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void onResume(int i) {
        this.mResumed = true;
        this.mPasswordEntry.clearFocus();
        this.mPasswordEntry.requestFocus();
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        super.onViewAttached();
        int i = 1;
        boolean z = !this.mLockPatternUtils.isPinEnhancedPrivacyEnabled(this.mSelectedUserInteractor.getSelectedUserId());
        this.mPasswordEntry.setShowPassword(z);
        int i2 = 0;
        for (NumPadKey numPadKey : ((KeyguardPinBasedInputView) this.mView).getButtons()) {
            KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 keyguardPinBasedInputViewController$$ExternalSyntheticLambda0 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0(i2);
            keyguardPinBasedInputViewController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            numPadKey.setOnTouchListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda0);
            numPadKey.setAnimationEnabled(z);
            numPadKey.setBouncerHapticHelper(this.mBouncerHapticPlayer);
        }
        this.mPasswordEntry.setOnKeyListener(this.mOnKeyListener);
        PasswordTextView passwordTextView = this.mPasswordEntry;
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda1 keyguardPinBasedInputViewController$$ExternalSyntheticLambda1 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda1();
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        passwordTextView.setUserActivityListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda1);
        View viewFindViewById = ((KeyguardPinBasedInputView) this.mView).findViewById(R.id.delete_button);
        viewFindViewById.setOnTouchListener(this.mActionButtonTouchListener);
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda2 keyguardPinBasedInputViewController$$ExternalSyntheticLambda2 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda2(i2);
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnClickListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda2);
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3 keyguardPinBasedInputViewController$$ExternalSyntheticLambda3 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3();
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnLongClickListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda3);
        View viewFindViewById2 = ((KeyguardPinBasedInputView) this.mView).findViewById(R.id.key_enter);
        if (viewFindViewById2 != null) {
            KeyguardPinBasedInputViewController$$ExternalSyntheticLambda2 keyguardPinBasedInputViewController$$ExternalSyntheticLambda22 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda2(i);
            keyguardPinBasedInputViewController$$ExternalSyntheticLambda22.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById2.setOnClickListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda22);
        }
        PasswordTextView passwordTextView2 = this.mPasswordEntry;
        Flow flowIsAnyKeyboardConnected = this.mKeyguardKeyboardInteractor.isAnyKeyboardConnected();
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda5 keyguardPinBasedInputViewController$$ExternalSyntheticLambda5 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda5();
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(passwordTextView2, flowIsAnyKeyboardConnected, keyguardPinBasedInputViewController$$ExternalSyntheticLambda5);
        ViewGroup.LayoutParams layoutParams = this.mPasswordEntry.getLayoutParams();
        layoutParams.width = (int) getResources().getDimension(R.dimen.keyguard_pin_field_width);
        layoutParams.height = (int) getResources().getDimension(R.dimen.keyguard_pin_field_height);
        this.mPasswordEntry.sendAccessibilityEvent(8);
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewDetached() {
        for (NumPadKey numPadKey : ((KeyguardPinBasedInputView) this.mView).getButtons()) {
            numPadKey.setOnTouchListener(null);
            numPadKey.setBouncerHapticHelper(null);
        }
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public void resetState$1() {
        this.mMessageAreaController.setMessage(getInitialMessageResId());
        ((KeyguardPinBasedInputView) this.mView).setPasswordEntryEnabled(true);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void startErrorAnimation() {
        KeyguardPinBasedInputView keyguardPinBasedInputView = (KeyguardPinBasedInputView) this.mView;
        keyguardPinBasedInputView.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 1; i <= 9; i++) {
            arrayList2.add(keyguardPinBasedInputView.mButtons[i]);
        }
        arrayList2.add(keyguardPinBasedInputView.mDeleteButton);
        arrayList2.add(keyguardPinBasedInputView.mButtons[0]);
        arrayList2.add(keyguardPinBasedInputView.mOkButton);
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            View view = (View) arrayList2.get(i3);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setStartDelay(i2);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.8f);
            Interpolator interpolator = Interpolators.STANDARD;
            valueAnimatorOfFloat.setInterpolator(interpolator);
            KeyguardPinBasedInputView$$ExternalSyntheticLambda0 keyguardPinBasedInputView$$ExternalSyntheticLambda0 = new KeyguardPinBasedInputView$$ExternalSyntheticLambda0(0);
            keyguardPinBasedInputView$$ExternalSyntheticLambda0.f$0 = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(keyguardPinBasedInputView$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.setDuration(50L);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
            valueAnimatorOfFloat2.setInterpolator(interpolator);
            KeyguardPinBasedInputView$$ExternalSyntheticLambda0 keyguardPinBasedInputView$$ExternalSyntheticLambda02 = new KeyguardPinBasedInputView$$ExternalSyntheticLambda0(1);
            keyguardPinBasedInputView$$ExternalSyntheticLambda02.f$0 = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(keyguardPinBasedInputView$$ExternalSyntheticLambda02);
            valueAnimatorOfFloat2.setDuration(617L);
            animatorSet2.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            arrayList.add(animatorSet2);
            i2 += 33;
        }
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }
}
