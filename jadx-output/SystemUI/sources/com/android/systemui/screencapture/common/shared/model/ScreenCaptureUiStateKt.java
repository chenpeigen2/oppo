package com.android.systemui.screencapture.common.shared.model;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ScreenCaptureUiStateKt {
    public static final String getMethodName(ScreenCaptureUiState screenCaptureUiState) {
        if (screenCaptureUiState instanceof ScreenCaptureUiState.Visible) {
            return "ScreenCapture#show";
        }
        if (screenCaptureUiState instanceof ScreenCaptureUiState.Invisible) {
            return "ScreenCapture#dismiss";
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final int getTracingCookie(ScreenCaptureUiState screenCaptureUiState) {
        return screenCaptureUiState.hashCode();
    }
}
