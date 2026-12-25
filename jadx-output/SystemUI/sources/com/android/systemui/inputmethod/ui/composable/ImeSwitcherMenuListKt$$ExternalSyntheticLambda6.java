package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImeSwitcherMenuListKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ ImeSwitcherMenuViewModel.MenuItem f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ LayoutSpecs f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ImeSwitcherMenuViewModel.MenuItem menuItem = this.f$0;
        long j = this.f$1;
        LayoutSpecs layoutSpecs = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        ImeSwitcherMenuListKt.m5812SubtypeIconOrShortLabeliJQMabo(menuItem, j, layoutSpecs, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
