package com.android.systemui.screencapture.ui;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayUi$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureCameraTransformationViewModel f$0;

    public /* synthetic */ ScreenCaptureOverlayUi$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel = this.f$0;
        switch (i) {
            case 0:
                screenCaptureCameraTransformationViewModel.onSurfaceScreenBoundsUpdated(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, false));
                break;
            default:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope.setTranslationX(screenCaptureCameraTransformationViewModel.getOffsetX());
                reusableGraphicsLayerScope.setTranslationY(screenCaptureCameraTransformationViewModel.getOffsetY());
                reusableGraphicsLayerScope.setRotationZ(screenCaptureCameraTransformationViewModel.getRotation());
                reusableGraphicsLayerScope.setScaleX(screenCaptureCameraTransformationViewModel.getScale());
                reusableGraphicsLayerScope.setScaleY(screenCaptureCameraTransformationViewModel.getScale());
                break;
        }
        return Unit.INSTANCE;
    }
}
