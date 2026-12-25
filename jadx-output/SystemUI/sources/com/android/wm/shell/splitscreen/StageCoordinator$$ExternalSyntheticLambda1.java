package com.android.wm.shell.splitscreen;

import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecentTasksController f$0;

    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        RecentTasksController recentTasksController = this.f$0;
        Integer num = (Integer) obj;
        switch (i) {
            case 0:
                StageCoordinator.lambda$clearSplitPairedInRecents$12(recentTasksController, num);
                break;
            case 1:
                StageCoordinator.lambda$clearSplitPairedInRecents$14(recentTasksController, num);
                break;
            default:
                StageCoordinator.lambda$clearSplitPairedInRecents$15(recentTasksController, num);
                break;
        }
    }
}
