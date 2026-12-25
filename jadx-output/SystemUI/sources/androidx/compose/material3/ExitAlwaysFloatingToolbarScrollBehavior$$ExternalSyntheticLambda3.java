package androidx.compose.material3;

import androidx.compose.material3.FloatingToolbarExitDirection;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ ExitAlwaysFloatingToolbarScrollBehavior f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExitAlwaysFloatingToolbarScrollBehavior exitAlwaysFloatingToolbarScrollBehavior = this.f$0;
        Placeable placeable = this.f$1;
        float f = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int iMo1256getExitDirection8LIK8E = exitAlwaysFloatingToolbarScrollBehavior.mo1256getExitDirection8LIK8E();
        FloatingToolbarExitDirection.Companion companion = FloatingToolbarExitDirection.Companion;
        if (iMo1256getExitDirection8LIK8E == companion.m1313getStart8LIK8E()) {
            Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, MathKt.roundToInt(f), 0, null, 12);
        } else if (iMo1256getExitDirection8LIK8E == companion.m1312getEnd8LIK8E()) {
            Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, -MathKt.roundToInt(f), 0, null, 12);
        } else if (iMo1256getExitDirection8LIK8E == companion.m1314getTop8LIK8E()) {
            Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, 0, MathKt.roundToInt(f), null, 12);
        } else if (iMo1256getExitDirection8LIK8E == companion.m1311getBottom8LIK8E()) {
            Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, 0, -MathKt.roundToInt(f), null, 12);
        }
        return Unit.INSTANCE;
    }
}
