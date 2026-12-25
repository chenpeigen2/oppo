package com.oplusos.systemui.common.sched;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSysUiSchedMgr$onSystemUiVisibilityChanged$1 implements Runnable {
    public /* synthetic */ boolean $isVisible;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.$isVisible;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onSystemUiVisibilityChanged, uiType: 1, isVisible: ", "OplusSysUiSchedMgr-->", "SystemUi--Common", z);
        }
        OplusFrameworkStatsLog.write(100270, 1, this.$isVisible, System.currentTimeMillis());
    }
}
