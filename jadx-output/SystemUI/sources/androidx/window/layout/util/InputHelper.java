package androidx.window.layout.util;

import android.hardware.input.InputManager;
import android.os.Handler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface InputHelper {
    int[] getInputDeviceIds();

    int getKeyboardType(int i);

    boolean isEnabled(int i);

    boolean isVirtual(int i);

    void registerInputDeviceListener(InputManager.InputDeviceListener inputDeviceListener, Handler handler);

    boolean supportsSource(int i, int i2);

    void unregisterInputDeviceListener(InputManager.InputDeviceListener inputDeviceListener);
}
