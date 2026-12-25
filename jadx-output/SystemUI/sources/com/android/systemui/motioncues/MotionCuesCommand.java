package com.android.systemui.motioncues;

import com.android.systemui.CoreStartable;
import com.android.systemui.ProtoDumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.nano.SystemUIProtoDump;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MotionCuesCommand implements CoreStartable, ProtoDumpable {
    private final DumpManager dumpManager;
    private final MotionCuesManager motionCuesManager;

    public MotionCuesCommand(MotionCuesManager motionCuesManager, DumpManager dumpManager) {
        this.motionCuesManager = motionCuesManager;
        this.dumpManager = dumpManager;
    }

    @Override // com.android.systemui.ProtoDumpable
    public void dumpProto(SystemUIProtoDump systemUIProtoDump, String[] strArr) {
        systemUIProtoDump.motionCueState = this.motionCuesManager.getMotionCuesUi().getState();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.dumpManager.registerCriticalDumpable("MotionCuesManager", this);
    }
}
