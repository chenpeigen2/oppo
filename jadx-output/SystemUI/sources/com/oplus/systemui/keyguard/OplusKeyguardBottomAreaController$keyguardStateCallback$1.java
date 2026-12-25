package com.oplus.systemui.keyguard;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardBottomAreaController$keyguardStateCallback$1 implements OplusKeyguardStateControllerEx.Callback, KeyguardStateController.Callback {
    public /* synthetic */ OplusKeyguardBottomAreaController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.this$0;
        if (((KeyguardStateController) oplusKeyguardBottomAreaController.keyguardStateController.get()).isVisible()) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().addVisibilityListener(oplusKeyguardBottomAreaController.mFpVisibilityListener);
        } else {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().removeVisibilityListener(oplusKeyguardBottomAreaController.mFpVisibilityListener);
        }
    }
}
