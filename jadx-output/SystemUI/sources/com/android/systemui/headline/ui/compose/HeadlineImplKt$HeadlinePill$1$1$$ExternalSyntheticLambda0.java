package com.android.systemui.headline.ui.compose;

import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$HeadlinePill$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        Placeable placeable2 = this.f$3;
        int i3 = this.f$4;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i, DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(placeable, i2, 2), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, (i3 - placeable2.getWidth()) - i, DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(placeable2, i2, 2), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
