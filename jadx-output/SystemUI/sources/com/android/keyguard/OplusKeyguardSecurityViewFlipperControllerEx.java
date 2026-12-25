package com.android.keyguard;

import android.content.res.Resources;
import android.view.inputmethod.InputMethodManager;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.oplusos.systemui.common.BaseBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusKeyguardSecurityViewFlipperControllerEx implements BaseBinder {
    private KeyguardSecurityViewFlipperController base;

    public void bind(KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController) {
        setBase((Object) keyguardSecurityViewFlipperController);
    }

    public void clear() {
    }

    public KeyguardInputViewController createKeyguardInputViewController(KeyguardInputView keyguardInputView, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityModel.SecurityMode securityMode, LockPatternUtils lockPatternUtils, KeyguardSecurityCallback keyguardSecurityCallback, InputMethodManager inputMethodManager, DelayableExecutor delayableExecutor, Resources resources, FalsingCollector falsingCollector, KeyguardViewController keyguardViewController, EmergencyButtonController.Factory factory, KeyguardMessageAreaController.Factory factory2, KeyguardInputViewController.Factory factory3, FeatureFlags featureFlags) {
        return null;
    }

    public boolean getOrAsyncInflateSecurityView(KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, KeyguardSecurityViewFlipperController.OnViewInflatedCallback onViewInflatedCallback) {
        return false;
    }

    public AsyncLayoutInflater makeNewAsyncLayoutInflater() {
        return null;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    public KeyguardSecurityViewFlipperController getBase() {
        return this.base;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    public void setBase(KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController) {
        this.base = keyguardSecurityViewFlipperController;
    }
}
