package com.android.wm.shell.splitscreen;

import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda21 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda21(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        RecentTasksController recentTasksController = (RecentTasksController) obj;
        switch (i) {
            case 0:
                recentTasksController.removeSplitPair(i2);
                break;
            default:
                recentTasksController.removeSplitPair(i2);
                break;
        }
    }
}
