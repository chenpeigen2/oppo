package com.android.wm.shell.recents;

import android.content.res.Resources;
import com.android.wm.shell.recents.RecentsTransitionHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RecentsTransitionHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RecentsTransitionHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((RecentsTransitionHandler) obj).onInit();
                break;
            case 1:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$10();
                break;
            case 2:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$20();
                break;
            case 3:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$22();
                break;
            case 4:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$11();
                break;
            case 5:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$12();
                break;
            case 6:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$13();
                break;
            case 7:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$14();
                break;
            case 8:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$15();
                break;
            case 9:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$new$0();
                break;
            case 10:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$merge$21();
                break;
            default:
                ((RecentsTransitionHandler.RecentsController) obj).lambda$detachNavigationBarFromApp$31();
                break;
        }
    }
}
