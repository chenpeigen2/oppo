package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda24 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ float f$10;
    public /* synthetic */ float f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ Function0 f$15;
    public /* synthetic */ ResizeableItemFrameViewModel f$16;
    public /* synthetic */ Function1 f$17;
    public /* synthetic */ Function2 f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ LazyGridState f$2;
    public /* synthetic */ int f$20;
    public /* synthetic */ int f$21;
    public /* synthetic */ PaddingValues f$3;
    public /* synthetic */ Arrangement.Vertical f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ long f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        long j = this.f$1;
        LazyGridState lazyGridState = this.f$2;
        PaddingValues paddingValues = this.f$3;
        Arrangement.Vertical vertical = this.f$4;
        Modifier modifier = this.f$5;
        boolean z = this.f$6;
        float f = this.f$7;
        float f2 = this.f$8;
        long j2 = this.f$9;
        float f3 = this.f$10;
        float f4 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$14;
        Function0 function0 = this.f$15;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$16;
        Function1 function1 = this.f$17;
        Function2 function2 = this.f$18;
        int i4 = this.f$19;
        int i5 = this.f$20;
        int i6 = this.f$21;
        ((Integer) obj2).intValue();
        ResizeableItemFrameKt.m5655ResizableItemFramekAcpLy0(str, j, lazyGridState, paddingValues, vertical, modifier, z, f, f2, j2, f3, f4, i, i2, i3, function0, resizeableItemFrameViewModel, function1, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }
}
