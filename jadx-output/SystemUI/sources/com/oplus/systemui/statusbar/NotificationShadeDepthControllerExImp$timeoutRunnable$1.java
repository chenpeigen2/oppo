package com.oplus.systemui.statusbar;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationShadeDepthControllerExImp$timeoutRunnable$1 implements Runnable {
    public /* synthetic */ NotificationShadeDepthControllerExImp this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.sceneFlags.get() != 0) {
            LogUtil.i$default(LogUtil.TAG_COMMON, "NotificationShadeDepthC", "Timeout 5s, reset sceneFlags 0x000", null, 8);
            this.this$0.sceneFlags.set(0);
            this.this$0.getController().restrainNavigationBarInvertColor(false);
        }
    }
}
