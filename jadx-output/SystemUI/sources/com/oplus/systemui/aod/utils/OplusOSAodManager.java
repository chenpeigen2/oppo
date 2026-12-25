package com.oplus.systemui.aod.utils;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.monet.ColorScheme$$ExternalSyntheticLambda0;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature;
import vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusOSAodManager {
    public static volatile OplusOSAodManager sOplusOSAodManager;
    public Integer[] mAodDefaultFingerprintArea;
    public IAodDisplayStateChange mAodDisplayStateChange;
    public boolean mAodIsShow;
    public volatile int mLastFakeAodState;
    public boolean mLastFullscreenState;
    public boolean mLastPanoramicAodState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IAodDisplayStateChange {
        void onEnergySavingNotifyHide();

        void onNearStateChange(int i);

        void onOrientationUpsideDown(int i);
    }

    public static OplusOSAodManager getInstance() {
        if (sOplusOSAodManager == null) {
            synchronized (OplusOSAodManager.class) {
                try {
                    if (sOplusOSAodManager == null) {
                        OplusOSAodManager oplusOSAodManager = new OplusOSAodManager();
                        oplusOSAodManager.mAodDefaultFingerprintArea = new Integer[]{453, 2098, 200, 180, 0, 3, 0, 255};
                        oplusOSAodManager.mLastFakeAodState = 0;
                        oplusOSAodManager.mLastFullscreenState = false;
                        oplusOSAodManager.mLastPanoramicAodState = false;
                        sOplusOSAodManager = oplusOSAodManager;
                    }
                } finally {
                }
            }
        }
        return sOplusOSAodManager;
    }

    private void setAodArea(ArrayList<Integer> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            KgdLogUtil.i("OplusOSAodManager", "setAodArea return,value is null");
            return;
        }
        try {
            IDisplayPanelFeature aidlService = KeyguardUtils.Companion.getAidlService();
            if (aidlService != null) {
                aidlService.setDisplayPanelFeatureValue(192, Arrays.stream((Integer[]) arrayList.toArray(new Integer[arrayList.size()])).mapToInt(new ColorScheme$$ExternalSyntheticLambda0()).toArray());
                return;
            }
            vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature service = vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature.getService();
            if (service != null) {
                ((IDisplayPanelFeature.Proxy) service).setDisplayPanelFeatureValue(arrayList, 192);
            }
        } catch (Exception e) {
            KgdLogUtil.e("OplusOSAodManager", "setAodArea exception : " + e.toString());
        }
    }

    public void setAODLightMode(int i) {
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().getDozeScreenState() == 1) {
            KgdLogUtil.w("OplusOSAodManager", "setAODLightMode display is off, return!");
            return;
        }
        try {
            vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature aidlService = KeyguardUtils.Companion.getAidlService();
            if (aidlService != null) {
                aidlService.setDisplayPanelFeatureValue(7, new int[]{i});
                KgdLogUtil.i("OplusOSAodManager", "aidl service set AOD light mode: " + i);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(i));
            vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature service = vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature.getService();
            if (service != null) {
                ((IDisplayPanelFeature.Proxy) service).setDisplayPanelFeatureValue(arrayList, 7);
            }
            KgdLogUtil.i("OplusOSAodManager", "set AOD light mode: " + i);
        } catch (Exception e) {
            KgdLogUtil.i("OplusOSAodManager", "set AOD light mode exception : " + e);
        }
    }

    public void setAodIsShow(boolean z) {
        this.mAodIsShow = z;
    }

    public void setAodNearState(int i) {
        IAodDisplayStateChange iAodDisplayStateChange = this.mAodDisplayStateChange;
        if (iAodDisplayStateChange != null) {
            iAodDisplayStateChange.onNearStateChange(i);
        }
    }

    public void setFakeAodState(int i) {
        if (this.mLastFakeAodState == i) {
            return;
        }
        this.mLastFakeAodState = i;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        try {
            vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature aidlService = KeyguardUtils.Companion.getAidlService();
            if (aidlService != null) {
                aidlService.setDisplayPanelFeatureValue(213, new int[]{i});
                KgdLogUtil.i("OplusOSAodManager", "setFakeAodState aidl: " + i);
            } else {
                vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature service = vendor.oplus.hardware.displaypanelfeature.V1_0.IDisplayPanelFeature.getService();
                if (service != null) {
                    ((IDisplayPanelFeature.Proxy) service).setDisplayPanelFeatureValue(arrayList, 213);
                    KgdLogUtil.i("OplusOSAodManager", "setFakeAodState hidl: " + i);
                }
            }
            KgdLogUtil.i("OplusOSAodManager", "setFakeAodState: " + i);
        } catch (Exception e) {
            this.mLastFakeAodState = 0;
            KgdLogUtil.e("OplusOSAodManager", "setFakeAodState exception : " + e);
        }
    }

    public void setSfPanoramicAodToSF(boolean z) {
        IBinder service;
        if (this.mLastPanoramicAodState == z || (service = ServiceManager.getService("SurfaceFlinger")) == null) {
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
        try {
            try {
                try {
                    parcelObtain.writeBoolean(z);
                    service.transact(23332, parcelObtain, null, 0);
                    this.mLastPanoramicAodState = z;
                    KgdLogUtil.i("OplusOSAodManager", "setSfPanoramicAodToSF: " + z);
                } catch (RemoteException e) {
                    KgdLogUtil.i("OplusOSAodManager", "setSfPanoramicAodToSF remote: " + e.getMessage());
                }
            } catch (Exception e2) {
                KgdLogUtil.i("OplusOSAodManager", "setSfPanoramicAodToSF exception: " + e2.getMessage());
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    public void setSubDisplayFullscreenAodToSF(boolean z) {
        IBinder service;
        if (this.mLastFullscreenState == z || (service = ServiceManager.getService("SurfaceFlinger")) == null) {
            return;
        }
        Trace.traceBegin(8L, "setFullscreenAodToSF:" + z);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("android.ui.ISurfaceComposer");
        try {
            try {
                parcelObtain.writeInt(2);
                parcelObtain.writeBoolean(z);
                service.transact(23331, parcelObtain, null, 0);
                this.mLastFullscreenState = z;
                KgdLogUtil.i("OplusOSAodManager", "setSubDisplayFullscreenAodToSF: " + z);
            } catch (RemoteException e) {
                KgdLogUtil.i("OplusOSAodManager", "setFullscreenAodToSF remote: " + e.getMessage());
            } catch (Exception e2) {
                KgdLogUtil.i("OplusOSAodManager", "setFullscreenAodToSF exception: " + e2.getMessage());
            }
            Trace.traceEnd(8L);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final void updateAodArea(ArrayList arrayList) {
        setAodArea(arrayList);
    }

    public final void updateFingerPrintArea(Context context) {
        Integer[] numArr = this.mAodDefaultFingerprintArea;
        LogUtil.i(LogUtil.TAG_AOD, "OplusOSAodManager", "updateFingerPrintArea: isAodNeedUpdateInFirstTime: " + AodData.getInstance(context).mIsAodNeedUpdateInFirstTime);
        if (AodData.getInstance(context).mIsAodNeedUpdateInFirstTime) {
            return;
        }
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        companion.getKeyguardUtils(context);
        int realScreenWidth = companion.getRealScreenWidth() / 2;
        int realScreenHeight = companion.getRealScreenHeight() - KeyguardFingerprintUtils.INSTANCE.getIconMarginBottom();
        numArr[0] = Integer.valueOf(realScreenWidth - 137);
        numArr[1] = Integer.valueOf(realScreenHeight - 127);
        numArr[2] = Integer.valueOf(((realScreenWidth + 87) - (realScreenWidth - 87)) + AFConstants.DEVICE_BOND_STATE_NONE);
        numArr[3] = Integer.valueOf(((realScreenHeight + 87) - (realScreenHeight - 87)) + 80);
        ArrayList<Integer> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, numArr);
        LogUtil.i(LogUtil.TAG_AOD, "OplusOSAodManager", "updateFingerPrintArea: value is " + arrayList);
        setAodArea(arrayList);
    }
}
