package com.oplus.epona;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.provider.Settings;
import com.oplus.epona.interceptor.IPCInterceptor;
import com.oplus.epona.internal.ActivityStackManager;
import com.oplus.epona.internal.BinderCache;
import com.oplus.epona.internal.ProviderRepo;
import com.oplus.epona.internal.RealCall;
import com.oplus.epona.ipc.local.DefaultTransferController;
import com.oplus.epona.ipc.local.RemoteTransferController;
import com.oplus.epona.ipc.remote.Dispatcher;
import com.oplus.utils.Logger;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Epona {
    public static final DefaultTransferController DEFAULT_CONTROLLER;
    public static final PermissionCheck DEFAULT_PERMISSION;
    public static final Object mLock;
    public static final AtomicBoolean sInitialized;
    public static Epona sInstance;
    public final ActivityStackManager mActivityStackManager;
    public Application mApp;
    public Context mContext;
    public final ProviderRepo mRepo;
    public final Route mRoute;
    public final Map mDumpMap = new ConcurrentHashMap();
    public final List mInterceptors = new ArrayList();
    public RemoteTransferController mController = DEFAULT_CONTROLLER;
    public IPermission mPermission = DEFAULT_PERMISSION;
    public Interceptor mIPCInterceptor = new IPCInterceptor();

    static {
        DefaultTransferController defaultTransferController = new DefaultTransferController();
        defaultTransferController.mBinderCache = BinderCache.getInstance();
        VarHandle.storeStoreFence();
        DEFAULT_CONTROLLER = defaultTransferController;
        DEFAULT_PERMISSION = new PermissionCheck();
        mLock = new Object();
        sInitialized = new AtomicBoolean(false);
    }

    public Epona() {
        ExecutorService executorService;
        ProviderRepo providerRepo = new ProviderRepo();
        providerRepo.mDynamicProviders = new ConcurrentHashMap();
        providerRepo.mProviders = new ConcurrentHashMap();
        new ConcurrentHashMap();
        VarHandle.storeStoreFence();
        this.mRepo = providerRepo;
        Route route = new Route();
        synchronized (route) {
            try {
                if (route.mExecutorService == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue = new SynchronousQueue();
                    Boolean bool = Boolean.FALSE;
                    Route$$ExternalSyntheticLambda0 route$$ExternalSyntheticLambda0 = new Route$$ExternalSyntheticLambda0();
                    route$$ExternalSyntheticLambda0.f$0 = "Epona Route";
                    route$$ExternalSyntheticLambda0.f$1 = bool;
                    VarHandle.storeStoreFence();
                    route.mExecutorService = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, route$$ExternalSyntheticLambda0);
                }
                executorService = route.mExecutorService;
            } catch (Throwable th) {
                throw th;
            }
        }
        route.mExecutorService = executorService;
        route.mReadyAsyncCalls = new ArrayDeque();
        route.mRunningAsyncCalls = new ArrayDeque();
        this.mRoute = route;
        ActivityStackManager activityStackManager = new ActivityStackManager();
        activityStackManager.mActivityStack = new Stack();
        ActivityStackManager.AnonymousClass1 anonymousClass1 = new ActivityStackManager.AnonymousClass1();
        anonymousClass1.this$0 = activityStackManager;
        VarHandle.storeStoreFence();
        activityStackManager.mActivityLifecycleCallback = anonymousClass1;
        VarHandle.storeStoreFence();
        this.mActivityStackManager = activityStackManager;
    }

    public static void dump(PrintWriter printWriter) {
        ProviderRepo providerRepo = getInstance().mRepo;
        providerRepo.getClass();
        printWriter.println("---------start dump epona register info---------");
        if (providerRepo.mDynamicProviders.isEmpty()) {
            printWriter.println("Dynamic register provider is empty\n");
        } else {
            printWriter.println("dynamic:");
            Iterator it = providerRepo.mDynamicProviders.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                Status$$ExternalSyntheticBUOutline0.m();
                return;
            }
            printWriter.println("");
        }
        if (providerRepo.mProviders.isEmpty()) {
            printWriter.println("Auto register provider is empty\n");
        } else {
            printWriter.println("static:");
            Iterator it2 = providerRepo.mProviders.entrySet().iterator();
            if (it2.hasNext()) {
                ((Map.Entry) it2.next()).getValue().getClass();
                Status$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        printWriter.println("-------------------- end -----------------------");
    }

    public static void findComponent(String str) {
        if (getInstance().mRepo.mDynamicProviders.get(str) == null) {
            return;
        }
        Status$$ExternalSyntheticBUOutline0.m();
    }

    public static void findProviderComponent(String str) {
        if (getInstance().mRepo.mProviders.get(str) == null) {
            return;
        }
        Status$$ExternalSyntheticBUOutline0.m();
    }

    public static Application getApplication() {
        return getInstance().mApp;
    }

    public static Context getContext() {
        return getInstance().mContext;
    }

    public static Activity getCurrentActivity() {
        return getInstance().mActivityStackManager.getCurrentActivity();
    }

    public static Dispatcher getDumper(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return (Dispatcher) getInstance().mDumpMap.get(str);
    }

    public static Interceptor getIPCInterceptor() {
        return getInstance().mIPCInterceptor;
    }

    private static Epona getInstance() {
        synchronized (mLock) {
            try {
                if (sInstance == null) {
                    sInstance = new Epona();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sInstance;
    }

    public static List<Interceptor> getInterceptors() {
        return getInstance().mInterceptors;
    }

    public static IPermission getPermissionCheck() {
        return getInstance().mPermission;
    }

    public static RemoteTransferController getTransferController() {
        return getInstance().mController;
    }

    public static void init(Context context) {
        if (sInitialized.getAndSet(true)) {
            return;
        }
        Epona epona = getInstance();
        epona.mContext = context;
        if (context instanceof Application) {
            epona.mApp = (Application) context;
        } else {
            epona.mApp = (Application) context.getApplicationContext();
        }
        ActivityStackManager activityStackManager = epona.mActivityStackManager;
        Application application = epona.mApp;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(activityStackManager.mActivityLifecycleCallback);
        } else {
            activityStackManager.getClass();
        }
        Dispatcher dispatcher = Dispatcher.getInstance();
        Map map = getInstance().mDumpMap;
        if (dispatcher != null && !map.containsKey("oplus_epona")) {
            map.put("oplus_epona", dispatcher);
        }
        Logger.getInstance().getClass();
        if (Logger.sInitialized.getAndSet(true) || context.getContentResolver() == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), false, new Logger.LoggerObserver(null));
    }

    public static RealCall newCall(Request request) {
        Route route = getInstance().mRoute;
        route.getClass();
        RealCall realCall = new RealCall();
        realCall.sExecuted = new AtomicBoolean(false);
        realCall.mRoute = route;
        realCall.mRequest = request;
        VarHandle.storeStoreFence();
        return realCall;
    }

    public static void setIPCInterceptor(Interceptor interceptor) {
        getInstance().mIPCInterceptor = interceptor;
    }

    public static void setPermissionCheck(IPermission iPermission) {
        getInstance().mPermission = iPermission;
    }

    public static void setTransferController(RemoteTransferController remoteTransferController) {
        getInstance().mController = remoteTransferController;
    }
}
