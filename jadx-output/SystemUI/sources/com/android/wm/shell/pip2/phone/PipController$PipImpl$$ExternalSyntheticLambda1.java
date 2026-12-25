package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.pip2.phone.PipController;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipController$PipImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipController.PipImpl f$0;
    public /* synthetic */ Consumer f$1;
    public /* synthetic */ Executor f$2;

    public /* synthetic */ PipController$PipImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$addPipExclusionBoundsChangeListener$2(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$addOnIsInPipStateChangedListener$0(this.f$2, this.f$1);
                break;
        }
    }
}
