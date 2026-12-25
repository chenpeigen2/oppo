package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridDslKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GridCells f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ LazyGridDslKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                GridCells gridCells = this.f$0;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal) this.f$1;
                Density density = (Density) obj;
                Constraints constraints = (Constraints) obj2;
                if (Constraints.m4498getMaxWidthimpl(constraints.value) == Integer.MAX_VALUE) {
                    InlineClassHelperKt.throwIllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
                }
                int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(constraints.value);
                int[] intArray = CollectionsKt___CollectionsKt.toIntArray(((GridCells.Fixed) gridCells).calculateCrossAxisCellSizes(density, iM4498getMaxWidthimpl, density.mo233roundToPx0680j_4(horizontal.mo390getSpacingD9Ej5fM())));
                int[] iArr = new int[intArray.length];
                horizontal.arrange(density, iM4498getMaxWidthimpl, intArray, LayoutDirection.Ltr, iArr);
                return new LazyGridSlots(intArray, iArr);
            default:
                GridCells gridCells2 = this.f$0;
                Arrangement.Vertical vertical = (Arrangement.Vertical) this.f$1;
                Density density2 = (Density) obj;
                Constraints constraints2 = (Constraints) obj2;
                if (Constraints.m4497getMaxHeightimpl(constraints2.value) == Integer.MAX_VALUE) {
                    InlineClassHelperKt.throwIllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                }
                int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(constraints2.value);
                int[] intArray2 = CollectionsKt___CollectionsKt.toIntArray(((GridCells.Fixed) gridCells2).calculateCrossAxisCellSizes(density2, iM4497getMaxHeightimpl, density2.mo233roundToPx0680j_4(vertical.mo390getSpacingD9Ej5fM())));
                int[] iArr2 = new int[intArray2.length];
                vertical.arrange(density2, iM4497getMaxHeightimpl, intArray2, iArr2);
                return new LazyGridSlots(intArray2, iArr2);
        }
    }
}
