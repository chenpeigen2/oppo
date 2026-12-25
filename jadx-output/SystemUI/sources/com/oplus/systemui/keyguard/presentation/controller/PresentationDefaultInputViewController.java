package com.oplus.systemui.keyguard.presentation.controller;

import android.text.method.ScrollingMovementMethod;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.ViewMediatorCallback;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.OplusBouncerKeyguardMessageArea;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.presentation.view.PresentationDefaultInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationDefaultInputViewController extends PresentationInputViewController {
    public PresentationDefaultInputViewController(PresentationDefaultInputView presentationDefaultInputView, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, ViewMediatorCallback viewMediatorCallback, KeyguardMessageAreaController.Factory factory, OplusExtPromptController oplusExtPromptController, PresentationLockIconView presentationLockIconView) {
        super(presentationDefaultInputView, presentationSecurityMode, lazy, lazy2, keyguardUpdateMonitor, lockPatternUtils, viewMediatorCallback, factory, oplusExtPromptController, presentationLockIconView);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public LockscreenCredential getEnteredCredential() {
        throw new UnsupportedOperationException("not implemented");
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public int getInitialMessageResId() {
        return R.string.keyguard_unlock_with_phone;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onInit() {
        KgdLogUtil.i(PresentationInputViewController.TAG, "PresentationDefaultInputViewController: onInit");
        OplusBouncerKeyguardMessageArea bouncerKeyguardMessageArea = getBouncerKeyguardMessageArea();
        bouncerKeyguardMessageArea.setMovementMethod(ScrollingMovementMethod.getInstance());
        setMessageAreaController(getMessageAreaControllerFactory().create(bouncerKeyguardMessageArea));
        KeyguardMessageAreaController messageAreaController = getMessageAreaController();
        if (messageAreaController != null) {
            messageAreaController.init();
        }
        KeyguardMessageAreaController messageAreaController2 = getMessageAreaController();
        if (messageAreaController2 != null) {
            messageAreaController2.setIsVisible(true);
        }
        displayDefaultSecurityMessage(false);
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        throw new UnsupportedOperationException("not implemented");
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public final void resetState$1() {
        throw new UnsupportedOperationException("not implemented");
    }
}
