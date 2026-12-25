package com.oplus.posteffect.manager;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.oplus.blur.session.IBlurService;
import com.oplus.posteffect.manager.BlurDrawableManager;
import com.oplus.posteffect.util.Log;
import com.oplus.posteffect.util.TraceUtilsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ServiceConnector {
    private final Context appContext;
    private Exception bindServiceException;
    private final Runnable bindServiceRunnable;
    private final Function1 binderAsInterface;
    private final IInterface connection;
    private final IBinder.DeathRecipient deathRecipient;
    private final Function1 onConnectionStateChanged;
    private final Function0 onReconnect;
    private final Lazy retryHelper$delegate;
    private volatile IInterface service;
    private final ServiceConnection serviceConnection;
    private final Intent serviceIntent;
    private final List<Runnable> serviceListener;
    public int status;
    private final Lazy workThreadExecutor$delegate;
    private final Handler workThreadHandler;
    private final Object serviceLock = new Object();
    private final AtomicBoolean isRequestScheduled = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface BlockingRequest {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Request {
        void process(Object obj, Object obj2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ServiceConnectionImpl implements ServiceConnection {
        public /* synthetic */ ServiceConnector this$0;

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            Log.e("ServiceConnector", "[onBindingDied] name=" + componentName);
            this.this$0.unbindService();
            this.this$0.getRetryHelper().requestRetry();
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            Log.e("ServiceConnector", "[onNullBinding] name=" + componentName);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            boolean z = false;
            try {
                iBinder.linkToDeath(this.this$0.deathRecipient, 0);
                z = true;
            } catch (DeadObjectException unused) {
                Log.e("ServiceConnector", "[onServiceConnected]");
            }
            Log.i("ServiceConnector", "[onServiceConnected] service=" + iBinder + ", linkSuccess=" + z + ", status=" + this.this$0.status);
            if (!z || !this.this$0.updateStatus(101)) {
                this.this$0.unbindService();
                this.this$0.getRetryHelper().requestRetry();
                this.this$0.onConnectionStateChanged.invoke(Boolean.FALSE);
                return;
            }
            Object obj = this.this$0.serviceLock;
            ServiceConnector serviceConnector = this.this$0;
            synchronized (obj) {
                try {
                    serviceConnector.service = (IInterface) serviceConnector.binderAsInterface.invoke(iBinder);
                    Iterator it = serviceConnector.serviceListener.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    serviceConnector.serviceListener.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            RetryHelper retryHelper = this.this$0.getRetryHelper();
            if (!retryHelper.retryRequested && retryHelper.retryTimes != 0) {
                retryHelper.retrySuccessful = true;
            }
            this.this$0.onConnectionStateChanged.invoke(Boolean.TRUE);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.e("ServiceConnector", "[onServiceDisconnected] name=" + componentName);
        }
    }

    public static void $r8$lambda$2dNcFnixs0AYzl3gfPTwRyWorag(ServiceConnector serviceConnector) {
        Log.e("ServiceConnector", "[binderDied] status=" + serviceConnector.status);
        serviceConnector.unbindService();
        serviceConnector.getRetryHelper().requestRetry();
        serviceConnector.onConnectionStateChanged.invoke(Boolean.FALSE);
    }

    public static void $r8$lambda$veiL7OtY8xuuoWYBHSIVktObIMI(ServiceConnector serviceConnector) {
        if (serviceConnector.isRequestScheduled.compareAndSet(true, false)) {
            serviceConnector.bindService();
        }
    }

    public ServiceConnector(Context context, Intent intent, IInterface iInterface, Handler handler, Function1 function1, Function1 function12, Function0 function0) {
        this.appContext = context;
        this.serviceIntent = intent;
        this.connection = iInterface;
        this.workThreadHandler = handler;
        this.binderAsInterface = function1;
        this.onConnectionStateChanged = function12;
        this.onReconnect = function0;
        ServiceConnector$$ExternalSyntheticLambda0 serviceConnector$$ExternalSyntheticLambda0 = new ServiceConnector$$ExternalSyntheticLambda0(0);
        serviceConnector$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.bindServiceRunnable = serviceConnector$$ExternalSyntheticLambda0;
        ServiceConnectionImpl serviceConnectionImpl = new ServiceConnectionImpl();
        serviceConnectionImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.serviceConnection = serviceConnectionImpl;
        ServiceConnector$$ExternalSyntheticLambda1 serviceConnector$$ExternalSyntheticLambda1 = new ServiceConnector$$ExternalSyntheticLambda1();
        serviceConnector$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.deathRecipient = serviceConnector$$ExternalSyntheticLambda1;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.retryHelper$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.posteffect.manager.ServiceConnector$retryHelper$2

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.posteffect.manager.ServiceConnector$retryHelper$2$1, reason: invalid class name */
            /* loaded from: classes.dex */
            final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2 {
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj).longValue();
                    ((Number) obj2).intValue();
                    ServiceConnector.access$onRetry((ServiceConnector) this.receiver);
                    return Unit.INSTANCE;
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final RetryHelper invoke() {
                return new RetryHelper(30000L, this.this$0.workThreadHandler, RetryHelperKt.newRatioRetryDelayProvider(1000L, 2, 3600000L), new AnonymousClass1(2, this.this$0, ServiceConnector.class, "onRetry", "onRetry(JI)V", 0));
            }
        });
        this.workThreadExecutor$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.posteffect.manager.ServiceConnector$workThreadExecutor$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Executor invoke() {
                ServiceConnector serviceConnector = this.this$0;
                ServiceConnector$workThreadExecutor$2$$ExternalSyntheticLambda0 serviceConnector$workThreadExecutor$2$$ExternalSyntheticLambda0 = new ServiceConnector$workThreadExecutor$2$$ExternalSyntheticLambda0();
                serviceConnector$workThreadExecutor$2$$ExternalSyntheticLambda0.f$0 = serviceConnector;
                VarHandle.storeStoreFence();
                return serviceConnector$workThreadExecutor$2$$ExternalSyntheticLambda0;
            }
        });
        this.serviceListener = new ArrayList();
        this.status = 100;
    }

    public static final void access$onRetry(ServiceConnector serviceConnector) {
        if (((Boolean) serviceConnector.onReconnect.invoke()).booleanValue()) {
            serviceConnector.bindService();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RetryHelper getRetryHelper() {
        return (RetryHelper) this.retryHelper$delegate.getValue();
    }

    private final IInterface getService() {
        IInterface iInterface;
        synchronized (this.serviceLock) {
            iInterface = this.service;
        }
        return iInterface;
    }

    private final IInterface getServiceBlock() throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            synchronized (this.serviceLock) {
                IInterface iInterface = this.service;
                if (iInterface != null) {
                    return iInterface;
                }
                List<Runnable> list = this.serviceListener;
                ServiceConnector$$ExternalSyntheticLambda0 serviceConnector$$ExternalSyntheticLambda0 = new ServiceConnector$$ExternalSyntheticLambda0(3);
                serviceConnector$$ExternalSyntheticLambda0.f$0 = countDownLatch;
                VarHandle.storeStoreFence();
                list.add(serviceConnector$$ExternalSyntheticLambda0);
                scheduleBindService();
            }
            countDownLatch.await();
        }
        Log.e("ServiceConnector", "[getServiceBlock] interrupt for exceeding loop limit 5");
        throw new InterruptedException("Fail to get service in loop limit");
    }

    private final Executor getWorkThreadExecutor() {
        return (Executor) this.workThreadExecutor$delegate.getValue();
    }

    public final void bindService() {
        boolean zBindService;
        if (getRetryHelper().retryRequested) {
            Log.w("ServiceConnector", "[bindService] wait for retry");
            return;
        }
        Exception exc = this.bindServiceException;
        if (exc != null) {
            Log.e("ServiceConnector", "[bindService] device isn't supported", exc);
            return;
        }
        if (!updateStatus(102)) {
            Log.e("ServiceConnector", "[bindService] illegal status=" + this.status);
            return;
        }
        try {
            zBindService = this.appContext.bindService(this.serviceIntent, 1, getWorkThreadExecutor(), this.serviceConnection);
        } catch (SecurityException e) {
            Log.e("ServiceConnector", "[bindService] fail to bind service", e);
            this.bindServiceException = e;
            zBindService = false;
        }
        Log.i("ServiceConnector", "[bindService] success=" + zBindService);
        if (zBindService) {
            return;
        }
        updateStatus(100);
        if (this.bindServiceException == null) {
            getRetryHelper().requestRetry();
        }
    }

    public final boolean processSafely(final Request request, final IInterface iInterface) {
        try {
            BlurDrawableManager.BlurRequest blurRequest = request instanceof BlurDrawableManager.BlurRequest ? (BlurDrawableManager.BlurRequest) request : null;
            TraceUtilsKt.addDebugTrace(16777216L, "SendRequest=" + request.getClass().getSimpleName() + " drawable=" + (blurRequest != null ? blurRequest.getDrawableId() : -1), new Function0() { // from class: com.oplus.posteffect.manager.ServiceConnector.processSafely.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    request.process(iInterface, this.connection);
                    return Unit.INSTANCE;
                }
            });
            return false;
        } catch (DeadObjectException unused) {
            Log.e("ServiceConnector", "[processSafely] service is dead");
            return true;
        } catch (RemoteException e) {
            Log.e("ServiceConnector", "[processSafely] fail to request", e);
            return false;
        }
    }

    public final void runInWorkThread(Runnable runnable) {
        if (this.workThreadHandler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.workThreadHandler.post(runnable);
        }
    }

    public final void scheduleBindService() {
        if (this.isRequestScheduled.compareAndSet(false, true)) {
            this.workThreadHandler.post(this.bindServiceRunnable);
        }
    }

    public final <Result> Result sendBlockingRequest(BlockingRequest blockingRequest) {
        try {
            IInterface serviceBlock = getServiceBlock();
            try {
                BlurDrawableManager.BlurBuffers blurBuffers = (BlurDrawableManager.BlurBuffers) blockingRequest;
                blurBuffers.getClass();
                return (Result) blurBuffers.process((IBlurService) serviceBlock);
            } catch (DeadObjectException unused) {
                Log.e("ServiceConnector", "[processSafely] service is dead");
                return (Result) ((BlurDrawableManager.BlurBuffers) blockingRequest).defaultValue();
            } catch (RemoteException e) {
                Log.e("ServiceConnector", "[processSafely] fail to request", e);
                return (Result) ((BlurDrawableManager.BlurBuffers) blockingRequest).defaultValue();
            }
        } catch (InterruptedException unused2) {
            return (Result) ((BlurDrawableManager.BlurBuffers) blockingRequest).defaultValue();
        }
    }

    public final void sendRequest(Request request) {
        IInterface service = getService();
        if (service == null) {
            scheduleBindService();
        } else {
            processSafely(request, service);
        }
    }

    public final void sendRequests(List<? extends Request> list) {
        IInterface service = getService();
        if (service == null) {
            scheduleBindService();
            return;
        }
        Iterator<? extends Request> it = list.iterator();
        while (it.hasNext() && !processSafely(it.next(), service)) {
        }
    }

    public final void unbindService() {
        IInterface iInterface;
        IBinder iBinderAsBinder;
        if (updateStatus(100)) {
            try {
                synchronized (this.serviceLock) {
                    iInterface = this.service;
                    this.service = null;
                }
                if (Log.DEBUG) {
                    Log.d("ServiceConnector", "[unbindService] service=" + iInterface);
                }
                if (iInterface != null && (iBinderAsBinder = iInterface.asBinder()) != null) {
                    iBinderAsBinder.unlinkToDeath(this.deathRecipient, 0);
                }
                this.appContext.unbindService(this.serviceConnection);
            } catch (IllegalArgumentException e) {
                if (Log.DEBUG) {
                    Log.d("ServiceConnector", "[unbindService] fail. e=" + e.getMessage());
                }
            }
        }
    }

    public final boolean updateStatus(int i) {
        switch (i) {
            case 100:
                if (this.status == 100) {
                    return false;
                }
                break;
            case 101:
                if (this.status != 102) {
                    return false;
                }
                break;
            case 102:
                if (this.status != 100) {
                    return false;
                }
                break;
            default:
                return false;
        }
        this.status = i;
        return true;
    }
}
