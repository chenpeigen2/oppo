package com.oplus.systemui.viewdialog.ui.viewmodel;

import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewDialogContentViewModel$qsClosingCallBack$1 implements QSFragmentHelper.BeginClosingCallback {
    public /* synthetic */ ViewDialogContentViewModel this$0;

    @Override // com.oplus.systemui.qs.helper.QSFragmentHelper.BeginClosingCallback
    public final void onClosingBegin() {
        ViewDialogContentViewModel viewDialogContentViewModel = this.this$0;
        LogUtil.i$default(LogUtil.TAG_QS, viewDialogContentViewModel.logTag, "onClosingBegin: ", null, 8);
        viewDialogContentViewModel.dialogInteractor.dismissDialog("middle");
    }

    @Override // com.oplus.systemui.qs.helper.QSFragmentHelper.BeginClosingCallback
    public final void onClosingEnd() {
        ViewDialogContentViewModel viewDialogContentViewModel = this.this$0;
        LogUtil.i$default(LogUtil.TAG_QS, viewDialogContentViewModel.logTag, "onClosingEnd: ", null, 8);
        viewDialogContentViewModel.dialogInteractor.dismissDialog("instant");
    }
}
