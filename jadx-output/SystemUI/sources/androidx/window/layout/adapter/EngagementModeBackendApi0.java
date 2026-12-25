package androidx.window.layout.adapter;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import androidx.core.util.Consumer;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.InputDeviceTracker;
import androidx.window.layout.util.CallbackWrapper;
import androidx.window.layout.util.EngagementModeHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EngagementModeBackendApi0 implements EngagementModeBackend, InputDeviceTracker.Listener {
    private static volatile EngagementModeBackend globalInstance;
    private final EngagementModeHelper engagementModeHelper;
    private final InputDeviceTracker inputDeviceTracker;
    public static final Companion Companion = new Companion(0);
    private static final ReentrantLock globalLock = new ReentrantLock();
    private final ReentrantLock lock = new ReentrantLock();
    private final List<EngagementModeChangeCallbackWrapper> engagementChangeCallbacks = new ArrayList();
    private final Map<Context, ConfigChangeCallback> contextRegistrations = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ConfigChangeCallback implements ComponentCallbacks2 {
        public int count;
        public /* synthetic */ EngagementModeBackendApi0 this$0;

        public final int getCount() {
            return this.count;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            EngagementModeBackendApi0 engagementModeBackendApi0 = this.this$0;
            Companion companion = EngagementModeBackendApi0.Companion;
            engagementModeBackendApi0.updateAllCallbacks();
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
        }

        public final void setCount(int i) {
            this.count = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EngagementModeChangeCallbackWrapper extends CallbackWrapper<WindowLayoutInfo.EngagementMode> {
        private final Consumer callback;
        private final Context context;

        public EngagementModeChangeCallbackWrapper(Context context, Executor executor, Consumer consumer) {
            super(executor, consumer);
            this.context = context;
            this.callback = consumer;
        }

        public final Consumer getCallback() {
            return this.callback;
        }

        public final Context getContext() {
            return this.context;
        }
    }

    public EngagementModeBackendApi0(EngagementModeHelper engagementModeHelper, InputDeviceTracker inputDeviceTracker) {
        this.engagementModeHelper = engagementModeHelper;
        this.inputDeviceTracker = inputDeviceTracker;
    }

    public static final EngagementModeBackend getInstance(Context context) {
        return Companion.getInstance(context);
    }

    @Override // androidx.window.layout.adapter.EngagementModeBackend
    public void addEngagementLayoutChangeCallback(Context context, Executor executor, Consumer consumer) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            List<EngagementModeChangeCallbackWrapper> list = this.engagementChangeCallbacks;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((EngagementModeChangeCallbackWrapper) it.next()).getCallback() == consumer) {
                        reentrantLock.unlock();
                        return;
                    }
                }
            }
            boolean zIsEmpty = this.engagementChangeCallbacks.isEmpty();
            EngagementModeChangeCallbackWrapper engagementModeChangeCallbackWrapper = new EngagementModeChangeCallbackWrapper(context, executor, consumer);
            this.engagementChangeCallbacks.add(engagementModeChangeCallbackWrapper);
            Map<Context, ConfigChangeCallback> map = this.contextRegistrations;
            ConfigChangeCallback configChangeCallback = map.get(context);
            if (configChangeCallback == null) {
                configChangeCallback = new ConfigChangeCallback();
                configChangeCallback.this$0 = this;
                VarHandle.storeStoreFence();
                context.registerComponentCallbacks(configChangeCallback);
                map.put(context, configChangeCallback);
            }
            ConfigChangeCallback configChangeCallback2 = configChangeCallback;
            configChangeCallback2.setCount(configChangeCallback2.getCount() + 1);
            if (zIsEmpty) {
                this.inputDeviceTracker.addListener(this);
            }
            reentrantLock.unlock();
            engagementModeChangeCallbackWrapper.accept(calculateEngagementMode(context));
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final WindowLayoutInfo.EngagementMode calculateEngagementMode(Context context) {
        return (this.inputDeviceTracker.isMouseAndKeyboardConnected() && this.engagementModeHelper.hasLargeEnoughDisplay(context)) ? WindowLayoutInfo.EngagementMode.ENGAGEMENT_PRECISE_POINTER : WindowLayoutInfo.EngagementMode.ENGAGEMENT_TOUCH;
    }

    @Override // androidx.window.layout.adapter.EngagementModeBackend
    public WindowLayoutInfo.EngagementMode engagementMode(Context context) {
        return calculateEngagementMode(context);
    }

    @Override // androidx.window.layout.adapter.EngagementModeBackend
    public WindowLayoutInfo.EngagementMode getCurrentEngagementLayoutMode(Context context) {
        return this.engagementModeHelper.isPointerMode(context) ? WindowLayoutInfo.EngagementMode.ENGAGEMENT_PRECISE_POINTER : WindowLayoutInfo.EngagementMode.ENGAGEMENT_TOUCH;
    }

    @Override // androidx.window.layout.adapter.InputDeviceTracker.Listener
    public final void onInputDeviceConnectionChanged() {
        updateAllCallbacks();
    }

    @Override // androidx.window.layout.adapter.EngagementModeBackend
    public void removeEngagementLayoutChangeCallback(Consumer consumer) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            ArrayList arrayList = new ArrayList();
            for (EngagementModeChangeCallbackWrapper engagementModeChangeCallbackWrapper : this.engagementChangeCallbacks) {
                if (engagementModeChangeCallbackWrapper.getCallback() == consumer) {
                    arrayList.add(engagementModeChangeCallbackWrapper);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Context context = ((EngagementModeChangeCallbackWrapper) obj).getContext();
                ConfigChangeCallback configChangeCallback = this.contextRegistrations.get(context);
                if (configChangeCallback != null) {
                    configChangeCallback.setCount(configChangeCallback.getCount() - 1);
                    if (configChangeCallback.getCount() == 0) {
                        context.unregisterComponentCallbacks(configChangeCallback);
                        this.contextRegistrations.remove(context);
                    }
                }
            }
            this.engagementChangeCallbacks.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
            if (this.engagementChangeCallbacks.isEmpty()) {
                this.inputDeviceTracker.removeListener(this);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void updateAllCallbacks() {
        ArrayList arrayList = new ArrayList();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            for (EngagementModeChangeCallbackWrapper engagementModeChangeCallbackWrapper : this.engagementChangeCallbacks) {
                arrayList.add(TuplesKt.to(engagementModeChangeCallbackWrapper, calculateEngagementMode(engagementModeChangeCallbackWrapper.getContext())));
            }
            reentrantLock.unlock();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Pair pair = (Pair) obj;
                ((EngagementModeChangeCallbackWrapper) pair.component1()).accept((WindowLayoutInfo.EngagementMode) pair.component2());
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final EngagementModeBackend getInstance(Context context) {
            if (EngagementModeBackendApi0.globalInstance == null) {
                ReentrantLock reentrantLock = EngagementModeBackendApi0.globalLock;
                reentrantLock.lock();
                try {
                    if (EngagementModeBackendApi0.globalInstance == null) {
                        EngagementModeHelper companion = EngagementModeHelper.Companion.getInstance(context);
                        EngagementModeBackendApi0.globalInstance = new EngagementModeBackendApi0(companion, new InputDeviceTracker(companion));
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            EngagementModeBackend engagementModeBackend = EngagementModeBackendApi0.globalInstance;
            engagementModeBackend.getClass();
            return engagementModeBackend;
        }

        private Companion() {
        }
    }
}
