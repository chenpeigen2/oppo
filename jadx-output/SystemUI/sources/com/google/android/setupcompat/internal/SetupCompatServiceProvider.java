package com.google.android.setupcompat.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.setupcompat.ISetupCompatService;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import io.grpc.internal.JsonUtil$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SetupCompatServiceProvider {
    public static volatile SetupCompatServiceProvider instance;
    public final AtomicReference connectedConditionRef;
    public final Context context;
    final ServiceConnection serviceConnection;
    public volatile ServiceContext serviceContext;
    public static final Logger LOG = new Logger("SetupCompatServiceProvider");
    static final Intent COMPAT_SERVICE_INTENT = new Intent().setPackage(PartnerConfigHelper.SUW_PACKAGE_NAME).setAction("com.google.android.setupcompat.SetupCompatService.BIND");
    static boolean disableLooperCheckForTesting = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.internal.SetupCompatServiceProvider$1, reason: invalid class name */
    public final class AnonymousClass1 implements ServiceConnection {
        public /* synthetic */ SetupCompatServiceProvider this$0;

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            this.this$0.swapServiceContextAndNotify(new ServiceContext(State.REBIND_REQUIRED));
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            this.this$0.swapServiceContextAndNotify(new ServiceContext(State.SERVICE_NOT_USABLE));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            State state;
            if (iBinder == null) {
                SetupCompatServiceProvider.LOG.w("Binder is null when onServiceConnected was called!");
                state = State.DISCONNECTED;
            } else {
                state = State.CONNECTED;
            }
            this.this$0.swapServiceContextAndNotify(new ServiceContext(state, ISetupCompatService.Stub.asInterface(iBinder)));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.this$0.swapServiceContextAndNotify(new ServiceContext(State.DISCONNECTED));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State BINDING;
        public static final State BIND_FAILED;
        public static final State CONNECTED;
        public static final State DISCONNECTED;
        public static final State NOT_STARTED;
        public static final State REBIND_REQUIRED;
        public static final State SERVICE_NOT_USABLE;

        static {
            State state = new State("NOT_STARTED", 0);
            NOT_STARTED = state;
            State state2 = new State("BIND_FAILED", 1);
            BIND_FAILED = state2;
            State state3 = new State("BINDING", 2);
            BINDING = state3;
            State state4 = new State("CONNECTED", 3);
            CONNECTED = state4;
            State state5 = new State("DISCONNECTED", 4);
            DISCONNECTED = state5;
            State state6 = new State("SERVICE_NOT_USABLE", 5);
            SERVICE_NOT_USABLE = state6;
            State state7 = new State("REBIND_REQUIRED", 6);
            REBIND_REQUIRED = state7;
            $VALUES = new State[]{state, state2, state3, state4, state5, state6, state7};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public SetupCompatServiceProvider(Context context) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.serviceConnection = anonymousClass1;
        this.serviceContext = new ServiceContext(State.NOT_STARTED);
        this.connectedConditionRef = new AtomicReference();
        this.context = context.getApplicationContext();
    }

    private CountDownLatch getAndClearConnectedCondition() {
        return (CountDownLatch) this.connectedConditionRef.getAndSet(null);
    }

    private CountDownLatch getConnectedCondition() {
        CountDownLatch countDownLatchCreateCountDownLatch;
        do {
            CountDownLatch countDownLatch = (CountDownLatch) this.connectedConditionRef.get();
            if (countDownLatch != null) {
                return countDownLatch;
            }
            countDownLatchCreateCountDownLatch = createCountDownLatch();
        } while (!this.connectedConditionRef.compareAndSet(null, countDownLatchCreateCountDownLatch));
        return countDownLatchCreateCountDownLatch;
    }

    private synchronized ServiceContext getCurrentServiceState() {
        return this.serviceContext;
    }

    public static SetupCompatServiceProvider getInstance(Context context) {
        SetupCompatServiceProvider setupCompatServiceProvider;
        Preconditions.checkNotNull(context, "Context object cannot be null.");
        SetupCompatServiceProvider setupCompatServiceProvider2 = instance;
        if (setupCompatServiceProvider2 != null) {
            return setupCompatServiceProvider2;
        }
        synchronized (SetupCompatServiceProvider.class) {
            try {
                setupCompatServiceProvider = instance;
                if (setupCompatServiceProvider == null) {
                    setupCompatServiceProvider = new SetupCompatServiceProvider(context.getApplicationContext());
                    instance = setupCompatServiceProvider;
                    instance.requestServiceBind();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return setupCompatServiceProvider;
    }

    public static void setInstanceForTesting(SetupCompatServiceProvider setupCompatServiceProvider) {
        instance = setupCompatServiceProvider;
    }

    public CountDownLatch createCountDownLatch() {
        return new CountDownLatch(1);
    }

    public State getCurrentState() {
        return this.serviceContext.state;
    }

    public ISetupCompatService getService(long j, TimeUnit timeUnit) {
        if (!(disableLooperCheckForTesting || Looper.getMainLooper() != Looper.myLooper())) {
            Path$$ExternalSyntheticBUOutline0.m$1("getService blocks and should not be called from the main thread.");
            return null;
        }
        ServiceContext currentServiceState = getCurrentServiceState();
        switch (currentServiceState.state.ordinal()) {
            case 0:
                LOG.w("NOT_STARTED state only possible before instance is created.");
                return null;
            case 1:
            case 5:
                return null;
            case 2:
            case 4:
                return waitForConnection(j, timeUnit);
            case 3:
                return currentServiceState.compatService;
            case 6:
                requestServiceBind();
                return waitForConnection(j, timeUnit);
            default:
                JsonUtil$$ExternalSyntheticBUOutline0.m(currentServiceState.state, "Unknown state = ");
                return null;
        }
    }

    public final synchronized void requestServiceBind() {
        boolean zBindService;
        State state = getCurrentServiceState().state;
        if (state == State.CONNECTED) {
            LOG.atInfo("Refusing to rebind since current state is already connected");
            return;
        }
        if (state != State.NOT_STARTED) {
            LOG.atInfo("Unbinding existing service connection.");
            this.context.unbindService(this.serviceConnection);
        }
        try {
            zBindService = this.context.bindService(COMPAT_SERVICE_INTENT, this.serviceConnection, 1);
        } catch (SecurityException e) {
            LOG.e("Unable to bind to compat service. " + e);
            zBindService = false;
        }
        if (!zBindService) {
            swapServiceContextAndNotify(new ServiceContext(State.BIND_FAILED));
            LOG.e("Context#bindService did not succeed.");
        } else if (getCurrentState() != State.CONNECTED) {
            swapServiceContextAndNotify(new ServiceContext(State.BINDING));
            LOG.atInfo("Context#bindService went through, now waiting for service connection");
        }
    }

    public void swapServiceContextAndNotify(ServiceContext serviceContext) {
        LOG.atInfo("State changed: " + this.serviceContext.state + " -> " + serviceContext.state);
        this.serviceContext = serviceContext;
        CountDownLatch andClearConnectedCondition = getAndClearConnectedCondition();
        if (andClearConnectedCondition != null) {
            andClearConnectedCondition.countDown();
        }
    }

    public final ISetupCompatService waitForConnection(long j, TimeUnit timeUnit) throws TimeoutException {
        ServiceContext currentServiceState = getCurrentServiceState();
        if (currentServiceState.state == State.CONNECTED) {
            return currentServiceState.compatService;
        }
        CountDownLatch connectedCondition = getConnectedCondition();
        Logger logger = LOG;
        logger.atInfo("Waiting for service to get connected");
        if (connectedCondition.await(j, timeUnit)) {
            ServiceContext currentServiceState2 = getCurrentServiceState();
            logger.atInfo("Finished waiting for service to get connected. Current state = " + currentServiceState2.state);
            return currentServiceState2.compatService;
        }
        requestServiceBind();
        throw new TimeoutException("Failed to acquire connection after [" + j + " " + timeUnit + "]");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ServiceContext {
        public final ISetupCompatService compatService;
        public final State state;

        public ServiceContext(State state, ISetupCompatService iSetupCompatService) {
            this.state = state;
            this.compatService = iSetupCompatService;
            if (state == State.CONNECTED) {
                Preconditions.checkNotNull(iSetupCompatService, "CompatService cannot be null when state is connected");
            }
        }

        public ServiceContext(State state) {
            this(state, null);
        }
    }
}
