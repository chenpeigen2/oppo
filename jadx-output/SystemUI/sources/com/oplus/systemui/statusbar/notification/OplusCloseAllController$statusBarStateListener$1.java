package com.oplus.systemui.statusbar.notification;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.systemui.statusbar.notification.view.OplusCloseAllButton;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCloseAllController$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusCloseAllController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        OplusCloseAllController oplusCloseAllController = this.this$0;
        if (i == 2) {
            OplusCloseAllButton oplusCloseAllButton = oplusCloseAllController.oplusCloseAllButton;
            if (oplusCloseAllButton != null) {
                oplusCloseAllButton.setAlpha(1.0f);
            }
            OplusCloseAllButton oplusCloseAllButton2 = oplusCloseAllController.oplusCloseAllButton;
            if (oplusCloseAllButton2 != null) {
                oplusCloseAllButton2.setVisibility(0);
            }
        } else {
            OplusCloseAllButton oplusCloseAllButton3 = oplusCloseAllController.oplusCloseAllButton;
            if (oplusCloseAllButton3 != null) {
                oplusCloseAllButton3.setVisibility(4);
            }
        }
        if (ScrimUtil.isBPAnimLevel(false) && i == 2) {
            OplusCloseAllController.updatePlatformBlurDrawable$default(oplusCloseAllController);
        }
    }
}
