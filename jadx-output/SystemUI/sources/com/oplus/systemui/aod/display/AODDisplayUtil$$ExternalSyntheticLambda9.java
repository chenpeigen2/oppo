package com.oplus.systemui.aod.display;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AODDisplayUtil$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AODDisplayUtil$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusSysUiSchedMgr.getInstance().unbindMainThreadFromCpu7();
                break;
            case 1:
                OplusSysUiSchedMgr.getInstance().bindMainThreadToCpu7();
                break;
            default:
                ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).requestAODSmoothTransitionAnimBoost();
                break;
        }
    }
}
