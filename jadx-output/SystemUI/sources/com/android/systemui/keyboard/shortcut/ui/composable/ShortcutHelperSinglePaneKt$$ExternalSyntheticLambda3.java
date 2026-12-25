package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                ShortcutHelperSinglePaneKt.ShortcutCategoryDetailsSinglePane(this.f$0, (ShortcutCategoryUi) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                ShortcutHelperSinglePaneKt.ShortcutSubCategorySinglePane(this.f$0, (ShortcutSubCategory) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
