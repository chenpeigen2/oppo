package com.android.systemui.screencapture.common.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureRecentTaskInteractor;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.common.domain.model.TargetModel;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecentTasksViewModelImpl extends HydratedActivatable implements RecentTasksViewModel, DrawableLoaderViewModel, AudioSwitchViewModel {
    public final /* synthetic */ DrawableLoaderViewModel $$delegate_0;
    public final /* synthetic */ AudioSwitchViewModel $$delegate_1;
    private final MutableState _selectedTarget;
    private final RecentTaskViewModel.Factory recentTaskViewModelFactory;
    private final State selectedTarget;
    private final State targets;

    public RecentTasksViewModelImpl(ScreenCaptureRecentTaskInteractor screenCaptureRecentTaskInteractor, RecentTaskViewModel.Factory factory, DrawableLoaderViewModel drawableLoaderViewModel, AudioSwitchViewModel audioSwitchViewModel) {
        super(3, null, false);
        this.$$delegate_0 = drawableLoaderViewModel;
        this.$$delegate_1 = audioSwitchViewModel;
        this.recentTaskViewModelFactory = factory;
        this.targets = hydratedStateOf(screenCaptureRecentTaskInteractor.getRecentTasks(), "RecentTasksViewModel#recentTasks", null);
        MutableState mutableStateMutableStateOf = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this._selectedTarget = mutableStateMutableStateOf;
        this.selectedTarget = mutableStateMutableStateOf;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    public RecentTaskViewModel createViewModelFor(TargetModel targetModel) {
        return this.recentTaskViewModelFactory.create((ScreenCaptureRecentTask) targetModel);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.AudioSwitchViewModel
    public State getCaptureAudio() {
        return this.$$delegate_1.getCaptureAudio();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    public State getSelectedTarget() {
        return this.selectedTarget;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    public State getTargets() {
        return this.targets;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public Object loadDrawable(Context context, int i, Continuation continuation) {
        return this.$$delegate_0.loadDrawable(context, i, continuation);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.AudioSwitchViewModel
    public void setCaptureAudio(boolean z) {
        this.$$delegate_1.setCaptureAudio(z);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.RecentTasksViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    public void setSelectedTarget(TargetViewModel targetViewModel) {
        this._selectedTarget.setValue((RecentTaskViewModel) targetViewModel);
    }
}
