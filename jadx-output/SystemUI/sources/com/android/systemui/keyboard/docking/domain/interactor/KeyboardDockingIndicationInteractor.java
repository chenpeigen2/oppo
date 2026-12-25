package com.android.systemui.keyboard.docking.domain.interactor;

import com.android.systemui.keyboard.data.repository.KeyboardRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardDockingIndicationInteractor {
    private final Flow onKeyboardConnected;

    public KeyboardDockingIndicationInteractor(KeyboardRepository keyboardRepository) {
        this.onKeyboardConnected = keyboardRepository.isAnyKeyboardConnected();
    }

    public final Flow getOnKeyboardConnected() {
        return this.onKeyboardConnected;
    }
}
