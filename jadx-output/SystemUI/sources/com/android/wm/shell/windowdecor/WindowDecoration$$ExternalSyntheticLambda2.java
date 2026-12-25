package com.android.wm.shell.windowdecor;

import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WindowDecoration$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowDecoration f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ WindowDecoration$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$updateCaptionContainerSurface$0((SurfaceControl[]) this.f$1);
                break;
            default:
                this.f$0.lambda$close$3((WindowContainerTransaction) this.f$1);
                break;
        }
    }
}
