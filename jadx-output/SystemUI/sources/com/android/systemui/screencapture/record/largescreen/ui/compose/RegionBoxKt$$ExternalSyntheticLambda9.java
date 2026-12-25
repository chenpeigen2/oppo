package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ RegionBoxState f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ Density f$3;
    public /* synthetic */ Placeable f$4;
    public /* synthetic */ Placeable f$5;
    public /* synthetic */ Placeable f$6;
    public /* synthetic */ Placeable f$7;
    public /* synthetic */ Placeable f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        RegionBoxState regionBoxState = this.f$1;
        Placeable placeable2 = this.f$2;
        Density density = this.f$3;
        Placeable placeable3 = this.f$4;
        Placeable placeable4 = this.f$5;
        Placeable placeable5 = this.f$6;
        Placeable placeable6 = this.f$7;
        Placeable placeable7 = this.f$8;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.place(placeable, 0, 0, 0.0f);
        if (regionBoxState.getDragMode() == DragMode.RESIZING || regionBoxState.getDragMode() == DragMode.DRAWING) {
            placementScope.place(placeable2, 0, 0, 0.0f);
        }
        if (regionBoxState.getDragMode() == DragMode.NONE) {
            float fMo239toPx0680j_4 = density.mo239toPx0680j_4(Dp.m4514constructorimpl(48.0f)) / 2.0f;
            float fMo239toPx0680j_42 = density.mo239toPx0680j_4(Dp.m4514constructorimpl(1.0f));
            float f = (-fMo239toPx0680j_4) + fMo239toPx0680j_42;
            placementScope.place(placeable3, MathKt.roundToInt(f), MathKt.roundToInt(f), 0.0f);
            placementScope.place(placeable4, MathKt.roundToInt((placeable.getWidth() - fMo239toPx0680j_4) - fMo239toPx0680j_42), MathKt.roundToInt(f), 0.0f);
            placementScope.place(placeable5, MathKt.roundToInt((placeable.getWidth() - fMo239toPx0680j_4) - fMo239toPx0680j_42), MathKt.roundToInt((placeable.getHeight() - fMo239toPx0680j_4) - fMo239toPx0680j_42), 0.0f);
            placementScope.place(placeable6, MathKt.roundToInt(f), MathKt.roundToInt((placeable.getHeight() - fMo239toPx0680j_4) - fMo239toPx0680j_42), 0.0f);
        }
        placementScope.place(placeable7, 0, 0, 0.0f);
        return Unit.INSTANCE;
    }
}
