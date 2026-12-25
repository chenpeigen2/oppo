package com.android.wm.shell.compatui.api;

import android.app.ActivityManager;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.sysui.ShellInit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUISharedRepositoryCleanUp implements ShellTaskOrganizer.TaskVanishedListener {
    private final CompatUISharedStateRepository sharedStateRepository;

    public CompatUISharedRepositoryCleanUp(ShellInit shellInit, final ShellTaskOrganizer shellTaskOrganizer, CompatUISharedStateRepository compatUISharedStateRepository) {
        this.sharedStateRepository = compatUISharedStateRepository;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.compatui.api.CompatUISharedRepositoryCleanUp.1
            @Override // java.lang.Runnable
            public final void run() {
                shellTaskOrganizer.addTaskVanishedListener(this);
            }
        }, this);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.sharedStateRepository.delete(runningTaskInfo.taskId);
    }
}
