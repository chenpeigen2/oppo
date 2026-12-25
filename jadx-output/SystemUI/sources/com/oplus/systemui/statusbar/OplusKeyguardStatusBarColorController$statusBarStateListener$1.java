package com.oplus.systemui.statusbar;

import android.util.Log;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardStatusBarColorController$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusKeyguardStatusBarColorController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        super.onStateChanged(i);
        OplusKeyguardStatusBarColorController oplusKeyguardStatusBarColorController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onStateChanged ", oplusKeyguardStatusBarColorController.statusBarState, i, " -> ", "OplusKeyguardStatusBarColorController-->"));
        }
        OplusKeyguardStatusBarColorController oplusKeyguardStatusBarColorController2 = this.this$0;
        int i2 = oplusKeyguardStatusBarColorController2.statusBarState;
        if (i != i2) {
            long j = (i == 2 && i2 == 1) ? 100L : 0L;
            oplusKeyguardStatusBarColorController2.statusBarState = i;
            oplusKeyguardStatusBarColorController2.usingLightBgInShadeLock = i == 2 && KeyguardUtils.Companion.getKeyguardUtils(oplusKeyguardStatusBarColorController2.context).isUseReverseColor;
            this.this$0.updateColor(j, "onStateChanged");
        }
    }
}
