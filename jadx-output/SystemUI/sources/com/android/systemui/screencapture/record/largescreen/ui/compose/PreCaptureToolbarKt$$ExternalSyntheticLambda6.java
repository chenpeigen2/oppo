package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntRectKt;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreCaptureToolbarKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreCaptureToolbarViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        PreCaptureToolbarViewModel preCaptureToolbarViewModel = this.f$0;
        switch (i) {
            case 0:
                preCaptureToolbarViewModel.setToolbarBounds(RectHelper_androidKt.toAndroidRect(IntRectKt.roundToIntRect(LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj, true))));
                break;
            default:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setAlpha(preCaptureToolbarViewModel.getToolbarOpacity());
                break;
        }
        return Unit.INSTANCE;
    }
}
