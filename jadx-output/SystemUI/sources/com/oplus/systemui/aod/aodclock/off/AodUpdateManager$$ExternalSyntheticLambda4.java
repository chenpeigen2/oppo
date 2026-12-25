package com.oplus.systemui.aod.aodclock.off;

import android.content.Context;
import android.content.Intent;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodUpdateManager$$ExternalSyntheticLambda4 implements IReceiverListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodUpdateManager f$0;

    public /* synthetic */ AodUpdateManager$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        OplusOSAodManager.IAodDisplayStateChange iAodDisplayStateChange;
        OplusOSAodManager.IAodDisplayStateChange iAodDisplayStateChange2;
        int i = this.$r8$classId;
        boolean z = true;
        AodUpdateManager aodUpdateManager = this.f$0;
        switch (i) {
            case 0:
                LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", "mWakeUpReceiver : wake Aod up");
                AODDisplayUtil.getInstance(aodUpdateManager.mContext).acquireWakeLockInWorkThread(6, 500L);
                aodUpdateManager.setShowClockFromAwake(true);
                OplusDozeServiceEx oplusDozeService = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService();
                if (oplusDozeService != null) {
                    oplusDozeService.startShow(true);
                    break;
                }
                break;
            default:
                if (!aodUpdateManager.mAodData.mAodIsInShow) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "mHideAodReceiver, aod is not showing, return!");
                        break;
                    }
                } else {
                    aodUpdateManager.mAodPreventUpdateCount.addAndGet(aodUpdateManager.mAodData.getEnergySavingIntervalTimes());
                    aodUpdateManager.mTotalUpdateCount.addAndGet(aodUpdateManager.mAodData.getEnergySavingIntervalTimes());
                    int totalUpdateCount = aodUpdateManager.getTotalUpdateCount();
                    AodData aodData = aodUpdateManager.mAodData;
                    boolean z2 = totalUpdateCount >= aodData.getMaxUpdateTimes() && aodData.getCurrentHideTime() < aodData.getMinimumHideTime();
                    StringBuilder sb = new StringBuilder("onReceived mHideAodReceiver,hasUserTrigger:");
                    PromptIconState$$ExternalSyntheticOutline0.m(totalUpdateCount, ", totalUpdateCount:", ", getEnergySavingIntervalTimes:", sb, aodUpdateManager.mAodData.mIsTriggerByUser);
                    sb.append(aodUpdateManager.mAodData.getEnergySavingIntervalTimes());
                    sb.append(", isEnoughForceHideCondition ");
                    sb.append(z2);
                    LogUtil.i(LogUtil.TAG_AOD, "AodUpdateManager", sb.toString());
                    if (!AodData.getInstance(aodUpdateManager.mContext).mAodOptionsMgr.isCurrentEnergySavingOpen() && !AODDisplayUtil.getInstance(aodUpdateManager.mContext).isPanoramicProcessTypeInEnergySaveSituation()) {
                        AodFeatureOption.INSTANCE.getClass();
                        if (!AodFeatureOption.isVideoModeAodSupport()) {
                            z = false;
                        }
                    }
                    AodFeatureOption.INSTANCE.getClass();
                    boolean zIsLcdScreenAodModeSupport = AodFeatureOption.isLcdScreenAodModeSupport();
                    AodData aodData2 = aodUpdateManager.mAodData;
                    if (zIsLcdScreenAodModeSupport) {
                        if ((!aodData2.mIsTriggerByUser || z2 || z) && (iAodDisplayStateChange2 = OplusOSAodManager.getInstance().mAodDisplayStateChange) != null) {
                            iAodDisplayStateChange2.onEnergySavingNotifyHide();
                        }
                        if (z) {
                            AodData.getInstance(aodUpdateManager.mContext).setUserTrigger(false);
                        }
                    } else if ((!aodData2.mIsTriggerByUser || z2) && (iAodDisplayStateChange = OplusOSAodManager.getInstance().mAodDisplayStateChange) != null) {
                        iAodDisplayStateChange.onEnergySavingNotifyHide();
                    }
                    if (z) {
                        aodUpdateManager.mAodPreventUpdateCount.set(0);
                    }
                    if (AODDisplayUtil.getInstance(aodUpdateManager.mContext).getDeviceDisplayState() == 2 && AODDisplayUtil.getInstance(aodUpdateManager.mContext).isDreaming()) {
                        if (!((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx().getKeyguardViewMediator().mDeviceInteractive || ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).getLastWakeReason() != 98) {
                            LogUtil.w(LogUtil.TAG_AOD, "AodUpdateManager", "currentDisplayState abnormal while receive HideAodRecever");
                            AODDisplayUtil.getInstance(aodUpdateManager.mContext).updateDisplayStateWithoutAodClientPolicy("mHideAodReceiver");
                            break;
                        }
                    }
                }
                break;
        }
    }
}
