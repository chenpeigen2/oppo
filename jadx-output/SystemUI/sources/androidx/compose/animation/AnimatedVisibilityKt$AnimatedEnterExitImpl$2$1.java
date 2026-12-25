package androidx.compose.animation;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1 extends Lambda implements Function3 {
    final /* synthetic */ OnLookaheadMeasured $onLookaheadMeasured;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        final Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(((Constraints) obj3).value);
        if (!measureScope.isLookingAhead()) {
            return MeasureScope.layout$default(measureScope, placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getHeight(), null, new Function1() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    ((Placeable.PlacementScope) obj4).place(placeableMo3825measureBRTryo0, 0, 0, 0.0f);
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        placeableMo3825measureBRTryo0.getWidth();
        placeableMo3825measureBRTryo0.getHeight();
        throw null;
    }
}
