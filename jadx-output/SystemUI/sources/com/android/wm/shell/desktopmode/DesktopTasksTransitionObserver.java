package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.TopTransparentFullscreenTaskData;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerControllerExtensionsKt;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopTasksTransitionObserver implements Transitions.TransitionObserver {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String TAG = "DesktopTasksTransitionObserver";
    private int currentProfileId;
    private final DesktopMixedTransitionHandler desktopMixedTransitionHandler;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    private final DisplayController displayController;
    private final PinnedLayerController pinnedLayerController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private CloseWallpaperTransition transitionToCloseWallpaper;
    private final Transitions transitions;
    private HashMap<IBinder, TransitionInfo> closingTransitionToTransitionInfo = new HashMap<>();
    private final Set<IBinder> pendingUserBoundsChangeTransitions = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CloseWallpaperTransition {
        private final int displayId;
        private final IBinder transition;

        public CloseWallpaperTransition(IBinder iBinder, int i) {
            this.transition = iBinder;
            this.displayId = i;
        }

        public static /* synthetic */ CloseWallpaperTransition copy$default(CloseWallpaperTransition closeWallpaperTransition, IBinder iBinder, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                iBinder = closeWallpaperTransition.transition;
            }
            if ((i2 & 2) != 0) {
                i = closeWallpaperTransition.displayId;
            }
            return closeWallpaperTransition.copy(iBinder, i);
        }

        public final IBinder component1() {
            return this.transition;
        }

        public final int component2() {
            return this.displayId;
        }

        public final CloseWallpaperTransition copy(IBinder iBinder, int i) {
            return new CloseWallpaperTransition(iBinder, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CloseWallpaperTransition)) {
                return false;
            }
            CloseWallpaperTransition closeWallpaperTransition = (CloseWallpaperTransition) obj;
            return Intrinsics.areEqual(this.transition, closeWallpaperTransition.transition) && this.displayId == closeWallpaperTransition.displayId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final IBinder getTransition() {
            return this.transition;
        }

        public int hashCode() {
            return Integer.hashCode(this.displayId) + (this.transition.hashCode() * 31);
        }

        public String toString() {
            return "CloseWallpaperTransition(transition=" + this.transition + ", displayId=" + this.displayId + ")";
        }
    }

    public DesktopTasksTransitionObserver(DesktopUserRepositories desktopUserRepositories, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, DesktopMixedTransitionHandler desktopMixedTransitionHandler, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController, PinnedLayerController pinnedLayerController, DesktopState desktopState, ShellInit shellInit) {
        this.desktopUserRepositories = desktopUserRepositories;
        this.transitions = transitions;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.desktopMixedTransitionHandler = desktopMixedTransitionHandler;
        this.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
        this.displayController = displayController;
        this.pinnedLayerController = pinnedLayerController;
        if (desktopState.canEnterDesktopMode()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopTasksTransitionObserver.1
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopTasksTransitionObserver.this.onInit();
                }
            }, this);
        }
        this.currentProfileId = ActivityManager.getCurrentUser();
    }

    private final boolean containsClosingTaskInDesktop(TransitionInfo transitionInfo) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.taskId != -1 && this.desktopUserRepositories.getProfile(taskInfo.userId).isAnyDeskActive(taskInfo.displayId) && change.getMode() == 2 && taskInfo.getWindowingMode() == 5) {
                return true;
            }
        }
        return false;
    }

    private final boolean isDesktopTask(TaskInfo taskInfo) {
        PinnedLayerController pinnedLayerController;
        return taskInfo.isFreeform() && (pinnedLayerController = this.pinnedLayerController) != null && PinnedLayerControllerExtensionsKt.isNotPinned(pinnedLayerController, taskInfo.taskId);
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void removeClosingTasks(TransitionInfo transitionInfo) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            if (((TransitionInfo.Change) obj).getMode() == 2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) obj2).getTaskInfo();
            if (taskInfo != null) {
                arrayList2.add(taskInfo);
            }
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj3;
            if (runningTaskInfo.getWindowingMode() == 5) {
                windowContainerTransaction.removeTask(runningTaskInfo.token, true, false);
                ProtoLog.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopTasksTransitionObserver: removing closing task=%d fully", new Object[]{Integer.valueOf(runningTaskInfo.taskId)});
            }
        }
        if (windowContainerTransaction.isEmpty()) {
            return;
        }
        this.transitions.startTransition(2, windowContainerTransaction, null);
    }

    private final void removeWallpaperOnLastTaskClosingIfNeeded(IBinder iBinder, TransitionInfo transitionInfo) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.taskId != -1 && !this.desktopUserRepositories.getProfile(taskInfo.userId).isAnyDeskActive(taskInfo.displayId) && change.getMode() == 2 && taskInfo.getWindowingMode() == 5 && this.desktopWallpaperActivityTokenProvider.getToken(taskInfo.displayId) != null) {
                this.transitionToCloseWallpaper = new CloseWallpaperTransition(iBinder, taskInfo.displayId);
                this.currentProfileId = taskInfo.userId;
            }
        }
    }

    private final void updateRememberedBoundsIfNeeded(TransitionInfo transitionInfo, IBinder iBinder) {
        DisplayLayout displayLayout;
        ComponentName componentNameForRememberedBounds;
        String packageName;
        String packageName2;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && change.getMode() == 1 && !taskInfo.isResizeable) {
                DesktopRepository profile = this.desktopUserRepositories.getProfile(taskInfo.userId);
                ComponentName componentNameForRememberedBounds2 = DesktopModeUtils.getComponentNameForRememberedBounds(taskInfo);
                if (componentNameForRememberedBounds2 == null || (packageName2 = componentNameForRememberedBounds2.getPackageName()) == null) {
                    break;
                }
                profile.clearRememberedBoundsRatio(packageName2);
                logV("Remembered bounds is cleared as task#%d is unresizable", Integer.valueOf(taskInfo.taskId));
            }
        }
        if (this.pendingUserBoundsChangeTransitions.contains(iBinder)) {
            this.pendingUserBoundsChangeTransitions.remove(iBinder);
            for (TransitionInfo.Change change2 : transitionInfo.getChanges()) {
                ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
                if (taskInfo2 != null) {
                    if (change2.getMode() != 6 || Intrinsics.areEqual(change2.getStartAbsBounds(), change2.getEndAbsBounds()) || !isDesktopTask(taskInfo2)) {
                        return;
                    }
                    if (!taskInfo2.isResizeable) {
                        logV("Remembered bounds is NOT updated as task#%d is unresizable", Integer.valueOf(taskInfo2.taskId));
                        return;
                    }
                    AppCompatTaskInfo appCompatTaskInfo = taskInfo2.appCompatTaskInfo;
                    if (appCompatTaskInfo != null && appCompatTaskInfo.hasIsExcludeCaptionInsets()) {
                        logV("Remembered bounds is NOT updated as task#%d has isExcludeCaptionInsets", Integer.valueOf(taskInfo2.taskId));
                        return;
                    }
                    DesktopRepository profile2 = this.desktopUserRepositories.getProfile(taskInfo2.userId);
                    if (profile2.isTaskInFullImmersiveState(taskInfo2.taskId) || (displayLayout = this.displayController.getDisplayLayout(taskInfo2.displayId)) == null || (componentNameForRememberedBounds = DesktopModeUtils.getComponentNameForRememberedBounds(taskInfo2)) == null || (packageName = componentNameForRememberedBounds.getPackageName()) == null) {
                        return;
                    }
                    displayLayout.getStableBoundsForDesktopMode(new Rect());
                    Rect bounds = taskInfo2.configuration.windowConfiguration.getBounds();
                    RectF rectF = new RectF();
                    rectF.left = (bounds.left - r4.left) / r4.width();
                    rectF.top = (bounds.top - r4.top) / r4.height();
                    rectF.right = (bounds.right - r4.left) / r4.width();
                    rectF.bottom = (bounds.bottom - r4.top) / r4.height();
                    logV("Remembered bounds for package=%s is updated as task#%d was resized to %s: boundsRatio=%s", packageName, Integer.valueOf(taskInfo2.taskId), bounds, rectF);
                    profile2.setRememberedBoundsRatio(packageName, rectF);
                }
            }
        }
    }

    private final void updateTopTransparentFullscreenTaskId(TransitionInfo transitionInfo) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null) {
                DesktopRepository profile = this.desktopUserRepositories.getProfile(taskInfo.userId);
                Integer activeDeskId = profile.getActiveDeskId(taskInfo.displayId);
                if (activeDeskId == null) {
                    return;
                }
                int iIntValue = activeDeskId.intValue();
                TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = profile.getTopTransparentFullscreenTaskData(iIntValue);
                Integer numValueOf = topTransparentFullscreenTaskData != null ? Integer.valueOf(topTransparentFullscreenTaskData.getTaskId()) : null;
                if (numValueOf == null) {
                    return;
                }
                int mode = change.getMode();
                int i = taskInfo.taskId;
                boolean z = false;
                boolean z2 = i == numValueOf.intValue() && TransitionUtil.isClosingMode(mode);
                if (i != numValueOf.intValue() && TransitionUtil.isOpeningMode(mode)) {
                    z = true;
                }
                if (z2 || z) {
                    profile.clearTopTransparentFullscreenTaskData(iIntValue);
                    return;
                }
            }
        }
    }

    private final void updateWallpaperToken(TransitionInfo transitionInfo) {
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_WALLPAPER_ACTIVITY.isTrue()) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo)) {
                    int mode = change.getMode();
                    if (mode == 1) {
                        this.desktopWallpaperActivityTokenProvider.setToken(taskInfo.token, taskInfo.displayId);
                        this.shellTaskOrganizer.applyTransaction(new WindowContainerTransaction().setTaskTrimmableFromRecents(taskInfo.token, false));
                    } else if (mode == 2) {
                        this.desktopWallpaperActivityTokenProvider.removeToken(taskInfo.displayId);
                    }
                }
            }
        }
    }

    public final void addPendingUserBoundsChangeTransition(IBinder iBinder) {
        this.pendingUserBoundsChangeTransitions.add(iBinder);
    }

    public final void onInit() {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopTasksTransitionObserver: onInit", new Object[0]);
        this.transitions.registerObserver(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
        CloseWallpaperTransition closeWallpaperTransition = this.transitionToCloseWallpaper;
        if (Intrinsics.areEqual(closeWallpaperTransition != null ? closeWallpaperTransition.getTransition() : null, iBinder)) {
            WindowContainerToken token = this.desktopWallpaperActivityTokenProvider.getToken(closeWallpaperTransition.getDisplayId());
            if (token != null) {
                boolean zIsTrue = DesktopModeFlags.ENABLE_DESKTOP_WALLPAPER_ACTIVITY_FOR_SYSTEM_USER.isTrue();
                Transitions transitions = this.transitions;
                if (zIsTrue) {
                    transitions.startTransition(4, new WindowContainerTransaction().reorder(token, false), null);
                } else {
                    transitions.startTransition(2, new WindowContainerTransaction().removeTask(token), null);
                }
            }
            this.transitionToCloseWallpaper = null;
        }
        TransitionInfo transitionInfoRemove = this.closingTransitionToTransitionInfo.remove(iBinder);
        if (transitionInfoRemove == null) {
            return;
        }
        removeClosingTasks(transitionInfoRemove);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        updateTopTransparentFullscreenTaskId(transitionInfo);
        updateWallpaperToken(transitionInfo);
        if (!this.desktopMixedTransitionHandler.hasTransition(iBinder) && containsClosingTaskInDesktop(transitionInfo)) {
            this.desktopMixedTransitionHandler.addPendingMixedTransition(new DesktopMixedTransitionHandler.PendingMixedTransition.Close(iBinder));
            this.closingTransitionToTransitionInfo.put(iBinder, transitionInfo);
        }
        removeWallpaperOnLastTaskClosingIfNeeded(iBinder, transitionInfo);
        updateRememberedBoundsIfNeeded(transitionInfo, iBinder);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(IBinder iBinder) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
