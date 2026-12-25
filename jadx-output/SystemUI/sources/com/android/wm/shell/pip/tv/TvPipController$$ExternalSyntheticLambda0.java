package com.android.wm.shell.pip.tv;

import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.tv.TvPipAction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipController$$ExternalSyntheticLambda0 implements TvPipAction.SystemActionsHandler, PipAppOpsListener.Callback {
    public /* synthetic */ DisplayController.OnDisplaysChangedListener f$0;

    @Override // com.android.wm.shell.common.pip.PipAppOpsListener.Callback
    public void dismissPip() {
        ((PipTaskOrganizer) this.f$0).removePip();
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction.SystemActionsHandler
    public void executeAction(int i) {
        ((TvPipController) this.f$0).executeAction(i);
    }
}
