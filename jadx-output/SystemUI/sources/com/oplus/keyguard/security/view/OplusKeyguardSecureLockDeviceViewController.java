package com.oplus.keyguard.security.view;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusKeyguardSecureLockDeviceViewController extends OplusKeyguardInputViewController implements OplusLockPatternChecker.OnCheckCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardSecureLockDeviceViewController";
    private final EmergencyButtonController.EmergencyButtonCallback emergencyButtonCallback;
    private final EmergencyButtonController emergencyButtonController;
    private final FalsingCollector falsingCollector;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    private final LockPatternUtils lockPatternUtils;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final Lazy oplusKeyguardVibratorHelperLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKeyguardSecureLockDeviceViewController(OplusKeyguardSecureLockDeviceView oplusKeyguardSecureLockDeviceView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardSecureLockDeviceView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.falsingCollector = falsingCollector;
        this.emergencyButtonController = emergencyButtonController;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
        OplusKeyguardSecureLockDeviceViewController$emergencyButtonCallback$1 oplusKeyguardSecureLockDeviceViewController$emergencyButtonCallback$1 = new OplusKeyguardSecureLockDeviceViewController$emergencyButtonCallback$1();
        oplusKeyguardSecureLockDeviceViewController$emergencyButtonCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.emergencyButtonCallback = oplusKeyguardSecureLockDeviceViewController$emergencyButtonCallback$1;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return R.string.oplus_secure_lock_device;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public KeyguardSecurityCallback getKeyguardSecurityCallback() {
        return super.getKeyguardSecurityCallback();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((OplusKeyguardSecureLockDeviceView) this.mView).getSwitchable();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void handleAttemptLockout(int i, Duration duration, boolean z, boolean z2) {
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() throws Resources.NotFoundException {
        super.onPause();
        KgdLogUtil.i(TAG, "clearFocus");
        this.mView.setFocusable(false);
        this.mView.setFocusableInTouchMode(false);
        ((ViewGroup) this.mView).clearFocus();
        displayDefaultSecurityMessage(false);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) {
        this.mPaused = false;
        requestFocus$2();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        this.emergencyButtonController.setEmergencyButtonCallback(this.emergencyButtonCallback);
        requestFocus$2();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        KgdLogUtil.i(TAG, "onViewDetached");
        this.emergencyButtonController.setEmergencyButtonCallback(null);
        KgdLogUtil.i(TAG, "clearFocus");
        this.mView.setFocusable(false);
        this.mView.setFocusableInTouchMode(false);
        ((ViewGroup) this.mView).clearFocus();
    }

    public final void requestFocus$2() {
        KgdLogUtil.i(TAG, "requestFocus");
        if (this.mView.isEnabled() && this.mView.isShown()) {
            this.mView.setFocusable(true);
            this.mView.setFocusableInTouchMode(true);
            this.mView.requestFocus();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void resetPasswordForBiometricFail(BiometricSourceType biometricSourceType) {
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public final void showSecureLockDeviceFailedMessage(int i) {
        TextView tipsView = ((OplusKeyguardSecureLockDeviceView) this.mView).getTipsView();
        if (tipsView != null) {
            tipsView.setText(getContext().getResources().getString(i));
        }
    }
}
