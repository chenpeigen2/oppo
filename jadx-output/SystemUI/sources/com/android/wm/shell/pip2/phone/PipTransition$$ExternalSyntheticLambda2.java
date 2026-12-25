package com.android.wm.shell.pip2.phone;

import android.view.SurfaceControl;
import com.android.wm.shell.pip2.animation.PipEnterAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipTransition$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((PipEnterAnimator) obj).clearAppIconOverlay();
                break;
            default:
                PipTransition.lambda$handleSwipePipToHomeTransition$2((SurfaceControl) obj);
                break;
        }
    }
}
