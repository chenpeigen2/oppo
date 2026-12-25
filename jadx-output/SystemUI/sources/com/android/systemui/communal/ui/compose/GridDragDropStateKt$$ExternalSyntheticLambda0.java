package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GridDragDropStateKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LazyGridItemScope f$0;
    public /* synthetic */ GridDragDropState f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LazyGridItemScope lazyGridItemScope = this.f$0;
                GridDragDropState gridDragDropState = this.f$1;
                Object obj3 = this.f$2;
                boolean z = this.f$3;
                boolean z2 = this.f$4;
                Modifier modifier = this.f$5;
                Function3 function3 = this.f$6;
                int i = this.f$7;
                int i2 = this.f$8;
                ((Integer) obj2).getClass();
                GridDragDropStateKt.DraggableItem(lazyGridItemScope, gridDragDropState, obj3, z, z2, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                LazyGridItemScope lazyGridItemScope2 = this.f$0;
                GridDragDropState gridDragDropState2 = this.f$1;
                Object obj4 = this.f$2;
                boolean z3 = this.f$3;
                boolean z4 = this.f$4;
                Modifier modifier2 = this.f$5;
                Function3 function32 = this.f$6;
                int i3 = this.f$7;
                int i4 = this.f$8;
                ((Integer) obj2).intValue();
                GridDragDropStateKt.DraggableItem(lazyGridItemScope2, gridDragDropState2, obj4, z3, z4, modifier2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
