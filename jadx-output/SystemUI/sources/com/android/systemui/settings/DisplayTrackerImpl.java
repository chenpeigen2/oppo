package com.android.systemui.settings;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Display;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayTrackerImpl implements DisplayTracker {
    private final Handler backgroundHandler;
    private final DisplayManager.DisplayListener displayBrightnessChangedListener;
    private final DisplayManager.DisplayListener displayChangedListener;
    private final DisplayManager displayManager;
    private final List<DisplayTrackerDataItem> displayCallbacks = new ArrayList();
    private final List<DisplayTrackerDataItem> brightnessCallbacks = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class DisplayTrackerDataItem {
        private final WeakReference<DisplayTracker.Callback> callback;
        private final Executor executor;

        public DisplayTrackerDataItem(WeakReference<DisplayTracker.Callback> weakReference, Executor executor) {
            this.callback = weakReference;
            this.executor = executor;
        }

        public final WeakReference<DisplayTracker.Callback> component1() {
            return this.callback;
        }

        public final Executor component2() {
            return this.executor;
        }

        public final DisplayTrackerDataItem copy(WeakReference<DisplayTracker.Callback> weakReference, Executor executor) {
            return new DisplayTrackerDataItem(weakReference, executor);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayTrackerDataItem)) {
                return false;
            }
            DisplayTrackerDataItem displayTrackerDataItem = (DisplayTrackerDataItem) obj;
            return Intrinsics.areEqual(this.callback, displayTrackerDataItem.callback) && Intrinsics.areEqual(this.executor, displayTrackerDataItem.executor);
        }

        public final WeakReference<DisplayTracker.Callback> getCallback() {
            return this.callback;
        }

        public final Executor getExecutor() {
            return this.executor;
        }

        public final int hashCode() {
            return this.executor.hashCode() + (this.callback.hashCode() * 31);
        }

        public final boolean sameOrEmpty(DisplayTracker.Callback callback) {
            DisplayTracker.Callback callback2 = this.callback.get();
            if (callback2 != null) {
                return callback2.equals(callback);
            }
            return true;
        }

        public String toString() {
            return "DisplayTrackerDataItem(callback=" + this.callback + ", executor=" + this.executor + ")";
        }
    }

    public DisplayTrackerImpl(DisplayManager displayManager, Handler handler) {
        this.displayManager = displayManager;
        this.backgroundHandler = handler;
        DisplayTrackerImpl$displayChangedListener$1 displayTrackerImpl$displayChangedListener$1 = new DisplayTrackerImpl$displayChangedListener$1(0);
        displayTrackerImpl$displayChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayChangedListener = displayTrackerImpl$displayChangedListener$1;
        DisplayTrackerImpl$displayChangedListener$1 displayTrackerImpl$displayChangedListener$12 = new DisplayTrackerImpl$displayChangedListener$1(1);
        displayTrackerImpl$displayChangedListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayBrightnessChangedListener = displayTrackerImpl$displayChangedListener$12;
    }

    public static final void access$onDisplayAdded(DisplayTrackerImpl displayTrackerImpl, int i, List list) {
        Assert.isNotMainThread();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DisplayTrackerDataItem displayTrackerDataItem = (DisplayTrackerDataItem) it.next();
            if (displayTrackerDataItem.getCallback().get() != null) {
                Executor executor = displayTrackerDataItem.getExecutor();
                DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 = new DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1(0);
                displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$it = displayTrackerDataItem;
                displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$displayId$inlined = i;
                VarHandle.storeStoreFence();
                executor.execute(displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1);
            }
        }
    }

    public static final void access$onDisplayChanged(DisplayTrackerImpl displayTrackerImpl, int i, List list) {
        Assert.isNotMainThread();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DisplayTrackerDataItem displayTrackerDataItem = (DisplayTrackerDataItem) it.next();
            if (displayTrackerDataItem.getCallback().get() != null) {
                Executor executor = displayTrackerDataItem.getExecutor();
                DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 = new DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1(1);
                displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$it = displayTrackerDataItem;
                displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$displayId$inlined = i;
                VarHandle.storeStoreFence();
                executor.execute(displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1);
            }
        }
    }

    public static final void access$onDisplayRemoved(DisplayTrackerImpl displayTrackerImpl, int i, List list) {
        Assert.isNotMainThread();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DisplayTrackerDataItem displayTrackerDataItem = (DisplayTrackerDataItem) it.next();
            if (displayTrackerDataItem.getCallback().get() != null) {
                Executor executor = displayTrackerDataItem.getExecutor();
                DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1 = new DisplayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1(2);
                displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$it = displayTrackerDataItem;
                displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1.$displayId$inlined = i;
                VarHandle.storeStoreFence();
                executor.execute(displayTrackerImpl$onDisplayAdded$$inlined$notifySubscribers$1);
            }
        }
    }

    public static /* synthetic */ void getDisplayBrightnessChangedListener$annotations() {
    }

    public static /* synthetic */ void getDisplayChangedListener$annotations() {
    }

    @Override // com.android.systemui.settings.DisplayTracker
    public void addBrightnessChangeCallback(DisplayTracker.Callback callback, Executor executor) {
        synchronized (this.brightnessCallbacks) {
            try {
                if (this.brightnessCallbacks.isEmpty()) {
                    this.displayManager.registerDisplayListener(this.displayBrightnessChangedListener, this.backgroundHandler, 32L);
                }
                this.brightnessCallbacks.add(new DisplayTrackerDataItem(new WeakReference(callback), executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.settings.DisplayTracker
    public void addDisplayChangeCallback(DisplayTracker.Callback callback, Executor executor) {
        synchronized (this.displayCallbacks) {
            try {
                if (this.displayCallbacks.isEmpty()) {
                    this.displayManager.registerDisplayListener(this.displayChangedListener, this.backgroundHandler);
                }
                this.displayCallbacks.add(new DisplayTrackerDataItem(new WeakReference(callback), executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.settings.DisplayTracker
    public Display[] getAllDisplays() {
        return this.displayManager.getDisplays();
    }

    public final Handler getBackgroundHandler() {
        return this.backgroundHandler;
    }

    @Override // com.android.systemui.settings.DisplayTracker
    public int getDefaultDisplayId() {
        return 0;
    }

    @Override // com.android.systemui.settings.DisplayTracker
    public Display getDisplay(int i) {
        return this.displayManager.getDisplay(i);
    }

    public final DisplayManager.DisplayListener getDisplayBrightnessChangedListener() {
        return this.displayBrightnessChangedListener;
    }

    public final DisplayManager.DisplayListener getDisplayChangedListener() {
        return this.displayChangedListener;
    }

    public final DisplayManager getDisplayManager() {
        return this.displayManager;
    }

    @Override // com.android.systemui.settings.DisplayTracker
    public void removeCallback(final DisplayTracker.Callback callback) {
        synchronized (this.displayCallbacks) {
            if (this.displayCallbacks.removeIf(new Predicate() { // from class: com.android.systemui.settings.DisplayTrackerImpl$removeCallback$1$changed$1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((DisplayTrackerImpl.DisplayTrackerDataItem) obj).sameOrEmpty(callback);
                }
            }) && this.displayCallbacks.isEmpty()) {
                this.displayManager.unregisterDisplayListener(this.displayChangedListener);
            }
        }
        synchronized (this.brightnessCallbacks) {
            if (this.brightnessCallbacks.removeIf(new Predicate() { // from class: com.android.systemui.settings.DisplayTrackerImpl$removeCallback$2$changed$1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((DisplayTrackerImpl.DisplayTrackerDataItem) obj).sameOrEmpty(callback);
                }
            }) && this.brightnessCallbacks.isEmpty()) {
                this.displayManager.unregisterDisplayListener(this.displayBrightnessChangedListener);
            }
        }
    }
}
