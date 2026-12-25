package androidx.compose.material3;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda27 implements Function3 {
    public /* synthetic */ BottomAppBarScrollBehavior f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BottomAppBarState state;
        BottomAppBarState state2;
        BottomAppBarScrollBehavior bottomAppBarScrollBehavior = this.f$0;
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(((Constraints) obj3).value);
        if (bottomAppBarScrollBehavior != null && (state2 = bottomAppBarScrollBehavior.getState()) != null) {
            ((BottomAppBarStateImpl) state2).setHeightOffsetLimit(-placeableMo3825measureBRTryo0.getHeight());
        }
        float height = placeableMo3825measureBRTryo0.getHeight() + ((bottomAppBarScrollBehavior == null || (state = bottomAppBarScrollBehavior.getState()) == null) ? 0.0f : ((BottomAppBarStateImpl) state).getHeightOffset());
        float f = height >= 0.0f ? height : 0.0f;
        int width = placeableMo3825measureBRTryo0.getWidth();
        int iRoundToInt = MathKt.roundToInt(f);
        AppBarKt$$ExternalSyntheticLambda26 appBarKt$$ExternalSyntheticLambda26 = new AppBarKt$$ExternalSyntheticLambda26(1);
        appBarKt$$ExternalSyntheticLambda26.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, iRoundToInt, null, appBarKt$$ExternalSyntheticLambda26, 4, null);
    }
}
