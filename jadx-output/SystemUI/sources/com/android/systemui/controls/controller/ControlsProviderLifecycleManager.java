package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.UserHandle;
import android.service.controls.IControlsActionCallback;
import android.service.controls.IControlsSubscriber;
import android.service.controls.IControlsSubscription;
import android.service.controls.actions.ControlAction;
import android.util.ArraySet;
import android.util.Log;
import com.android.internal.annotations.GuardedBy;
import com.android.systemui.controls.controller.PackageUpdateMonitor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsProviderLifecycleManager {
    public static final Companion Companion = new Companion();
    public final String TAG;
    private final IControlsActionCallback.Stub actionCallbackService;
    private final ComponentName componentName;
    private final Context context;
    private final DelayableExecutor executor;
    private final Intent intent;
    public boolean lastForPanel;
    private Runnable onLoadCanceller;
    private final PackageUpdateMonitor packageUpdateMonitor;

    @GuardedBy({"queuedServiceMethods"})
    private final Set<ServiceMethod> queuedServiceMethods;
    public boolean requiresBound;
    private final ControlsProviderLifecycleManager$serviceConnection$1 serviceConnection;
    private final IBinder token;
    private final UserHandle user;
    private ServiceWrapper wrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Action extends ServiceMethod {
        private final ControlAction action;
        private final String id;

        public Action(String str, ControlAction controlAction) {
            super();
            this.id = str;
            this.action = controlAction;
        }

        @Override // com.android.systemui.controls.controller.ControlsProviderLifecycleManager.ServiceMethod
        public final boolean callWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = ControlsProviderLifecycleManager.this;
            Log.d(controlsProviderLifecycleManager.TAG, "onAction " + controlsProviderLifecycleManager.getComponentName() + " - " + this.id);
            ServiceWrapper serviceWrapper = controlsProviderLifecycleManager.wrapper;
            if (serviceWrapper != null) {
                return serviceWrapper.action(this.id, this.action, controlsProviderLifecycleManager.actionCallbackService);
            }
            return false;
        }

        public final ControlAction getAction() {
            return this.action;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Load extends ServiceMethod {
        private final IControlsSubscriber.Stub subscriber;

        public Load(IControlsSubscriber.Stub stub) {
            super();
            this.subscriber = stub;
        }

        @Override // com.android.systemui.controls.controller.ControlsProviderLifecycleManager.ServiceMethod
        public final boolean callWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = ControlsProviderLifecycleManager.this;
            Log.d(controlsProviderLifecycleManager.TAG, "load " + controlsProviderLifecycleManager.getComponentName());
            ServiceWrapper serviceWrapper = controlsProviderLifecycleManager.wrapper;
            if (serviceWrapper != null) {
                return serviceWrapper.load(this.subscriber);
            }
            return false;
        }

        public final IControlsSubscriber.Stub getSubscriber() {
            return this.subscriber;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ServiceMethod {
        public ServiceMethod() {
        }

        public abstract boolean callWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();

        public final void run() {
            if (callWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) {
                return;
            }
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = ControlsProviderLifecycleManager.this;
            controlsProviderLifecycleManager.queueServiceMethod(this);
            DelayableExecutor delayableExecutor = controlsProviderLifecycleManager.executor;
            ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(0);
            controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = controlsProviderLifecycleManager;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsProviderLifecycleManager$ServiceMethod$run$1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Subscribe extends ServiceMethod {
        private final List<String> list;
        private final IControlsSubscriber subscriber;

        public Subscribe(List<String> list, IControlsSubscriber iControlsSubscriber) {
            super();
            this.list = list;
            this.subscriber = iControlsSubscriber;
        }

        @Override // com.android.systemui.controls.controller.ControlsProviderLifecycleManager.ServiceMethod
        public final boolean callWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = ControlsProviderLifecycleManager.this;
            Log.d(controlsProviderLifecycleManager.TAG, "subscribe " + controlsProviderLifecycleManager.getComponentName() + " - " + this.list);
            ServiceWrapper serviceWrapper = controlsProviderLifecycleManager.wrapper;
            if (serviceWrapper != null) {
                return serviceWrapper.subscribe(this.list, this.subscriber);
            }
            return false;
        }

        public final List<String> getList() {
            return this.list;
        }

        public final IControlsSubscriber getSubscriber() {
            return this.subscriber;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Suggest extends ServiceMethod {
        private final IControlsSubscriber.Stub subscriber;

        public Suggest(IControlsSubscriber.Stub stub) {
            super();
            this.subscriber = stub;
        }

        @Override // com.android.systemui.controls.controller.ControlsProviderLifecycleManager.ServiceMethod
        public final boolean callWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            ControlsProviderLifecycleManager controlsProviderLifecycleManager = ControlsProviderLifecycleManager.this;
            Log.d(controlsProviderLifecycleManager.TAG, "suggest " + controlsProviderLifecycleManager.getComponentName());
            ServiceWrapper serviceWrapper = controlsProviderLifecycleManager.wrapper;
            if (serviceWrapper != null) {
                return serviceWrapper.loadSuggested(this.subscriber);
            }
            return false;
        }

        public final IControlsSubscriber.Stub getSubscriber() {
            return this.subscriber;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsProviderLifecycleManager$bindService$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $bind;
        public /* synthetic */ boolean $forPanel;
        public /* synthetic */ ControlsProviderLifecycleManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ControlsProviderLifecycleManager.access$bindServiceBackground(this.this$0, this.$bind, this.$forPanel);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsProviderLifecycleManager$maybeBindAndLoad$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC13031 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ IControlsSubscriber.Stub $subscriber;
        public /* synthetic */ ControlsProviderLifecycleManager this$0;

        public /* synthetic */ RunnableC13031(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
                    Log.d(controlsProviderLifecycleManager.TAG, "Timeout waiting onLoad for " + controlsProviderLifecycleManager.getComponentName());
                    this.$subscriber.onError(this.this$0.getToken(), "Timeout waiting onLoad");
                    this.this$0.unbindService();
                    break;
                default:
                    ControlsProviderLifecycleManager controlsProviderLifecycleManager2 = this.this$0;
                    Log.d(controlsProviderLifecycleManager2.TAG, "Timeout waiting onLoadSuggested for " + controlsProviderLifecycleManager2.getComponentName());
                    this.$subscriber.onError(this.this$0.getToken(), "Timeout waiting onLoadSuggested");
                    this.this$0.unbindService();
                    break;
            }
        }
    }

    public ControlsProviderLifecycleManager(Context context, DelayableExecutor delayableExecutor, IControlsActionCallback.Stub stub, UserHandle userHandle, ComponentName componentName, PackageUpdateMonitor.Factory factory) {
        this.context = context;
        this.executor = delayableExecutor;
        this.actionCallbackService = stub;
        this.user = userHandle;
        this.componentName = componentName;
        Binder binder = new Binder();
        this.token = binder;
        this.queuedServiceMethods = new ArraySet();
        this.TAG = "ControlsProviderLifecycleManager";
        Intent intent = new Intent("android.service.controls.ControlsProviderService");
        intent.setComponent(componentName);
        Bundle bundle = new Bundle();
        bundle.putBinder("CALLBACK_TOKEN", binder);
        intent.putExtra("CALLBACK_BUNDLE", bundle);
        this.intent = intent;
        String packageName = componentName.getPackageName();
        ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(2);
        controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.packageUpdateMonitor = factory.create(userHandle, packageName, controlsProviderLifecycleManager$ServiceMethod$run$1);
        ControlsProviderLifecycleManager$serviceConnection$1 controlsProviderLifecycleManager$serviceConnection$1 = new ControlsProviderLifecycleManager$serviceConnection$1();
        controlsProviderLifecycleManager$serviceConnection$1.this$0 = this;
        controlsProviderLifecycleManager$serviceConnection$1.connected = new AtomicBoolean(false);
        VarHandle.storeStoreFence();
        this.serviceConnection = controlsProviderLifecycleManager$serviceConnection$1;
    }

    public static final void access$bindServiceBackground(ControlsProviderLifecycleManager controlsProviderLifecycleManager, boolean z, boolean z2) {
        String str = controlsProviderLifecycleManager.TAG;
        controlsProviderLifecycleManager.requiresBound = z;
        if (!z) {
            controlsProviderLifecycleManager.unbindAndCleanup("unbind requested");
            controlsProviderLifecycleManager.packageUpdateMonitor.stopMonitoring();
            return;
        }
        if (controlsProviderLifecycleManager.wrapper == null) {
            Log.d(str, "Binding service " + controlsProviderLifecycleManager.intent);
            try {
                controlsProviderLifecycleManager.lastForPanel = z2;
                if (controlsProviderLifecycleManager.serviceConnection.getConnected().compareAndSet(false, true) ? controlsProviderLifecycleManager.context.bindServiceAsUser(controlsProviderLifecycleManager.intent, controlsProviderLifecycleManager.serviceConnection, z2 ? 257 : 67109121, controlsProviderLifecycleManager.user) : false) {
                    return;
                }
                Log.d(str, "Couldn't bind to " + controlsProviderLifecycleManager.intent);
                if (controlsProviderLifecycleManager.serviceConnection.getConnected().compareAndSet(true, false)) {
                    controlsProviderLifecycleManager.context.unbindService(controlsProviderLifecycleManager.serviceConnection);
                }
            } catch (SecurityException e) {
                Log.e(str, "Failed to bind to service", e);
                controlsProviderLifecycleManager.serviceConnection.getConnected().set(false);
            }
        }
    }

    public static final void access$handlePendingServiceMethods(ControlsProviderLifecycleManager controlsProviderLifecycleManager) {
        ArraySet arraySet;
        synchronized (controlsProviderLifecycleManager.queuedServiceMethods) {
            arraySet = new ArraySet(controlsProviderLifecycleManager.queuedServiceMethods);
            controlsProviderLifecycleManager.queuedServiceMethods.clear();
        }
        Iterator it = arraySet.iterator();
        while (it.hasNext()) {
            ((ServiceMethod) it.next()).run();
        }
    }

    public final void bindService(boolean z, boolean z2) {
        DelayableExecutor delayableExecutor = this.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$bind = z;
        anonymousClass1.$forPanel = z2;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    public final void cancelLoadTimeout() {
        Runnable runnable = this.onLoadCanceller;
        if (runnable != null) {
            runnable.run();
        }
        this.onLoadCanceller = null;
    }

    public final void cancelSubscription(IControlsSubscription iControlsSubscription) {
        Log.d(this.TAG, "cancelSubscription: " + iControlsSubscription);
        ServiceWrapper serviceWrapper = this.wrapper;
        if (serviceWrapper != null) {
            serviceWrapper.cancel(iControlsSubscription);
        }
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final IBinder getToken() {
        return this.token;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final void invokeOrQueue(ServiceMethod serviceMethod) {
        if (this.wrapper != null) {
            serviceMethod.run();
        } else {
            queueServiceMethod(serviceMethod);
            bindService(true, false);
        }
    }

    public final void maybeBindAndLoad(IControlsSubscriber.Stub stub) {
        DelayableExecutor delayableExecutor = this.executor;
        RunnableC13031 runnableC13031 = new RunnableC13031(0);
        runnableC13031.this$0 = this;
        runnableC13031.$subscriber = stub;
        VarHandle.storeStoreFence();
        this.onLoadCanceller = ((ExecutorImpl) delayableExecutor).executeDelayed(runnableC13031, 20L, TimeUnit.SECONDS);
        invokeOrQueue(new Load(stub));
    }

    public final void maybeBindAndLoadSuggested(IControlsSubscriber.Stub stub) {
        DelayableExecutor delayableExecutor = this.executor;
        RunnableC13031 runnableC13031 = new RunnableC13031(1);
        runnableC13031.this$0 = this;
        runnableC13031.$subscriber = stub;
        VarHandle.storeStoreFence();
        this.onLoadCanceller = ((ExecutorImpl) delayableExecutor).executeDelayed(runnableC13031, 20L, TimeUnit.SECONDS);
        invokeOrQueue(new Suggest(stub));
    }

    public final void maybeBindAndSendAction(String str, ControlAction controlAction) {
        invokeOrQueue(new Action(str, controlAction));
    }

    public final void maybeBindAndSubscribe(List<String> list, IControlsSubscriber iControlsSubscriber) {
        invokeOrQueue(new Subscribe(list, iControlsSubscriber));
    }

    public final void queueServiceMethod(ServiceMethod serviceMethod) {
        synchronized (this.queuedServiceMethods) {
            this.queuedServiceMethods.add(serviceMethod);
        }
    }

    public final void startSubscription(IControlsSubscription iControlsSubscription, long j) {
        Log.d(this.TAG, "startSubscription: " + iControlsSubscription);
        ServiceWrapper serviceWrapper = this.wrapper;
        if (serviceWrapper != null) {
            serviceWrapper.request(iControlsSubscription, j);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ControlsProviderLifecycleManager(");
        sb.append("component=" + this.componentName);
        sb.append(", user=" + this.user);
        sb.append(")");
        return sb.toString();
    }

    public final void unbindAndCleanup(String str) {
        String str2 = "Unbinding service " + this.intent + ". Reason: " + str;
        String str3 = this.TAG;
        Log.d(str3, str2);
        this.wrapper = null;
        try {
            if (this.serviceConnection.getConnected().compareAndSet(true, false)) {
                this.context.unbindService(this.serviceConnection);
            }
        } catch (IllegalArgumentException e) {
            Log.e(str3, "Failed to unbind service", e);
        }
    }

    public final void unbindService() {
        Runnable runnable = this.onLoadCanceller;
        if (runnable != null) {
            runnable.run();
        }
        this.onLoadCanceller = null;
        bindService(false, false);
    }
}
