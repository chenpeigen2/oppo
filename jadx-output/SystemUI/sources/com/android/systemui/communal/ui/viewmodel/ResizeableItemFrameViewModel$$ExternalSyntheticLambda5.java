package com.android.systemui.communal.ui.viewmodel;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.Unit;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameViewModel$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ ResizeableItemFrameViewModel.GridLayoutInfo f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ResizeableItemFrameViewModel.GridLayoutInfo gridLayoutInfo = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = this.f$3;
        DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj;
        int resizeMultiple = gridLayoutInfo.getResizeMultiple();
        if (resizeMultiple <= 0) {
            Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(resizeMultiple, "Step must be positive, was: ", "."));
            return null;
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i, i2, resizeMultiple);
        if (i <= progressionLastElement) {
            while (true) {
                draggableAnchorsConfig.at(Integer.valueOf(i - i3), Integer.signum(r4) * ((int) ((gridLayoutInfo.heightPerSpanPx + gridLayoutInfo.verticalItemSpacingPx) * Math.abs(r4))));
                if (i == progressionLastElement) {
                    break;
                }
                i += resizeMultiple;
            }
        }
        return Unit.INSTANCE;
    }
}
