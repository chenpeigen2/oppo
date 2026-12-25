package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridDslKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GridCells f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ LazyGridState f$2;
    public /* synthetic */ PaddingValues f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Arrangement.Vertical f$5;
    public /* synthetic */ Arrangement.Horizontal f$6;
    public /* synthetic */ FlingBehavior f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ OverscrollEffect f$9;

    public /* synthetic */ LazyGridDslKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                GridCells gridCells = this.f$0;
                Modifier modifier = this.f$1;
                LazyGridState lazyGridState = this.f$2;
                PaddingValues paddingValues = this.f$3;
                boolean z = this.f$4;
                Arrangement.Vertical vertical = this.f$5;
                Arrangement.Horizontal horizontal = this.f$6;
                FlingBehavior flingBehavior = this.f$7;
                boolean z2 = this.f$8;
                OverscrollEffect overscrollEffect = this.f$9;
                Function1 function1 = this.f$10;
                int i = this.f$11;
                int i2 = this.f$12;
                int i3 = this.f$13;
                ((Integer) obj2).intValue();
                LazyGridDslKt.LazyVerticalGrid(gridCells, modifier, lazyGridState, paddingValues, z, vertical, horizontal, flingBehavior, z2, overscrollEffect, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                break;
            default:
                GridCells gridCells2 = this.f$0;
                Modifier modifier2 = this.f$1;
                LazyGridState lazyGridState2 = this.f$2;
                PaddingValues paddingValues2 = this.f$3;
                boolean z3 = this.f$4;
                Arrangement.Horizontal horizontal2 = this.f$6;
                Arrangement.Vertical vertical2 = this.f$5;
                FlingBehavior flingBehavior2 = this.f$7;
                boolean z4 = this.f$8;
                OverscrollEffect overscrollEffect2 = this.f$9;
                Function1 function12 = this.f$10;
                int i4 = this.f$11;
                int i5 = this.f$12;
                int i6 = this.f$13;
                ((Integer) obj2).intValue();
                LazyGridDslKt.LazyHorizontalGrid(gridCells2, modifier2, lazyGridState2, paddingValues2, z3, horizontal2, vertical2, flingBehavior2, z4, overscrollEffect2, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
