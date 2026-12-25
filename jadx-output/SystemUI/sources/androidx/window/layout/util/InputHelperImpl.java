package androidx.window.layout.util;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.view.InputDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InputHelperImpl implements InputHelper {
    private final InputManager inputManager;

    public InputHelperImpl(Context context) {
        this.inputManager = (InputManager) context.getApplicationContext().getSystemService("input");
    }

    @Override // androidx.window.layout.util.InputHelper
    public int[] getInputDeviceIds() {
        return this.inputManager.getInputDeviceIds();
    }

    @Override // androidx.window.layout.util.InputHelper
    public final int getKeyboardType(int i) {
        InputDevice inputDevice = this.inputManager.getInputDevice(i);
        if (inputDevice != null) {
            return inputDevice.getKeyboardType();
        }
        return 0;
    }

    @Override // androidx.window.layout.util.InputHelper
    public final boolean isEnabled(int i) {
        InputDevice inputDevice = this.inputManager.getInputDevice(i);
        if (inputDevice != null) {
            return inputDevice.isEnabled();
        }
        return false;
    }

    @Override // androidx.window.layout.util.InputHelper
    public final boolean isVirtual(int i) {
        InputDevice inputDevice = this.inputManager.getInputDevice(i);
        if (inputDevice != null) {
            return inputDevice.isVirtual();
        }
        return true;
    }

    @Override // androidx.window.layout.util.InputHelper
    public void registerInputDeviceListener(InputManager.InputDeviceListener inputDeviceListener, Handler handler) {
        this.inputManager.registerInputDeviceListener(inputDeviceListener, handler);
    }

    @Override // androidx.window.layout.util.InputHelper
    public final boolean supportsSource(int i, int i2) {
        InputDevice inputDevice = this.inputManager.getInputDevice(i);
        if (inputDevice != null) {
            return inputDevice.supportsSource(i2);
        }
        return false;
    }

    @Override // androidx.window.layout.util.InputHelper
    public void unregisterInputDeviceListener(InputManager.InputDeviceListener inputDeviceListener) {
        this.inputManager.unregisterInputDeviceListener(inputDeviceListener);
    }
}
