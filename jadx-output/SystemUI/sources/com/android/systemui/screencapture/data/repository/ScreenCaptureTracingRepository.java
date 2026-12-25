package com.android.systemui.screencapture.data.repository;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenCaptureTracingRepository {
    void beginVisibilityChangeSection(ScreenCaptureUiState screenCaptureUiState);

    void endVisibilityChangeSection(ScreenCaptureUiState screenCaptureUiState);
}
