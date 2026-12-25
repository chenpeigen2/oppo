package com.oplus.systemui.subdisplay.security;

import android.hardware.biometrics.BiometricSourceType;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.security.view.WrongAnimationType;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.subdisplay.SubDisplayUiController;
import com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusSubDisplayKeyguardPinBaseInputViewController extends OplusSubDisplayKeyguardInputViewController {
    public static final Companion Companion = new Companion();
    public static final String KEYGUARD_QUICK_UNLOCK = "keyguard_quick_unlock";
    public static final String TAG = "OplusSubDisplayKeyguardAbsKeyInputViewController";
    private final Lazy clickArea$delegate;
    private final EmergencyButtonController emergencyButtonController;
    private final FalsingCollector falsingCollector;
    private final Lazy keyboardWidget$delegate;
    private final OplusSubDisplayKeyguardPinBaseInputViewController$keyguardTipsCallback$1 keyguardTipsCallback;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final dagger.Lazy keyguardVerifyManagerLazy;
    private final OplusSubDisplayKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1 mKeyboardClickItemListener;
    private final dagger.Lazy oplusBiometricAuthControllerLazy;
    private final dagger.Lazy oplusKeyguardVibratorHelperLazy;
    private final SubDisplayUiController subDisplayUiController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ OplusSubDisplayKeyguardPinBaseInputViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (FaceSwitchHelper.getInstance(this.this$0.getContext()).mFaceUnlockEnable) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusSubDisplayKeyguardAbsKeyInputViewController-->clickArea startFaceChecking");
                }
                this.this$0.keyguardUpdateMonitor.requestFaceAuth("Face auth start because enter into security container");
                AutoConfigTextView tipTextView = ((OplusSubDisplayKeyguardPinBaseInputView) this.this$0.mView).getTipTextView();
                if (tipTextView != null) {
                    tipTextView.setText(SubKeyboardTipController.Companion.getInstance(this.this$0.getContext()).getDefaultTipTitle());
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController$onViewAttached$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnTouchListener {
        public /* synthetic */ OplusSubDisplayKeyguardPinBaseInputViewController this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 0) {
                return false;
            }
            this.this$0.falsingCollector.avoidGesture();
            return false;
        }
    }

    public OplusSubDisplayKeyguardPinBaseInputViewController(OplusSubDisplayKeyguardPinBaseInputView oplusSubDisplayKeyguardPinBaseInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, SubDisplayUiController subDisplayUiController, dagger.Lazy lazy4, dagger.Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusSubDisplayKeyguardPinBaseInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, subDisplayUiController, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.falsingCollector = falsingCollector;
        this.emergencyButtonController = emergencyButtonController;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.subDisplayUiController = subDisplayUiController;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
        OplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda0 oplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda0 = new OplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda0(0);
        oplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyboardWidget$delegate = LazyKt__LazyJVMKt.lazy(oplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda0);
        OplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda0 oplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda02 = new OplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda0(1);
        oplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.clickArea$delegate = LazyKt__LazyJVMKt.lazy(oplusSubDisplayKeyguardPinBaseInputViewController$$ExternalSyntheticLambda02);
        OplusSubDisplayKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1 oplusSubDisplayKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1 = new OplusSubDisplayKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1();
        oplusSubDisplayKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyboardClickItemListener = oplusSubDisplayKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1;
        OplusSubDisplayKeyguardPinBaseInputViewController$keyguardTipsCallback$1 oplusSubDisplayKeyguardPinBaseInputViewController$keyguardTipsCallback$1 = new OplusSubDisplayKeyguardPinBaseInputViewController$keyguardTipsCallback$1();
        oplusSubDisplayKeyguardPinBaseInputViewController$keyguardTipsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardTipsCallback = oplusSubDisplayKeyguardPinBaseInputViewController$keyguardTipsCallback$1;
    }

    private final View getClickArea() {
        return (View) this.clickArea$delegate.getValue();
    }

    private final SubNumericKeyboardWidget getKeyboardWidget() {
        return (SubNumericKeyboardWidget) this.keyboardWidget$delegate.getValue();
    }

    public abstract LockscreenCredential getEnteredCredential();

    public abstract String inputEntry();

    public void onDeleteClick() {
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67) {
            this.mKeyboardClickItemListener.onClickRight();
            return true;
        }
        if (i >= 7 && i <= 16) {
            this.mKeyboardClickItemListener.onClickNumber(i - 7);
            return true;
        }
        if (i < 144 || i > 153) {
            return this.mView.onKeyDown(i, keyEvent);
        }
        this.mKeyboardClickItemListener.onClickNumber(i - SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
        return true;
    }

    public void onNumberClick(int i) {
        AutoConfigTextView tipTextView = ((OplusSubDisplayKeyguardPinBaseInputView) this.mView).getTipTextView();
        if (tipTextView != null) {
            tipTextView.setVisibility(4);
        }
        SubKeyboardTipController.Companion.getInstance(getContext()).removeResetRunnable();
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputViewController, com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        super.onPasswordChecked(z, z2, z3, i, i2);
        if (z) {
            return;
        }
        OplusSubDisplayKeyguardPinBaseInputView oplusSubDisplayKeyguardPinBaseInputView = (OplusSubDisplayKeyguardPinBaseInputView) this.mView;
        OplusSubDisplayKeyguardPinBaseInputView.Companion companion = OplusSubDisplayKeyguardPinBaseInputView.Companion;
        oplusSubDisplayKeyguardPinBaseInputView.resetPasswordText(true, false, WrongAnimationType.PASSWORD);
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) {
        OplusSubDisplayKeyguardPinBaseInputView oplusSubDisplayKeyguardPinBaseInputView = (OplusSubDisplayKeyguardPinBaseInputView) this.mView;
        OplusSubDisplayKeyguardPinBaseInputView.Companion companion = OplusSubDisplayKeyguardPinBaseInputView.Companion;
        oplusSubDisplayKeyguardPinBaseInputView.resetPasswordText(false, false, WrongAnimationType.PASSWORD);
        super.onResume(i);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        super.onViewAttached();
        View clickArea = getClickArea();
        if (clickArea != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            clickArea.setOnClickListener(anonymousClass1);
        }
        SubNumericKeyboardWidget keyboardWidget = getKeyboardWidget();
        if (keyboardWidget != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            keyboardWidget.setOnTouchListener(anonymousClass2);
        }
        SubNumericKeyboardWidget keyboardWidget2 = getKeyboardWidget();
        if (keyboardWidget2 != null) {
            keyboardWidget2.setOnClickItemListener(this.mKeyboardClickItemListener);
        }
        SubKeyboardTipController.Companion.getInstance(getContext()).addCallback(this.keyguardTipsCallback);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewDetached() {
        super.onViewDetached();
        View clickArea = getClickArea();
        if (clickArea != null) {
            clickArea.setOnClickListener(null);
        }
        SubKeyboardTipController.Companion.getInstance(getContext()).removeCallback(this.keyguardTipsCallback);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void resetPasswordForBiometricFail(BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FACE) {
            ((OplusSubDisplayKeyguardPinBaseInputView) this.mView).resetPasswordText(true, false, WrongAnimationType.FACE);
        }
    }

    public abstract void updateInputWidget(boolean z);

    public final void verifyPasswordAndUnlock() {
        if (getDismissing()) {
            return;
        }
        OplusSubDisplayKeyguardInputView oplusSubDisplayKeyguardInputView = (OplusSubDisplayKeyguardInputView) this.mView;
        int i = OplusSubDisplayKeyguardInputView.$r8$clinit;
        oplusSubDisplayKeyguardInputView.setPasswordEntryEnabled(false, false);
        getChecker().checkPassword(getLockPatternUtils(), getEnteredCredential(), getContext(), this);
    }
}
