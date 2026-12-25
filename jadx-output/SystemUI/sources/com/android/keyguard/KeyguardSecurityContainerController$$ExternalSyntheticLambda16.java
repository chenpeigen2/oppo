package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.R;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.util.settings.GlobalSettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda16 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public /* synthetic */ KeyguardSecurityContainerController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ KeyguardSecurityModel.SecurityMode f$2;
    public /* synthetic */ KeyguardSecurityViewFlipperController.OnViewInflatedCallback f$3;

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        GlobalSettings globalSettings;
        FalsingManager falsingManager;
        UserSwitcherController userSwitcherController;
        KeyguardSecurityContainerController keyguardSecurityContainerController = this.f$0;
        boolean z = this.f$1;
        KeyguardSecurityModel.SecurityMode securityMode = this.f$2;
        KeyguardSecurityViewFlipperController.OnViewInflatedCallback onViewInflatedCallback = this.f$3;
        OplusKeyguardSecurityContainerControllerEx oplusKeyguardSecurityContainerControllerEx = keyguardSecurityContainerController.mExt;
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = (KeyguardSecurityViewFlipper) keyguardSecurityContainer.findViewById(R.id.view_flipper);
        keyguardSecurityContainer.mSecurityViewFlipper = keyguardSecurityViewFlipper;
        if (keyguardSecurityViewFlipper != null && (globalSettings = keyguardSecurityContainer.mGlobalSettings) != null && (falsingManager = keyguardSecurityContainer.mFalsingManager) != null && (userSwitcherController = keyguardSecurityContainer.mUserSwitcherController) != null) {
            keyguardSecurityContainer.mViewMode.init(keyguardSecurityContainer, globalSettings, keyguardSecurityViewFlipper, falsingManager, userSwitcherController, keyguardSecurityContainer.mFalsingA11yDelegate, keyguardSecurityContainer.mBouncerInteractor);
        }
        if (z || keyguardSecurityContainerController.mSecurityModeChangedButOnPause) {
            oplusKeyguardSecurityContainerControllerEx.updateSecurityMode(securityMode, keyguardSecurityContainerController.mKeyguardSecurityCallback);
            keyguardSecurityContainerController.mSecurityModeChangedButOnPause = false;
        }
        oplusKeyguardSecurityContainerControllerEx.updateSecurityContainerViewAndClick((KeyguardSecurityContainer) keyguardSecurityContainerController.mView);
        onViewInflatedCallback.onViewInflated(keyguardInputViewController);
    }
}
