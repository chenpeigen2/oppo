package com.android.wm.shell.pip2.tv;

import android.graphics.Rect;
import android.window.TransitionInfo;
import com.android.wm.shell.pip2.animation.PipEnterAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipTransition$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ TvPipTransition$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((TvPipTransition) this.f$0).lambda$startBoundsChangeAnimation$6((Rect) this.f$1);
                break;
            default:
                ((PipEnterAnimator) this.f$0).setEnterStartState((TransitionInfo.Change) this.f$1);
                break;
        }
    }
}
