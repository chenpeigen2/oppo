package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImeSwitcherMenuListKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ ImeSwitcherMenuViewModel.MenuItem f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ImeSwitcherMenuViewModel f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ LayoutSpecs f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Integer) obj2).getClass();
        ImeSwitcherMenuListKt.ImeSwitcherMenuListItem(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
