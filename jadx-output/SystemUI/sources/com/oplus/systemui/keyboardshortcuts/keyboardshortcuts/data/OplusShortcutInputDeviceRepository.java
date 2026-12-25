package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data;

import android.hardware.input.InputManager;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusShortcutInputDeviceRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusShortcutInputDeviceRepository";
    private final StateFlow activeInputDevice;
    private final CoroutineContext backgroundContext;
    private final CoroutineScope backgroundScope;
    private final InputManager inputManager;
    private final OplusShortcutStateRepository stateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusShortcutInputDeviceRepository(OplusShortcutStateRepository oplusShortcutStateRepository, InputManager inputManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.stateRepository = oplusShortcutStateRepository;
        this.inputManager = inputManager;
        this.backgroundScope = coroutineScope;
        this.backgroundContext = coroutineContext;
        StateFlow state = oplusShortcutStateRepository.getState();
        OplusShortcutInputDeviceRepository$special$$inlined$map$1 oplusShortcutInputDeviceRepository$special$$inlined$map$1 = new OplusShortcutInputDeviceRepository$special$$inlined$map$1();
        oplusShortcutInputDeviceRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = state;
        oplusShortcutInputDeviceRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeInputDevice = FlowKt.stateIn(oplusShortcutInputDeviceRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getLazily(), null);
    }

    public final StateFlow getActiveInputDevice() {
        return this.activeInputDevice;
    }
}
