package com.android.systemui.screencapture.common.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.screencapture.common.domain.model.TargetModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TargetsViewModel extends Activatable, DrawableLoaderViewModel, AudioSwitchViewModel {
    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    TargetViewModel createViewModelFor(TargetModel targetModel);

    /* synthetic */ State getCaptureAudio();

    State getSelectedTarget();

    State getTargets();

    /* synthetic */ Object loadDrawable(Context context, int i, Continuation continuation);

    /* synthetic */ void setCaptureAudio(boolean z);

    void setSelectedTarget(TargetViewModel targetViewModel);
}
