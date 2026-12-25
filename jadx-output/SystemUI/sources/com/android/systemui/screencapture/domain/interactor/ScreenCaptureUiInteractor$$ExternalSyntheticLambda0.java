package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureUiInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScreenCaptureUiParameters f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) obj;
        return screenCaptureUiState instanceof ScreenCaptureUiState.Visible ? screenCaptureUiState : new ScreenCaptureUiState.Visible(this.f$0);
    }
}
