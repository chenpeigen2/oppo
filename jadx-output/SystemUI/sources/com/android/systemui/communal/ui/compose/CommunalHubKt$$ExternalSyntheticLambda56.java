package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda56 implements Function2 {
    public /* synthetic */ PaddingValues f$0;
    public /* synthetic */ LazyGridState f$1;
    public /* synthetic */ GridDragDropState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda53 f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PaddingValues paddingValues = this.f$0;
        LazyGridState lazyGridState = this.f$1;
        GridDragDropState gridDragDropState = this.f$2;
        Function1 function1 = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        Modifier modifier = this.f$6;
        CommunalHubKt$$ExternalSyntheticLambda53 communalHubKt$$ExternalSyntheticLambda53 = this.f$7;
        int i = this.f$8;
        ((Integer) obj2).getClass();
        CommunalHubKt.m5603HorizontalGridWrappertOXsyB8(paddingValues, lazyGridState, gridDragDropState, function1, f, f2, modifier, communalHubKt$$ExternalSyntheticLambda53, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
