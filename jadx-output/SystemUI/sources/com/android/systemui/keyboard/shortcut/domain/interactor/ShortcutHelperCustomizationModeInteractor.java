package com.android.systemui.keyboard.shortcut.domain.interactor;

import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperCustomizationModeRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutHelperCustomizationModeInteractor {
    private final ShortcutHelperCustomizationModeRepository customizationModeRepository;
    private final StateFlow isCustomizationModeEnabled;

    public ShortcutHelperCustomizationModeInteractor(ShortcutHelperCustomizationModeRepository shortcutHelperCustomizationModeRepository) {
        this.customizationModeRepository = shortcutHelperCustomizationModeRepository;
        this.isCustomizationModeEnabled = shortcutHelperCustomizationModeRepository.isCustomizationModeEnabled();
    }

    public final StateFlow isCustomizationModeEnabled() {
        return this.isCustomizationModeEnabled;
    }

    public final void toggleCustomizationMode(boolean z) {
        this.customizationModeRepository.toggleCustomizationMode(z);
    }
}
