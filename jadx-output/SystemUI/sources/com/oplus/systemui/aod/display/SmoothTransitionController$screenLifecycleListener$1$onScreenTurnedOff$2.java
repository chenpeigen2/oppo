package com.oplus.systemui.aod.display;

import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SmoothTransitionController$screenLifecycleListener$1$onScreenTurnedOff$2 implements Runnable {
    public static final SmoothTransitionController$screenLifecycleListener$1$onScreenTurnedOff$2 INSTANCE = new SmoothTransitionController$screenLifecycleListener$1$onScreenTurnedOff$2();

    @Override // java.lang.Runnable
    public final void run() {
        OplusSysUiSchedMgr.Companion.getInstance().unbindMainThreadFromCpu7();
    }
}
