package com.oplus.systemui.aod.aodclock.helper;

import com.oplus.touchnode.OplusTouchNodeManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AodStateHelper$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ int f$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f$0 == 1) {
            OplusTouchNodeManager.getInstance().writeNodeFile(100, String.valueOf(1));
        } else {
            OplusTouchNodeManager.getInstance().writeNodeFile(100, String.valueOf(0));
        }
    }
}
