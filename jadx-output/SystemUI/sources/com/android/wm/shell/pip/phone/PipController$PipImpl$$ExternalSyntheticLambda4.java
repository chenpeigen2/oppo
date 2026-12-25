package com.android.wm.shell.pip.phone;

import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.phone.PipController;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipController$PipImpl$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipController.PipImpl f$0;
    public /* synthetic */ Executor f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ PipController$PipImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$addOnIsInPipStateChangedListener$2(this.f$1, (Consumer) this.f$2);
                break;
            case 1:
                this.f$0.lambda$addPipExclusionBoundsChangeListener$4(this.f$1, (Consumer) this.f$2);
                break;
            default:
                this.f$0.lambda$registerPipTransitionCallback$7((PipTransitionController.PipTransitionCallback) this.f$2, this.f$1);
                break;
        }
    }
}
