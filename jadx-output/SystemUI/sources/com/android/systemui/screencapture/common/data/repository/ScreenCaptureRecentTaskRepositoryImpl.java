package com.android.systemui.screencapture.common.data.repository;

import com.android.systemui.mediaprojection.appselector.data.RecentTaskListProvider;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRecentTaskRepositoryImpl implements ScreenCaptureRecentTaskRepository {
    private final StateFlow recentTasks;

    public ScreenCaptureRecentTaskRepositoryImpl(CoroutineScope coroutineScope, CoroutineContext coroutineContext, RecentTaskListProvider recentTaskListProvider, TaskStackChangeListeners taskStackChangeListeners) {
        this.recentTasks = FlowKt.stateIn(FlowKt.flowOn(LatestConflatedKt.mapLatestConflated(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1(taskStackChangeListeners, null)), new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$2(2, null)), new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3(recentTaskListProvider, null)), coroutineContext), coroutineScope, SharingStarted.Companion.getEagerly(), null);
    }

    @Override // com.android.systemui.screencapture.common.data.repository.ScreenCaptureRecentTaskRepository
    public StateFlow getRecentTasks() {
        return this.recentTasks;
    }
}
