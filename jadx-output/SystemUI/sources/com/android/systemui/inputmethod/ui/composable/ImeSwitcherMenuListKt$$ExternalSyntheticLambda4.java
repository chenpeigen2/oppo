package com.android.systemui.inputmethod.ui.composable;

import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImeSwitcherMenuListKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ImeSwitcherMenuViewModel f$1;
    public /* synthetic */ ImeSwitcherMenuViewModel.MenuItem f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        ImeSwitcherMenuViewModel imeSwitcherMenuViewModel = this.f$1;
        ImeSwitcherMenuViewModel.MenuItem menuItem = this.f$2;
        Function0 function0 = this.f$3;
        if (!z) {
            imeSwitcherMenuViewModel.onImeAndSubtypeSelected(menuItem.getImeId(), menuItem.getSubtypeIndex());
        }
        function0.invoke();
        return Unit.INSTANCE;
    }
}
