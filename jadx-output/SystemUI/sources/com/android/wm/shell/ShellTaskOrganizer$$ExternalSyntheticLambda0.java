package com.android.wm.shell;

import android.window.TaskAppearedInfo;
import com.android.wm.shell.compatui.api.CompatUIEvent;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShellTaskOrganizer$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShellTaskOrganizer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ShellTaskOrganizer.lambda$onTaskAppeared$1((TaskAppearedInfo) obj2, (RecentTasksController) obj);
                break;
            default:
                ((ShellTaskOrganizer) obj2).lambda$onInit$0((CompatUIEvent) obj);
                break;
        }
    }
}
