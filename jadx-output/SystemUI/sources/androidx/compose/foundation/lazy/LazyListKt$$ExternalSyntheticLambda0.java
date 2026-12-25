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
public final /* synthetic */ class LazyListKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ LazyListState f$1;
    public /* synthetic */ Arrangement.Vertical f$10;
    public /* synthetic */ Alignment.Vertical f$11;
    public /* synthetic */ Arrangement.Horizontal f$12;
    public /* synthetic */ Function1 f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ PaddingValues f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ FlingBehavior f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ OverscrollEffect f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ Alignment.Horizontal f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        LazyListState lazyListState = this.f$1;
        PaddingValues paddingValues = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        FlingBehavior flingBehavior = this.f$5;
        boolean z3 = this.f$6;
        OverscrollEffect overscrollEffect = this.f$7;
        int i = this.f$8;
        Alignment.Horizontal horizontal = this.f$9;
        Arrangement.Vertical vertical = this.f$10;
        Alignment.Vertical vertical2 = this.f$11;
        Arrangement.Horizontal horizontal2 = this.f$12;
        Function1 function1 = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        int i4 = this.f$16;
        ((Integer) obj2).intValue();
        LazyListKt.LazyList(modifier, lazyListState, paddingValues, z, z2, flingBehavior, z3, overscrollEffect, i, horizontal, vertical, vertical2, horizontal2, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }
}
