package com.oplus.systemui.usb;

import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbManager;
import android.hardware.usb.UsbPort;
import android.hardware.usb.UsbPortStatus;
import android.os.SystemProperties;
import android.text.TextUtils;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusUsbBackend {
    public static volatile OplusUsbBackend sInstance;
    public volatile DelayableExecutor mBgExecutor;
    public volatile boolean mBlockedUsbFlagStatus;
    public volatile Intent mCachedServerIntent;
    public Context mContext;
    public AtomicInteger mCurrentBlockedValue;
    public UsbPort mPort;
    public UsbPortStatus mPortStatus;
    public UsbManager mUsbManager;

    public static OplusUsbBackend getInstance(Context context) {
        OplusUsbBackend oplusUsbBackend;
        if (sInstance != null) {
            return sInstance;
        }
        synchronized (OplusUsbBackend.class) {
            try {
                if (sInstance == null) {
                    OplusUsbBackend oplusUsbBackend2 = new OplusUsbBackend();
                    oplusUsbBackend2.mBlockedUsbFlagStatus = false;
                    oplusUsbBackend2.mCachedServerIntent = null;
                    oplusUsbBackend2.mCurrentBlockedValue = new AtomicInteger(-1);
                    oplusUsbBackend2.mContext = context;
                    oplusUsbBackend2.mUsbManager = (UsbManager) context.getSystemService(UsbManager.class);
                    VarHandle.storeStoreFence();
                    sInstance = oplusUsbBackend2;
                }
                oplusUsbBackend = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oplusUsbBackend;
    }

    public boolean getCanChangePowerRole() {
        try {
            String str = SystemProperties.get("sys.oplus.usb.service_can_change_power_role", "0");
            if (TextUtils.isEmpty(str)) {
                LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "getCanChangePowerRole value is null");
                return false;
            }
            boolean zEquals = "1".equals(str);
            LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "getCanChangePowerRole value:" + str + ",canChangePowerRole:" + zEquals);
            return zEquals;
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "getCanChangePowerRole error:" + e.getMessage());
            return false;
        }
    }

    public int getDataRole() {
        updatePorts();
        UsbPortStatus usbPortStatus = this.mPortStatus;
        if (usbPortStatus == null) {
            return 0;
        }
        return usbPortStatus.getCurrentDataRole();
    }

    public boolean getIsServiceRunning() {
        try {
            String str = SystemProperties.get("sys.oplus.usb.service_is_running", "0");
            boolean zEquals = "1".equals(str);
            LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "getIsServiceRunning value:" + str);
            return zEquals;
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "getIsServiceRunning error: " + e.getMessage());
            return false;
        }
    }

    public int getPowerRole() {
        updatePorts();
        UsbPortStatus usbPortStatus = this.mPortStatus;
        if (usbPortStatus == null) {
            return 0;
        }
        return usbPortStatus.getCurrentPowerRole();
    }

    public void setBackgroundExecutor(DelayableExecutor delayableExecutor) {
        this.mBgExecutor = delayableExecutor;
    }

    public void setBlockedUsbDialogFlagStatus(int i) {
        this.mBlockedUsbFlagStatus = (i & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0;
    }

    public void setBlockedValue(int i) {
        DelayableExecutor delayableExecutor;
        this.mCurrentBlockedValue.set(i);
        LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "setBlockedValue: blocked = " + i);
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isSupportReverseCharging() || (delayableExecutor = this.mBgExecutor) == null) {
            return;
        }
        OplusUsbBackend$$ExternalSyntheticLambda0 oplusUsbBackend$$ExternalSyntheticLambda0 = new OplusUsbBackend$$ExternalSyntheticLambda0();
        oplusUsbBackend$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(oplusUsbBackend$$ExternalSyntheticLambda0);
    }

    public void setCanChangePowerRole(boolean z) {
        try {
            LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "setCanChangePowerRole canChangePowerRole:" + z);
            SystemProperties.set("sys.oplus.usb.service_can_change_power_role", z ? "1" : "0");
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "setCanChangePowerRole error:" + e.getMessage());
        }
    }

    public void setIsServiceRunning(boolean z) {
        try {
            LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "setIsServiceRunning isRunning:" + z);
            SystemProperties.set("sys.oplus.usb.service_is_running", z ? "1" : "0");
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "setIsServiceRunning error:" + e.getMessage());
        }
    }

    public void setPowerRole(int i) {
        int dataRole = getDataRole();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("setPowerRole  powerRole:", i, dataRole, "  ,newDateRole:", "  ,mPort:");
        sbM.append(this.mPort);
        LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", sbM.toString());
        UsbPort usbPort = this.mPort;
        if (usbPort != null) {
            usbPort.setRoles(i, dataRole);
        }
    }

    public void setServiceCurrentDataRole(int i) {
        try {
            LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "setServiceCurrentDataRole:" + i);
            SystemProperties.set("sys.oplus.usb.service_data_role", String.valueOf(i));
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "setServiceCurrentDataRole error:" + e.getMessage());
        }
    }

    public final boolean shouldBlockService() {
        StringBuilder sb = new StringBuilder("shouldBlockService: blockedValue: ");
        sb.append(this.mCurrentBlockedValue);
        sb.append(", blockedFlagStatus: ");
        ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", sb, this.mBlockedUsbFlagStatus);
        return this.mBlockedUsbFlagStatus && this.mCurrentBlockedValue.get() != 0;
    }

    public final void updatePorts() {
        this.mPort = null;
        List ports = this.mUsbManager.getPorts();
        int size = ports.size();
        for (int i = 0; i < size; i++) {
            UsbPortStatus status = ((UsbPort) ports.get(i)).getStatus();
            if (status != null && status.isConnected()) {
                this.mPort = (UsbPort) ports.get(i);
                this.mPortStatus = status;
                return;
            }
        }
    }
}
