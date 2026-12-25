package com.android.systemui.screencapture.record.camera.ui.viewmodel;

import androidx.compose.foundation.gestures.DefaultTransformableState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureCameraTransformationViewModel f$0;

    public /* synthetic */ ScreenCaptureCameraTransformationViewModel$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel = this.f$0;
        switch (i) {
            case 0:
                return ScreenCaptureCameraTransformationViewModel.m6591$r8$lambda$V5lwEOqQIQ966jSp3Sp5fPFUTk(screenCaptureCameraTransformationViewModel);
            case 1:
                return Boolean.valueOf(((DefaultTransformableState) screenCaptureCameraTransformationViewModel.getTransformableState()).isTransformInProgress());
            case 2:
                return screenCaptureCameraTransformationViewModel.getSafeGestureBounds();
            default:
                return screenCaptureCameraTransformationViewModel.getSurfaceScreenBounds();
        }
    }
}
