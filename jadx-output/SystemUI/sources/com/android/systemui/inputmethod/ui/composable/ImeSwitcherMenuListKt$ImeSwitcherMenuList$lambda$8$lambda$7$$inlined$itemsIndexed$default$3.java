package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImeSwitcherMenuListKt$ImeSwitcherMenuList$lambda$8$lambda$7$$inlined$itemsIndexed$default$3 implements Function4 {
    public /* synthetic */ Function0 $dismissAction$inlined;
    public /* synthetic */ List $items;
    public /* synthetic */ LayoutSpecs $specs$inlined;
    public /* synthetic */ ImeSwitcherMenuViewModel $viewModel$inlined;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i;
        ImeSwitcherMenuViewModel imeSwitcherMenuViewModel = this.$viewModel$inlined;
        LazyItemScope lazyItemScope = (LazyItemScope) obj;
        int iIntValue = ((Number) obj2).intValue();
        Composer composer = (Composer) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (composer.changed(lazyItemScope) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= composer.changed(iIntValue) ? 32 : 16;
        }
        if (composer.shouldExecute((i & 147) != 146, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2039820996, i, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            ImeSwitcherMenuViewModel.MenuItem menuItem = (ImeSwitcherMenuViewModel.MenuItem) this.$items.get(iIntValue);
            composer.startReplaceGroup(-1417431658);
            ImeSwitcherMenuListKt.ImeSwitcherMenuListItem(menuItem, iIntValue == ((SnapshotMutableIntStateImpl) imeSwitcherMenuViewModel.getSelectedIndex()).getIntValue(), imeSwitcherMenuViewModel, this.$dismissAction$inlined, this.$specs$inlined, composer, 0);
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
