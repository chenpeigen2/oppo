package com.oplus.systemui.aod.display;

import com.android.systemui.DependencyEx;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.util.JankUtils;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class AODDisplayUtil$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AODDisplayUtil f$0;

    public /* synthetic */ AODDisplayUtil$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AODDisplayUtil aODDisplayUtil = this.f$0;
        switch (i) {
            case 0:
                try {
                    aODDisplayUtil.isDeviceUpgrading();
                    break;
                } catch (RuntimeException e) {
                    LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "preloadDeviceUpgradingState failed: " + e);
                    return;
                }
            case 1:
                aODDisplayUtil.mOplusAODMaskAnimController.resumeAodMaskAnim();
                break;
            case 2:
                OplusAODMaskAnimController oplusAODMaskAnimController = aODDisplayUtil.mOplusAODMaskAnimController;
                oplusAODMaskAnimController.getClass();
                OplusAODMaskAnimController.stopAodMaskAnim$default(oplusAODMaskAnimController, 3);
                break;
            case 3:
                aODDisplayUtil.mOplusAODMaskAnimController.resumeAodMaskAnim();
                break;
            case 4:
                Runnable runnable = aODDisplayUtil.mEnableDozeWithOffRunnable;
                if (runnable != null) {
                    runnable.run();
                    aODDisplayUtil.mEnableDozeWithOffRunnable = null;
                    break;
                }
                break;
            case 5:
                aODDisplayUtil.mOplusAODMaskAnimController.prepareAodMaskAnim(0, aODDisplayUtil.mIAodMaskAnimatorListener, 5);
                aODDisplayUtil.startOffForAODAnim();
                break;
            case 6:
                aODDisplayUtil.mHasReleasedKgdGoSleepUXResource = false;
                break;
            case 7:
                AodSensorManager aodSensorManager = AodSensorManager.getInstance(aODDisplayUtil.mContext);
                if (aodSensorManager.mAodLightController == null) {
                    aodSensorManager.mAodLightController = new OplusPanoramicAODLightController(aodSensorManager.mContext);
                }
                aodSensorManager.mAodLightController.registerLightSensor("AodSensorManager");
                break;
            case 8:
                aODDisplayUtil.mOplusAODMaskAnimController.prepareAodMaskAnim(1, aODDisplayUtil.mIAodMaskAnimatorListener);
                aODDisplayUtil.readyToDimmingAnim();
                break;
            case 9:
                aODDisplayUtil.mOplusAODMaskAnimController.prepareAodMaskAnim(2, null);
                break;
            case 10:
                aODDisplayUtil.mOplusAODMaskAnimController.prepareAodMaskAnim(3, aODDisplayUtil.mNoneLocalHBMPanoramicAodMaskAnimatorListener);
                aODDisplayUtil.readyToDimmingAnim();
                break;
            case 11:
                aODDisplayUtil.mOplusAODMaskAnimController.prepareAodMaskAnim(0, aODDisplayUtil.mIAodMaskAnimatorListener);
                break;
            case 12:
                aODDisplayUtil.mOplusAODMaskAnimController.prepareAodMaskAnim(0, aODDisplayUtil.mIAodMaskAnimatorListener);
                break;
            case 13:
                OplusAODMaskAnimController oplusAODMaskAnimController2 = aODDisplayUtil.mOplusAODMaskAnimController;
                oplusAODMaskAnimController2.getClass();
                OplusAODMaskAnimController.stopAodMaskAnim$default(oplusAODMaskAnimController2, 2);
                break;
            case 14:
                AODDisplayUtil.m10148$r8$lambda$rYrHIFp533MbN6_1fSjSddWnTo(aODDisplayUtil);
                break;
            case 15:
                JankUtils.gfxSceneEnd(aODDisplayUtil.mContext, 42);
                ((PanelAnimationEx) DependencyEx.sDependency.getDependency(PanelAnimationEx.class)).pullDownNotificationPanelAnimatorEnd();
                break;
            case 16:
                if (aODDisplayUtil.isDreaming()) {
                    if (!aODDisplayUtil.isLargeScreenInCall()) {
                        aODDisplayUtil.mOplusAODMaskAnimController.prepareAodMaskAnim(0, aODDisplayUtil.mIAodMaskAnimatorListener);
                        aODDisplayUtil.startOffForAODAnim();
                        break;
                    } else {
                        aODDisplayUtil.updateDisplayStateWithoutAodClientPolicy("reshowWhileDreaming#isLargeScreenInCall");
                        break;
                    }
                }
                break;
            case 17:
                AODDisplayUtil.m10147$r8$lambda$YZgoMb7AW2ZC6bDQqUaKp0ESNk(aODDisplayUtil);
                break;
            case 18:
                OplusAODMaskAnimController oplusAODMaskAnimController3 = aODDisplayUtil.mOplusAODMaskAnimController;
                oplusAODMaskAnimController3.getClass();
                OplusAODMaskAnimController.stopAodMaskAnim$default(oplusAODMaskAnimController3, 3);
                break;
            case 19:
                aODDisplayUtil.mOplusAODMaskAnimController.resumeAodMaskAnim();
                break;
            case 20:
                aODDisplayUtil.mOplusAODMaskAnimController.maskForDeviceStateChange();
                break;
            case 21:
                AODDisplayUtil.m10146$r8$lambda$vvGJmc46eONliq1r66pAz_obs(aODDisplayUtil);
                break;
            case 22:
                aODDisplayUtil.mOplusAODMaskAnimController.prepareAodMaskAnim(0, aODDisplayUtil.mIAodMaskAnimatorListener);
                aODDisplayUtil.startOffForAODAnim();
                break;
            case 23:
                aODDisplayUtil.startOffForAODAnim();
                break;
            case 24:
                aODDisplayUtil.startOffForAODAnim();
                break;
            case 25:
                aODDisplayUtil.startOffForAODAnim();
                break;
            case 26:
                aODDisplayUtil.startOffForAODAnim();
                break;
            default:
                aODDisplayUtil.hideAodBlackView("onFinishedWakingUp");
                break;
        }
    }
}
