package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.data.repository.ScreenCaptureTracingRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureTracingInteractor {
    private final ScreenCaptureTracingRepository repository;

    public ScreenCaptureTracingInteractor(ScreenCaptureTracingRepository screenCaptureTracingRepository) {
        this.repository = screenCaptureTracingRepository;
    }

    public final void beginVisibilityChangeSection(ScreenCaptureUiState screenCaptureUiState) {
        this.repository.beginVisibilityChangeSection(screenCaptureUiState);
    }

    public final void endVisibilityChangeSection(ScreenCaptureUiState screenCaptureUiState) {
        this.repository.endVisibilityChangeSection(screenCaptureUiState);
    }
}
