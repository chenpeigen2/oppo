package com.android.wm.shell.freeform;

import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ArrayList f$0;

    public /* synthetic */ FreeformTaskTransitionHandler$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ArrayList arrayList = this.f$0;
        switch (i) {
            case 0:
                FreeformTaskTransitionHandler.lambda$mergeAnimation$3(arrayList);
                break;
            default:
                FreeformTaskTransitionHandler.lambda$startAnimation$2(arrayList);
                break;
        }
    }
}
