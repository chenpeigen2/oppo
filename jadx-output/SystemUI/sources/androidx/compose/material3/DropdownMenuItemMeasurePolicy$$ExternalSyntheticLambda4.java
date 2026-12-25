package androidx.compose.material3;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, placeable, 0, Alignment.Companion.getCenterVertically().align(placeable.getHeight(), this.f$1), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
