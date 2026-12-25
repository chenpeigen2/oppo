package com.oplus.pantaconnect.sdk.ipc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import carambola.carambola;
import carambola.cherry;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.ipc.ServiceConnectivityImpl;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ServiceConnectivityImpl implements ServiceConnectivity {
    private long lastBindServiceTime;
    private volatile cherry outerIpcInterface;
    private volatile boolean serviceBound;
    private final SdkLogger logger = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "ServiceConnectivityImpl", null, 2, null);
    private final Context context = PlatformInitialization.INSTANCE.getContext();
    private volatile ConnectState connectState = ConnectState.DISCONNECTED;
    private final Object lock = new Object();
    private final ServerDeathRecipient deathRecipient = ServerDeathRecipient.INSTANCE;
    private final ServiceConnectivityImpl$connection$1 connection = new ServiceConnection() { // from class: com.oplus.pantaconnect.sdk.ipc.ServiceConnectivityImpl$connection$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            cherry c0054carambola;
            SdkLogger sdkLogger = this.this$0.logger;
            StringBuilder sbCarambola = carambola.carambola("onServiceConnected, ");
            Unit unit = null;
            sbCarambola.append(componentName != null ? componentName.getClassName() : null);
            sdkLogger.info(sbCarambola.toString());
            this.this$0.serviceBound = true;
            this.this$0.logger.printPTCSdkInfo();
            ServiceConnectivityImpl serviceConnectivityImpl = this.this$0;
            int i = cherry.carambola.f127carambola;
            if (iBinder == null) {
                c0054carambola = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.pantaconnect.service.IOuterIpcInterface");
                c0054carambola = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof cherry)) ? new cherry.carambola.C0054carambola(iBinder) : (cherry) iInterfaceQueryLocalInterface;
            }
            serviceConnectivityImpl.outerIpcInterface = c0054carambola;
            if (iBinder != null) {
                try {
                    iBinder.linkToDeath(this.this$0.deathRecipient, 0);
                    unit = Unit.INSTANCE;
                } catch (RemoteException e) {
                    SdkLogger sdkLogger2 = this.this$0.logger;
                    StringBuilder sbCarambola2 = carambola.carambola("link to server death exception, message: ");
                    sbCarambola2.append(e.getMessage());
                    sdkLogger2.error(sbCarambola2.toString());
                }
            }
            if (unit == null) {
                this.this$0.logger.error("link to death failed");
            }
            Object obj = this.this$0.lock;
            ServiceConnectivityImpl serviceConnectivityImpl2 = this.this$0;
            synchronized (obj) {
                serviceConnectivityImpl2.connectState = ServiceConnectivityImpl.ConnectState.CONNECTED;
                serviceConnectivityImpl2.lock.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SdkLogger sdkLogger = this.this$0.logger;
            StringBuilder sbCarambola = carambola.carambola("onServiceDisconnected!, ");
            sbCarambola.append(componentName != null ? componentName.getClassName() : null);
            sdkLogger.info(sbCarambola.toString());
            this.this$0.serviceBound = false;
            PlatformInitialization.INSTANCE.clearFrameworkVersionName$core_release();
            this.this$0.outerIpcInterface = null;
            Object obj = this.this$0.lock;
            ServiceConnectivityImpl serviceConnectivityImpl = this.this$0;
            synchronized (obj) {
                serviceConnectivityImpl.connectState = ServiceConnectivityImpl.ConnectState.DISCONNECTED;
                serviceConnectivityImpl.lock.notifyAll();
            }
            this.this$0.deathRecipient.handleServiceDisconnected();
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConnectState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ConnectState[] $VALUES;
        public static final ConnectState CONNECTED = new ConnectState("CONNECTED", 0);
        public static final ConnectState DISCONNECTED = new ConnectState("DISCONNECTED", 1);
        public static final ConnectState CONNECTING = new ConnectState("CONNECTING", 2);

        private static final /* synthetic */ ConnectState[] $values() {
            return new ConnectState[]{CONNECTED, DISCONNECTED, CONNECTING};
        }

        static {
            ConnectState[] connectStateArr$values = $values();
            $VALUES = connectStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(connectStateArr$values);
        }

        private ConnectState(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ConnectState valueOf(String str) {
            return (ConnectState) Enum.valueOf(ConnectState.class, str);
        }

        public static ConnectState[] values() {
            return (ConnectState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OuterIpcCallback extends carambola.AbstractBinderC0052carambola {
        private final String filterMethod;
        private final Function2 receiver;

        public OuterIpcCallback(String str, Function2 function2) {
            this.filterMethod = str;
            this.receiver = function2;
        }

        @Override // carambola.carambola
        public boolean callback(String str, byte[] bArr, Bundle bundle) {
            if (!Intrinsics.areEqual(str, this.filterMethod)) {
                return false;
            }
            Function2 function2 = this.receiver;
            if (bArr == null) {
                bArr = new byte[0];
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            return ((Boolean) function2.invoke(bArr, bundle)).booleanValue();
        }
    }

    private final cherry getIpcInterfaceInternal() {
        if (this.outerIpcInterface != null) {
            return this.outerIpcInterface;
        }
        SdkLogger sdkLogger = this.logger;
        StringBuilder sbCarambola = com.oplus.pantaconnect.sdk.carambola.carambola("getIpcInterfaceInternal, connectState -> ");
        sbCarambola.append(this.connectState);
        sbCarambola.append('.');
        sdkLogger.info(sbCarambola.toString());
        bind();
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            this.logger.warning("can not bind and wait in main thread!");
            return this.outerIpcInterface;
        }
        synchronized (this.lock) {
            int i = 0;
            while (!isConnected() && i <= 2) {
                this.lock.wait(2000L);
                this.logger.debug("wait finished, connectState=" + this.connectState + ", retryTimes=" + i);
                if (!isConnected()) {
                    i++;
                    this.connectState = ConnectState.DISCONNECTED;
                    bind();
                }
            }
        }
        return this.outerIpcInterface;
    }

    private final boolean isConnecting() {
        return this.connectState == ConnectState.CONNECTING;
    }

    @Override // com.oplus.pantaconnect.sdk.ipc.ServiceConnectivity
    public boolean bind() {
        this.logger.debug("bind service if need");
        if (isConnected()) {
            this.logger.info("current service is running.");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConnectState connectState = this.connectState;
        ConnectState connectState2 = ConnectState.CONNECTING;
        if (connectState == connectState2 && Math.abs(jCurrentTimeMillis - this.lastBindServiceTime) < 2000) {
            this.logger.info("current service is binding, time interval in 2s");
            return false;
        }
        synchronized (this.lock) {
            if (!isConnected() && !isConnecting()) {
                this.logger.debug("bind service in locked");
                this.lastBindServiceTime = System.currentTimeMillis();
                this.connectState = connectState2;
                Context context = this.context;
                Intent intent = new Intent();
                intent.setClassName("com.heytap.accessory", "com.oplus.pantaconnect.service.CoreService");
                if (!context.bindService(intent, this.connection, 33)) {
                    this.logger.warning("bind ptc failed.");
                }
                return true;
            }
            this.logger.info("current service is running or binding, connectState: " + this.connectState);
            return false;
        }
    }

    @Override // com.oplus.pantaconnect.sdk.ipc.ServiceConnectivity
    public carambola.carambola getIpcCallback(String str, Function2 function2) {
        return new OuterIpcCallback(str, function2);
    }

    @Override // com.oplus.pantaconnect.sdk.ipc.ServiceConnectivity
    public cherry getIpcInterface() {
        return getIpcInterfaceInternal();
    }

    @Override // com.oplus.pantaconnect.sdk.ipc.ServiceConnectivity
    public boolean isConnected() {
        return this.connectState == ConnectState.CONNECTED;
    }

    @Override // com.oplus.pantaconnect.sdk.ipc.ServiceConnectivity
    public synchronized boolean unbind() {
        boolean z = this.serviceBound;
        SdkLogger sdkLogger = this.logger;
        if (!z) {
            sdkLogger.warning("unbindService: service has unbound");
            return false;
        }
        sdkLogger.info("unbindService");
        this.serviceBound = false;
        this.outerIpcInterface = null;
        try {
            this.context.unbindService(this.connection);
        } catch (Exception e) {
            SdkLogger sdkLogger2 = this.logger;
            StringBuilder sbCarambola = com.oplus.pantaconnect.sdk.carambola.carambola("link to server death exception, message: ");
            sbCarambola.append(e.getMessage());
            sdkLogger2.error(sbCarambola.toString());
        }
        return true;
    }
}
