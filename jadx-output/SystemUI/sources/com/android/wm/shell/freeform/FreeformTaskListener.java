package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import android.content.Context;
import android.util.SparseArray;
import android.view.SurfaceControl;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.pip.PipTransitionState$$ExternalSyntheticBUOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FreeformTaskListener implements ShellTaskOrganizer.TaskListener, ShellTaskOrganizer.FocusListener {
    private static final String TAG = "FreeformTaskListener";
    private final Context mContext;
    private final DesktopModeLoggerTransitionObserver mDesktopModeLoggerTransitionObserver;
    private final DesktopState mDesktopState;
    private final Optional<DesktopTasksController> mDesktopTasksController;
    private final Optional<DesktopUserRepositories> mDesktopUserRepositories;
    private final LaunchAdjacentController mLaunchAdjacentController;
    private final ShellTaskOrganizer mShellTaskOrganizer;
    private final Optional<TaskChangeListener> mTaskChangeListener;
    private final SparseArray<State> mTasks = new SparseArray<>();
    private final WindowDecorViewModel mWindowDecorationViewModel;

    public FreeformTaskListener(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Optional<DesktopUserRepositories> optional, Optional<DesktopTasksController> optional2, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver, LaunchAdjacentController launchAdjacentController, WindowDecorViewModel windowDecorViewModel, Optional<TaskChangeListener> optional3, DesktopState desktopState) {
        this.mContext = context;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mWindowDecorationViewModel = windowDecorViewModel;
        this.mDesktopUserRepositories = optional;
        this.mDesktopTasksController = optional2;
        this.mDesktopModeLoggerTransitionObserver = desktopModeLoggerTransitionObserver;
        this.mLaunchAdjacentController = launchAdjacentController;
        this.mTaskChangeListener = optional3;
        this.mDesktopState = desktopState;
        if (FreeformComponents.requiresFreeformComponents(desktopState)) {
            FreeformTaskListener$$ExternalSyntheticLambda1 freeformTaskListener$$ExternalSyntheticLambda1 = new FreeformTaskListener$$ExternalSyntheticLambda1();
            freeformTaskListener$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(freeformTaskListener$$ExternalSyntheticLambda1, this);
        }
    }

    private SurfaceControl findTaskSurface(int i) {
        if (this.mTasks.contains(i)) {
            return this.mTasks.get(i).mLeash;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "There is no surface for taskId="));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mShellTaskOrganizer.addListenerForType(this, -5);
        if (this.mDesktopState.canEnterDesktopMode()) {
            this.mShellTaskOrganizer.addFocusListener(this);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        builder.setParent(findTaskSurface(i));
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + this);
        printWriter.println(strM + this.mTasks.size() + " tasks");
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.FocusListener
    public void onFocusTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (this.mTasks.get(runningTaskInfo.taskId) != null) {
            PipTransitionState$$ExternalSyntheticBUOutline0.m(runningTaskInfo.taskId, "Task appeared more than once: #");
            return;
        }
        int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -522657126447760400L, 1L, Long.valueOf(runningTaskInfo.taskId));
        }
        State state = new State(i);
        state.mTaskInfo = runningTaskInfo;
        state.mLeash = surfaceControl;
        this.mTasks.put(runningTaskInfo.taskId, state);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        State state = this.mTasks.get(runningTaskInfo.taskId);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -6374475520259048639L, 1L, Long.valueOf(runningTaskInfo.taskId));
        }
        this.mWindowDecorationViewModel.onTaskInfoChanged(runningTaskInfo);
        state.mTaskInfo = runningTaskInfo;
        if (this.mDesktopState.canEnterDesktopMode()) {
            Optional<TaskChangeListener> optional = this.mTaskChangeListener;
            FreeformTaskListener$$ExternalSyntheticLambda0 freeformTaskListener$$ExternalSyntheticLambda0 = new FreeformTaskListener$$ExternalSyntheticLambda0();
            freeformTaskListener$$ExternalSyntheticLambda0.f$0 = runningTaskInfo;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskListener$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -4742266005662387936L, 1L, Long.valueOf(runningTaskInfo.taskId));
        }
        this.mTasks.remove(runningTaskInfo.taskId);
        this.mDesktopModeLoggerTransitionObserver.onTaskVanished(runningTaskInfo);
        this.mWindowDecorationViewModel.onTaskVanished(runningTaskInfo);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public void reparentChildSurfaceToTask(int i, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        transaction.reparent(surfaceControl, findTaskSurface(i));
    }

    public String toString() {
        return TAG;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class State {
        SurfaceControl mLeash;
        ActivityManager.RunningTaskInfo mTaskInfo;

        public /* synthetic */ State(int i) {
            this();
        }

        private State() {
        }
    }
}
