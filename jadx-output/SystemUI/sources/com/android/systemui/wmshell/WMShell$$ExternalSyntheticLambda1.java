package com.android.systemui.wmshell;

import com.android.systemui.model.SysUiState;
import com.android.wm.shell.pip.Pip;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class WMShell$$ExternalSyntheticLambda1 implements SysUiState.SysUiStateCallback {
    public /* synthetic */ WMShell f$0;
    public /* synthetic */ Pip f$1;

    @Override // com.android.systemui.model.SysUiState.SysUiStateCallback
    public final void onSystemUiStateChanged(long j, int i) {
        this.f$1.onSystemUiStateChanged((8440396 & j) == 0, j);
    }
}
