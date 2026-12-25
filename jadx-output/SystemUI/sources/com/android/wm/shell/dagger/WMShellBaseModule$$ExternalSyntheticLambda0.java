package com.android.wm.shell.dagger;

import com.android.wm.shell.appzoomout.AppZoomOutController;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.scrolltotop.ScrollToTopController;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import com.oplus.zoom.ZoomController;
import dagger.Lazy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WMShellBaseModule$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WMShellBaseModule$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((RecentTasksController) obj).asRecentTasks();
            case 1:
                return WMShellBaseModule.lambda$providePackageUpdateController$12((Lazy) obj);
            case 2:
                return ((BubbleController) obj).asBubbles();
            case 3:
                return WMShellBaseModule.lambda$provideInteractiveTasksTransitionObserver$6((Lazy) obj);
            case 4:
                return ((AppZoomOutController) obj).asAppZoomOut();
            case 5:
                return ((SplitScreenController) obj).asSplitScreen();
            case 6:
                return ((BackAnimationController) obj).getBackAnimationImpl();
            case 7:
                return ((AppHandleNotifier) obj).asAppHandleImpl();
            case 8:
                return ((OneHandedController) obj).asOneHanded();
            case 9:
                return ((ZoomController) obj).asZoom();
            default:
                return ((ScrollToTopController) obj).asScrollToTop();
        }
    }
}
