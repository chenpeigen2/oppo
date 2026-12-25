package com.android.systemui.screencapture.data.repository;

import android.os.Trace;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiStateKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureTracingRepositoryImpl implements ScreenCaptureTracingRepository {
    @Override // com.android.systemui.screencapture.data.repository.ScreenCaptureTracingRepository
    public void beginVisibilityChangeSection(ScreenCaptureUiState screenCaptureUiState) {
        Trace.beginAsyncSection(ScreenCaptureUiStateKt.getMethodName(screenCaptureUiState), ScreenCaptureUiStateKt.getTracingCookie(screenCaptureUiState));
    }

    @Override // com.android.systemui.screencapture.data.repository.ScreenCaptureTracingRepository
    public void endVisibilityChangeSection(ScreenCaptureUiState screenCaptureUiState) {
        Trace.endAsyncSection(ScreenCaptureUiStateKt.getMethodName(screenCaptureUiState), ScreenCaptureUiStateKt.getTracingCookie(screenCaptureUiState));
    }
}
