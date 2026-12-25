package com.oplus.systemui.keyguard.customize;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$kgdStateCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onPrimaryBouncerShowingChanged() {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        if (((KeyguardStateControllerImpl) oplusGLKgdBottomTipsController.keyguardStateController).mPrimaryBouncerShowing) {
            oplusGLKgdBottomTipsController.hidePermanentDisplay("bouncer");
        } else {
            OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "bouncerDone", 6);
        }
    }
}
