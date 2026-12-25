package com.android.systemui.statusbar.policy;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.util.ArraySet;
import android.util.SparseBooleanArray;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DeviceProvisionedControllerImpl implements DeviceProvisionedController, DeviceProvisionedController.DeviceProvisionedListener, Dumpable {
    public static final Companion Companion = new Companion();
    protected static final String TAG = "DeviceProvisionedControllerImpl";
    private final HandlerExecutor backgroundExecutor;
    private final Handler backgroundHandler;
    private final AtomicBoolean deviceProvisioned = new AtomicBoolean(false);
    private final Uri deviceProvisionedUri;
    private final DumpManager dumpManager;
    private final GlobalSettings globalSettings;
    private final AtomicBoolean initted;
    private final ArraySet<DeviceProvisionedController.DeviceProvisionedListener> listeners;
    private final Object lock;
    private final Executor mainExecutor;
    private final DeviceProvisionedControllerImpl$observer$1 observer;
    private final SecureSettings secureSettings;
    private final DeviceProvisionedControllerImpl$userChangedCallback$1 userChangedCallback;
    private final SparseBooleanArray userSetupComplete;
    private final Uri userSetupUri;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$dispatchChange$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function1 $callback;
        public /* synthetic */ ArrayList $listenersCopy;

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList arrayList = this.$listenersCopy;
            Function1 function1 = this.$callback;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                function1.invoke(obj);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$onDeviceProvisionedChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final /* synthetic */ class C16651 extends FunctionReferenceImpl implements Function1 {
        public static final C16651 INSTANCE = new C16651();

        public C16651() {
            super(1, DeviceProvisionedController.DeviceProvisionedListener.class, "onDeviceProvisionedChanged", "onDeviceProvisionedChanged()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((DeviceProvisionedController.DeviceProvisionedListener) obj).onDeviceProvisionedChanged();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$onUserSetupChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final /* synthetic */ class C16661 extends FunctionReferenceImpl implements Function1 {
        public static final C16661 INSTANCE = new C16661();

        public C16661() {
            super(1, DeviceProvisionedController.DeviceProvisionedListener.class, "onUserSetupChanged", "onUserSetupChanged()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((DeviceProvisionedController.DeviceProvisionedListener) obj).onUserSetupChanged();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$onUserSwitched$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final /* synthetic */ class C16671 extends FunctionReferenceImpl implements Function1 {
        public static final C16671 INSTANCE = new C16671();

        public C16671() {
            super(1, DeviceProvisionedController.DeviceProvisionedListener.class, "onUserSwitched", "onUserSwitched()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((DeviceProvisionedController.DeviceProvisionedListener) obj).onUserSwitched();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$observer$1] */
    public DeviceProvisionedControllerImpl(SecureSettings secureSettings, GlobalSettings globalSettings, UserTracker userTracker, DumpManager dumpManager, final Handler handler, Executor executor) {
        this.secureSettings = secureSettings;
        this.globalSettings = globalSettings;
        this.userTracker = userTracker;
        this.dumpManager = dumpManager;
        this.backgroundHandler = handler;
        this.mainExecutor = executor;
        this.deviceProvisionedUri = globalSettings.getUriFor("device_provisioned");
        this.userSetupUri = secureSettings.getUriFor("user_setup_complete");
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.userSetupComplete = sparseBooleanArray;
        this.listeners = new ArraySet<>();
        this.lock = new Object();
        this.backgroundExecutor = new HandlerExecutor(handler);
        this.initted = new AtomicBoolean(false);
        this.observer = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl$observer$1
            public final void onChange(boolean z, Collection collection, int i, int i2) {
                boolean zContains = collection.contains(this.this$0.deviceProvisionedUri);
                if (!collection.contains(this.this$0.userSetupUri)) {
                    i2 = -2;
                }
                this.this$0.updateValues(i2, zContains);
                if (zContains) {
                    this.this$0.onDeviceProvisionedChanged();
                }
                if (i2 != -2) {
                    this.this$0.onUserSetupChanged();
                }
            }
        };
        DeviceProvisionedControllerImpl$userChangedCallback$1 deviceProvisionedControllerImpl$userChangedCallback$1 = new DeviceProvisionedControllerImpl$userChangedCallback$1();
        deviceProvisionedControllerImpl$userChangedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userChangedCallback = deviceProvisionedControllerImpl$userChangedCallback$1;
        sparseBooleanArray.put(getCurrentUser(), false);
    }

    private final int get_currentUser() {
        return this.userTracker.getUserId();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(DeviceProvisionedController.DeviceProvisionedListener deviceProvisionedListener) {
        synchronized (this.lock) {
            this.listeners.add(deviceProvisionedListener);
        }
    }

    public final void dispatchChange(Function1 function1) {
        ArrayList arrayList;
        synchronized (this.lock) {
            arrayList = new ArrayList(this.listeners);
        }
        Executor executor = this.mainExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$listenersCopy = arrayList;
        anonymousClass1.$callback = function1;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "Device provisioned: ", this.deviceProvisioned.get());
        synchronized (this.lock) {
            printWriter.println("User setup complete: " + this.userSetupComplete);
            printWriter.println("Listeners: " + this.listeners);
        }
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController
    public int getCurrentUser() {
        return get_currentUser();
    }

    public final void init() {
        if (this.initted.compareAndSet(false, true)) {
            this.dumpManager.registerDumpable(this);
            updateValues(-1, true);
            this.userTracker.addCallback(this.userChangedCallback, this.backgroundExecutor);
            this.globalSettings.registerContentObserverSync(this.deviceProvisionedUri, this.observer);
            this.secureSettings.registerContentObserverForUserSync(this.userSetupUri, this.observer, -1);
        }
    }

    public final boolean isCurrentUserSetup() {
        return isUserSetup(getCurrentUser());
    }

    public final boolean isDeviceProvisioned() {
        return this.deviceProvisioned.get();
    }

    public final boolean isUserSetup(int i) {
        int iIndexOfKey;
        boolean z;
        synchronized (this.lock) {
            iIndexOfKey = this.userSetupComplete.indexOfKey(i);
        }
        if (iIndexOfKey >= 0) {
            synchronized (this.lock) {
                z = this.userSetupComplete.get(i, false);
            }
            return z;
        }
        boolean z2 = this.secureSettings.getIntForUser("user_setup_complete", 0, i) != 0;
        synchronized (this.lock) {
            this.userSetupComplete.put(i, z2);
        }
        return z2;
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onDeviceProvisionedChanged() {
        dispatchChange(C16651.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSetupChanged() {
        dispatchChange(C16661.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSwitched() {
        dispatchChange(C16671.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(DeviceProvisionedController.DeviceProvisionedListener deviceProvisionedListener) {
        synchronized (this.lock) {
            this.listeners.remove(deviceProvisionedListener);
        }
    }

    public final void updateValues(int i, boolean z) {
        boolean z2 = true;
        if (z) {
            this.deviceProvisioned.set(this.globalSettings.getInt("device_provisioned", 0) != 0);
        }
        synchronized (this.lock) {
            try {
                if (i == -1) {
                    int size = this.userSetupComplete.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        int iKeyAt = this.userSetupComplete.keyAt(i2);
                        this.userSetupComplete.put(iKeyAt, this.secureSettings.getIntForUser("user_setup_complete", 0, iKeyAt) != 0);
                    }
                } else if (i != -2) {
                    if (this.secureSettings.getIntForUser("user_setup_complete", 0, i) == 0) {
                        z2 = false;
                    }
                    this.userSetupComplete.put(i, z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
