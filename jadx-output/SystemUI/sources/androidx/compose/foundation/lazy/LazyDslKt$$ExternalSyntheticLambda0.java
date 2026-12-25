package androidx.compose.foundation.lazy;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyDslKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ LazyListState f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ PaddingValues f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ FlingBehavior f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ OverscrollEffect f$8;
    public /* synthetic */ Function1 f$9;

    public /* synthetic */ LazyDslKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                LazyListState lazyListState = this.f$1;
                PaddingValues paddingValues = this.f$2;
                boolean z = this.f$3;
                Arrangement.Vertical vertical = (Arrangement.Vertical) this.f$4;
                Alignment.Horizontal horizontal = (Alignment.Horizontal) this.f$5;
                FlingBehavior flingBehavior = this.f$6;
                boolean z2 = this.f$7;
                OverscrollEffect overscrollEffect = this.f$8;
                Function1 function1 = this.f$9;
                int i = this.f$10;
                int i2 = this.f$11;
                ((Integer) obj2).intValue();
                LazyDslKt.LazyColumn(modifier, lazyListState, paddingValues, z, vertical, horizontal, flingBehavior, z2, overscrollEffect, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Modifier modifier2 = this.f$0;
                LazyListState lazyListState2 = this.f$1;
                PaddingValues paddingValues2 = this.f$2;
                boolean z3 = this.f$3;
                Arrangement.Horizontal horizontal2 = (Arrangement.Horizontal) this.f$4;
                Alignment.Vertical vertical2 = (Alignment.Vertical) this.f$5;
                FlingBehavior flingBehavior2 = this.f$6;
                boolean z4 = this.f$7;
                OverscrollEffect overscrollEffect2 = this.f$8;
                Function1 function12 = this.f$9;
                int i3 = this.f$10;
                int i4 = this.f$11;
                ((Integer) obj2).intValue();
                LazyDslKt.LazyRow(modifier2, lazyListState2, paddingValues2, z3, horizontal2, vertical2, flingBehavior2, z4, overscrollEffect2, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
