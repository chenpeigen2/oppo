package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImeSwitcherMenuListKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ImeSwitcherMenuViewModel f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        ImeSwitcherMenuViewModel imeSwitcherMenuViewModel = this.f$1;
        Function0 function0 = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).intValue();
        ImeSwitcherMenuListKt.ImeSwitcherMenuList(list, imeSwitcherMenuViewModel, function0, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
