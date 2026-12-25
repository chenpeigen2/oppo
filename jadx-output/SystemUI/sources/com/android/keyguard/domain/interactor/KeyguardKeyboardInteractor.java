package com.android.keyguard.domain.interactor;

import com.android.systemui.keyboard.data.repository.KeyboardRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardKeyboardInteractor {
    private final Flow isAnyKeyboardConnected;

    public KeyguardKeyboardInteractor(KeyboardRepository keyboardRepository) {
        this.isAnyKeyboardConnected = keyboardRepository.isAnyKeyboardConnected();
    }

    public final Flow isAnyKeyboardConnected() {
        return this.isAnyKeyboardConnected;
    }
}
