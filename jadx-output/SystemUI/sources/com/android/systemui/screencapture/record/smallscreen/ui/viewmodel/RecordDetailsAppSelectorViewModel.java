package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsAppSelectorViewModel extends HydratedActivatable {
    private final RecentTaskViewModel.Factory recentTaskViewModelFactory;
    private final State recentTasks$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RecordDetailsAppSelectorViewModel create();
    }

    public RecordDetailsAppSelectorViewModel(RecordDetailsTargetInteractor recordDetailsTargetInteractor, RecentTaskViewModel.Factory factory) {
        super(3, null, false);
        this.recentTaskViewModelFactory = factory;
        this.recentTasks$delegate = hydratedStateOf(recordDetailsTargetInteractor.getRecentTasks(), "RecordDetailsAppSelectorViewModel#recentTasks");
    }

    public final RecentTaskViewModel createTaskViewModel(ScreenCaptureRecentTask screenCaptureRecentTask) {
        return this.recentTaskViewModelFactory.create(screenCaptureRecentTask);
    }

    public final List<ScreenCaptureRecentTask> getRecentTasks() {
        return (List) this.recentTasks$delegate.getValue();
    }
}
