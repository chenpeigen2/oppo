package com.android.systemui.screencapture.common.domain.interactor;

import com.android.systemui.screencapture.common.data.repository.ScreenCaptureRecentTaskRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRecentTaskInteractor {
    private final Flow recentTasks;

    public ScreenCaptureRecentTaskInteractor(ScreenCaptureRecentTaskRepository screenCaptureRecentTaskRepository) {
        StateFlow recentTasks = screenCaptureRecentTaskRepository.getRecentTasks();
        ScreenCaptureRecentTaskInteractor$special$$inlined$mapNotNull$1 screenCaptureRecentTaskInteractor$special$$inlined$mapNotNull$1 = new ScreenCaptureRecentTaskInteractor$special$$inlined$mapNotNull$1();
        screenCaptureRecentTaskInteractor$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = recentTasks;
        VarHandle.storeStoreFence();
        this.recentTasks = screenCaptureRecentTaskInteractor$special$$inlined$mapNotNull$1;
    }

    public final Flow getRecentTasks() {
        return this.recentTasks;
    }
}
