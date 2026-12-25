package androidx.window.layout.adapter;

import androidx.window.layout.util.EngagementModeHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InputDeviceTracker {
    private final EngagementModeHelper engagementModeHelper;
    private final InputDeviceTracker$inputListener$1 inputListener;
    public boolean lastMouseAndKeyboardConnected;
    private final ReentrantLock lock = new ReentrantLock();
    private final List<Listener> listeners = new ArrayList();
    private final Set<Integer> qualifiedKeyboards = new LinkedHashSet();
    private final Set<Integer> qualifiedPointers = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onInputDeviceConnectionChanged();
    }

    public InputDeviceTracker(EngagementModeHelper engagementModeHelper) {
        this.engagementModeHelper = engagementModeHelper;
        InputDeviceTracker$inputListener$1 inputDeviceTracker$inputListener$1 = new InputDeviceTracker$inputListener$1();
        inputDeviceTracker$inputListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.inputListener = inputDeviceTracker$inputListener$1;
    }

    public static final void access$notifyListeners(InputDeviceTracker inputDeviceTracker) {
        ReentrantLock reentrantLock = inputDeviceTracker.lock;
        reentrantLock.lock();
        try {
            List list = CollectionsKt___CollectionsKt.toList(inputDeviceTracker.listeners);
            reentrantLock.unlock();
            inputDeviceTracker.isMouseAndKeyboardConnected();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).onInputDeviceConnectionChanged();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void addListener(Listener listener) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            boolean zIsEmpty = this.listeners.isEmpty();
            this.listeners.add(listener);
            if (zIsEmpty) {
                EngagementModeHelper engagementModeHelper = this.engagementModeHelper;
                InputDeviceTracker$inputListener$1 inputDeviceTracker$inputListener$1 = this.inputListener;
                EngagementModeHelper.Companion companion = EngagementModeHelper.Companion;
                engagementModeHelper.registerInputDeviceListener(inputDeviceTracker$inputListener$1, null);
                for (int i : this.engagementModeHelper.getInputDeviceIds()) {
                    refreshInput(i);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean isMouseAndKeyboardConnected() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.lastMouseAndKeyboardConnected;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean refreshInput(int i) {
        this.qualifiedKeyboards.remove(Integer.valueOf(i));
        this.qualifiedPointers.remove(Integer.valueOf(i));
        if (this.engagementModeHelper.isPhysicalKeyboardDevice(i)) {
            this.qualifiedKeyboards.add(Integer.valueOf(i));
        }
        if (this.engagementModeHelper.isMouseDeviceEnabled(i)) {
            this.qualifiedPointers.add(Integer.valueOf(i));
        }
        boolean z = (this.qualifiedKeyboards.isEmpty() || this.qualifiedPointers.isEmpty()) ? false : true;
        if (this.lastMouseAndKeyboardConnected == z) {
            return false;
        }
        this.lastMouseAndKeyboardConnected = z;
        return true;
    }

    public final void removeListener(Listener listener) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.listeners.remove(listener);
            if (this.listeners.isEmpty()) {
                this.engagementModeHelper.unregisterInputDeviceListener(this.inputListener);
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
