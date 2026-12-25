package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ ShortcutCategoryType f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1 = this.f$0;
        Modifier modifier = this.f$1;
        List list = this.f$2;
        Function0 function0 = this.f$3;
        ShortcutCategoryType shortcutCategoryType = this.f$4;
        Function1 function12 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).intValue();
        ShortcutHelperStartSidePanelKt.StartSidePanel(function1, modifier, list, function0, shortcutCategoryType, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
