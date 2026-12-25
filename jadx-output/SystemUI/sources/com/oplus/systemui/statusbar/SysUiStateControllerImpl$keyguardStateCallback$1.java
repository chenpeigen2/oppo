package com.oplus.systemui.statusbar;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.seamless.FakeBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SysUiStateControllerImpl$keyguardStateCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ SysUiStateControllerImpl this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        SysUiStateControllerImpl sysUiStateControllerImpl = this.this$0;
        sysUiStateControllerImpl._isKeyguardShowing.setValue(Boolean.valueOf(sysUiStateControllerImpl.m10487isKeyguardShowing()));
        if (!sysUiStateControllerImpl.getQsExpanded() || sysUiStateControllerImpl.m10487isKeyguardShowing()) {
            return;
        }
        ((FakeBinder) sysUiStateControllerImpl.fakeBinder.get()).unbindQsFakeView(true);
        ((FakeBinder) sysUiStateControllerImpl.fakeBinder.get()).bindQsFakeView(false);
    }
}
