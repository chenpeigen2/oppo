package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.StageCoordinatorExt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinatorExt$6$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StageCoordinatorExt$6$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((StageCoordinatorExt.AnonymousClass6) obj).lambda$onAnimationCancelled$0();
                break;
            default:
                ((StageCoordinatorExt.AnonymousClass5.AnonymousClass1) obj).lambda$onAnimationFinished$0();
                break;
        }
    }
}
