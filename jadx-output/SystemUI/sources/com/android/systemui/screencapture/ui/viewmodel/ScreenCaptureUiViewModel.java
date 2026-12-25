package com.android.systemui.screencapture.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureTracingInteractor;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureUiViewModel extends HydratedActivatable {
    private final ScreenCaptureUiInteractor interactor;
    private final State state$delegate;
    private final ScreenCaptureTracingInteractor tracingInteractor;
    private final ScreenCaptureType type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ScreenCaptureUiViewModel create(ScreenCaptureType screenCaptureType);
    }

    public ScreenCaptureUiViewModel(ScreenCaptureType screenCaptureType, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenCaptureTracingInteractor screenCaptureTracingInteractor) {
        super(3, null, false);
        this.type = screenCaptureType;
        this.interactor = screenCaptureUiInteractor;
        this.tracingInteractor = screenCaptureTracingInteractor;
        this.state$delegate = hydratedStateOf(screenCaptureUiInteractor.uiState(screenCaptureType), "ScreenCaptureUiViewModel#state", new ScreenCaptureUiState.Invisible());
    }

    public final ScreenCaptureUiState getState() {
        return (ScreenCaptureUiState) this.state$delegate.getValue();
    }

    public final void onFinishedChangingVisibility() {
        this.tracingInteractor.endVisibilityChangeSection(getState());
    }
}
