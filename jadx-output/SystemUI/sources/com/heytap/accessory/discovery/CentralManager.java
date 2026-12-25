package com.heytap.accessory.discovery;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.accessory.Config;
import com.heytap.accessory.api.ICentralService;
import com.heytap.accessory.api.IDirectPairCallback;
import com.heytap.accessory.api.IDisPairCallback;
import com.heytap.accessory.api.IDisScanCallback;
import com.heytap.accessory.api.IDiscoveryNativeService;
import com.heytap.accessory.api.ILanCacheIpServiceCallback;
import com.heytap.accessory.api.INsdDevicesCallback;
import com.heytap.accessory.api.IPermissionCallback;
import com.heytap.accessory.bean.DeviceInfo;
import com.heytap.accessory.bean.DirectPairInfo;
import com.heytap.accessory.bean.DiscoveryException;
import com.heytap.accessory.bean.Message;
import com.heytap.accessory.bean.PairSetting;
import com.heytap.accessory.bean.ScanSetting;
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
public class CentralManager extends BaseManager {
    public static final int AUTHENTICATION_MODE_CUSTOMIZE = 2;
    public static final int AUTHENTICATION_MODE_PIN = 1;
    public static final int ERROR_AUTHENTICATION_FAILED = -1;
    public static final int ERROR_DEVICE = -2;
    public static final int ERROR_NONE = 0;
    public static final int ERROR_PAIR_CONNECT_FAILED = -3;
    private static final String PREFIX = "ctl_";
    private static final String TAG = "CentralManager";
    private static volatile CentralManager sInstance;
    private Context mContext;
    private final Set<BaseManager.ManagerCallbackWrapper> mManagerCallbackSet = new HashSet();
    private String mPackageName;
    private volatile ICentralService mService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.CentralManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements IJob {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ CentralManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.startInnerScanInternal();
                    break;
                default:
                    this.this$0.cancelScanInternal();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.CentralManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements IJob {
        public /* synthetic */ CentralManager this$0;
        public /* synthetic */ IScanCallback val$callback;
        public /* synthetic */ List val$filters;
        public /* synthetic */ ScanSetting val$setting;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.startScanInternal(this.val$setting, this.val$filters, this.val$callback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.CentralManager$4, reason: invalid class name */
    public final class AnonymousClass4 implements IJob {
        public /* synthetic */ CentralManager this$0;
        public /* synthetic */ DeviceInfo val$deviceInfo;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.cancelPairInternal(this.val$deviceInfo);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.CentralManager$5, reason: invalid class name */
    public final class AnonymousClass5 implements IJob {
        public /* synthetic */ CentralManager this$0;
        public /* synthetic */ boolean val$fEnable;
        public /* synthetic */ int val$fMajor;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.enableDiscoverabilityInternal(this.val$fMajor, this.val$fEnable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.CentralManager$6, reason: invalid class name */
    public final class AnonymousClass6 implements IJob {
        public /* synthetic */ CentralManager this$0;
        public /* synthetic */ IDirectCallback val$callback;
        public /* synthetic */ DirectPairInfo val$directPairInfo;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.directPairInternal(this.val$directPairInfo, this.val$callback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.CentralManager$7, reason: invalid class name */
    public final class AnonymousClass7 implements IJob {
        public /* synthetic */ CentralManager this$0;
        public /* synthetic */ IQRCodeCallback val$callback;
        public /* synthetic */ int val$deviceType;
        public /* synthetic */ String val$modelId;
        public /* synthetic */ String val$type;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            this.this$0.startQRCodeContentInternal(this.val$type, this.val$deviceType, this.val$modelId, this.val$callback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.discovery.CentralManager$8, reason: invalid class name */
    public final class AnonymousClass8 implements IJob {
        public /* synthetic */ CentralManager this$0;
        public /* synthetic */ boolean val$isEnable;

        @Override // com.heytap.accessory.discovery.IJob
        public final void run() {
            try {
                this.this$0.mService.enableBlackScreenSenselessScan(this.val$isEnable);
            } catch (RemoteException e) {
                SdkLog.e(CentralManager.TAG, e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DirectPairCallbackNative extends IDirectPairCallback.Stub {
        private final IDirectCallback mCallback;

        public DirectPairCallbackNative(IDirectCallback iDirectCallback) {
            this.mCallback = iDirectCallback;
        }

        @Override // com.heytap.accessory.api.IDirectPairCallback
        public void onPairFailure(DeviceInfo deviceInfo, Message message) {
            this.mCallback.onPairFailure(deviceInfo, message);
        }

        @Override // com.heytap.accessory.api.IDirectPairCallback
        public void onPairSuccess(DeviceInfo deviceInfo, Message message) {
            this.mCallback.onPairSuccess(deviceInfo, message);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class GrantPermissionCallbackNative extends IPermissionCallback.Stub {
        private final IPermissionGrantCallback mPermissionCallback;

        public GrantPermissionCallbackNative(IPermissionGrantCallback iPermissionGrantCallback) {
        }

        @Override // com.heytap.accessory.api.IPermissionCallback
        public void onGrantedFail(int i) {
            throw null;
        }

        @Override // com.heytap.accessory.api.IPermissionCallback
        public void onGrantedSuccess() {
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ILanCacheIpNative extends ILanCacheIpServiceCallback.Stub {
        private final ILanCacheIpCallback mCallback;

        public ILanCacheIpNative(ILanCacheIpCallback iLanCacheIpCallback) {
        }

        @Override // com.heytap.accessory.api.ILanCacheIpServiceCallback
        public void onLanCacheIpFinished(DeviceInfo deviceInfo, Message message) {
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class INsdDevicesNative extends INsdDevicesCallback.Stub {
        private final ILanPairedDevicesCallback mCallback;

        public INsdDevicesNative(ILanPairedDevicesCallback iLanPairedDevicesCallback) {
        }

        @Override // com.heytap.accessory.api.INsdDevicesCallback
        public void onNsdDevicesFinished(List<DeviceInfo> list) {
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PairCallbackNative extends IDisPairCallback.Stub {
        private final IPairCallback mPairCallback;

        public PairCallbackNative(IPairCallback iPairCallback) {
            this.mPairCallback = iPairCallback;
        }

        @Override // com.heytap.accessory.api.IDisPairCallback
        public void onPairFailure(DeviceInfo deviceInfo, Message message) {
            SdkLog.i(CentralManager.TAG, "onPairFailure, deviceInfo: " + deviceInfo);
            try {
                this.mPairCallback.onPairFailure(deviceInfo, message.getBundle());
            } catch (Exception e) {
                SdkLog.e(CentralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IDisPairCallback
        public void onPairMessage(DeviceInfo deviceInfo, Message message) {
            SdkLog.i(CentralManager.TAG, "onPairMessage, deviceInfo: " + deviceInfo);
            Bundle bundle = message.getBundle();
            if (bundle == null) {
                SdkLog.e(CentralManager.TAG, "onPairMessage failed, bundle is null");
                return;
            }
            bundle.putInt(Message.SDK_VERSION, Config.getSdkVersionCode());
            try {
                int fpCoreVersion = CentralManager.this.getFpCoreVersion();
                SdkLog.i(CentralManager.TAG, "getFpCoreVersion: " + fpCoreVersion);
                if (fpCoreVersion < 10200) {
                    bundle.putByteArray(Message.KEY_MSG_AUTH_DATA, this.mPairCallback.onPairData(deviceInfo, bundle));
                    return;
                }
                if (fpCoreVersion >= 10200) {
                    if (!bundle.containsKey(Message.KEY_MSG_AUTH_MODE) && !bundle.containsKey(Message.KEY_MSG_AUTH_LIMIT_LENGTH)) {
                        if (bundle.containsKey(Message.KEY_MSG_TYPE_PAIR_TYPE_RECEIVED)) {
                            bundle.putInt(Message.KEY_MSG_TYPE_PAIR_TYPE_RECEIVED, this.mPairCallback.onPairTypeReceived(deviceInfo, bundle));
                            return;
                        }
                        return;
                    }
                    bundle.putByteArray(Message.KEY_MSG_AUTH_DATA, this.mPairCallback.onPairData(deviceInfo, bundle));
                }
            } catch (Exception e) {
                SdkLog.e(CentralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IDisPairCallback
        public void onPairSuccess(DeviceInfo deviceInfo, Message message) {
            SdkLog.i(CentralManager.TAG, "onPairSuccess, deviceInfo: " + deviceInfo);
            try {
                this.mPairCallback.onPairSuccess(deviceInfo, message.getBundle());
            } catch (Exception e) {
                SdkLog.e(CentralManager.TAG, e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ScanCallbackNative extends IDisScanCallback.Stub {
        private final IScanCallback mScanCallback;

        public ScanCallbackNative(IScanCallback iScanCallback) {
            this.mScanCallback = iScanCallback;
        }

        @Override // com.heytap.accessory.api.IDisScanCallback
        public void onCancel() {
            try {
                this.mScanCallback.onCancel();
            } catch (Exception e) {
                SdkLog.e(CentralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IDisScanCallback
        public void onCancelV2(int i) {
            try {
                this.mScanCallback.onCancel(i);
            } catch (Exception e) {
                SdkLog.e(CentralManager.TAG, e);
            }
        }

        @Override // com.heytap.accessory.api.IDisScanCallback
        public void onDeviceFound(DeviceInfo deviceInfo) {
            try {
                this.mScanCallback.onDeviceFound(deviceInfo);
            } catch (Exception e) {
                SdkLog.e(CentralManager.TAG, e);
            }
        }
    }

    private CentralManager() {
    }

    private boolean bindService(Context context) {
        if (this.mService != null) {
            SdkLog.i(TAG, "already bind service");
            return true;
        }
        Intent intent = new Intent(AFConstants.SCAN_SERVICE_INTENT);
        intent.setPackage("com.heytap.accessory");
        intent.putExtra(AFConstants.KEY_SUB_SERVICE, 1);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelPairInternal(DeviceInfo deviceInfo) {
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return;
        }
        try {
            this.mService.cancelPair(deviceInfo);
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelScanInternal() {
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return;
        }
        try {
            this.mService.cancelScan();
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    private void checkLocationIsAvailableInternal(IPermissionGrantCallback iPermissionGrantCallback) {
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return;
        }
        try {
            this.mService.checkLocationIsAvailable(new GrantPermissionCallbackNative(iPermissionGrantCallback));
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int directPairInternal(DirectPairInfo directPairInfo, IDirectCallback iDirectCallback) {
        int iDirectPair;
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return 1;
        }
        try {
            iDirectPair = this.mService.directPair(directPairInfo, new DirectPairCallbackNative(iDirectCallback));
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            iDirectPair = 7;
        }
        if (iDirectPair != 0) {
            SdkLog.e(TAG, "directPair failed, err: " + iDirectPair);
            Message message = new Message();
            message.getBundle().putInt(Message.KEY_MSG_ERROR_CODE, iDirectPair);
            iDirectCallback.onPairFailure(new DeviceInfo(), message);
        }
        return iDirectPair;
    }

    private int earlyPairInternal(DeviceInfo deviceInfo) {
        int iEarlyPair;
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return 1;
        }
        try {
            iEarlyPair = this.mService.earlyPair(deviceInfo);
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            iEarlyPair = 7;
        }
        if (iEarlyPair != 0) {
            SdkLog.e(TAG, "earlyPair failed, err: " + iEarlyPair);
        }
        return iEarlyPair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableDiscoverabilityInternal(int i, boolean z) {
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return;
        }
        try {
            this.mService.enableDiscoverability(i, z);
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    private int enableOnetScanInternal(boolean z, IScanCallback iScanCallback) {
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return 1;
        }
        try {
            return this.mService.enableOnetScan(z, new ScanCallbackNative(iScanCallback));
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static CentralManager getInstance() {
        if (sInstance == null) {
            synchronized (CentralManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new CentralManager();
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

    private Bundle packFilterBundle(List<IScanFilter> list) {
        Bundle bundle = new Bundle();
        if (list != null) {
            for (IScanFilter iScanFilter : list) {
                bundle.putParcelable(iScanFilter.getKey(), iScanFilter);
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int startInnerScanInternal() {
        int iStartInnerScan;
        if (this.mService == null) {
            SdkLog.e(TAG, "inner scan service is null");
            return 1;
        }
        try {
            iStartInnerScan = this.mService.startInnerScan();
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            iStartInnerScan = 2;
        }
        if (iStartInnerScan != 0) {
            SdkLog.e(TAG, "start inner Scan failed, err: " + iStartInnerScan);
        }
        return iStartInnerScan;
    }

    private int startPairInternal(PairSetting pairSetting, DeviceInfo deviceInfo, IPairCallback iPairCallback) {
        int iStartPair;
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return 1;
        }
        try {
            deviceInfo.setLocalSupportKeyType(pairSetting.getKeyType());
            iStartPair = this.mService.startPair(pairSetting, deviceInfo, new PairCallbackNative(iPairCallback));
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            iStartPair = 7;
        }
        if (iStartPair != 0) {
            SdkLog.e(TAG, "startPair failed, err: " + iStartPair);
            Bundle bundle = new Bundle();
            bundle.putInt(Message.KEY_MSG_ERROR_CODE, iStartPair);
            iPairCallback.onPairFailure(deviceInfo, bundle);
        }
        return iStartPair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startQRCodeContentInternal(String str, int i, String str2, IQRCodeCallback iQRCodeCallback) {
        if (this.mService == null) {
            SdkLog.e(TAG, "inner scan service is null");
            if (iQRCodeCallback != null) {
                try {
                    iQRCodeCallback.onFailure(1);
                    return;
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(AFConstants.PARAM_QR_TYPE, str);
            bundle.putInt("deviceType", i);
            bundle.putString("model_id", str2);
            this.mService.getQRCodeContent(bundle, iQRCodeCallback);
        } catch (Exception e2) {
            SdkLog.e(TAG, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int startScanInternal(ScanSetting scanSetting, List<IScanFilter> list, IScanCallback iScanCallback) {
        int iStartScan;
        if (this.mService == null) {
            SdkLog.e(TAG, "service is null");
            return 1;
        }
        try {
            int fpCoreVersion = getFpCoreVersion();
            scanSetting.setFpCoreVersion(fpCoreVersion);
            if (fpCoreVersion >= 30003) {
                iStartScan = this.mService.startScanV2(scanSetting, packFilterBundle(list), new ScanCallbackNative(iScanCallback)).getBundle().getInt(Message.KEY_MSG_ERROR_CODE);
                if (iStartScan == 0) {
                    SdkLog.d(TAG, "startScan successfully " + iScanCallback);
                }
            } else if (scanSetting.getScanType() == 1) {
                SdkLog.d(TAG, "startScan successfully");
                scanSetting.resetScanType(0);
                iStartScan = this.mService.startScan(scanSetting, packFilterBundle(list), new ScanCallbackNative(iScanCallback));
            } else {
                SdkLog.w(TAG, "startScan with incompatible scanType:" + scanSetting.getScanType());
                iStartScan = 6;
            }
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            iStartScan = 2;
        }
        if (iStartScan != 0) {
            SdkLog.e(TAG, "startScan failed, err: " + iStartScan);
            iScanCallback.onCancel();
        }
        return iStartScan;
    }

    public void cancelPair(DeviceInfo deviceInfo) throws DiscoveryException {
        SdkLog.i(TAG, "cancelPair, deviceInfo: " + deviceInfo);
        if (this.mService != null) {
            cancelPairInternal(deviceInfo);
            return;
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "cancelPair failed, service and context is null");
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.val$deviceInfo = deviceInfo;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass4);
    }

    public void cancelScan() throws DiscoveryException {
        if (this.mService != null) {
            cancelScanInternal();
            return;
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "cancelScan failed, service and context is null");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass1);
    }

    public boolean checkDiscoverability(int i) throws DiscoveryException {
        if (this.mService == null) {
            throw DiscoveryException.create(2, "checkDiscoverability failed, service is null");
        }
        try {
            return this.mService.checkDiscoverability(i);
        } catch (Exception e) {
            SdkLog.e(TAG, e);
            throw DiscoveryException.create(1, e.getMessage());
        }
    }

    public void checkLocationIsAvailable(IPermissionGrantCallback iPermissionGrantCallback) throws DiscoveryException {
        SdkLog.i(TAG, "checkPresentIsAvailable");
        if (iPermissionGrantCallback == null) {
            throw DiscoveryException.create(3, "grantCallback shouldn't be null");
        }
        if (this.mService == null) {
            throw DiscoveryException.create(2, "checkLocationIsAvailable fail");
        }
        checkLocationIsAvailableInternal(iPermissionGrantCallback);
    }

    public int directPair(DirectPairInfo directPairInfo, IDirectCallback iDirectCallback) throws DiscoveryException {
        if (this.mService != null) {
            return directPairInternal(directPairInfo, iDirectCallback);
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "directPair failed, service is null");
        }
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        anonymousClass6.val$directPairInfo = directPairInfo;
        anonymousClass6.val$callback = iDirectCallback;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass6);
        return 0;
    }

    public int earlyPair(DeviceInfo deviceInfo) throws DiscoveryException {
        if (this.mService != null) {
            return earlyPairInternal(deviceInfo);
        }
        throw DiscoveryException.create(2, "earlyPair failed, service and context is null");
    }

    public void enableDiscoverability(int i, boolean z) throws DiscoveryException {
        SdkLog.i(TAG, "enableDiscoverability, major: " + i + ", enable: " + z);
        if (this.mService != null) {
            enableDiscoverabilityInternal(i, z);
            return;
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "enableDiscoverability failed, service and context is null");
        }
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        anonymousClass5.val$fMajor = i;
        anonymousClass5.val$fEnable = z;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass5);
    }

    public int enableOnetScan(boolean z, IScanCallback iScanCallback) throws DiscoveryException {
        SdkLog.i(TAG, "enableOnetScan");
        if (z && iScanCallback == null) {
            throw DiscoveryException.create(3, "callback shouldn't be null");
        }
        if (this.mService != null) {
            return enableOnetScanInternal(z, iScanCallback);
        }
        throw DiscoveryException.create(2, "enableOnetScan fail");
    }

    public boolean enableScreenOffSenselessScan(boolean z) throws DiscoveryException {
        SdkLog.d(TAG, "senseless scan enableBlackScreenSenselessScan - isEnable: " + z);
        if (this.mService != null) {
            try {
                return this.mService.enableBlackScreenSenselessScan(z);
            } catch (RemoteException e) {
                SdkLog.e(TAG, e);
                return false;
            }
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "enableBlackScreenSenselessScan failed, service and context is null");
        }
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        anonymousClass8.val$isEnable = z;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass8);
        return true;
    }

    public void findPairedLanDevices(ILanPairedDevicesCallback iLanPairedDevicesCallback) throws DiscoveryException {
        if (this.mService == null) {
            throw DiscoveryException.create(2, "directPair failed, service is null");
        }
        try {
            this.mService.findPairedLanDevices(new INsdDevicesNative(iLanPairedDevicesCallback));
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public /* bridge */ /* synthetic */ int getFpCoreVersion() {
        return super.getFpCoreVersion();
    }

    public void getLanCacheIp(String str, ILanCacheIpCallback iLanCacheIpCallback) throws DiscoveryException {
        if (this.mService == null) {
            throw DiscoveryException.create(2, "directPair failed, service is null");
        }
        try {
            this.mService.getLanCacheIp(str, new ILanCacheIpNative(iLanCacheIpCallback));
        } catch (Exception e) {
            SdkLog.e(TAG, e);
        }
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public String getPackageName() {
        return PREFIX + this.mPackageName;
    }

    public void getQRCodeContent(String str, int i, String str2, IQRCodeCallback iQRCodeCallback) throws DiscoveryException {
        if (this.mService != null) {
            startQRCodeContentInternal(str, i, str2, iQRCodeCallback);
            return;
        }
        Context context = this.mContext;
        if (context != null) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7();
            anonymousClass7.this$0 = this;
            anonymousClass7.val$type = str;
            anonymousClass7.val$deviceType = i;
            anonymousClass7.val$modelId = str2;
            anonymousClass7.val$callback = iQRCodeCallback;
            VarHandle.storeStoreFence();
            runOnBackGround(context, anonymousClass7);
        }
        throw DiscoveryException.create(2, "start inner Scan failed, service and context is null");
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
                this.mService = iDiscoveryNativeService.getScanService();
                notifyAll();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        new ArrayList();
        synchronized (this.mManagerCallbackSet) {
            list = (List) this.mManagerCallbackSet.stream().filter(new CentralManager$$ExternalSyntheticLambda0()).map(new CentralManager$$ExternalSyntheticLambda1(0)).collect(Collectors.toList());
        }
        list.forEach(new CentralManager$$ExternalSyntheticLambda2(0));
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public void onSubServiceDisconnected() {
        List list;
        SdkLog.i(TAG, "onSubServiceDisconnected");
        this.mService = null;
        new ArrayList();
        synchronized (this.mManagerCallbackSet) {
            list = (List) this.mManagerCallbackSet.stream().map(new CentralManager$$ExternalSyntheticLambda1(1)).collect(Collectors.toList());
            this.mManagerCallbackSet.clear();
        }
        list.forEach(new CentralManager$$ExternalSyntheticLambda2(1));
    }

    public synchronized void release() {
        SdkLog.i(TAG, "release");
        if (this.mService == null) {
            return;
        }
        this.mContext.unbindService(this);
        this.mService = null;
        this.mContext = null;
        synchronized (this.mManagerCallbackSet) {
            this.mManagerCallbackSet.clear();
        }
    }

    public void saveModelId(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            SdkLog.i(TAG, "save modelId and remoteDeviceId");
            Bundle bundle = new Bundle();
            bundle.putInt(AFConstants.KEY_BUSINESS_TYPE, 2);
            bundle.putByteArray("model_id", bArr3);
            bundle.putByteArray(AFConstants.KEY_REMOTE_DEVICE_ID, bArr2);
            bundle.putByteArray(AFConstants.KEY_LOCAL_DEVICE_ID, bArr);
            this.mService.saveParameters(bundle);
        } catch (RemoteException e) {
            SdkLog.e(TAG, e.toString());
            e.printStackTrace();
        }
    }

    public int startInnerScan() throws DiscoveryException {
        if (this.mService != null) {
            return startInnerScanInternal();
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "start inner Scan failed, service and context is null");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass1);
        return 0;
    }

    public int startPair(PairSetting pairSetting, DeviceInfo deviceInfo, IPairCallback iPairCallback) throws DiscoveryException {
        SdkLog.i(TAG, "startPair, deviceInfo: " + deviceInfo);
        if (this.mService != null) {
            return startPairInternal(pairSetting, deviceInfo, iPairCallback);
        }
        throw DiscoveryException.create(2, "startPair failed, service and context is null");
    }

    public int startScan(ScanSetting scanSetting, List<IScanFilter> list, IScanCallback iScanCallback) throws DiscoveryException {
        if (this.mService != null) {
            return startScanInternal(scanSetting, list, iScanCallback);
        }
        Context context = this.mContext;
        if (context == null) {
            throw DiscoveryException.create(2, "startScan failed, service and context is null");
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$setting = scanSetting;
        anonymousClass2.val$filters = list;
        anonymousClass2.val$callback = iScanCallback;
        VarHandle.storeStoreFence();
        runOnBackGround(context, anonymousClass2);
        return 0;
    }

    public void cancelScan(IScanCallback iScanCallback) throws DiscoveryException {
        SdkLog.i(TAG, "call legacy cancelScan");
        cancelScan();
    }

    public int startPair(DeviceInfo deviceInfo, IPairCallback iPairCallback) {
        return startPair(new PairSetting.Builder().build(), deviceInfo, iPairCallback);
    }

    public synchronized void release(Context context) {
        release();
    }

    public void saveModelId(byte[] bArr, byte[] bArr2) {
        try {
            SdkLog.i(TAG, "save modelId and remoteDeviceId");
            Bundle bundle = new Bundle();
            bundle.putInt(AFConstants.KEY_BUSINESS_TYPE, 1);
            bundle.putByteArray("model_id", bArr2);
            bundle.putByteArray(AFConstants.KEY_REMOTE_DEVICE_ID, bArr);
            this.mService.saveParameters(bundle);
        } catch (RemoteException e) {
            SdkLog.e(TAG, e.toString());
            e.printStackTrace();
        }
    }
}
