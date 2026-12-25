package com.oplus.systemui.dump;

import com.oplus.systemui.keyguard.ChargeUtils;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAutoDumpController$performLogBufferDump$1 implements Runnable {
    public static final OplusAutoDumpController$performLogBufferDump$1 INSTANCE = new OplusAutoDumpController$performLogBufferDump$1();

    @Override // java.lang.Runnable
    public final void run() {
        OplusSysUiSchedMgr.Companion.getInstance().trimMemory(ChargeUtils.UPDATE_ANIM_SCREEN_OFF);
    }
}
