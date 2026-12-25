package androidx.compose.material3;

import androidx.compose.material3.FloatingToolbarExitDirection;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ ExitAlwaysFloatingToolbarScrollBehavior f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        ExitAlwaysFloatingToolbarScrollBehavior exitAlwaysFloatingToolbarScrollBehavior = this.f$1;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        ref$BooleanRef.element = measureScope.getLayoutDirection() == LayoutDirection.Rtl;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(constraints.value);
        FloatingToolbarExitDirection.Companion companion = FloatingToolbarExitDirection.Companion;
        float offset = (CollectionsKt__CollectionsKt.listOf((Object[]) new FloatingToolbarExitDirection[]{FloatingToolbarExitDirection.m1309boximpl(companion.m1313getStart8LIK8E()), FloatingToolbarExitDirection.m1309boximpl(companion.m1312getEnd8LIK8E())}).contains(FloatingToolbarExitDirection.m1309boximpl(exitAlwaysFloatingToolbarScrollBehavior.mo1256getExitDirection8LIK8E())) && ref$BooleanRef.element) ? -((FloatingToolbarStateImpl) exitAlwaysFloatingToolbarScrollBehavior.getState()).getOffset() : ((FloatingToolbarStateImpl) exitAlwaysFloatingToolbarScrollBehavior.getState()).getOffset();
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda3 exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda3 = new ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda3();
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda3.f$0 = exitAlwaysFloatingToolbarScrollBehavior;
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda3.f$1 = placeableMo3825measureBRTryo0;
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda3.f$2 = offset;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda3, 4, null);
    }
}
