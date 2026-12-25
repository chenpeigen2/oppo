package com.android.systemui.screencapture.ui;

import androidx.compose.foundation.AndroidExternalSurfaceScope;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayUi$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureCameraViewModel f$0;

    public /* synthetic */ ScreenCaptureOverlayUi$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ScreenCaptureCameraViewModel screenCaptureCameraViewModel = this.f$0;
        switch (i) {
            case 0:
                ((AndroidExternalSurfaceScope) obj).onSurface(new ScreenCaptureOverlayUi$Camera$4$2$1$1(screenCaptureCameraViewModel, null));
                break;
            default:
                screenCaptureCameraViewModel.onSurfaceDestroyed();
                break;
        }
        return Unit.INSTANCE;
    }
}
