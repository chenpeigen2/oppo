package androidx.compose.material3;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        int i = this.f$1;
        Placeable placeable2 = this.f$2;
        Placeable placeable3 = this.f$3;
        int i2 = this.f$4;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        Alignment.Companion companion = Alignment.Companion;
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, companion.getCenterVertically().align(placeable.getHeight(), i), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, placeable.getWidth(), companion.getCenterVertically().align(placeable2.getHeight(), i), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i2 - placeable3.getWidth(), companion.getCenterVertically().align(placeable3.getHeight(), i), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
