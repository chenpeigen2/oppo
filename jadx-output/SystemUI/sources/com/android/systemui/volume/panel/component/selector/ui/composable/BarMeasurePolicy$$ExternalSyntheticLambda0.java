package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BarMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ Placeable f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        Placeable placeable2 = this.f$1;
        Placeable placeable3 = this.f$2;
        Placeable placeable4 = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.placeRelative(placeable, 0, 0, RadioButtonBarComponent.ButtonsBackground.getZIndex());
        placementScope.placeRelative(placeable2, 0, 0, RadioButtonBarComponent.Indicator.getZIndex());
        placementScope.placeRelative(placeable3, 0, 0, RadioButtonBarComponent.Buttons.getZIndex());
        placementScope.placeRelative(placeable4, 0, placeable.getHeight(), RadioButtonBarComponent.Labels.getZIndex());
        return Unit.INSTANCE;
    }
}
