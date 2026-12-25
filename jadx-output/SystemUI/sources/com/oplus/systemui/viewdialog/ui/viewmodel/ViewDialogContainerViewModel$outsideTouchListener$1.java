package com.oplus.systemui.viewdialog.ui.viewmodel;

import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewDialogContainerViewModel$outsideTouchListener$1 implements View.OnClickListener {
    public /* synthetic */ ViewDialogContainerViewModel this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LogUtil.i$default(LogUtil.TAG_QS, "ViewDialogContainerViewModel", "outsideTouchListener: ", null, 8);
        this.this$0.dialogInteractor.onBackAction();
    }
}
