package com.oplus.systemui.keyguard.presentation.controller;

import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.ViewMediatorCallback;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.presentation.view.PresentationFixedPinSixView;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationFixedPinSixViewController extends PresentationFixedPinViewController {
    public PresentationFixedPinSixViewController(PresentationFixedPinSixView presentationFixedPinSixView, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, ViewMediatorCallback viewMediatorCallback, KeyguardMessageAreaController.Factory factory, OplusExtPromptController oplusExtPromptController, PresentationLockIconView presentationLockIconView) {
        super(presentationFixedPinSixView, presentationSecurityMode, lazy, lazy2, keyguardUpdateMonitor, lockPatternUtils, viewMediatorCallback, factory, oplusExtPromptController, presentationLockIconView);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationFixedPinViewController
    public int getMaxEntryLength() {
        return 6;
    }
}
