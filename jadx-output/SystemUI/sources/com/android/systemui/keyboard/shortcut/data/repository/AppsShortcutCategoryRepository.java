package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppsShortcutCategoryRepository implements ShortcutCategoriesRepository {
    private final Flow categories;

    public AppsShortcutCategoryRepository(UserVisibleAppsRepository userVisibleAppsRepository, Context context, ShortcutHelperStateRepository shortcutHelperStateRepository) {
        this.categories = FlowKt.flowCombine(shortcutHelperStateRepository.getState(), userVisibleAppsRepository.getUserVisibleApps(), new AppsShortcutCategoryRepository$categories$1(context, this, null));
    }

    @Override // com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesRepository
    public Flow getCategories() {
        return this.categories;
    }
}
