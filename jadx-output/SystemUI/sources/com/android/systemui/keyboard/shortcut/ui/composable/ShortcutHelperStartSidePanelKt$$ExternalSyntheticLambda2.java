package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.material3.NavigationDrawerItemColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ IconSource f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ NavigationDrawerItemColors f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        ShortcutHelperStartSidePanelKt.CategoryItemTwoPane(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(65));
        return Unit.INSTANCE;
    }
}
