package com.oplusos.systemui.common.util;

import android.os.Process;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileHandlerThread$1$1 implements Runnable {
    public static final TileHandlerThread$1$1 INSTANCE = new TileHandlerThread$1$1();

    @Override // java.lang.Runnable
    public final void run() {
        OplusSysUiSchedMgr.Companion.getInstance().reportKeyThread("SysUiTileBg", Process.myTid(), OplusSysUiSchedMgr.UafSceneEvent.CONTROL_PANEL_SWITCH, false);
    }
}
