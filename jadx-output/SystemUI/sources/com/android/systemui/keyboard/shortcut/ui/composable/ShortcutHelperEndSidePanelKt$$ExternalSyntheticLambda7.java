package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ ShortcutCategoryUi f$0;
    public /* synthetic */ ShortcutsUiState.Active f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ShortcutCategoryUi shortcutCategoryUi = this.f$0;
        ShortcutsUiState.Active active = this.f$1;
        Function1 function1 = this.f$2;
        Function1 function12 = this.f$3;
        LazyListScope lazyListScope = (LazyListScope) obj;
        ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9();
        shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9.f$0 = shortcutCategoryUi;
        shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9.f$1 = active;
        VarHandle.storeStoreFence();
        lazyListScope.stickyHeader(null, null, ComposableLambdaKt.composableLambdaInstance(1813712573, true, shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9));
        List<ShortcutSubCategory> subCategories = shortcutCategoryUi.getSubCategories();
        int size = subCategories.size();
        ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3 shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3 = new ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3();
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3.$items = subCategories;
        VarHandle.storeStoreFence();
        ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4 shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4 = new ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4();
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.$items = subCategories;
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.$uiState$inlined = active;
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.$category$inlined = shortcutCategoryUi;
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.$onShortcutCustomizationRequested$inlined = function1;
        VarHandle.storeStoreFence();
        lazyListScope.items(size, null, shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3, ComposableLambdaKt.composableLambdaInstance(802480018, true, shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4));
        if (Intrinsics.areEqual(shortcutCategoryUi.getType(), ShortcutCategoryType.AppCategories.INSTANCE) && !active.isCustomizationModeEnabled && active.isExtendedAppCategoryFlagEnabled && active.getAllowExtendedAppShortcutsCustomization()) {
            ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda10 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda10 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda10();
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda10.f$0 = function12;
            VarHandle.storeStoreFence();
            LazyListScope.item$default(lazyListScope, null, ComposableLambdaKt.composableLambdaInstance(-593284338, true, shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda10), 3);
        }
        return Unit.INSTANCE;
    }
}
