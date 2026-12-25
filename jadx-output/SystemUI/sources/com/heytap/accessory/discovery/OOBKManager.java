package com.heytap.accessory.discovery;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import com.heytap.accessory.api.IDiscoveryNativeService;
import com.heytap.accessory.api.IOOBKAidlCallback;
import com.heytap.accessory.api.IOOBKService;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OOBKManager extends BaseManager {
    public static volatile OOBKManager sInstance;
    public OOBKAidlCallbackStub mCallbackStub;
    public Set mManagerCallbackSet;
    public volatile IOOBKService mService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OOBKAidlCallbackStub extends IOOBKAidlCallback.Stub {
        private OOBKAidlCallbackStub() {
        }

        @Override // com.heytap.accessory.api.IOOBKAidlCallback
        public void onOOBKNegoReceived(byte[] bArr) {
            OOBKManager oOBKManager = OOBKManager.this;
            OOBKManager oOBKManager2 = OOBKManager.sInstance;
            oOBKManager.getClass();
            SdkLog.w("OOBKManager", "onOOBKNegoReceived failed, IOOBKCallback is null");
        }

        @Override // com.heytap.accessory.api.IOOBKAidlCallback
        public void onOOBKReady() {
            OOBKManager oOBKManager = OOBKManager.this;
            OOBKManager oOBKManager2 = OOBKManager.sInstance;
            oOBKManager.getClass();
            SdkLog.w("OOBKManager", "onOOBKReady failed, IOOBKCallback is null");
        }
    }

    public static OOBKManager getInstance() {
        if (sInstance == null) {
            synchronized (OOBKManager.class) {
                try {
                    if (sInstance == null) {
                        OOBKManager oOBKManager = new OOBKManager();
                        oOBKManager.mManagerCallbackSet = new HashSet();
                        oOBKManager.mCallbackStub = new OOBKAidlCallbackStub();
                        VarHandle.storeStoreFence();
                        sInstance = oOBKManager;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public /* bridge */ /* synthetic */ int getFpCoreVersion() {
        return super.getFpCoreVersion();
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public String getPackageName() {
        return "oobk_null";
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public /* bridge */ /* synthetic */ int getServiceVersion() {
        return super.getServiceVersion();
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public final void onSubBindService(Context context) {
        String str = "bind service cost: ";
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zBindService = true;
            if (this.mService != null) {
                SdkLog.i("OOBKManager", "already bind service");
            } else {
                Intent intent = new Intent(AFConstants.SCAN_SERVICE_INTENT);
                intent.setPackage("com.heytap.accessory");
                intent.putExtra(AFConstants.KEY_SUB_SERVICE, 4);
                zBindService = context.bindService(intent, this, 1);
            }
            if (!zBindService) {
                SdkLog.e("OOBKManager", "bindServiceSync failed");
                return;
            }
            try {
                try {
                    wait(9000L);
                    str = "OOBKManager";
                    SdkLog.i("OOBKManager", "bind service cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (InterruptedException e) {
                    SdkLog.e("OOBKManager", "bindServiceSync failed, InterruptedException: " + e.getMessage());
                    e.printStackTrace();
                    str = "OOBKManager";
                    SdkLog.i("OOBKManager", "bind service cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            } catch (Throwable th) {
                SdkLog.i("OOBKManager", str + (System.currentTimeMillis() - jCurrentTimeMillis));
                throw th;
            }
        }
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public final void onSubServiceConnected(IDiscoveryNativeService iDiscoveryNativeService) {
        List list;
        SdkLog.i("OOBKManager", "onSubServiceConnected");
        synchronized (this) {
            try {
                try {
                    this.mService = iDiscoveryNativeService.getOOBKService();
                    if (this.mService != null) {
                        this.mService.registerOOBKListener(this.mCallbackStub);
                    }
                    notifyAll();
                } catch (RemoteException e) {
                    SdkLog.w("OOBKManager", "", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        new ArrayList();
        synchronized (this.mManagerCallbackSet) {
            list = (List) this.mManagerCallbackSet.stream().filter(new OOBKManager$$ExternalSyntheticLambda0()).map(new OOBKManager$$ExternalSyntheticLambda1(0)).collect(Collectors.toList());
        }
        list.forEach(new CentralManager$$ExternalSyntheticLambda2(0));
    }

    @Override // com.heytap.accessory.discovery.BaseManager
    public final void onSubServiceDisconnected() {
        List list;
        this.mService = null;
        synchronized (this.mManagerCallbackSet) {
            list = (List) this.mManagerCallbackSet.stream().map(new OOBKManager$$ExternalSyntheticLambda1(1)).collect(Collectors.toList());
            this.mManagerCallbackSet.clear();
        }
        list.forEach(new CentralManager$$ExternalSyntheticLambda2(1));
    }

    public boolean setupOOBK(byte[] bArr) {
        try {
            this.mService.setupOOBK(bArr);
            return true;
        } catch (RemoteException e) {
            SdkLog.w("OOBKManager", "", e);
            return false;
        }
    }
}
