package androidx.compose.foundation.pager;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PagerKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ NestedScrollConnection f$11;
    public /* synthetic */ SnapPosition f$12;
    public /* synthetic */ OverscrollEffect f$13;
    public /* synthetic */ Function4 f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ PaddingValues f$2;
    public /* synthetic */ PageSize f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Object f$6;
    public /* synthetic */ TargetedFlingBehavior f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    public /* synthetic */ PagerKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                PagerState pagerState = this.f$0;
                Modifier modifier = this.f$1;
                PaddingValues paddingValues = this.f$2;
                PageSize pageSize = this.f$3;
                int i = this.f$4;
                float f = this.f$5;
                Alignment.Horizontal horizontal = (Alignment.Horizontal) this.f$6;
                TargetedFlingBehavior targetedFlingBehavior = this.f$7;
                boolean z = this.f$8;
                boolean z2 = this.f$9;
                Function1 function1 = this.f$10;
                NestedScrollConnection nestedScrollConnection = this.f$11;
                SnapPosition snapPosition = this.f$12;
                OverscrollEffect overscrollEffect = this.f$13;
                Function4 function4 = this.f$14;
                int i2 = this.f$15;
                int i3 = this.f$16;
                int i4 = this.f$17;
                ((Integer) obj2).intValue();
                PagerKt.m608VerticalPager8jOkeI(pagerState, modifier, paddingValues, pageSize, i, f, horizontal, targetedFlingBehavior, z, z2, function1, nestedScrollConnection, snapPosition, overscrollEffect, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                break;
            default:
                PagerState pagerState2 = this.f$0;
                Modifier modifier2 = this.f$1;
                PaddingValues paddingValues2 = this.f$2;
                PageSize pageSize2 = this.f$3;
                int i5 = this.f$4;
                float f2 = this.f$5;
                Alignment.Vertical vertical = (Alignment.Vertical) this.f$6;
                TargetedFlingBehavior targetedFlingBehavior2 = this.f$7;
                boolean z3 = this.f$8;
                boolean z4 = this.f$9;
                Function1 function12 = this.f$10;
                NestedScrollConnection nestedScrollConnection2 = this.f$11;
                SnapPosition snapPosition2 = this.f$12;
                OverscrollEffect overscrollEffect2 = this.f$13;
                Function4 function42 = this.f$14;
                int i6 = this.f$15;
                int i7 = this.f$16;
                int i8 = this.f$17;
                ((Integer) obj2).intValue();
                PagerKt.m607HorizontalPager8jOkeI(pagerState2, modifier2, paddingValues2, pageSize2, i5, f2, vertical, targetedFlingBehavior2, z3, z4, function12, nestedScrollConnection2, snapPosition2, overscrollEffect2, function42, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i6 | 1), RecomposeScopeImplKt.updateChangedFlags(i7), i8);
                break;
        }
        return Unit.INSTANCE;
    }
}
