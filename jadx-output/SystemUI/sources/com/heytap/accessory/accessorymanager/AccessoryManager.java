package com.heytap.accessory.accessorymanager;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.heytap.accessory.BaseAgent$$ExternalSyntheticOutline0;
import com.heytap.accessory.Config;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.api.GenericAdapter;
import com.heytap.accessory.bean.AccountInfo;
import com.heytap.accessory.bean.FlowControlConfig;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.bean.TrafficControlConfig;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.HexUtils;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AccessoryManager {
    public static final String ACTION_ACCESSORY_ATTACHED_EVENT = "com.heytap.accessory.device.action.ACCESSORY_ATTACHED";
    public static final String ACTION_ACCESSORY_DETACHED_EVENT = "com.heytap.accessory.device.action.ACCESSORY_DETACHED";
    private static final int KCS_LENGTH_16 = 16;
    private static final int RESULT_CODE_ERROR = 100;

    @Deprecated
    public static final int RETRY_MODE_DEFAULT = 0;

    @Deprecated
    public static final int RETRY_MODE_LIMITED = 1;

    @Deprecated
    public static final int RETRY_MODE_STICKY = 2;
    public static final int TRANSPORT_ALL = 255;
    public static final int TRANSPORT_BLE = 4;
    public static final int TRANSPORT_BT = 2;
    public static final int TRANSPORT_WIFI = 1;
    public static final int TRANSPORT_WIFI_LAN = 8;
    private static volatile AccessoryManager sOnlyInstance;
    private ConnectionEventReceiver mConnectionEventReceiver;
    private final Context mContext;
    private GenericAdapter mGenericAdapter;
    private boolean mIsConnected = false;
    private static final String VERSION = Config.getSdkVersionName();
    private static final String TAG = "AccessoryManager";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AccessoryEventListener {
        void onAccessoryConnected(PeerAccessory peerAccessory);

        void onAccessoryDisconnected(PeerAccessory peerAccessory, int i);

        void onAccessoryDormant(PeerAccessory peerAccessory, boolean z);

        void onError(PeerAccessory peerAccessory, int i);
    }

    private AccessoryManager(Context context, AccessoryEventListener accessoryEventListener) throws Throwable {
        this.mContext = context;
        Initializer.initAFMAccessory(context);
        if (accessoryEventListener != null) {
            ConnectionEventReceiver connectionEventReceiver = new ConnectionEventReceiver(null);
            connectionEventReceiver.b = new CopyOnWriteArrayList();
            connectionEventReceiver.a = accessoryEventListener;
            this.mConnectionEventReceiver = connectionEventReceiver;
        } else {
            SdkLog.d(TAG, "getInstance: eventCallback is null..");
        }
        if (this.mIsConnected) {
            return;
        }
        SdkLog.d(TAG, "mOnlyInstance.mIsConnected is false");
        bindOaf(context, accessoryEventListener);
    }

    private void bindOaf(Context context, AccessoryEventListener accessoryEventListener) throws Throwable {
        boolean z;
        String str = TAG;
        SdkLog.i(str, "try to bind OAF");
        GenericAdapter genericAdapter = GenericAdapter.getInstance(context);
        this.mGenericAdapter = genericAdapter;
        if (genericAdapter != null) {
            synchronized (genericAdapter) {
                z = genericAdapter.mProxy != null;
            }
            if (z) {
                this.mIsConnected = true;
                if (accessoryEventListener != null) {
                    this.mGenericAdapter.registerAccessoryCallback(this.mConnectionEventReceiver);
                    SdkLog.d(str, "registerAccessoryCallback.. if case");
                }
            }
        }
    }

    private void checkKscValid(byte[] bArr) {
        if (bArr == null || bArr.length == 16) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("ksc length must be 16");
    }

    public static AccessoryManager getInstance(Context context, AccessoryEventListener accessoryEventListener) {
        if (context == null) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid argument input context.");
            return null;
        }
        String str = TAG;
        SdkLog.i(str, "AccessoryManager sdk version: " + VERSION);
        if (sOnlyInstance == null) {
            synchronized (AccessoryManager.class) {
                try {
                    if (sOnlyInstance == null) {
                        sOnlyInstance = new AccessoryManager(context, accessoryEventListener);
                    }
                } finally {
                }
            }
        }
        synchronized (AccessoryManager.class) {
            try {
                if (!sOnlyInstance.mIsConnected) {
                    SdkLog.i(str, "bind oaf failed. try once agent.");
                    sOnlyInstance.bindOaf(context, accessoryEventListener);
                }
            } finally {
            }
        }
        return sOnlyInstance;
    }

    private void validateTransportDetails(String str, int i) {
        if (str == null || str.length() == 0) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid transport address");
            return;
        }
        if (i != 1) {
            if (i == 2 || i == 4) {
                if (Pattern.compile("^([0-9A-F]{2}[:-]){5}([0-9A-F]{2})$").matcher(str).matches()) {
                    return;
                }
                Regex$$ExternalSyntheticBUOutline0.m(HexUtils.hide(4, str), "Invalid BT Address:");
            } else {
                if (i == 8) {
                    return;
                }
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid transport type:"));
            }
        }
    }

    public boolean checkKscExist(byte[] bArr, byte[] bArr2) {
        int i;
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        GenericAdapter genericAdapter = this.mGenericAdapter;
        synchronized (genericAdapter) {
            Bundle bundle = new Bundle();
            bundle.putByteArray(AFConstants.EXTRA_CONNECT_PARAM_DEVICE_ID, bArr);
            bundle.putByteArray(AFConstants.EXTRA_CONNECT_PARAM_KSC_ALIAS, bArr2);
            try {
                i = genericAdapter.sendCommand(genericAdapter.mProxy, genericAdapter.mAppConnectionId, 20, bundle).getInt("statusCode");
            } catch (RemoteException e) {
                SdkLog.e("GenericAdapter", "exception: " + e.getMessage());
                i = -1;
            }
        }
        SdkLog.d(TAG, "checkKscExist, deviceId: " + HexUtils.hide(bArr) + ", alias: " + HexUtils.hide(bArr2) + ", result: " + i);
        return i == 0;
    }

    public void connect(ConnectConfig connectConfig) throws Throwable {
        int i;
        validateTransportDetails(connectConfig.getAddress(), connectConfig.getTransportType());
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        ConnectionEventReceiver connectionEventReceiver = this.mConnectionEventReceiver;
        if (connectionEventReceiver != null) {
            this.mGenericAdapter.registerAccessoryCallback(connectionEventReceiver);
            ConnectionEventReceiver connectionEventReceiver2 = this.mConnectionEventReceiver;
            Iterator it = connectionEventReceiver2.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    connectionEventReceiver2.b.add(connectConfig);
                    SdkLog.d(TAG, "add config :" + connectConfig);
                    break;
                }
                ConnectConfig connectConfig2 = (ConnectConfig) it.next();
                if (connectConfig2.getAddress().equals(connectConfig.getAddress()) && connectConfig2.getTransportType() == connectConfig.getTransportType() && connectConfig2.getUidType() == connectConfig.getUidType()) {
                    SdkLog.d(TAG, "connect config duplicate.....");
                    break;
                }
            }
        }
        GenericAdapter genericAdapter = this.mGenericAdapter;
        synchronized (genericAdapter) {
            Bundle bundle = new Bundle();
            bundle.putAll(connectConfig.getBundle());
            try {
                i = genericAdapter.sendCommand(genericAdapter.mProxy, genericAdapter.mAppConnectionId, 8, bundle).getInt("statusCode");
            } catch (RemoteException e) {
                SdkLog.e("GenericAdapter", "exception: connect " + e.getMessage());
                e.printStackTrace();
                i = -1;
            }
        }
        if (i != 0) {
            if (i == 3) {
                SdkLog.e(TAG, "connect not support");
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$2(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Connect request failed："));
                return;
            }
        }
        SdkLog.d(TAG, "Connect requested successfully for address:" + HexUtils.hide(4, connectConfig.getAddress()) + " Transport Type:" + connectConfig.getTransportType());
    }

    public void disconnect(String str, int i, int i2) throws Throwable {
        boolean z;
        int i3;
        ConnectionEventReceiver connectionEventReceiver;
        String str2 = TAG;
        SdkLog.d(str2, "disconnect oaf channel:" + HexUtils.hide(4, str) + " Transport:" + i + " UUname:" + i2);
        validateTransportDetails(str, i);
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        synchronized (this.mGenericAdapter) {
            z = GenericAdapter.sOnlyInstance.mAccessoryEventReceiver != null;
        }
        if (!z && (connectionEventReceiver = this.mConnectionEventReceiver) != null) {
            this.mGenericAdapter.registerAccessoryCallback(connectionEventReceiver);
        }
        GenericAdapter genericAdapter = this.mGenericAdapter;
        synchronized (genericAdapter) {
            Bundle bundle = new Bundle();
            bundle.putString(EarphoneController.COLUMN_ADDRESS, str);
            bundle.putInt("transportType", i);
            bundle.putInt(AFConstants.EXTRA_UUID, i2);
            try {
                i3 = genericAdapter.sendCommand(genericAdapter.mProxy, genericAdapter.mAppConnectionId, 3, bundle).getInt("statusCode");
            } catch (RemoteException e) {
                SdkLog.e("GenericAdapter", "exception: disconnect " + e.getMessage());
                e.printStackTrace();
                i3 = -1;
            }
        }
        if (i3 != 0) {
            Path$$ExternalSyntheticBUOutline0.m$2("Disconnect request failed");
            return;
        }
        SdkLog.d(str2, "Disconnect requested successfully for address:" + HexUtils.hide(4, str) + " Transport Type:" + i);
    }

    public List<AccountInfo> getAccountInfoArray() {
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        return this.mGenericAdapter.getAccountInfoList();
    }

    public List<ServiceProfile> getAvailableServices(long j) {
        ArrayList arrayList;
        SdkLog.d(TAG, "getAvailableServices,accessoryId:" + j);
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        GenericAdapter genericAdapter = this.mGenericAdapter;
        synchronized (genericAdapter) {
            try {
                arrayList = new ArrayList();
                Bundle bundle = new Bundle();
                bundle.putLong("accessoryId", j);
                try {
                    Bundle bundleSendCommand = genericAdapter.sendCommand(genericAdapter.mProxy, genericAdapter.mAppConnectionId, 12, bundle);
                    bundleSendCommand.setClassLoader(ServiceProfile.class.getClassLoader());
                    if (bundleSendCommand.getInt("statusCode", -1) == 0) {
                        arrayList = bundleSendCommand.getParcelableArrayList("remoteServices");
                    }
                    StringBuilder sb = new StringBuilder("return accessoryId:");
                    sb.append(j);
                    sb.append(" services size:");
                    sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : "null");
                    SdkLog.d("GenericAdapter", sb.toString());
                } catch (RemoteException e) {
                    SdkLog.e("GenericAdapter", "getAvailableServices exception: " + e.getMessage());
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public List<PeerAccessory> getConnectedAccessories() {
        SdkLog.d(TAG, "getConnectedAccessories");
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        return this.mGenericAdapter.getConnectedAccessories();
    }

    public byte[] getLocalDeviceId() throws Throwable {
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        byte[] localDeviceId = this.mGenericAdapter.getLocalDeviceId();
        if (localDeviceId == null) {
            SdkLog.w(TAG, "loadLocalDeviceId is null");
            return localDeviceId;
        }
        SdkLog.i(TAG, "loadLocalDeviceId success");
        return localDeviceId;
    }

    public int getLocalDeviceType() throws IOException {
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        try {
            return this.mGenericAdapter.getLocalDeviceType();
        } catch (RemoteException e) {
            throw new IOException(e);
        }
    }

    public boolean hasBoundFramework() {
        boolean z;
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        GenericAdapter genericAdapter = this.mGenericAdapter;
        synchronized (genericAdapter) {
            z = genericAdapter.mProxy != null;
        }
        return z;
    }

    public boolean isAccessoryEnabled() {
        boolean z;
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        GenericAdapter genericAdapter = this.mGenericAdapter;
        synchronized (genericAdapter) {
            z = false;
            try {
                int i = genericAdapter.sendCommand(genericAdapter.mProxy, genericAdapter.mAppConnectionId, 31, new Bundle()).getInt(AFConstants.EXTRA_OAF_SWITCH_STATE, -1);
                SdkLog.d("GenericAdapter", "isQuickConnectSwitchOpened state:" + i);
                if (i != 0) {
                    z = true;
                }
            } catch (RemoteException e) {
                SdkLog.e("GenericAdapter", "exception: isQuickConnectSwitchOpened " + e.getMessage());
                e.printStackTrace();
            }
        }
        return z;
    }

    @Deprecated
    public byte[] loadLocalDeviceId() {
        return getLocalDeviceId();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #2 {, blocks: (B:8:0x0012, B:10:0x001d, B:12:0x0034, B:18:0x0055, B:20:0x005b, B:24:0x0070, B:23:0x0066, B:17:0x0040), top: B:35:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void release() {
        /*
            r8 = this;
            java.lang.String r0 = com.heytap.accessory.accessorymanager.AccessoryManager.TAG
            java.lang.String r1 = "release"
            com.heytap.accessory.logging.SdkLog.d(r0, r1)
            boolean r0 = r8.mIsConnected
            if (r0 == 0) goto L86
            com.heytap.accessory.api.GenericAdapter r1 = r8.mGenericAdapter
            if (r1 == 0) goto L83
            java.lang.String r7 = "exception: "
            monitor-enter(r1)
            android.os.Bundle r6 = new android.os.Bundle     // Catch: java.lang.Throwable -> L3c
            r6.<init>()     // Catch: java.lang.Throwable -> L3c
            com.heytap.accessory.api.GenericAdapter r0 = com.heytap.accessory.api.GenericAdapter.sOnlyInstance     // Catch: java.lang.Throwable -> L3c
            com.heytap.accessory.api.IGenFrameworkManager r0 = r0.mProxy     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L7f
            com.heytap.accessory.api.GenericAdapter r0 = com.heytap.accessory.api.GenericAdapter.sOnlyInstance     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3f
            com.heytap.accessory.api.IGenFrameworkManager r2 = r0.mProxy     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3f
            com.heytap.accessory.api.GenericAdapter r0 = com.heytap.accessory.api.GenericAdapter.sOnlyInstance     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3f
            long r3 = r0.mAppConnectionId     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3f
            r5 = 5
            android.os.Bundle r0 = r1.sendCommand(r2, r3, r5, r6)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3f
            java.lang.String r2 = "statusCode"
            r3 = -1
            int r0 = r0.getInt(r2, r3)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3f
            if (r0 != 0) goto L55
            java.lang.String r0 = "GenericAdapter"
            java.lang.String r2 = "Framework connection terminated successfully."
            com.heytap.accessory.logging.SdkLog.d(r0, r2)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3f
            goto L55
        L3c:
            r0 = move-exception
            r8 = r0
            goto L81
        L3f:
            r0 = move-exception
            java.lang.String r2 = "GenericAdapter"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L3c
            r3.append(r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L3c
            com.heytap.accessory.logging.SdkLog.e(r2, r0)     // Catch: java.lang.Throwable -> L3c
        L55:
            com.heytap.accessory.api.GenericAdapter r0 = com.heytap.accessory.api.GenericAdapter.sOnlyInstance     // Catch: java.lang.Throwable -> L3c
            android.content.Context r0 = r0.mContext     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L70
            com.heytap.accessory.api.GenericAdapter r0 = com.heytap.accessory.api.GenericAdapter.sOnlyInstance     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L65
            android.content.Context r0 = r0.mContext     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L65
            com.heytap.accessory.api.GenericAdapter$1 r2 = com.heytap.accessory.api.GenericAdapter.sGenericConnection     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L65
            r0.unbindService(r2)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L65
            goto L70
        L65:
            r0 = move-exception
            java.lang.String r2 = "GenericAdapter"
            java.lang.String r3 = "exception: unbind"
            com.heytap.accessory.logging.SdkLog.e(r2, r3)     // Catch: java.lang.Throwable -> L3c
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L3c
        L70:
            com.heytap.accessory.api.GenericAdapter r0 = com.heytap.accessory.api.GenericAdapter.sOnlyInstance     // Catch: java.lang.Throwable -> L3c
            r2 = 0
            r0.mProxy = r2     // Catch: java.lang.Throwable -> L3c
            com.heytap.accessory.api.GenericAdapter r0 = com.heytap.accessory.api.GenericAdapter.sOnlyInstance     // Catch: java.lang.Throwable -> L3c
            r3 = -1
            r0.mAppConnectionId = r3     // Catch: java.lang.Throwable -> L3c
            com.heytap.accessory.api.GenericAdapter r0 = com.heytap.accessory.api.GenericAdapter.sOnlyInstance     // Catch: java.lang.Throwable -> L3c
            r0.mAccessoryEventReceiver = r2     // Catch: java.lang.Throwable -> L3c
        L7f:
            monitor-exit(r1)
            goto L83
        L81:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3c
            throw r8
        L83:
            r0 = 0
            r8.mIsConnected = r0
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.accessorymanager.AccessoryManager.release():void");
    }

    public boolean removeKsc(byte[] bArr, byte[] bArr2) {
        int i;
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        GenericAdapter genericAdapter = this.mGenericAdapter;
        synchronized (genericAdapter) {
            Bundle bundle = new Bundle();
            bundle.putByteArray(AFConstants.EXTRA_CONNECT_PARAM_DEVICE_ID, bArr);
            bundle.putByteArray(AFConstants.EXTRA_CONNECT_PARAM_KSC_ALIAS, bArr2);
            try {
                i = genericAdapter.sendCommand(genericAdapter.mProxy, genericAdapter.mAppConnectionId, 21, bundle).getInt("statusCode");
            } catch (RemoteException e) {
                SdkLog.e("GenericAdapter", "exception: " + e.getMessage());
                i = -1;
            }
        }
        SdkLog.d(TAG, "checkKscExist, deviceId: " + HexUtils.hide(bArr) + ", alias: " + HexUtils.hide(bArr2) + ", result: " + i);
        return i == 0;
    }

    public synchronized boolean setAccessoryDormant(boolean z) {
        int accessoryDormant;
        try {
            if (this.mGenericAdapter == null) {
                this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
            }
            accessoryDormant = this.mGenericAdapter.setAccessoryDormant(z);
            if (accessoryDormant == 0) {
                SdkLog.i(TAG, "acc status successfully set");
            } else {
                SdkLog.w(TAG, "acc status set failed");
            }
        } catch (Throwable th) {
            throw th;
        }
        return accessoryDormant == 0;
    }

    public int setFlowControlConfig(FlowControlConfig flowControlConfig) throws Throwable {
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        int flowControlConfig2 = this.mGenericAdapter.setFlowControlConfig(flowControlConfig);
        if (flowControlConfig2 != 0) {
            BaseAgent$$ExternalSyntheticOutline0.m(flowControlConfig2, "setFlowControlConfig failed: ", TAG);
            return flowControlConfig2;
        }
        SdkLog.i(TAG, "setFlowControlConfig success:" + flowControlConfig);
        return flowControlConfig2;
    }

    public boolean setKsc(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i;
        String str = TAG;
        SdkLog.d(str, "setKsc, " + HexUtils.hide(bArr3));
        checkKscValid(bArr3);
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        GenericAdapter genericAdapter = this.mGenericAdapter;
        synchronized (genericAdapter) {
            Bundle bundle = new Bundle();
            bundle.putByteArray(AFConstants.EXTRA_CONNECT_PARAM_DEVICE_ID, bArr);
            bundle.putByteArray(AFConstants.EXTRA_CONNECT_PARAM_KSC_ALIAS, bArr2);
            bundle.putByteArray(AFConstants.EXTRA_CONNECT_PARAM_KSC, bArr3);
            SdkLog.d("GenericAdapter", "adapter setKsc, deviceId:" + HexUtils.hide(bArr) + ", alias:" + HexUtils.hide(bArr2));
            try {
                i = genericAdapter.sendCommand(genericAdapter.mProxy, genericAdapter.mAppConnectionId, 9, bundle).getInt("statusCode");
            } catch (RemoteException e) {
                SdkLog.e("GenericAdapter", "exception: " + e.getMessage());
                i = -1;
            }
        }
        if (i == 0) {
            SdkLog.i(str, "ksc successfully set");
        } else if (i == 4) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "ksc set duplicate: ", str);
        } else {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "ksc set error: ", str);
        }
        return i == 0;
    }

    @Deprecated
    public int setTrafficControlConfig(TrafficControlConfig trafficControlConfig) throws Throwable {
        if (this.mGenericAdapter == null) {
            this.mGenericAdapter = GenericAdapter.getInstance(this.mContext);
        }
        int trafficControlConfig2 = this.mGenericAdapter.setTrafficControlConfig(trafficControlConfig);
        if (trafficControlConfig2 != 0) {
            BaseAgent$$ExternalSyntheticOutline0.m(trafficControlConfig2, "setTrafficControlConfig(deprecated. instead of setFlowControlConfig) failed: ", TAG);
            return trafficControlConfig2;
        }
        SdkLog.w(TAG, "setTrafficControlConfig(deprecated. instead of setFlowControlConfig) success:" + trafficControlConfig);
        return trafficControlConfig2;
    }

    public boolean checkKscExist(byte[] bArr) {
        return checkKscExist(null, bArr);
    }

    public boolean removeKsc(byte[] bArr) {
        return removeKsc(null, bArr);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConnectionEventReceiver extends ResultReceiver {
        public AccessoryEventListener a;
        public CopyOnWriteArrayList b;

        public final void a(int i, PeerAccessory peerAccessory, int i2) {
            if (i == 109) {
                String str = AccessoryManager.TAG;
                StringBuilder sb = new StringBuilder(" onReceiveResult: DEVICE_STATE_CHANGED: isDormant:");
                sb.append(peerAccessory.getStatus() == 1);
                SdkLog.d(str, sb.toString());
                this.a.onAccessoryDormant(peerAccessory, peerAccessory.getStatus() == 1);
                return;
            }
            if (i == 114) {
                SdkLog.d(AccessoryManager.TAG, " onReceiveResult: DEVICE_ATTACHED uidType:" + peerAccessory.getUUIDType());
                this.a.onAccessoryConnected(peerAccessory);
                return;
            }
            if (i == 115) {
                SdkLog.d(AccessoryManager.TAG, " onReceiveResult: DEVICE_DETACHED and error code 0x" + Integer.toHexString(i2) + " uidType:" + peerAccessory.getUUIDType());
                this.a.onAccessoryDisconnected(peerAccessory, i2);
                b(peerAccessory);
                return;
            }
            SdkLog.d(AccessoryManager.TAG, " onReceiveResult: onError and result code:" + i2);
            Iterator it = this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (a((ConnectConfig) it.next(), peerAccessory)) {
                    SdkLog.w(AccessoryManager.TAG, "accessory is available, notify...");
                    this.a.onError(peerAccessory, i2);
                    break;
                }
            }
            b(peerAccessory);
        }

        public final void b(PeerAccessory peerAccessory) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ConnectConfig connectConfig = (ConnectConfig) it.next();
                if (a(connectConfig, peerAccessory)) {
                    SdkLog.d(AccessoryManager.TAG, "remove connect config success.....");
                    arrayList.add(connectConfig);
                }
            }
            this.b.removeAll(arrayList);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            if (bundle == null) {
                SdkLog.w(AccessoryManager.TAG, "onReceiveResult: resultData is null");
                return;
            }
            SdkLog.d(AccessoryManager.TAG, " onReceiveResult: resultCode= " + i);
            PeerAccessory peerAccessoryCreateFromParcel = null;
            if (i == 20001) {
                SdkLog.w(AccessoryManager.TAG, "Accessory Framework has died or disconnected");
                if (AccessoryManager.sOnlyInstance != null) {
                    AccessoryManager.sOnlyInstance.mIsConnected = false;
                }
                SdkLog.d(AccessoryManager.TAG, "clear connect config...");
                this.b.clear();
                this.a.onError(null, 20001);
                return;
            }
            bundle.setClassLoader(PeerAccessory.class.getClassLoader());
            byte[] byteArray = bundle.getByteArray(AFConstants.EXTRA_ACCESSORY);
            if (byteArray == null) {
                return;
            }
            try {
                Parcel parcelObtain = Parcel.obtain();
                if (parcelObtain != null) {
                    parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                    parcelObtain.setDataPosition(0);
                    peerAccessoryCreateFromParcel = PeerAccessory.CREATOR.createFromParcel(parcelObtain);
                    SdkLog.d(AccessoryManager.TAG, "onReceiveResult, peerAcc: " + peerAccessoryCreateFromParcel.toShortString());
                }
                if (parcelObtain != null) {
                    parcelObtain.recycle();
                }
                if (peerAccessoryCreateFromParcel == null) {
                    SdkLog.w(AccessoryManager.TAG, "onReceiveResult No accessory bundle, return...");
                } else if (this.a == null) {
                    SdkLog.w(AccessoryManager.TAG, "onReceiveResult callback is null.");
                } else {
                    a(i, peerAccessoryCreateFromParcel, bundle.getInt(AFConstants.EXTRA_ERROR_CODE));
                }
            } catch (Throwable th) {
                SdkLog.e(AccessoryManager.TAG, "unmarshalling peerAccessory failed", th);
            }
        }

        public static boolean a(ConnectConfig connectConfig, PeerAccessory peerAccessory) {
            return connectConfig.getAddress().equals(peerAccessory.getAddress()) && connectConfig.getTransportType() == peerAccessory.getTransportType() && connectConfig.getUidType() == peerAccessory.getUUIDType();
        }
    }

    public void disconnect(String str, int i) throws Throwable {
        disconnect(str, i, 0);
    }

    public void disconnect(byte[] bArr) throws Throwable {
        int i;
        int length;
        SdkLog.d(TAG, "disconnect oaf channel, deviceId:" + HexUtils.hide(bArr));
        List<PeerAccessory> connectedAccessories = getConnectedAccessories();
        ArrayList arrayList = new ArrayList();
        Iterator<PeerAccessory> it = connectedAccessories.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            PeerAccessory next = it.next();
            byte[] deviceId = next.getDeviceId();
            if (bArr != null || deviceId != null) {
                if (bArr != null && deviceId != null && (length = bArr.length) == deviceId.length) {
                    while (i < length) {
                        if (bArr[i] != deviceId[i]) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            arrayList.add(next);
        }
        if (arrayList.isEmpty()) {
            SdkLog.w(TAG, "disconnect oaf channel ignore. no device found:" + HexUtils.hide(bArr) + ", connected acc count: " + connectedAccessories.size());
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            PeerAccessory peerAccessory = (PeerAccessory) obj;
            disconnect(peerAccessory.getAddress(), peerAccessory.getTransportType(), peerAccessory.getUUIDType());
        }
    }
}
