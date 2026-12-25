package com.android.systemui.keyevent.domain.interactor;

import com.android.systemui.keyevent.data.repository.KeyEventRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyEventInteractor {
    private final Flow isPowerButtonDown;

    public KeyEventInteractor(KeyEventRepository keyEventRepository) {
        this.isPowerButtonDown = keyEventRepository.isPowerButtonDown();
    }

    public final Flow isPowerButtonDown() {
        return this.isPowerButtonDown;
    }
}
