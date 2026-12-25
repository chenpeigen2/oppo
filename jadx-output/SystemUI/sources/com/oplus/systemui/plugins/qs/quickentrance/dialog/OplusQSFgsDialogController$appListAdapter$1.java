package com.oplus.systemui.plugins.qs.quickentrance.dialog;

import android.util.Log;
import com.android.systemui.plugins.qs.QSFgs;
import com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSFgsDialogController$appListAdapter$1 implements OplusQSFgsDialogController.Callback {
    public /* synthetic */ OplusQSFgsDialogController this$0;

    @Override // com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController.Callback
    public final void handleClick(QSFgs.QSRunningApp qSRunningApp) {
        OplusQSFgsDialogController oplusQSFgsDialogController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "SeparateQSFgsDialogController-->".concat("handleClick runningApp: " + qSRunningApp));
        }
        oplusQSFgsDialogController.stopPackage(qSRunningApp.getUserId(), qSRunningApp.getPackageName());
        oplusQSFgsDialogController.quickEntrance.handleFgsStopOnClick();
    }
}
