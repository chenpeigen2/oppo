package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.graphics.Point;
import android.util.SparseArray;
import android.view.SurfaceControl;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.packageupdate.PackageUpdateController;
import com.android.wm.shell.pip.PipTransitionState$$ExternalSyntheticBUOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecorController;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.oplus.content.OplusIntent;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.util.OplusTypeCastingHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.util.Optional;
import oplus.content.res.OplusExtraConfiguration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FullscreenTaskListener implements ShellTaskOrganizer.TaskListener {
    private static final int LAUNCH_SCENARIO_DEFAULT = 0;
    public static final int OPLUS_FLAG_POCKET_STUDIO_EMBEDDED = 32768;
    private static final String TAG = "FullscreenTaskListener";
    private final Optional<DesktopWallpaperActivityTokenProvider> mDesktopWallpaperActivityTokenProviderOptional;
    private final FullscreenTaskWindowDecorController mFullscreenTaskWindowDecorController;
    private final Optional<PackageUpdateController> mPackageUpdateControllerOptional;
    private final Optional<RecentTasksController> mRecentTasksOptional;
    private final ShellTaskOrganizer mShellTaskOrganizer;
    private final SyncTransactionQueue mSyncQueue;
    private final SparseArray<State> mTasks;
    private final FullscreenTaskTransitionObserver mTransitionObserver;
    private final Optional<WindowDecorViewModel> mWindowDecorViewModelOptional;

    public FullscreenTaskListener(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, Optional<RecentTasksController> optional, Optional<WindowDecorViewModel> optional2, Optional<DesktopWallpaperActivityTokenProvider> optional3, Optional<PackageUpdateController> optional4, FullscreenTaskTransitionObserver fullscreenTaskTransitionObserver, FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController) {
        this.mTasks = new SparseArray<>();
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mSyncQueue = syncTransactionQueue;
        this.mRecentTasksOptional = optional;
        this.mWindowDecorViewModelOptional = optional2;
        this.mDesktopWallpaperActivityTokenProviderOptional = optional3;
        this.mPackageUpdateControllerOptional = optional4;
        this.mTransitionObserver = fullscreenTaskTransitionObserver;
        this.mFullscreenTaskWindowDecorController = fullscreenTaskWindowDecorController;
        if (shellInit != null) {
            FullscreenTaskListener$$ExternalSyntheticLambda5 fullscreenTaskListener$$ExternalSyntheticLambda5 = new FullscreenTaskListener$$ExternalSyntheticLambda5();
            fullscreenTaskListener$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(fullscreenTaskListener$$ExternalSyntheticLambda5, this);
        }
    }

    private SurfaceControl findTaskSurface(int i) {
        State state = this.mTasks.get(i);
        if (state != null) {
            return state.mLeash;
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[3]) {
            return null;
        }
        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -3720826526861609285L, 1L, Long.valueOf(i));
        return null;
    }

    private int getScenario(Configuration configuration) {
        OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, configuration);
        OplusExtraConfiguration oplusExtraConfiguration = oplusBaseConfiguration != null ? oplusBaseConfiguration.getOplusExtraConfiguration() : null;
        if (oplusExtraConfiguration == null) {
            return -1;
        }
        try {
            Class[] clsArr = new Class[0];
            return ((Integer) OplusExtraConfiguration.class.getMethod("getScenario", null).invoke(oplusExtraConfiguration, null)).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    private int getVisibleFlexibleTasks() {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        int size = this.mTasks.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            State stateValueAt = this.mTasks.valueAt(i2);
            if (stateValueAt != null && (runningTaskInfo = stateValueAt.mTaskInfo) != null && runningTaskInfo.isVisible() && FlexibleUtils.isFlexibleTaskAndHasCaption(runningTaskInfo)) {
                i++;
            }
        }
        return i;
    }

    private boolean isEmebeddedTask(Intent intent) {
        int iIntValue;
        try {
            Method method = OplusIntent.class.getMethod("getOplusFlags", Intent.class);
            method.setAccessible(true);
            iIntValue = ((Integer) method.invoke(null, intent)).intValue();
        } catch (Throwable unused) {
            iIntValue = 0;
        }
        return (iIntValue & 32768) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onTaskVanished$2(ActivityManager.RunningTaskInfo runningTaskInfo, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider) {
        if (DesktopWallpaperActivity.isWallpaperTask(runningTaskInfo)) {
            desktopWallpaperActivityTokenProvider.removeToken(runningTaskInfo.getToken());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateRecentsForVisibleFullscreenTask$4(ActivityManager.RunningTaskInfo runningTaskInfo, RecentTasksController recentTasksController) {
        if (runningTaskInfo.isVisible) {
            recentTasksController.removeSplitPair(runningTaskInfo.taskId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mShellTaskOrganizer.addListenerForType(this, -2);
    }

    private void updateRecentsForVisibleFullscreenTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Optional<RecentTasksController> optional = this.mRecentTasksOptional;
        FullscreenTaskListener$$ExternalSyntheticLambda0 fullscreenTaskListener$$ExternalSyntheticLambda0 = new FullscreenTaskListener$$ExternalSyntheticLambda0(3);
        fullscreenTaskListener$$ExternalSyntheticLambda0.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(fullscreenTaskListener$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        SurfaceControl surfaceControlFindTaskSurface = findTaskSurface(i);
        if (surfaceControlFindTaskSurface != null) {
            builder.setParent(surfaceControlFindTaskSurface);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + this);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append(this.mTasks.size());
        sb.append(" Tasks ,visibleFlexibleTasks:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(sb, getVisibleFlexibleTasks(), printWriter);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public boolean hasVisibleFlexibleTasks() {
        return getVisibleFlexibleTasks() != 0;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (this.mTasks.get(runningTaskInfo.taskId) != null) {
            PipTransitionState$$ExternalSyntheticBUOutline0.m(runningTaskInfo.taskId, "Task appeared more than once: #");
            return;
        }
        int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 1427696159067159186L, 1L, Long.valueOf(runningTaskInfo.taskId));
        }
        State state = new State(i);
        state.mLeash = surfaceControl;
        state.mTaskInfo = runningTaskInfo;
        this.mTasks.put(runningTaskInfo.taskId, state);
        FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController = this.mFullscreenTaskWindowDecorController;
        if (fullscreenTaskWindowDecorController != null) {
            fullscreenTaskWindowDecorController.onTaskAppeared(state.mTaskInfo, state.mLeash);
        }
        Optional<PackageUpdateController> optional = this.mPackageUpdateControllerOptional;
        FullscreenTaskListener$$ExternalSyntheticLambda0 fullscreenTaskListener$$ExternalSyntheticLambda0 = new FullscreenTaskListener$$ExternalSyntheticLambda0(4);
        fullscreenTaskListener$$ExternalSyntheticLambda0.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(fullscreenTaskListener$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        State state = this.mTasks.get(runningTaskInfo.taskId);
        ActivityManager.RunningTaskInfo runningTaskInfo2 = state.mTaskInfo;
        Point point = runningTaskInfo2.positionInParent;
        boolean z = runningTaskInfo2.isVisible;
        if (this.mWindowDecorViewModelOptional.isPresent()) {
            this.mWindowDecorViewModelOptional.get().onTaskInfoChanged(runningTaskInfo);
        }
        FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController = this.mFullscreenTaskWindowDecorController;
        if (fullscreenTaskWindowDecorController != null) {
            fullscreenTaskWindowDecorController.onTaskInfoChanged(state.mTaskInfo, runningTaskInfo);
        }
        state.mTaskInfo = runningTaskInfo;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 2639626852593250505L, 1L, Long.valueOf(runningTaskInfo.taskId));
        }
        this.mTasks.remove(runningTaskInfo.taskId);
        Optional<WindowDecorViewModel> optional = this.mWindowDecorViewModelOptional;
        FullscreenTaskListener$$ExternalSyntheticLambda0 fullscreenTaskListener$$ExternalSyntheticLambda0 = new FullscreenTaskListener$$ExternalSyntheticLambda0(i);
        fullscreenTaskListener$$ExternalSyntheticLambda0.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(fullscreenTaskListener$$ExternalSyntheticLambda0);
        Optional<DesktopWallpaperActivityTokenProvider> optional2 = this.mDesktopWallpaperActivityTokenProviderOptional;
        FullscreenTaskListener$$ExternalSyntheticLambda0 fullscreenTaskListener$$ExternalSyntheticLambda02 = new FullscreenTaskListener$$ExternalSyntheticLambda0(1);
        fullscreenTaskListener$$ExternalSyntheticLambda02.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional2.ifPresent(fullscreenTaskListener$$ExternalSyntheticLambda02);
        Optional<PackageUpdateController> optional3 = this.mPackageUpdateControllerOptional;
        FullscreenTaskListener$$ExternalSyntheticLambda0 fullscreenTaskListener$$ExternalSyntheticLambda03 = new FullscreenTaskListener$$ExternalSyntheticLambda0(2);
        fullscreenTaskListener$$ExternalSyntheticLambda03.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional3.ifPresent(fullscreenTaskListener$$ExternalSyntheticLambda03);
        FullscreenTaskWindowDecorController fullscreenTaskWindowDecorController = this.mFullscreenTaskWindowDecorController;
        if (fullscreenTaskWindowDecorController != null) {
            fullscreenTaskWindowDecorController.onTaskVanished(runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void reparentChildSurfaceToTask(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControlFindTaskSurface = findTaskSurface(i);
        if (surfaceControlFindTaskSurface != null) {
            transaction.reparent(surfaceControl, surfaceControlFindTaskSurface);
        }
    }

    public String toString() {
        return TAG;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class State {
        SurfaceControl mLeash;
        ActivityManager.RunningTaskInfo mTaskInfo;

        public /* synthetic */ State(int i) {
            this();
        }

        private State() {
        }
    }

    public FullscreenTaskListener(SyncTransactionQueue syncTransactionQueue) {
        this(null, null, syncTransactionQueue, Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), null, null);
    }
}
