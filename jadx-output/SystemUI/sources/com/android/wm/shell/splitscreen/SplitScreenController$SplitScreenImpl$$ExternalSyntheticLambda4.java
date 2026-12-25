package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController.SplitScreenImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Executor f$2;

    public /* synthetic */ SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$registerSplitAnimationListener$4((SplitScreen.SplitInvocationListener) this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$registerSplitScreenListener$1((SplitScreen.SplitScreenListener) this.f$1, this.f$2);
                break;
        }
    }
}
