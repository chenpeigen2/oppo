package com.oplus.systemui.keyguard;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardTipsViewController$keyguardStateControllerCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ OplusKeyguardTipsViewController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onPrimaryBouncerShowingChanged() {
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) oplusKeyguardTipsViewController.keyguardStateController.get())).mPrimaryBouncerShowing) {
            oplusKeyguardTipsViewController.hideTips("isPrimaryBouncerShowing");
        } else {
            oplusKeyguardTipsViewController.showTips("bouncerIsNotShowing", true);
        }
    }
}
