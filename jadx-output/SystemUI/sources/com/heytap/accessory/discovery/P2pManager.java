package com.heytap.accessory.discovery;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.heytap.accessory.api.IDiscoveryNativeService;
import com.heytap.accessory.api.IWifiP2pChangeReceiver;
import com.heytap.accessory.api.IWifiP2pService;
import com.heytap.accessory.bean.DeviceInfo;
import com.heytap.accessory.bean.DiscoveryException;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.discovery.BaseManager;
import com.heytap.accessory.logging.SdkLog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class P2pManager extends BaseManager {
    private static final String PREFIX = "p2p_";
    private static final String TAG = "P2pManager";
    private static volatile P2pManager sInstance;
    private Context mContext;
    private volatile IP2pCallback mIP2pCallback;
    private String mPackageName;
    private volatile IDiscoveryNativeService mProxy;
    private volatile IWifiP2pService mService;
    private final Set<BaseManager.ManagerCallbackWrapper> mManagerCallbackSet = new HashSet();
    private WifiP2pChangeReceiver mReceiver = new WifiP2pChangeReceiver(this, null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.P2pManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements IJob {
        public /* synthetic */ P2pManager this$0;
        public /* synthetic */ IP2pStateChangeListener val$listener;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.setP2pChangeListenerInternal(this.val$listener);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.P2pManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements IJob {
        public /* synthetic */ P2pManager this$0;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.removeP2pChangeListenerInternal();
        }
    }

    private P2pManager() {
    }

    private boolean bindService(Context context) {
        if (this.mService != null) {
            SdkLog.i(TAG, "already bind service");
            return true;
        }
        Intent intent = new Intent(AFConstants.SCAN_SERVICE_INTENT);
        intent.setPackage("com.heytap.accessory");
        intent.putExtra(AFConstants.KEY_SUB_SERVICE, 3);
        return context.bindService(intent, this, 1);
    }

    private synchronized boolean bindServiceSync(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!bindService(context)) {
            SdkLog.e(TAG, "bindServiceSync failed");
            return false;
        }
        try {
            try {
                wait(9000L);
                SdkLog.i(TAG, "bind service cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (InterruptedException e) {
                SdkLog.e(TAG, "bindServiceSync failed, InterruptedException: " + e.getMessage());
                e.printStackTrace();
                SdkLog.i(TAG, "bind service cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            return this.mService != null;
        } catch (Throwable th) {
            SdkLog.i(TAG, "bind service cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            throw th;
        }
    }

    public static P2pManager getInstance() {
        if (sInstance == null) {
            synchronized (P2pManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new P2pManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onSubServiceConnected$0(BaseManager.ManagerCallbackWrapper managerCallbackWrapper) {
        boolean z = !managerCallbackWrapper.mConnected;
        managerCallbackWrapper.mConnected = true;
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeP2pChangeListenerInternal() {
        if (this.mService == null) {
            SdkLog.e(TAG, "inner scan service is null");
            return;
        }
        try {
            this.mService.removeP2pChangeListener(this.mContext.getPackageName());
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setP2pChangeListenerInternal(IP2pStateChangeListener iP2pStateChangeListener) {
        if (this.mService == null) {
            SdkLog.e(TAG, "inner scan service is null");
            return;
        }
        try {
            this.mService.setP2pChangeListener(this.mContext.getPackageName(), iP2pStateChangeListener);
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    public List<DeviceInfo> getConnectedDevices() throws RemoteException {
        SdkLog.i(TAG, "getConnectedDevices");
        if (this.mService != null) {
            return this.mService.getCurrentWifiP2pDevices();
        }
        if (this.mProxy == null && this.mContext != null) {
            SdkLog.i(TAG, "getConnectedDevices, just bind service");
            runOnBackGround(this.mContext, null);
        }
        throw new RemoteException("Service not connected.");
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public /* bridge */ /* synthetic */ int getFpCoreVersion() {
        return super.getFpCoreVersion();
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public String getPackageName() {
        return PREFIX + this.mPackageName;
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public /* bridge */ /* synthetic */ int getServiceVersion() {
        return super.getServiceVersion();
    }

    public synchronized boolean init(Context context, IP2pCallback iP2pCallback) {
        try {
            SdkLog.i(TAG, "init");
            if (this.mIP2pCallback != iP2pCallback) {
                this.mIP2pCallback = iP2pCallback;
            }
            if (this.mService != null) {
                return true;
            }
            if (this.mProxy != null) {
                this.mService = this.mProxy.getWfiP2pService();
                if (this.mService != null) {
                    synchronized (this) {
                        this.mService.registerReceiver(this.mReceiver);
                    }
                }
                return true;
            }
            Context applicationContext = context.getApplicationContext();
            this.mContext = applicationContext;
            BaseManager.initAFMAccessory(applicationContext);
            this.mPackageName = this.mContext.getPackageName();
            if (bindServiceSync(this.mContext)) {
                return this.mService != null;
            }
            return false;
        } finally {
        }
    }

    public void initAsync(Context context, IP2pCallback iP2pCallback, IManagerCallback iManagerCallback) throws SdkUnsupportedException, PackageManager.NameNotFoundException {
        SdkLog.i(TAG, "initAsync");
        if (this.mIP2pCallback != iP2pCallback) {
            this.mIP2pCallback = iP2pCallback;
        }
        if (this.mService != null) {
            iManagerCallback.onInited();
            return;
        }
        try {
            if (this.mProxy != null) {
                this.mService = this.mProxy.getWfiP2pService();
                if (this.mService != null) {
                    if (this.mService != null) {
                        synchronized (this) {
                            this.mService.registerReceiver(this.mReceiver);
                        }
                    }
                    iManagerCallback.onInited();
                    return;
                }
            } else {
                SdkLog.i(TAG, "current proxy is null, go bind OAFP2pManager");
            }
        } catch (RemoteException e) {
            SdkLog.w(TAG, "initAsync getWfiP2pService failed，" + e);
        }
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        BaseManager.initAFMAccessory(applicationContext);
        this.mPackageName = this.mContext.getPackageName();
        synchronized (this.mManagerCallbackSet) {
            this.mManagerCallbackSet.add(new BaseManager.ManagerCallbackWrapper(iManagerCallback));
        }
        if (bindService(this.mContext)) {
            return;
        }
        SdkLog.e(TAG, "initAsync, bind ScanService failed");
        onSubServiceDisconnected();
    }

    public String joinP2p(DeviceInfo deviceInfo) throws RemoteException {
        SdkLog.i(TAG, "joinP2p");
        if (this.mService == null) {
            throw new RemoteException("Service not connected.");
        }
        if (deviceInfo != null) {
            return this.mService.joinWifiP2p(deviceInfo);
        }
        ViewKt$$ExternalSyntheticBUOutline0.m("device null exception");
        return null;
    }

    public void leaveP2p(DeviceInfo deviceInfo) throws RemoteException {
        SdkLog.i(TAG, "leaveP2p");
        if (this.mService == null) {
            throw new RemoteException("Service not connected.");
        }
        if (deviceInfo != null) {
            this.mService.leaveWifiP2p(deviceInfo);
        } else {
            ViewKt$$ExternalSyntheticBUOutline0.m("device null exception");
        }
    }

    @Override // com.heytap.accessory.discovery.BaseManager, android.content.ServiceConnection
    public /* bridge */ /* synthetic */ void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        super.onServiceConnected(componentName, iBinder);
    }

    @Override // com.heytap.accessory.discovery.BaseManager, android.content.ServiceConnection
    public /* bridge */ /* synthetic */ void onServiceDisconnected(ComponentName componentName) {
        super.onServiceDisconnected(componentName);
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public void onSubBindService(Context context) {
        bindServiceSync(context);
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public void onSubServiceConnected(IDiscoveryNativeService iDiscoveryNativeService) {
        List list;
        SdkLog.i(TAG, "onSubServiceConnected");
        this.mProxy = iDiscoveryNativeService;
        synchronized (this) {
            try {
                try {
                    this.mService = this.mProxy.getWfiP2pService();
                    if (this.mService != null) {
                        this.mService.registerReceiver(this.mReceiver);
                    }
                    notifyAll();
                } catch (RemoteException e) {
                    SdkLog.w(TAG, "", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        new ArrayList();
        synchronized (this.mManagerCallbackSet) {
            list = (List) this.mManagerCallbackSet.stream().filter(new P2pManager$$ExternalSyntheticLambda0()).map(new P2pManager$$ExternalSyntheticLambda1(0)).collect(Collectors.toList());
        }
        list.forEach(new CentralManager$$ExternalSyntheticLambda2(0));
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public void onSubServiceDisconnected() {
        List list;
        this.mService = null;
        new ArrayList();
        synchronized (this.mManagerCallbackSet) {
            list = (List) this.mManagerCallbackSet.stream().map(new P2pManager$$ExternalSyntheticLambda1(1)).collect(Collectors.toList());
            this.mManagerCallbackSet.clear();
        }
        list.forEach(new CentralManager$$ExternalSyntheticLambda2(1));
    }

    public synchronized void release() {
        try {
            SdkLog.i(TAG, "release");
            if (this.mService != null) {
                this.mService.unregisterReceiver(this.mReceiver);
            }
            Context context = this.mContext;
            if (context != null) {
                context.unbindService(this);
            }
            this.mService = null;
            this.mContext = null;
            synchronized (this.mManagerCallbackSet) {
                this.mManagerCallbackSet.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void removeP2pChangeListener() throws DiscoveryException {
        Context context;
        if (this.mService != null) {
            removeP2pChangeListenerInternal();
            return;
        }
        if (this.mProxy == null && (context = this.mContext) != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            runOnBackGround(context, anonymousClass2);
        }
        throw DiscoveryException.create(2, "start inner Scan failed, service and context is null");
    }

    public void setP2pChangeListener(IP2pStateChangeListener iP2pStateChangeListener) throws DiscoveryException {
        Context context;
        if (this.mService != null) {
            setP2pChangeListenerInternal(iP2pStateChangeListener);
            return;
        }
        if (this.mProxy == null && (context = this.mContext) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.val$listener = iP2pStateChangeListener;
            VarHandle.storeStoreFence();
            runOnBackGround(context, anonymousClass1);
        }
        throw DiscoveryException.create(2, "start inner Scan failed, service and context is null");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class WifiP2pChangeReceiver extends IWifiP2pChangeReceiver.Stub {
        private WifiP2pChangeReceiver() {
        }

        @Override // com.heytap.accessory.api.IWifiP2pChangeReceiver
        public void onStateChange(DeviceInfo deviceInfo, int i, int i2) {
            if (P2pManager.this.mIP2pCallback != null) {
                P2pManager.this.mIP2pCallback.onStateChange(deviceInfo, i, i2);
            } else {
                SdkLog.w(P2pManager.TAG, "onStateChange failed, IP2pCallback is null");
            }
        }

        public /* synthetic */ WifiP2pChangeReceiver(P2pManager p2pManager, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public synchronized void release(Context context) {
        release();
    }
}
