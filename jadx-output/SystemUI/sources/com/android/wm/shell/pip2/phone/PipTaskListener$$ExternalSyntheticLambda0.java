package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;
import com.android.wm.shell.ShellTaskOrganizer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipTaskListener$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTaskListener f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ PipTaskListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onPipTransitionStateChanged$4((Rect) this.f$1);
                break;
            default:
                this.f$0.lambda$new$0((ShellTaskOrganizer) this.f$1);
                break;
        }
    }
}
