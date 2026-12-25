package com.android.systemui.screencapture.ui;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayUi$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureOverlayUi f$0;

    public /* synthetic */ ScreenCaptureOverlayUi$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ScreenCaptureOverlayUi screenCaptureOverlayUi = this.f$0;
        switch (i) {
            case 0:
                return screenCaptureOverlayUi.cameraViewModelFactory.create();
            default:
                return screenCaptureOverlayUi.cameraTransformationViewModel.create();
        }
    }
}
