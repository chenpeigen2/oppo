package com.oplus.systemui.aod.zenmode;

import android.content.Context;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.aod.OplusDozeServiceExImpl;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenAodUtils$setZenAodSwitchState$2$1 implements Runnable {
    public /* synthetic */ Context $it;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ZenAodUtils$setZenAodSwitchState$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusDozeServiceEx oplusDozeService = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService();
                OplusDozeServiceExImpl oplusDozeServiceExImpl = oplusDozeService instanceof OplusDozeServiceExImpl ? (OplusDozeServiceExImpl) oplusDozeService : null;
                if (oplusDozeServiceExImpl != null && oplusDozeServiceExImpl.isCurrentInZenAod()) {
                    SmoothTransitionController companion = SmoothTransitionController.Companion.getInstance(this.$it);
                    if (SmoothTransitionController.isScreenON && !SmoothTransitionController.isGoingToSleep && !SmoothTransitionController.isDreaming) {
                        LogUtil.w$default(LogUtil.TAG_AOD, "ZenAodUtils", "setZenAodSwitchState: defer notifyPowerOffUiState while screen is ON", null, 8);
                        break;
                    } else {
                        AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(this.$it);
                        if (!aODDisplayUtil.mSmoothTransitionController.isPanoramicAod()) {
                            if (aODDisplayUtil.mSmoothTransitionController.isWorkShopAod()) {
                                aODDisplayUtil.mPerformAodType = 2;
                                aODDisplayUtil.mAODProcessType = FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT;
                            } else if (aODDisplayUtil.mSmoothTransitionController.isClassicAod()) {
                                aODDisplayUtil.mPerformAodType = 1;
                                aODDisplayUtil.mAODProcessType = 1002;
                            } else {
                                aODDisplayUtil.mPerformAodType = 0;
                                aODDisplayUtil.mAODProcessType = -2;
                            }
                            if (LogUtil.getNormalDebug()) {
                                StringBuilder sb = new StringBuilder("resetTypeOnZenAodChange, mPerformAodType: ");
                                sb.append(aODDisplayUtil.mPerformAodType);
                                sb.append(" mAODProcessType: ");
                                ClipboardOverlayView$$ExternalSyntheticOutline0.m(aODDisplayUtil.mAODProcessType, LogUtil.TAG_AOD, "AODDisplayUtil", sb);
                            }
                            SmoothTransitionController.notifyPowerOffUiStateOfSmoothTransition$default(companion);
                            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onZenAodChange();
                            break;
                        } else {
                            ZenAodUtils.wakeUpDevices(aODDisplayUtil.mContext);
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "resetTypeOnZenAodChange, wake up while it is panoramic aod!");
                                break;
                            }
                        }
                    }
                } else {
                    LogUtil.w$default(LogUtil.TAG_AOD, "ZenAodUtils", "setZenAodSwitchState: defer notifyPowerOffUiState while not in zen aod state!", null, 8);
                    break;
                }
                break;
            default:
                SmoothTransitionController.Companion companion2 = SmoothTransitionController.Companion;
                companion2.getInstance(this.$it).setBackLightFullScreenAOD();
                companion2.getInstance(this.$it).setDisplayStateByCurrentAodStyleType();
                break;
        }
    }
}
