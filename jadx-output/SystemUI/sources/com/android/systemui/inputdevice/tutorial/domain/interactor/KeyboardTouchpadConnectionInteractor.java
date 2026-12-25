package com.android.systemui.inputdevice.tutorial.domain.interactor;

import com.android.systemui.keyboard.data.repository.KeyboardRepository;
import com.android.systemui.touchpad.data.repository.TouchpadRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardTouchpadConnectionInteractor {
    private final Flow connectionState;

    public KeyboardTouchpadConnectionInteractor(KeyboardRepository keyboardRepository, TouchpadRepository touchpadRepository) {
        this.connectionState = FlowKt.combine(keyboardRepository.isAnyKeyboardConnected(), touchpadRepository.isAnyTouchpadConnected(), new KeyboardTouchpadConnectionInteractor$connectionState$1(3, null));
    }

    public final Flow getConnectionState() {
        return this.connectionState;
    }
}
