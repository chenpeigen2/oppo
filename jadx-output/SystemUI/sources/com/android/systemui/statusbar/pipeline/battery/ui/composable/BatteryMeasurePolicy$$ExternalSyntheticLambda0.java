package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BatteryMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MeasureScope f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Placeable f$4;
    public /* synthetic */ BatteryMeasurePolicy f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair pair;
        Pair pair2;
        MeasureScope measureScope = this.f$0;
        Placeable placeable = this.f$1;
        Placeable placeable2 = this.f$2;
        float f = this.f$3;
        Placeable placeable3 = this.f$4;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (measureScope.getLayoutDirection() == LayoutDirection.Rtl) {
            if (placeable != null) {
                pair2 = TuplesKt.to(Integer.valueOf(MathKt.roundToInt(placeable.getWidth() * 0.8f)), placeable);
            } else if (placeable2 != null) {
                pair2 = TuplesKt.to(Integer.valueOf(MathKt.roundToInt(f) + placeable2.getWidth()), placeable2);
            } else {
                pair2 = TuplesKt.to(0, null);
            }
            int iIntValue = ((Number) pair2.component1()).intValue();
            Placeable placeable4 = (Placeable) pair2.component2();
            placementScope.place(placeable3, iIntValue, 0, 0.0f);
            if (placeable4 != null) {
                placementScope.place(placeable4, 0, MathKt.roundToInt((placeable3.getHeight() - placeable4.getHeight()) / 2.0f), 0.0f);
            }
        } else {
            placementScope.place(placeable3, 0, 0, 0.0f);
            if (placeable != null) {
                pair = TuplesKt.to(Integer.valueOf(MathKt.roundToInt(placeable3.getWidth() - (placeable.getWidth() * 0.2f))), placeable);
            } else if (placeable2 != null) {
                pair = TuplesKt.to(Integer.valueOf(MathKt.roundToInt(f) + placeable3.getWidth()), placeable2);
            } else {
                pair = TuplesKt.to(0, null);
            }
            int iIntValue2 = ((Number) pair.component1()).intValue();
            Placeable placeable5 = (Placeable) pair.component2();
            if (placeable5 != null) {
                placementScope.place(placeable5, iIntValue2, MathKt.roundToInt((placeable3.getHeight() - placeable5.getHeight()) / 2.0f), 0.0f);
            }
        }
        return Unit.INSTANCE;
    }
}
