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
public final /* synthetic */ class EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ EnterAlwaysSearchBarScrollBehavior f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EnterAlwaysSearchBarScrollBehavior enterAlwaysSearchBarScrollBehavior = this.f$0;
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(((Constraints) obj3).value);
        int iRoundToInt = MathKt.roundToInt(enterAlwaysSearchBarScrollBehavior.getScrollOffset());
        int height = placeableMo3825measureBRTryo0.getHeight() + iRoundToInt;
        if (height < 0) {
            height = 0;
        }
        int width = placeableMo3825measureBRTryo0.getWidth();
        EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda5 enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda5 = new EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda5();
        enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda5.f$0 = placeableMo3825measureBRTryo0;
        enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda5.f$1 = iRoundToInt;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda5, 4, null);
    }
}
