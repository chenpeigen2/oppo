package com.android.systemui.keyboard.data.repository;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import com.android.systemui.keyboard.data.model.Keyboard;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyboardRepositoryImpl implements KeyboardRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "KeyboardRepositoryImpl";
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow backlight;
    private final Flow backlightStateListener;
    private final Flow connectedKeyboards;
    private final InputManager inputManager;
    private final Flow isAnyKeyboardConnected;
    private final Flow newlyConnectedKeyboard;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public KeyboardRepositoryImpl(CoroutineDispatcher coroutineDispatcher, InputManager inputManager, InputDeviceRepository inputDeviceRepository) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.inputManager = inputManager;
        Flow flowFlatMapConcat = FlowKt.flatMapConcat(inputDeviceRepository.getDeviceChange(), new KeyboardRepositoryImpl$newlyConnectedKeyboard$1(this, null));
        KeyboardRepositoryImpl$special$$inlined$map$3 keyboardRepositoryImpl$special$$inlined$map$3 = new KeyboardRepositoryImpl$special$$inlined$map$3(2);
        keyboardRepositoryImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = flowFlatMapConcat;
        keyboardRepositoryImpl$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.newlyConnectedKeyboard = FlowKt.flowOn(keyboardRepositoryImpl$special$$inlined$map$3, coroutineDispatcher);
        Flow deviceChange = inputDeviceRepository.getDeviceChange();
        int i = 0;
        KeyboardRepositoryImpl$special$$inlined$map$1 keyboardRepositoryImpl$special$$inlined$map$1 = new KeyboardRepositoryImpl$special$$inlined$map$1(i);
        keyboardRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceChange;
        VarHandle.storeStoreFence();
        KeyboardRepositoryImpl$special$$inlined$map$3 keyboardRepositoryImpl$special$$inlined$map$32 = new KeyboardRepositoryImpl$special$$inlined$map$3(3);
        keyboardRepositoryImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = keyboardRepositoryImpl$special$$inlined$map$1;
        keyboardRepositoryImpl$special$$inlined$map$32.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyboardRepositoryImpl$special$$inlined$map$32);
        KeyboardRepositoryImpl$special$$inlined$map$3 keyboardRepositoryImpl$special$$inlined$map$33 = new KeyboardRepositoryImpl$special$$inlined$map$3(i);
        keyboardRepositoryImpl$special$$inlined$map$33.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        keyboardRepositoryImpl$special$$inlined$map$33.this$0 = this;
        VarHandle.storeStoreFence();
        this.connectedKeyboards = keyboardRepositoryImpl$special$$inlined$map$33;
        Flow deviceChange2 = inputDeviceRepository.getDeviceChange();
        int i2 = 1;
        KeyboardRepositoryImpl$special$$inlined$map$3 keyboardRepositoryImpl$special$$inlined$map$34 = new KeyboardRepositoryImpl$special$$inlined$map$3(i2);
        keyboardRepositoryImpl$special$$inlined$map$34.$this_unsafeTransform$inlined = deviceChange2;
        keyboardRepositoryImpl$special$$inlined$map$34.this$0 = this;
        VarHandle.storeStoreFence();
        this.isAnyKeyboardConnected = FlowKt.flowOn(FlowKt.distinctUntilChanged(keyboardRepositoryImpl$special$$inlined$map$34), coroutineDispatcher);
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyboardRepositoryImpl$backlightStateListener$1(this, null));
        this.backlightStateListener = flowConflatedCallbackFlow;
        KeyboardRepositoryImpl$special$$inlined$map$1 keyboardRepositoryImpl$special$$inlined$map$12 = new KeyboardRepositoryImpl$special$$inlined$map$1(i2);
        keyboardRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        VarHandle.storeStoreFence();
        this.backlight = FlowKt.flowOn(keyboardRepositoryImpl$special$$inlined$map$12, coroutineDispatcher);
    }

    public static final Keyboard access$deviceIdToKeyboard(KeyboardRepositoryImpl keyboardRepositoryImpl, int i) {
        InputDevice inputDevice = keyboardRepositoryImpl.inputManager.getInputDevice(i);
        if (inputDevice == null) {
            return null;
        }
        return new Keyboard(inputDevice.getVendorId(), inputDevice.getProductId());
    }

    public static final boolean access$isPhysicalFullKeyboard(KeyboardRepositoryImpl keyboardRepositoryImpl, int i) {
        InputDevice inputDevice = keyboardRepositoryImpl.inputManager.getInputDevice(i);
        return (inputDevice == null || inputDevice.isVirtual() || !inputDevice.isFullKeyboard()) ? false : true;
    }

    public static /* synthetic */ void getNewlyConnectedKeyboard$annotations() {
    }

    @Override // com.android.systemui.keyboard.data.repository.KeyboardRepository
    public Flow getBacklight() {
        return this.backlight;
    }

    @Override // com.android.systemui.keyboard.data.repository.KeyboardRepository
    public Flow getConnectedKeyboards() {
        return this.connectedKeyboards;
    }

    @Override // com.android.systemui.keyboard.data.repository.KeyboardRepository
    public Flow getNewlyConnectedKeyboard() {
        return this.newlyConnectedKeyboard;
    }

    @Override // com.android.systemui.keyboard.data.repository.KeyboardRepository
    public Flow isAnyKeyboardConnected() {
        return this.isAnyKeyboardConnected;
    }
}
