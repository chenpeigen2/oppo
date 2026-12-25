package com.android.systemui.touchpad.data.repository;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TouchpadRepositoryImpl implements TouchpadRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "TouchpadRepositoryImpl";
    private final CoroutineDispatcher backgroundDispatcher;
    private final InputManager inputManager;
    private final Flow isAnyTouchpadConnected;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public TouchpadRepositoryImpl(CoroutineDispatcher coroutineDispatcher, InputManager inputManager, InputDeviceRepository inputDeviceRepository) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.inputManager = inputManager;
        Flow deviceChange = inputDeviceRepository.getDeviceChange();
        TouchpadRepositoryImpl$special$$inlined$map$1 touchpadRepositoryImpl$special$$inlined$map$1 = new TouchpadRepositoryImpl$special$$inlined$map$1();
        touchpadRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceChange;
        touchpadRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isAnyTouchpadConnected = FlowKt.flowOn(FlowKt.distinctUntilChanged(touchpadRepositoryImpl$special$$inlined$map$1), coroutineDispatcher);
    }

    public static final boolean access$isTouchpad(TouchpadRepositoryImpl touchpadRepositoryImpl, int i) {
        InputDevice inputDevice = touchpadRepositoryImpl.inputManager.getInputDevice(i);
        if (inputDevice == null) {
            return false;
        }
        return inputDevice.supportsSource(1048584);
    }

    @Override // com.android.systemui.touchpad.data.repository.TouchpadRepository
    public Flow isAnyTouchpadConnected() {
        return this.isAnyTouchpadConnected;
    }
}
