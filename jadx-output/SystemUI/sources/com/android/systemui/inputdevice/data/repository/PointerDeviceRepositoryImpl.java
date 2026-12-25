package com.android.systemui.inputdevice.data.repository;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PointerDeviceRepositoryImpl implements PointerDeviceRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PointerDeviceRepositoryImpl";
    private final CoroutineDispatcher backgroundDispatcher;
    private final InputManager inputManager;
    private final Flow isAnyPointerDeviceConnected;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public PointerDeviceRepositoryImpl(CoroutineDispatcher coroutineDispatcher, InputManager inputManager, InputDeviceRepository inputDeviceRepository) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.inputManager = inputManager;
        Flow deviceChange = inputDeviceRepository.getDeviceChange();
        PointerDeviceRepositoryImpl$special$$inlined$map$1 pointerDeviceRepositoryImpl$special$$inlined$map$1 = new PointerDeviceRepositoryImpl$special$$inlined$map$1();
        pointerDeviceRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceChange;
        pointerDeviceRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isAnyPointerDeviceConnected = FlowKt.flowOn(FlowKt.distinctUntilChanged(pointerDeviceRepositoryImpl$special$$inlined$map$1), coroutineDispatcher);
    }

    public static final boolean access$isPointerDeviceEnabled(PointerDeviceRepositoryImpl pointerDeviceRepositoryImpl, int i) {
        InputDevice inputDevice = pointerDeviceRepositoryImpl.inputManager.getInputDevice(i);
        if (inputDevice != null && inputDevice.isEnabled()) {
            return inputDevice.supportsSource(8194) || inputDevice.supportsSource(1048584);
        }
        return false;
    }

    @Override // com.android.systemui.inputdevice.data.repository.PointerDeviceRepository
    public Flow isAnyPointerDeviceConnected() {
        return this.isAnyPointerDeviceConnected;
    }
}
