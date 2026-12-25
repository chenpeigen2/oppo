package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperDualPaneKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ ShortcutCategoryType f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ ShortcutsUiState.Active f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1 = this.f$0;
        ShortcutCategoryType shortcutCategoryType = this.f$1;
        Function1 function12 = this.f$2;
        Function0 function0 = this.f$3;
        Function1 function13 = this.f$4;
        ShortcutsUiState.Active active = this.f$5;
        Modifier modifier = this.f$6;
        Function1 function14 = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        ShortcutHelperDualPaneKt.ShortcutHelperDualPane(function1, shortcutCategoryType, function12, function0, function13, active, modifier, function14, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
