package com.oplus.systemui.common;

import android.util.Log;
import android.view.View;
import com.android.systemui.plugins.statusbar.SysUiStateController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusHdrUIController$sysUiStateListener$1 implements SysUiStateController.ISysUiStateListener {
    public /* synthetic */ OplusHdrUIController this$0;

    @Override // com.android.systemui.plugins.statusbar.SysUiStateController.ISysUiStateListener
    public final void onPanelExpandedChanged(boolean z, View view) {
        Boolean bool;
        boolean z2 = this.this$0.isPanelExpanded;
        this.this$0.isPanelExpanded = z;
        if (!z2 || z || (bool = this.this$0.pendingHdrEnabled) == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.this$0.pendingHdrEnabled = null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusHdrUIController-->".concat("deliver pending HDR state " + zBooleanValue + " after panel collapsed"));
        }
        this.this$0.notifyHdrEffectChangedCallbacks(zBooleanValue);
    }
}
