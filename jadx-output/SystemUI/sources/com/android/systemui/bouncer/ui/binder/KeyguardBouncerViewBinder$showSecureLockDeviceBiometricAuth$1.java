package com.android.systemui.bouncer.ui.binder;

import com.android.keyguard.KeyguardInputView;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.ui.BouncerMessageView;
import com.android.systemui.log.BouncerLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public /* synthetic */ BouncerLogger $bouncerLogger;
    public /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
    public /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
        keyguardSecurityContainerController.getClass();
        keyguardSecurityContainerController.showPrimarySecurityScreen(false);
        keyguardSecurityContainerController.setInitialMessage();
        keyguardSecurityContainerController.appear();
        keyguardSecurityContainerController.onResume(1);
        BouncerLogger bouncerLogger = this.$bouncerLogger;
        bouncerLogger.bindingBouncerMessageView();
        BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
        KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
        BouncerMessageView bouncerMessageView = (BouncerMessageView) ((KeyguardInputView) keyguardInputViewController.mView).getBouncerMessageView();
        if (bouncerMessageView != null) {
            BouncerMessageViewBinder.bind(bouncerMessageView, bouncerMessageInteractor, factory, bouncerLogger);
        }
    }
}
