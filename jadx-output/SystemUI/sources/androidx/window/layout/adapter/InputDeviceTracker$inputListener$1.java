package androidx.window.layout.adapter;

import android.hardware.input.InputManager;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InputDeviceTracker$inputListener$1 implements InputManager.InputDeviceListener {
    public /* synthetic */ InputDeviceTracker this$0;

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        ReentrantLock reentrantLock = this.this$0.lock;
        InputDeviceTracker inputDeviceTracker = this.this$0;
        reentrantLock.lock();
        try {
            if (inputDeviceTracker.refreshInput(i)) {
                InputDeviceTracker.access$notifyListeners(this.this$0);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
        ReentrantLock reentrantLock = this.this$0.lock;
        InputDeviceTracker inputDeviceTracker = this.this$0;
        reentrantLock.lock();
        try {
            if (inputDeviceTracker.refreshInput(i)) {
                InputDeviceTracker.access$notifyListeners(this.this$0);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        ReentrantLock reentrantLock = this.this$0.lock;
        InputDeviceTracker inputDeviceTracker = this.this$0;
        reentrantLock.lock();
        try {
            inputDeviceTracker.qualifiedKeyboards.remove(Integer.valueOf(i));
            inputDeviceTracker.qualifiedPointers.remove(Integer.valueOf(i));
            boolean z = false;
            boolean z2 = (inputDeviceTracker.qualifiedKeyboards.isEmpty() || inputDeviceTracker.qualifiedPointers.isEmpty()) ? false : true;
            if (inputDeviceTracker.lastMouseAndKeyboardConnected != z2) {
                inputDeviceTracker.lastMouseAndKeyboardConnected = z2;
                z = true;
            }
            reentrantLock.unlock();
            if (z) {
                InputDeviceTracker.access$notifyListeners(this.this$0);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
