package com.oplus.systemui.common.dialog;

import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSDetailDialogProvider$beginClosingCallback$1 implements QSFragmentHelper.BeginClosingCallback {
    public /* synthetic */ OplusQSDetailDialogProvider this$0;

    @Override // com.oplus.systemui.qs.helper.QSFragmentHelper.BeginClosingCallback
    public final void onClosingBegin() {
        OplusQSDetailDialogProvider oplusQSDetailDialogProvider = this.this$0;
        OplusThemeSystemUiDialog innerDialog = oplusQSDetailDialogProvider.getInnerDialog();
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSDetailDialogProvider", "[beginClosingCallback] : isShowing=" + (innerDialog != null ? Boolean.valueOf(innerDialog.isShowing()) : null), null, 8);
        OplusThemeSystemUiDialog innerDialog2 = oplusQSDetailDialogProvider.getInnerDialog();
        if (innerDialog2 == null || !innerDialog2.isShowing()) {
            return;
        }
        oplusQSDetailDialogProvider.destroy(true);
    }

    @Override // com.oplus.systemui.qs.helper.QSFragmentHelper.BeginClosingCallback
    public final void onClosingEnd() {
        OplusThemeSystemUiDialog innerDialog = this.this$0.getInnerDialog();
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSDetailDialogProvider", "[endClosingCallback] : isShowing=" + (innerDialog != null ? Boolean.valueOf(innerDialog.isShowing()) : null), null, 8);
    }
}
