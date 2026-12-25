package com.heytap.accessory.discovery;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.heytap.accessory.api.IDiscoveryNativeService;
import com.heytap.accessory.api.IPeripheralCallback;
import com.heytap.accessory.api.IPeripheralService;
import com.heytap.accessory.bean.AdvertiseSetting;
import com.heytap.accessory.bean.AuthenticateMessage;
import com.heytap.accessory.bean.ConnectMessage;
import com.heytap.accessory.bean.DeviceInfo;
import com.heytap.accessory.bean.DiscoveryException;
import com.heytap.accessory.bean.Message;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.discovery.BaseManager;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.HexUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class PeripheralManager extends BaseManager {
    public static final int ADVERTISE_FAILED_ALREADY_STARTED = 3;
    public static final int ADVERTISE_FAILED_DATA_TOO_LARGE = 1;
    public static final int ADVERTISE_FAILED_FEATURE_UNSUPPORTED = 5;
    public static final int ADVERTISE_FAILED_INTERNAL_ERROR = 4;
    public static final int ADVERTISE_FAILED_SETUP_SERVER = 100;
    public static final int ADVERTISE_FAILED_TOO_MANY_ADVERTISERS = 2;
    public static final int CONNECT_RESULT_AGREE = 1;
    public static final int CONNECT_RESULT_AUTH_CUSTOMIZE = 4;
    public static final int CONNECT_RESULT_AUTH_PIN = 3;
    public static final int CONNECT_RESULT_REJECT = 2;
    public static final int ERROR_AUTHENTICATION_FAILED = 1;
    public static final int ERROR_DEVICE = 2;
    public static final int ERROR_NONE = 0;
    public static final int ERROR_PAIR_CONNECT_FAILED = 3;
    private static final String PREFIX = "ppl_";
    private static final String TAG = "PeripheralManager";
    private static volatile PeripheralManager sInstance;
    private Context mContext;
    private final Set<BaseManager.ManagerCallbackWrapper> mManagerCallbackSet = new HashSet();
    private String mPackageName;
    private byte[] mPreRdi;
    private volatile IPeripheralService mService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.PeripheralManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements IJob {
        public /* synthetic */ PeripheralManager this$0;
        public /* synthetic */ IPeplCallback val$callback;
        public /* synthetic */ AdvertiseSetting val$setting;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.startAdvertisingInternal(this.val$setting, this.val$callback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.PeripheralManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements IJob {
        public /* synthetic */ PeripheralManager this$0;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.stopAdvertisingInternal();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PeripheralCallbackNative extends IPeripheralCallback.Stub {
        private final IPeplCallback mCallback;

        public PeripheralCallbackNative(IPeplCallback iPeplCallback) {
            this.mCallback = iPeplCallback;
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onAdvertiseFailure(int i) {
            Bundle bundle = new Bundle();
            bundle.putInt(Message.KEY_MSG_SCAN_TYPE, 1);
            bundle.putInt(Message.KEY_MSG_ERROR_CODE, i);
            onAdvertiseFailureV2(new Message(bundle));
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onAdvertiseFailureV2(Message message) {
            int i = message.getBundle().getInt(Message.KEY_MSG_ERROR_CODE);
            SdkLog.i(PeripheralManager.TAG, "onAdvertiseFailureV2 scanType : " + message.getBundle().getInt(Message.KEY_MSG_SCAN_TYPE) + ", err: " + i);
            try {
                this.mCallback.onAdvertiseFailure(message);
            } catch (Exception e) {
                SdkLog.e(PeripheralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onAdvertiseStopped() {
            onAdvertiseStoppedV2(new Message(CommunalWidgetHost$$ExternalSyntheticOutline0.m(1, Message.KEY_MSG_SCAN_TYPE)));
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onAdvertiseStoppedV2(Message message) {
            SdkLog.i(PeripheralManager.TAG, "onAdvertiseStoppedV2 scanType : " + message.getBundle().getInt(Message.KEY_MSG_SCAN_TYPE));
            try {
                this.mCallback.onAdvertiseStopped(message);
            } catch (Exception e) {
                SdkLog.e(PeripheralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onAdvertiseSuccess() {
            SdkLog.d(PeripheralManager.TAG, "onAdvertiseSuccess scanType : 1");
            Bundle bundle = new Bundle();
            bundle.putInt(Message.KEY_MSG_SCAN_TYPE, 1);
            try {
                this.mCallback.onAdvertiseSuccess(new Message(bundle));
            } catch (Exception e) {
                SdkLog.e(PeripheralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onAdvertiseSuccessV2(Message message) {
            PeripheralManager.this.mPreRdi = message.getBundle().getByteArray(Message.KEY_MSG_RDI);
            if (PeripheralManager.this.getFpCoreVersion() < 30003) {
                StringBuilder sb = new StringBuilder("onAdvertiseSuccess preRdi : ");
                sb.append(PeripheralManager.this.mPreRdi != null ? HexUtils.byteArrayToHexStr(PeripheralManager.this.mPreRdi) : null);
                SdkLog.d(PeripheralManager.TAG, sb.toString());
                return;
            }
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(message.getBundle().getInt(Message.KEY_MSG_SCAN_TYPE), "onAdvertiseSuccessV2 scanType : ", ", preRdi : ");
            sbM.append(PeripheralManager.this.mPreRdi != null ? HexUtils.byteArrayToHexStr(PeripheralManager.this.mPreRdi) : null);
            SdkLog.d(PeripheralManager.TAG, sbM.toString());
            try {
                this.mCallback.onAdvertiseSuccess(message);
            } catch (Exception e) {
                SdkLog.e(PeripheralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onPairFailure(DeviceInfo deviceInfo, Message message) {
            Bundle bundle = message.getBundle();
            if (bundle == null) {
                SdkLog.e(PeripheralManager.TAG, "onPairFailure failed, bundle is null");
                return;
            }
            try {
                this.mCallback.onPairFailure(deviceInfo, bundle.getInt(Message.KEY_MSG_ERROR_CODE));
            } catch (Exception e) {
                SdkLog.e(PeripheralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onPairSuccess(DeviceInfo deviceInfo) {
            try {
                this.mCallback.onPairSuccess(deviceInfo);
            } catch (Exception e) {
                SdkLog.e(PeripheralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onRequestAuthenticate(DeviceInfo deviceInfo, Message message) {
            Bundle bundle = message.getBundle();
            if (bundle == null) {
                SdkLog.e(PeripheralManager.TAG, "onRequestAuthenticate failed, bundle is null");
                return;
            }
            try {
                this.mCallback.onRequestAuthenticate(deviceInfo, new AuthenticateMessage(bundle.getByteArray(Message.KEY_MSG_AUTH_DATA)));
            } catch (Exception e) {
                SdkLog.e(PeripheralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IPeripheralCallback
        public void onRequestConnect(DeviceInfo deviceInfo, Message message) {
            Bundle bundle = message.getBundle();
            if (bundle == null) {
                SdkLog.e(PeripheralManager.TAG, "onRequestConnect failed, bundle is null");
                return;
            }
            try {
                this.mCallback.onRequestConnect(deviceInfo, new ConnectMessage(bundle.getByteArray(Message.KEY_MSG_CONNECT_DATA)));
            } catch (Exception e) {
                SdkLog.e(PeripheralManager.TAG, e);
            }
        }
    }

    private PeripheralManager() {
    }

    private boolean bindService(Context context) {
        if (this.mService != null) {
            SdkLog.i(TAG, "already bind service");
            return true;
        }
        Intent intent = new Intent(AFConstants.SCAN_SERVICE_INTENT);
        intent.setPackage("com.heytap.accessory");
        intent.putExtra(AFConstants.KEY_SUB_SERVICE, 2);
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
            return true;
        } catch (Throwable th) {
            SdkLog.i(TAG, "bind service cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            throw th;
        }
    }

    public static PeripheralManager getInstance() {
        if (sInstance == null) {
            synchronized (PeripheralManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new PeripheralManager();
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
    public void startAdvertisingInternal(AdvertiseSetting advertiseSetting, IPeplCallback iPeplCallback) {
        SdkLog.i(TAG, "startAdvertisingInternal, scanType:" + advertiseSetting.getScanType());
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return;
        }
        try {
            advertiseSetting.setFpCoreVersion(getFpCoreVersion());
            if (this.mPreRdi != null) {
                byte[] bArr = {0, 0, 0, 0, 0, 0};
                if (advertiseSetting.getRdi() == null || Arrays.equals(advertiseSetting.getRdi(), bArr)) {
                    advertiseSetting.resetRdi(this.mPreRdi);
                }
            }
            this.mService.startAdvertising(advertiseSetting, new PeripheralCallbackNative(iPeplCallback));
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            Bundle bundle = new Bundle();
            bundle.putInt(Message.KEY_MSG_ERROR_CODE, 100);
            bundle.putInt(Message.KEY_MSG_SCAN_TYPE, advertiseSetting.getScanType());
            iPeplCallback.onAdvertiseFailure(new Message());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopAdvertisingInternal() {
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return;
        }
        try {
            this.mService.stopAdvertising();
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    public void createGroup(IPeplCallback iPeplCallback) {
        SdkLog.i(TAG, "disable createGroup without debug");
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

    public synchronized boolean init(Context context) {
        SdkLog.i(TAG, "init");
        if (this.mService != null) {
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
    }

    public void initAsync(Context context, IManagerCallback iManagerCallback) throws SdkUnsupportedException, PackageManager.NameNotFoundException {
        SdkLog.i(TAG, "initAsync");
        if (this.mService != null) {
            iManagerCallback.onInited();
            return;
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
        synchronized (this) {
            try {
                this.mService = iDiscoveryNativeService.getAdvertiseService();
                notifyAll();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        new ArrayList();
        synchronized (this.mManagerCallbackSet) {
            list = (List) this.mManagerCallbackSet.stream().filter(new PeripheralManager$$ExternalSyntheticLambda1()).map(new PeripheralManager$$ExternalSyntheticLambda0(1)).collect(Collectors.toList());
        }
        list.forEach(new CentralManager$$ExternalSyntheticLambda2(0));
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public void onSubServiceDisconnected() {
        SdkLog.i(TAG, "onSubServiceDisconnected");
        this.mService = null;
        new ArrayList();
        synchronized (this.mManagerCallbackSet) {
            List list = (List) this.mManagerCallbackSet.stream().map(new PeripheralManager$$ExternalSyntheticLambda0(0)).collect(Collectors.toList());
            this.mManagerCallbackSet.clear();
            list.forEach(new CentralManager$$ExternalSyntheticLambda2(1));
        }
    }

    public synchronized void release() {
        try {
            SdkLog.i(TAG, "release");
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

    public boolean responseAuthenticate(DeviceInfo deviceInfo, boolean z) throws DiscoveryException {
        SdkLog.i(TAG, "responseAuthenticate, deviceInfo: " + deviceInfo + ", agree: " + z);
        if (this.mService == null) {
            throw DiscoveryException.create(2, "responseAuthenticate failed, service is null");
        }
        try {
            this.mService.responseAuthenticate(deviceInfo, z);
            return true;
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            throw DiscoveryException.create(1, e.getMessage());
        }
    }

    public boolean responseConnect(DeviceInfo deviceInfo, int i) throws DiscoveryException {
        SdkLog.i(TAG, "responseConnect, deviceInfo: " + deviceInfo + ", result: " + i);
        if (deviceInfo == null) {
            throw DiscoveryException.create(3, "deviceInfo shouldn't be null");
        }
        if (i < 1 || i > 4) {
            throw DiscoveryException.create(3, "unknown connect result: " + i);
        }
        if (this.mService == null) {
            throw DiscoveryException.create(2, "responseConnect failed, service is null");
        }
        try {
            this.mService.responseConnect(deviceInfo, i);
            return true;
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            throw DiscoveryException.create(1, e.getMessage());
        }
    }

    public void saveModelId(byte[] bArr, byte[] bArr2) {
        try {
            SdkLog.i(TAG, "save modelId and remoteDeviceId");
            Bundle bundle = new Bundle();
            bundle.putInt(AFConstants.KEY_BUSINESS_TYPE, 3);
            bundle.putByteArray("model_id", bArr2);
            bundle.putByteArray(AFConstants.KEY_REMOTE_DEVICE_ID, bArr);
            this.mService.saveParameters(bundle);
        } catch (RemoteException e) {
            SdkLog.e(TAG, e.toString());
            e.printStackTrace();
        }
    }

    public int startAdvertise(AdvertiseSetting advertiseSetting, IPeplCallback iPeplCallback) throws DiscoveryException {
        if (this.mService != null) {
            startAdvertisingInternal(advertiseSetting, iPeplCallback);
            return 0;
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "startAdvertise failed, service and context is null");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$setting = advertiseSetting;
        anonymousClass1.val$callback = iPeplCallback;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass1);
        return 0;
    }

    public void stopAdvertise() throws DiscoveryException {
        if (this.mService != null) {
            stopAdvertisingInternal();
            return;
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "stopAdvertise failed, service and context is null");
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass2);
    }

    public synchronized void release(Context context) {
        release();
    }
}
