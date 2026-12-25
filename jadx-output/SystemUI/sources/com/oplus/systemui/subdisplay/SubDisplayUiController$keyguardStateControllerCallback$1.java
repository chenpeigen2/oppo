package com.oplus.systemui.subdisplay;

import android.os.Bundle;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayUiController$keyguardStateControllerCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ SubDisplayUiController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onUnlockedChanged() {
        SubDisplayUiController subDisplayUiController = this.this$0;
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) subDisplayUiController.keyguardStateControllerLazy.get())).mSecure;
        if (subDisplayUiController.secure != z) {
            subDisplayUiController.secure = z;
            Bundle bundle = new Bundle();
            bundle.putBoolean("secure_state", z);
            subDisplayUiController.sendMessage(5, bundle, false);
        }
    }
}
