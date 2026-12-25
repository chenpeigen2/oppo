package com.android.wm.shell.desktopmode.homescreenpeeking;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.R;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopHomeScreenPeekController {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopHomeScreenPeekController";
    private final Context context;
    private final DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    private final DesktopWallpaperActivityUtils desktopWallpaperActivityUtils;
    private final DisplayController displayController;
    private boolean isPeeking;
    private final int peekAmount;
    private final DesktopHomeScreenPeekTransitionHandler peekTransitionHandler;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private Map<Integer, Rect> taskBoundsBeforePeek;
    private final DesktopUserRepositories userRepositories;

    public DesktopHomeScreenPeekController(Context context, DesktopHomeScreenPeekTransitionHandler desktopHomeScreenPeekTransitionHandler, DisplayController displayController, ShellController shellController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, DesktopWallpaperActivityUtils desktopWallpaperActivityUtils, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider) {
        this.context = context;
        this.peekTransitionHandler = desktopHomeScreenPeekTransitionHandler;
        this.displayController = displayController;
        this.shellController = shellController;
        this.userRepositories = desktopUserRepositories;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.desktopWallpaperActivityUtils = desktopWallpaperActivityUtils;
        this.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
        this.peekAmount = context.getResources().getDimensionPixelSize(R.dimen.desktop_home_screen_peeking_visible_peek_amount);
    }

    private final Rect calculatePeekBounds(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(getDisplayId());
        if (displayLayout == null) {
            Context context = this.context;
            displayLayout = new DisplayLayout(context, context.getDisplay());
            ProtoLog.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: DisplayLayout for DisplayId %d is null.", new Object[]{TAG, Integer.valueOf(getDisplayId())});
        }
        int iWidth = displayLayout.width();
        int i = bounds.centerX() < iWidth / 2 ? (-bounds.width()) + this.peekAmount : iWidth - this.peekAmount;
        Rect rect = new Rect(bounds);
        rect.offsetTo(i, bounds.top);
        return rect;
    }

    private final Rect getRestoreBoundsForTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Rect rect;
        Map<Integer, Rect> map = this.taskBoundsBeforePeek;
        if (map != null && (rect = map.get(Integer.valueOf(runningTaskInfo.taskId))) != null) {
            return rect;
        }
        Rect rect2 = runningTaskInfo.lastNonFullscreenBounds;
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: appBoundsBeforePeek for task ID %d are null.Falling back to lastNonFullscreenBounds", new Object[]{TAG, Integer.valueOf(runningTaskInfo.taskId)});
        return rect2;
    }

    private final List<ActivityManager.RunningTaskInfo> getVisibleDesktopTasks() {
        ArrayList arrayList;
        DesktopRepository profile = this.userRepositories.getProfile(this.shellController.getCurrentUserId());
        Integer activeDeskId = profile.getActiveDeskId(getDisplayId());
        if (activeDeskId != null) {
            List<Integer> expandedTasksIdsInDeskOrdered = profile.getExpandedTasksIdsInDeskOrdered(activeDeskId.intValue());
            arrayList = new ArrayList();
            Iterator<T> it = expandedTasksIdsInDeskOrdered.iterator();
            while (it.hasNext()) {
                ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(((Number) it.next()).intValue());
                if (runningTaskInfo != null) {
                    arrayList.add(runningTaskInfo);
                }
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? CollectionsKt__CollectionsKt.emptyList() : arrayList;
    }

    private final void hideDesktopWallpaperActivityIfExists(WindowContainerTransaction windowContainerTransaction) {
        WindowContainerToken token;
        if (!this.desktopWallpaperActivityUtils.hasDesktopWallpaperActivityEnabled(getDisplayId()) || (token = this.desktopWallpaperActivityTokenProvider.getToken(getDisplayId())) == null) {
            return;
        }
        windowContainerTransaction.setHidden(token, true);
    }

    private static final Unit peek$lambda$1() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: peek transition completed", new Object[]{TAG});
        return Unit.INSTANCE;
    }

    private final void restoreDesktopWallpaperActivityIfExists(WindowContainerTransaction windowContainerTransaction) {
        WindowContainerToken token;
        if (!this.desktopWallpaperActivityUtils.hasDesktopWallpaperActivityEnabled(getDisplayId()) || (token = this.desktopWallpaperActivityTokenProvider.getToken(getDisplayId())) == null) {
            return;
        }
        windowContainerTransaction.setHidden(token, false);
        windowContainerTransaction.reorder(token, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unpeek$lambda$3(DesktopHomeScreenPeekController desktopHomeScreenPeekController) {
        desktopHomeScreenPeekController.isPeeking = false;
        desktopHomeScreenPeekController.taskBoundsBeforePeek = null;
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: unpeek transition completed", new Object[]{TAG});
        return Unit.INSTANCE;
    }

    public final int getDisplayId() {
        return 0;
    }

    public final boolean isPeeking() {
        return this.isPeeking;
    }

    public final void peek() {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: Unable to peek. Flag not enabled", new Object[]{TAG});
    }

    public final void setPeeking(boolean z) {
        this.isPeeking = z;
    }

    public final void unpeek() {
        if (!this.isPeeking) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: Unable to unpeek. Not currently peeking.", new Object[]{TAG});
            return;
        }
        List<ActivityManager.RunningTaskInfo> visibleDesktopTasks = getVisibleDesktopTasks();
        if (visibleDesktopTasks.isEmpty()) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: not unpeeking. No visible desktop tasks", new Object[]{TAG});
            return;
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: unpeek requested", new Object[]{TAG});
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        for (ActivityManager.RunningTaskInfo runningTaskInfo : visibleDesktopTasks) {
            Rect restoreBoundsForTask = getRestoreBoundsForTask(runningTaskInfo);
            if (restoreBoundsForTask == null || restoreBoundsForTask.isEmpty()) {
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: restoreBounds=%s for taskId %d, not setting bounds.", new Object[]{TAG, restoreBoundsForTask, Integer.valueOf(runningTaskInfo.taskId)});
            } else {
                windowContainerTransaction.setBounds(runningTaskInfo.token, restoreBoundsForTask);
                windowContainerTransaction.reorder(runningTaskInfo.token, true);
            }
        }
        restoreDesktopWallpaperActivityIfExists(windowContainerTransaction);
        DesktopHomeScreenPeekTransitionHandler desktopHomeScreenPeekTransitionHandler = this.peekTransitionHandler;
        DesktopHomeScreenPeekController$$ExternalSyntheticLambda0 desktopHomeScreenPeekController$$ExternalSyntheticLambda0 = new DesktopHomeScreenPeekController$$ExternalSyntheticLambda0();
        desktopHomeScreenPeekController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        desktopHomeScreenPeekTransitionHandler.startTransition(windowContainerTransaction, desktopHomeScreenPeekController$$ExternalSyntheticLambda0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
