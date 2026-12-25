package com.oplus.systemui.plugins.qs.quickentrance.dialog;

import android.util.Log;
import android.view.View;
import com.android.systemui.plugins.qs.QSFgs;
import com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSFgsListAdapter$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusQSFgsDialogController.Callback $call;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        QSFgs.QSRunningApp qSRunningApp = tag instanceof QSFgs.QSRunningApp ? (QSFgs.QSRunningApp) tag : null;
        if (qSRunningApp != null) {
            OplusQSFgsDialogController.Callback callback = this.$call;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "SeparateQSFgsListAdapter-->".concat("handleClick it: " + qSRunningApp));
            }
            ((OplusQSFgsDialogController$appListAdapter$1) callback).handleClick(qSRunningApp);
        }
    }
}
