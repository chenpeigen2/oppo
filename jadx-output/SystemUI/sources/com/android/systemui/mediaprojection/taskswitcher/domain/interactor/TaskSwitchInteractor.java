package com.android.systemui.mediaprojection.taskswitcher.domain.interactor;

import android.app.ActivityManager;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionRepository;
import com.android.systemui.mediaprojection.taskswitcher.data.repository.TasksRepository;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TaskSwitchInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "TaskSwitchInteractor";
    private final MediaProjectionRepository mediaProjectionRepository;
    private final Flow taskSwitchChanges;
    private final TasksRepository tasksRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TaskSwitchInteractor(MediaProjectionRepository mediaProjectionRepository, TasksRepository tasksRepository) {
        this.mediaProjectionRepository = mediaProjectionRepository;
        this.tasksRepository = tasksRepository;
        this.taskSwitchChanges = FlowKt.transformLatest(mediaProjectionRepository.getMediaProjectionState(), new TaskSwitchInteractor$special$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow getTaskSwitchChanges() {
        return this.taskSwitchChanges;
    }

    public final Object goBackToTask(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        Object objLaunchRecentTask = this.tasksRepository.launchRecentTask(runningTaskInfo, continuation);
        return objLaunchRecentTask == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLaunchRecentTask : Unit.INSTANCE;
    }

    public final Object switchProjectedTask(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        Object objSwitchProjectedTask = this.mediaProjectionRepository.switchProjectedTask(runningTaskInfo, continuation);
        return objSwitchProjectedTask == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSwitchProjectedTask : Unit.INSTANCE;
    }
}
