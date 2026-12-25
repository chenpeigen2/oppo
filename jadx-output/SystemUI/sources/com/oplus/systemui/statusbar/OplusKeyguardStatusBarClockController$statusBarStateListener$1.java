package com.oplus.systemui.statusbar;

import android.util.Log;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardStatusBarClockController$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusKeyguardStatusBarClockController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        super.onStateChanged(i);
        OplusKeyguardStatusBarClockController oplusKeyguardStatusBarClockController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onStateChanged ", oplusKeyguardStatusBarClockController.statusBarState, i, " -> ", "OplusKeyguardStatClockController-->"));
        }
        oplusKeyguardStatusBarClockController.statusBarState = i;
        if (i == 2) {
            OplusKeyguardStatusBarClockController.access$animateAppear(oplusKeyguardStatusBarClockController);
        } else {
            OplusKeyguardStatusBarClockController.access$animateDisappear(oplusKeyguardStatusBarClockController);
        }
    }
}
