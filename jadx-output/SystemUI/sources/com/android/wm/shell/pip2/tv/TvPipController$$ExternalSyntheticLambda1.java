package com.android.wm.shell.pip2.tv;

import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.pip.tv.TvPipAction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipController$$ExternalSyntheticLambda1 implements TvPipAction.SystemActionsHandler, PipAppOpsListener.Callback {
    public /* synthetic */ TvPipController f$0;

    @Override // com.android.wm.shell.common.pip.PipAppOpsListener.Callback
    public void dismissPip() {
        this.f$0.closePip();
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction.SystemActionsHandler
    public void executeAction(int i) {
        this.f$0.executeAction(i);
    }
}
