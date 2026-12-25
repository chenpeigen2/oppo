package com.oplus.systemui.statusbar.seeding;

import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingPluginManager$scheduleForPluginLoading$1 implements Runnable {
    public static final SeedlingPluginManager$scheduleForPluginLoading$1 INSTANCE = new SeedlingPluginManager$scheduleForPluginLoading$1();

    @Override // java.lang.Runnable
    public final void run() {
        OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEM_STATUS_ICON_ADDING);
    }
}
