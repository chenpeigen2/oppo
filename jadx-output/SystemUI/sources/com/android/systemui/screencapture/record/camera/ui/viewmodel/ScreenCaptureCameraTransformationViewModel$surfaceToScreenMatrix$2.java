package com.android.systemui.screencapture.record.camera.ui.viewmodel;

import android.util.Size;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Matrix;
import com.android.systemui.util.SizeExtKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureCameraTransformationViewModel this$0;

    public /* synthetic */ ScreenCaptureCameraTransformationViewModel$surfaceToScreenMatrix$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                float[] fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
                ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel = this.this$0;
                Size subjectSize = screenCaptureCameraTransformationViewModel.getSubjectSize();
                Rect surfaceScreenBounds = screenCaptureCameraTransformationViewModel.getSurfaceScreenBounds();
                if (!SizeExtKt.isEmpty(subjectSize) && !surfaceScreenBounds.isEmpty()) {
                    Matrix.m3097resetToPivotedTransformimpl$default(fArrM3091constructorimpl, 0.0f, 0.0f, surfaceScreenBounds.getLeft(), surfaceScreenBounds.getTop(), 0.0f, 0.0f, 0.0f, (surfaceScreenBounds.getRight() - surfaceScreenBounds.getLeft()) / subjectSize.getWidth(), (surfaceScreenBounds.getBottom() - surfaceScreenBounds.getTop()) / subjectSize.getHeight(), 1267);
                }
                return new Matrix(fArrM3091constructorimpl);
            default:
                ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel2 = this.this$0;
                Rect surfaceScreenBounds2 = screenCaptureCameraTransformationViewModel2.getSurfaceScreenBounds();
                float right = (surfaceScreenBounds2.getRight() - surfaceScreenBounds2.getLeft()) / 2.0f;
                float bottom = (surfaceScreenBounds2.getBottom() - surfaceScreenBounds2.getTop()) / 2.0f;
                float offsetX = screenCaptureCameraTransformationViewModel2.getOffsetX();
                float offsetY = screenCaptureCameraTransformationViewModel2.getOffsetY();
                float scale = screenCaptureCameraTransformationViewModel2.getScale();
                float rotation = screenCaptureCameraTransformationViewModel2.getRotation();
                float[] fArrM3091constructorimpl2 = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
                Matrix.m3097resetToPivotedTransformimpl$default(fArrM3091constructorimpl2, right, bottom, offsetX, offsetY, 0.0f, 0.0f, rotation, scale, scale, 1136);
                return new Matrix(fArrM3091constructorimpl2);
        }
    }
}
