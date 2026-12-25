package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class FullscreenTaskListener$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    public /* synthetic */ FullscreenTaskListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        switch (i) {
            case 0:
                ((WindowDecorViewModel) obj).onTaskVanished(runningTaskInfo);
                break;
            case 1:
                FullscreenTaskListener.lambda$onTaskVanished$2(runningTaskInfo, (DesktopWallpaperActivityTokenProvider) obj);
                break;
            case 2:
                ((PackageUpdateController) obj).onTaskVanished(runningTaskInfo);
                break;
            case 3:
                FullscreenTaskListener.lambda$updateRecentsForVisibleFullscreenTask$4(runningTaskInfo, (RecentTasksController) obj);
                break;
            default:
                ((PackageUpdateController) obj).onTaskAppeared(runningTaskInfo);
                break;
        }
    }
}
