package com.android.systemui.application.impl;

import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSystemUIApplicationEx$onConfigChangedFinished$2$1 implements Runnable {
    public /* synthetic */ OplusSystemUIApplicationEx this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.mUiModeChanged) {
            OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.UI_MODE_CHANGED);
        }
    }
}
