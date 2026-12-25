package com.oplus.systemui.subdisplay.security;

import android.util.Log;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubKeyboardTipController$mResetTipTitle$1 implements Runnable {
    public /* synthetic */ SubKeyboardTipController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "SubKeyboardTipController-->mResetTipTitle");
        }
        SubKeyboardTipController subKeyboardTipController = this.this$0;
        subKeyboardTipController.mTipsTitle = subKeyboardTipController.getDefaultTipTitle();
        SubKeyboardTipController subKeyboardTipController2 = this.this$0;
        subKeyboardTipController2.notifyTipsUpdateInner(subKeyboardTipController2.mTipsTitle);
        ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).setShowFamilyOpenTip(false);
    }
}
