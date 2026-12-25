package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
public final /* synthetic */ class ResponsiveLazyHorizontalGridKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ OverscrollEffect f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ LazyGridState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ PaddingValues f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ FlingBehavior f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        Modifier modifier = this.f$1;
        LazyGridState lazyGridState = this.f$2;
        Function1 function1 = this.f$3;
        PaddingValues paddingValues = this.f$4;
        boolean z = this.f$5;
        float f2 = this.f$6;
        float f3 = this.f$7;
        FlingBehavior flingBehavior = this.f$8;
        boolean z2 = this.f$9;
        OverscrollEffect overscrollEffect = this.f$10;
        Function2 function2 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$14;
        ((Integer) obj2).intValue();
        ResponsiveLazyHorizontalGridKt.m5658ResponsiveLazyHorizontalGridhW5Ac_0(f, modifier, lazyGridState, function1, paddingValues, z, f2, f3, flingBehavior, z2, overscrollEffect, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
