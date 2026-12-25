package com.oplus.systemui.keyguard.customize;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$stateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        if (i == 1) {
            OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "stateKgd", 6);
        } else {
            oplusGLKgdBottomTipsController.hidePermanentDisplay("stateNotKgd");
        }
    }
}
