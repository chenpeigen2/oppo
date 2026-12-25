package com.android.systemui.screencapture.ui;

import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureOverlayUi$Camera$4$5$1 implements Function0 {
    public /* synthetic */ ScreenCaptureCameraViewModel $viewModel;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.$viewModel.onSurfaceClicked();
        return Unit.INSTANCE;
    }
}
