package com.oplus.systemui.aod.anim;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAODMaskAnimController$startWaitingForMaskDraw$timeout$1 implements Runnable {
    public /* synthetic */ int $expectedGeneration;
    public /* synthetic */ OplusAODMaskAnimController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.pendingMaskDrawTimeout != this) {
            return;
        }
        this.this$0.pendingMaskDrawTimeout = null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->[ShadeReshowPending] timeout 150ms, run pending");
        }
        this.this$0.runPendingShadeReshowActions(this.$expectedGeneration, "timeout");
    }
}
