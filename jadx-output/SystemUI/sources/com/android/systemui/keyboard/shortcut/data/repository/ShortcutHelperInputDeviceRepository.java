package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.InputManager;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutHelperInputDeviceRepository {
    private final StateFlow activeInputDevice;
    private final CoroutineScope backgroundScope;
    private final CoroutineContext bgCoroutineContext;
    private final InputManager inputManager;

    public ShortcutHelperInputDeviceRepository(ShortcutHelperStateRepository shortcutHelperStateRepository, CoroutineScope coroutineScope, CoroutineContext coroutineContext, InputManager inputManager) {
        this.backgroundScope = coroutineScope;
        this.bgCoroutineContext = coroutineContext;
        this.inputManager = inputManager;
        StateFlow state = shortcutHelperStateRepository.getState();
        ShortcutHelperInputDeviceRepository$special$$inlined$map$1 shortcutHelperInputDeviceRepository$special$$inlined$map$1 = new ShortcutHelperInputDeviceRepository$special$$inlined$map$1();
        shortcutHelperInputDeviceRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = state;
        shortcutHelperInputDeviceRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeInputDevice = FlowKt.stateIn(shortcutHelperInputDeviceRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getLazily(), null);
    }

    public final StateFlow getActiveInputDevice() {
        return this.activeInputDevice;
    }
}
