package com.android.systemui.screencapture.common.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.screencapture.common.domain.model.TargetModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AppContentsViewModel extends TargetsViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AppContentsViewModel create(String str, int i, int i2, int i3);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    AppContentViewModel createViewModelFor(TargetModel targetModel);

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    /* synthetic */ TargetViewModel createViewModelFor(TargetModel targetModel);

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.AudioSwitchViewModel
    /* synthetic */ State getCaptureAudio();

    State getProjectionCallback();

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    State getSelectedTarget();

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    State getTargets();

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    /* synthetic */ Object loadDrawable(Context context, int i, Continuation continuation);

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.AudioSwitchViewModel
    /* synthetic */ void setCaptureAudio(boolean z);

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    /* synthetic */ void setSelectedTarget(TargetViewModel targetViewModel);
}
