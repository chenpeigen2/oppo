package com.oplus.systemui.keyguard.charginganim;

import android.os.BatteryManager;
import android.os.Handler;
import com.oplus.charge.viewmodel.OplusChargeAnimController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ChargingAnimationImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ChargingAnimationImpl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ ChargingAnimationImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ChargingAnimationImpl chargingAnimationImpl = this.f$0;
                int i = this.f$1;
                BatteryManager batteryManager = (BatteryManager) chargingAnimationImpl.mContext.getSystemService("batterymanager");
                if (batteryManager != null) {
                    int intProperty = batteryManager.getIntProperty(4);
                    Handler mainThreadHandler = chargingAnimationImpl.mContext.getMainThreadHandler();
                    ChargingAnimationImpl$$ExternalSyntheticLambda3 chargingAnimationImpl$$ExternalSyntheticLambda3 = new ChargingAnimationImpl$$ExternalSyntheticLambda3();
                    chargingAnimationImpl$$ExternalSyntheticLambda3.f$0 = chargingAnimationImpl;
                    chargingAnimationImpl$$ExternalSyntheticLambda3.f$1 = intProperty;
                    chargingAnimationImpl$$ExternalSyntheticLambda3.f$2 = i;
                    VarHandle.storeStoreFence();
                    mainThreadHandler.post(chargingAnimationImpl$$ExternalSyntheticLambda3);
                    break;
                }
                break;
            default:
                ChargingAnimationImpl chargingAnimationImpl2 = this.f$0;
                int i2 = this.f$1;
                chargingAnimationImpl2.mStateChanged = true;
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isFoldDevice()) {
                    chargingAnimationImpl2.mIsOpen = DeviceStateController.getInstance().isOpenOrHalfOpen();
                    KgdLogUtil.i("ChargingAnimationImpl", "onStateChanged , isOpen : " + chargingAnimationImpl2.mIsOpen + ", device state : " + i2);
                    OplusChargeAnimController oplusChargeAnimController = chargingAnimationImpl2.mOplusChargeAnimController;
                    if (oplusChargeAnimController != null) {
                        oplusChargeAnimController.updateOpenState(chargingAnimationImpl2.mIsOpen);
                        if (chargingAnimationImpl2.mSupportSubDisplay) {
                            boolean z = chargingAnimationImpl2.mIsOpen;
                            OplusChargeAnimController oplusChargeAnimController2 = chargingAnimationImpl2.mOplusChargeAnimController;
                            if (z) {
                                oplusChargeAnimController2.updateContext(chargingAnimationImpl2.mContext);
                            } else {
                                oplusChargeAnimController2.updateContext(chargingAnimationImpl2.mSubDisplayContext);
                            }
                        }
                    } else {
                        KgdLogUtil.w("ChargingAnimationImpl", "onStateChanged , mOplusChargeAnimController is null, something must be wrong!");
                    }
                }
                chargingAnimationImpl2.mStateChanged = false;
                break;
        }
    }
}
