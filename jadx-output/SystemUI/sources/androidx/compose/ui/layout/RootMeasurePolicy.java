package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RootMeasurePolicy extends LayoutNode.NoIntrinsicsMeasurePolicy {
    public static final RootMeasurePolicy INSTANCE = new RootMeasurePolicy("Undefined intrinsics block and it is required");

    @Override // androidx.compose.ui.node.LayoutNode.NoIntrinsicsMeasurePolicy, androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        int size = list.size();
        if (size == 0) {
            return MeasureScope.layout$default(measureScope, Constraints.m4500getMinWidthimpl(j), Constraints.m4499getMinHeightimpl(j), null, new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        if (size == 1) {
            final Placeable placeableMo3825measureBRTryo0 = list.get(0).mo3825measureBRTryo0(j);
            return MeasureScope.layout$default(measureScope, ConstraintsKt.m4509constrainWidthK40F9xA(placeableMo3825measureBRTryo0.getWidth(), j), ConstraintsKt.m4508constrainHeightK40F9xA(placeableMo3825measureBRTryo0.getHeight(), j), null, new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Placeable.PlacementScope.placeRelativeWithLayer$default((Placeable.PlacementScope) obj, placeableMo3825measureBRTryo0, 0, 0, 0.0f, (Function1) null, 12, (Object) null);
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        final ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size2; i++) {
            Placeable placeableMo3825measureBRTryo02 = list.get(i).mo3825measureBRTryo0(j);
            iMax = Math.max(placeableMo3825measureBRTryo02.getWidth(), iMax);
            iMax2 = Math.max(placeableMo3825measureBRTryo02.getHeight(), iMax2);
            arrayList.add(placeableMo3825measureBRTryo02);
        }
        return MeasureScope.layout$default(measureScope, ConstraintsKt.m4509constrainWidthK40F9xA(iMax, j), ConstraintsKt.m4508constrainHeightK40F9xA(iMax2, j), null, new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                List<Placeable> list2 = arrayList;
                int size3 = list2.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, list2.get(i2), 0, 0, 0.0f, (Function1) null, 12, (Object) null);
                }
                return Unit.INSTANCE;
            }
        }, 4, null);
    }
}
