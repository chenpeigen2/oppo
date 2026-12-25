package com.android.keyguard;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardInputView;
import com.android.settingslib.animation.AppearAnimationUtils;
import com.android.settingslib.animation.DisappearAnimationUtils;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import java.lang.invoke.VarHandle;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardPinViewController extends KeyguardPinBasedInputViewController {
    public NumPadButton mBackspaceKey;
    public boolean mDisabledAutoConfirmation;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public LockPatternUtils mLockPatternUtils;
    public View mOkButton;
    public long mPinLength;
    public KeyguardPinViewController$$ExternalSyntheticLambda0 mPostureCallback;
    public DevicePostureController mPostureController;
    public UiEventLogger mUiEventLogger;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    final class PinBouncerUiEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ PinBouncerUiEvent[] $VALUES;
        public static final PinBouncerUiEvent ATTEMPT_UNLOCK_WITH_AUTO_CONFIRM_FEATURE;
        private final int mId = 1547;

        static {
            PinBouncerUiEvent pinBouncerUiEvent = new PinBouncerUiEvent();
            ATTEMPT_UNLOCK_WITH_AUTO_CONFIRM_FEATURE = pinBouncerUiEvent;
            $VALUES = new PinBouncerUiEvent[]{pinBouncerUiEvent};
        }

        public static PinBouncerUiEvent valueOf(String str) {
            return (PinBouncerUiEvent) Enum.valueOf(PinBouncerUiEvent.class, str);
        }

        public static PinBouncerUiEvent[] values() {
            return (PinBouncerUiEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void handleAttemptLockout(Duration duration) {
        super.handleAttemptLockout(duration);
        updateAutoConfirmationState();
    }

    public final boolean isAutoPinConfirmEnabledInSettings() {
        return this.mLockPatternUtils.isAutoPinConfirmEnabled(this.mSelectedUserInteractor.getSelectedUserId()) && this.mPinLength != -1;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void onUserInput() {
        super.onUserInput();
        if (isAutoPinConfirmEnabledInSettings()) {
            updateAutoConfirmationState();
            if (this.mPasswordEntry.getText().length() == this.mPinLength && this.mOkButton.getVisibility() == 4) {
                this.mUiEventLogger.log(PinBouncerUiEvent.ATTEMPT_UNLOCK_WITH_AUTO_CONFIRM_FEATURE);
                verifyPasswordAndUnlock();
            }
        }
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onViewAttached();
        View viewFindViewById = ((KeyguardPINView) this.mView).findViewById(R.id.cancel_button);
        if (viewFindViewById != null) {
            KeyguardPinViewController$$ExternalSyntheticLambda1 keyguardPinViewController$$ExternalSyntheticLambda1 = new KeyguardPinViewController$$ExternalSyntheticLambda1();
            keyguardPinViewController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById.setOnClickListener(keyguardPinViewController$$ExternalSyntheticLambda1);
        }
        PasswordTextView passwordTextView = this.mPasswordEntry;
        KeyguardPinViewController$$ExternalSyntheticLambda2 keyguardPinViewController$$ExternalSyntheticLambda2 = new KeyguardPinViewController$$ExternalSyntheticLambda2();
        keyguardPinViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        passwordTextView.setUserActivityListener(keyguardPinViewController$$ExternalSyntheticLambda2);
        ((KeyguardPINView) this.mView).onDevicePostureChanged(this.mPostureController.getDevicePosture());
        ((DevicePostureControllerImpl) this.mPostureController).addCallback(this.mPostureCallback);
        this.mPasswordEntry.setUsePinShapes(true);
        updateAutoConfirmationState();
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        ((DevicePostureControllerImpl) this.mPostureController).removeCallback(this.mPostureCallback);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final boolean startDisappearAnimation(Runnable runnable) {
        KeyguardPINView keyguardPINView = (KeyguardPINView) this.mView;
        boolean z = this.mKeyguardUpdateMonitor.mNeedsSlowUnlockTransition;
        if (keyguardPINView.mAppearAnimator.isRunning()) {
            keyguardPINView.mAppearAnimator.cancel();
        }
        keyguardPINView.setTranslationY(0.0f);
        DisappearAnimationUtils disappearAnimationUtils = z ? keyguardPINView.mDisappearAnimationUtilsLocked : keyguardPINView.mDisappearAnimationUtils;
        float f = keyguardPINView.mDisappearYTranslation;
        Interpolator interpolator = keyguardPINView.mDisappearAnimationUtils.getInterpolator();
        KeyguardPINView$$ExternalSyntheticLambda0 keyguardPINView$$ExternalSyntheticLambda0 = new KeyguardPINView$$ExternalSyntheticLambda0();
        keyguardPINView$$ExternalSyntheticLambda0.f$0 = runnable;
        VarHandle.storeStoreFence();
        KeyguardInputView.AnonymousClass1 anonymousClass1 = new KeyguardInputView.AnonymousClass1(22);
        disappearAnimationUtils.getClass();
        AppearAnimationUtils.createAnimation(keyguardPINView, 0L, 200L, f, false, interpolator, keyguardPINView$$ExternalSyntheticLambda0, anonymousClass1);
        return true;
    }

    public final void updateAutoConfirmationState() {
        this.mDisabledAutoConfirmation = this.mLockPatternUtils.getCurrentFailedPasswordAttempts(this.mSelectedUserInteractor.getSelectedUserId()) >= 5;
        if (!isAutoPinConfirmEnabledInSettings() || this.mDisabledAutoConfirmation) {
            this.mOkButton.setVisibility(0);
        } else {
            this.mOkButton.setVisibility(4);
        }
        boolean zIsAutoPinConfirmEnabledInSettings = isAutoPinConfirmEnabledInSettings();
        this.mBackspaceKey.setTransparentMode(zIsAutoPinConfirmEnabledInSettings && !this.mDisabledAutoConfirmation);
        if (zIsAutoPinConfirmEnabledInSettings) {
            if (this.mPasswordEntry.getText().length() > 0 || this.mDisabledAutoConfirmation) {
                this.mBackspaceKey.setVisibility(0);
            } else {
                this.mBackspaceKey.setVisibility(4);
            }
        }
        this.mPasswordEntry.setIsPinHinting(isAutoPinConfirmEnabledInSettings() && this.mPinLength == 6 && !this.mDisabledAutoConfirmation);
    }
}
