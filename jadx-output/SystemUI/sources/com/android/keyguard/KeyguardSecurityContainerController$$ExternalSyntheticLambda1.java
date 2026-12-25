package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.util.settings.GlobalSettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda1 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardSecurityContainerController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardSecurityContainerController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        GlobalSettings globalSettings;
        FalsingManager falsingManager;
        UserSwitcherController userSwitcherController;
        GlobalSettings globalSettings2;
        FalsingManager falsingManager2;
        UserSwitcherController userSwitcherController2;
        switch (this.$r8$classId) {
            case 0:
                KeyguardSecurityContainerController keyguardSecurityContainerController = this.f$0;
                KeyguardBouncerViewBinder.AnonymousClass2.AnonymousClass1.C01412.AnonymousClass4.C01421 c01421 = (KeyguardBouncerViewBinder.AnonymousClass2.AnonymousClass1.C01412.AnonymousClass4.C01421) this.f$1;
                KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
                KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = (KeyguardSecurityViewFlipper) keyguardSecurityContainer.findViewById(R.id.view_flipper);
                keyguardSecurityContainer.mSecurityViewFlipper = keyguardSecurityViewFlipper;
                if (keyguardSecurityViewFlipper != null && (globalSettings = keyguardSecurityContainer.mGlobalSettings) != null && (falsingManager = keyguardSecurityContainer.mFalsingManager) != null && (userSwitcherController = keyguardSecurityContainer.mUserSwitcherController) != null) {
                    keyguardSecurityContainer.mViewMode.init(keyguardSecurityContainer, globalSettings, keyguardSecurityViewFlipper, falsingManager, userSwitcherController, keyguardSecurityContainer.mFalsingA11yDelegate, keyguardSecurityContainer.mBouncerInteractor);
                }
                c01421.onViewInflated(keyguardInputViewController);
                break;
            case 1:
                KeyguardSecurityContainerController keyguardSecurityContainerController2 = this.f$0;
                KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 = (KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1) this.f$1;
                KeyguardSecurityContainer keyguardSecurityContainer2 = (KeyguardSecurityContainer) keyguardSecurityContainerController2.mView;
                KeyguardSecurityViewFlipper keyguardSecurityViewFlipper2 = (KeyguardSecurityViewFlipper) keyguardSecurityContainer2.findViewById(R.id.view_flipper);
                keyguardSecurityContainer2.mSecurityViewFlipper = keyguardSecurityViewFlipper2;
                if (keyguardSecurityViewFlipper2 != null && (globalSettings2 = keyguardSecurityContainer2.mGlobalSettings) != null && (falsingManager2 = keyguardSecurityContainer2.mFalsingManager) != null && (userSwitcherController2 = keyguardSecurityContainer2.mUserSwitcherController) != null) {
                    keyguardSecurityContainer2.mViewMode.init(keyguardSecurityContainer2, globalSettings2, keyguardSecurityViewFlipper2, falsingManager2, userSwitcherController2, keyguardSecurityContainer2.mFalsingA11yDelegate, keyguardSecurityContainer2.mBouncerInteractor);
                }
                keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.onViewInflated(keyguardInputViewController);
                break;
            default:
                KeyguardSecurityContainerController keyguardSecurityContainerController3 = this.f$0;
                KeyguardSecurityModel.SecurityMode securityMode = (KeyguardSecurityModel.SecurityMode) this.f$1;
                KeyguardSecurityContainerController.AnonymousClass3 anonymousClass3 = keyguardSecurityContainerController3.mKeyguardSecurityCallback;
                keyguardInputViewController.onResume(2);
                KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController = keyguardSecurityContainerController3.mSecurityViewFlipperController;
                int iIndexOfChild = ((KeyguardSecurityViewFlipper) keyguardSecurityViewFlipperController.mView).indexOfChild(keyguardInputViewController.mView);
                if (iIndexOfChild != -1) {
                    ((KeyguardSecurityViewFlipper) keyguardSecurityViewFlipperController.mView).setDisplayedChild(iIndexOfChild);
                }
                keyguardSecurityContainerController3.configureMode();
                ((KeyguardViewMediator.AnonymousClass5) anonymousClass3.this$0.mViewMediatorCallback).setNeedsInput(keyguardInputViewController.needsInput());
                keyguardSecurityContainerController3.mExt.updateSecurityMode(securityMode, anonymousClass3);
                break;
        }
    }
}
