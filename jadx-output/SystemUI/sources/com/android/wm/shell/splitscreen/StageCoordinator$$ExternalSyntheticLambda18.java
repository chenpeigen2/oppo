package com.android.wm.shell.splitscreen;

import android.app.ActivityOptions;
import android.util.ArrayMap;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda18 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda18(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                StageCoordinator.lambda$prepareDismissAnimation$57((ArrayMap) obj2, (RecentTasksController) obj);
                break;
            default:
                StageCoordinator.lambda$addActivityOptions$24((ActivityOptions) obj2, (BubbleController) obj);
                break;
        }
    }
}
