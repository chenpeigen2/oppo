package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ResizeableItemFrameViewModel f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ LazyGridState f$2;
    public /* synthetic */ PaddingValues f$3;
    public /* synthetic */ Arrangement.Vertical f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ long f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$0;
        String str = this.f$1;
        LazyGridState lazyGridState = this.f$2;
        PaddingValues paddingValues = this.f$3;
        Arrangement.Vertical vertical = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        int i3 = this.f$7;
        long j = this.f$8;
        int i4 = this.f$9;
        ((Integer) obj2).getClass();
        ResizeableItemFrameKt.m5657UpdateGridLayoutInfoPiiTyQc(resizeableItemFrameViewModel, str, lazyGridState, paddingValues, vertical, i, i2, i3, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
        return Unit.INSTANCE;
    }
}
