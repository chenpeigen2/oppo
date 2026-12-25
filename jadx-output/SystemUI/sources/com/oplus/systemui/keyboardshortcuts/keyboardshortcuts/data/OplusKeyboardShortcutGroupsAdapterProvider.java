package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data;

import com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository;
import com.android.systemui.keyboard.shortcut.domain.interactor.ShortcutHelperCategoriesInteractor;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyboardShortcutGroupsAdapterProvider {
    private final Lazy interactorLazy;

    public OplusKeyboardShortcutGroupsAdapterProvider(Lazy lazy) {
        this.interactorLazy = lazy;
    }

    public final DefaultShortcutCategoriesRepository getRepository() {
        return ((ShortcutHelperCategoriesInteractor) this.interactorLazy.get()).getDefaultRepository();
    }
}
