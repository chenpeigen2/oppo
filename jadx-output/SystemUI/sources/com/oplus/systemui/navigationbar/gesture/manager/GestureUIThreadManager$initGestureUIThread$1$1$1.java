package com.oplus.systemui.navigationbar.gesture.manager;

import android.os.Process;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GestureUIThreadManager$initGestureUIThread$1$1$1 implements Runnable {
    public static final GestureUIThreadManager$initGestureUIThread$1$1$1 INSTANCE = new GestureUIThreadManager$initGestureUIThread$1$1$1();

    @Override // java.lang.Runnable
    public final void run() {
        OplusSysUiSchedMgr.Companion.getInstance().reportKeyThread("GestureUI", Process.myTid(), OplusSysUiSchedMgr.UafSceneEvent.GESTURE_SWIPE_DETECT, true);
    }
}
