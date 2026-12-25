package com.android.wm.shell.compatui.letterbox.state;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventKt;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class LetterboxTaskListenerAdapter implements ShellTaskOrganizer.TaskVanishedListener, ShellTaskOrganizer.TaskAppearedListener, ShellTaskOrganizer.TaskInfoChangedListener {
    private final LetterboxTaskInfoRepository letterboxTaskInfoRepository;

    public LetterboxTaskListenerAdapter(ShellInit shellInit, final ShellTaskOrganizer shellTaskOrganizer, LetterboxTaskInfoRepository letterboxTaskInfoRepository) {
        this.letterboxTaskInfoRepository = letterboxTaskInfoRepository;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.state.LetterboxTaskListenerAdapter.1
            @Override // java.lang.Runnable
            public final void run() {
                shellTaskOrganizer.addTaskAppearedListener(this);
                shellTaskOrganizer.addTaskVanishedListener(this);
                shellTaskOrganizer.addTaskInfoChangedListener(this);
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LetterboxTaskInfoState onTaskInfoChanged$lambda$0(ActivityManager.RunningTaskInfo runningTaskInfo, LetterboxTaskInfoState letterboxTaskInfoState) {
        return LetterboxTaskInfoState.copy$default(letterboxTaskInfoState, null, null, 0, 0, runningTaskInfo.configuration, 15, null);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        LetterboxTaskInfoRepositoryKt.updateTaskLeafState(this.letterboxTaskInfoRepository, runningTaskInfo, surfaceControl);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!LetterboxLifecycleEventKt.isALeafTask(runningTaskInfo)) {
            this.letterboxTaskInfoRepository.delete(runningTaskInfo.taskId);
        }
        LetterboxTaskInfoRepository letterboxTaskInfoRepository = this.letterboxTaskInfoRepository;
        int i = runningTaskInfo.taskId;
        LetterboxTaskListenerAdapter$$ExternalSyntheticLambda0 letterboxTaskListenerAdapter$$ExternalSyntheticLambda0 = new LetterboxTaskListenerAdapter$$ExternalSyntheticLambda0();
        letterboxTaskListenerAdapter$$ExternalSyntheticLambda0.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        letterboxTaskInfoRepository.update(i, letterboxTaskListenerAdapter$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.letterboxTaskInfoRepository.delete(runningTaskInfo.taskId);
    }
}
