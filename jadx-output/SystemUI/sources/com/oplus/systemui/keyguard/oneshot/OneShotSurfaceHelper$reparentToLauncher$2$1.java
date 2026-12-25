package com.oplus.systemui.keyguard.oneshot;

import android.graphics.Region;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotSurfaceHelper$reparentToLauncher$2$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OneShotSurfaceHelper$reparentToLauncher$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        AttachedSurfaceControl rootSurfaceControl;
        switch (this.$r8$classId) {
            case 0:
                SurfaceControlViewHost surfaceControlViewHost = ((OneShotSurfaceHelper) this.this$0).surfaceControlViewHost;
                if (surfaceControlViewHost != null && (view = surfaceControlViewHost.getView()) != null && (rootSurfaceControl = view.getRootSurfaceControl()) != null) {
                    rootSurfaceControl.setTouchableRegion(new Region(0, 0, 0, 0));
                    break;
                }
                break;
            default:
                ((SurfaceControl.Transaction) this.this$0).close();
                break;
        }
    }
}
