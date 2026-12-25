package com.oplus.systemui.aod.controller;

import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.CalendarUtils;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.receiver.AodUpdateReceiver;
import com.oplus.systemui.aod.scene.PanoramicAodGestureController;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.sensor.backlight.OplusAODLightController;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.statusbar.phone.ScrimControllerExImp;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanoramicAodController extends BaseAodController implements OplusOSAodManager.IAodDisplayStateChange {
    public static final Companion Companion = new Companion();
    private ValueAnimator runningAppearAnimation;
    private ValueAnimator runningDisAppearAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.controller.PanoramicAodController$startShow$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    PanoramicAodGestureController.Companion.getInstance(((PanoramicAodController) this.this$0).getContext()).unregisterPanoramicAodGestureMonitor();
                    break;
                case 1:
                    PanoramicAodGestureController.Companion.getInstance(((PanoramicAodController) this.this$0).getContext()).registerPanoramicAodGestureMonitor(false);
                    break;
                case 2:
                    PanoramicAodGestureController.Companion.getInstance(((PanoramicAodController) this.this$0).getContext()).unregisterPanoramicAodGestureMonitor();
                    break;
                default:
                    ((PanoramicAodController$$ExternalSyntheticLambda0) this.this$0).invoke();
                    break;
            }
        }
    }

    public PanoramicAodController(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void clearAllComponent() {
        clearAnimation();
        super.clearAllComponent();
    }

    public final void clearAnimation() {
        ValueAnimator valueAnimator = this.runningAppearAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.runningAppearAnimation = null;
        ValueAnimator valueAnimator2 = this.runningDisAppearAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.runningDisAppearAnimator = null;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public long getTimeToAlarm() {
        return CalendarUtils.getNextRtcTime();
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public void handleAodShowingStateChange(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 6) {
                            if (i != 107) {
                                if (i != 13) {
                                    if (i != 14) {
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (!getDreamingStarted()) {
                String tag = getTAG();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->showClock return because not in dreaming!", "SystemUi--Aod");
                    return;
                }
                return;
            }
            if (!getAodData().mAodIsInShow) {
                LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "showClock, showReason: "), null, 8);
                handlePanoramicAodWhenDisplayStateChange(i, true);
                return;
            }
            String tag2 = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag2, "-->showClock return because aod is already displayed", "SystemUi--Aod");
                return;
            }
            return;
        }
        hideClock(i);
    }

    public final void handlePanoramicAodWhenDisplayStateChange(int i, boolean z) {
        if (!getAodDisplayUtil().isPanoramicProcessType()) {
            String tag = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->handlePanoramicAodWhenDisplayStateChange, no need to process when not panoramic aod", "SystemUi--Aod");
                return;
            }
            return;
        }
        String tag2 = getTAG();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag2, LogUtil.SEPARATOR);
            sbM16m.append("handlePanoramicAodWhenDisplayStateChange, isShow = " + z + ", reason = " + i);
            Log.d("SystemUi--Aod", sbM16m.toString());
        }
        int i2 = 1;
        if (z) {
            getAodData().setAodIsInShow(true);
            getAodData().updateCurrentHideTime(true);
            getAodData().updateTodayDisplayTimeForUpload(true);
            AodUpdateManager.getInstance(getContext()).setIsHideBySpecialRule(false);
            SmoothTransitionController.Companion.getInstance(getContext()).updatePanoramicAodUiState(true);
            AODDisplayUtil.getInstance(getContext()).refreshRealPowerBlock(Boolean.FALSE, "panoramic-aod-show");
            startPanoramicAodShowAnim();
            getAodData().showAodClock();
            AodUpdateManager.getInstance(getContext()).setExactTimeForUpdateAlarm(getTimeToAlarm());
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i2);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(anonymousClass2);
            return;
        }
        getAodData().setAodIsInShow(false);
        getAodData().updateCurrentHideTime(false);
        getAodData().updateTodayDisplayTimeForUpload(false);
        AODDisplayUtil.getInstance(getContext()).removeScreenStateVirtualClient(SmoothTransitionController.SMTSCREENTAG);
        SmoothTransitionController.Companion.getInstance(getContext()).updatePanoramicAodUiState(false);
        ValueAnimator valueAnimator = this.runningDisAppearAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator panoramicMaskInAnim = OplusAODMaskAnimController.Companion.getInstance(getContext()).getPanoramicMaskInAnim();
        this.runningDisAppearAnimator = panoramicMaskInAnim;
        if (panoramicMaskInAnim != null) {
            panoramicMaskInAnim.addListener(new PanoramicAodController$startPanoramicAodShowAnim$1$1(this, i2));
            PanoramicAodController$startPanoramicAodHideAnim$1$1$2 panoramicAodController$startPanoramicAodHideAnim$1$1$2 = new PanoramicAodController$startPanoramicAodHideAnim$1$1$2();
            panoramicAodController$startPanoramicAodHideAnim$1$1$2.this$0 = this;
            VarHandle.storeStoreFence();
            panoramicMaskInAnim.addUpdateListener(panoramicAodController$startPanoramicAodHideAnim$1$1$2);
            panoramicMaskInAnim.start();
        } else {
            String tag3 = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag3, "-->startPanoramicAodHideAnim, getPanoramicMaskInAnim null, updatePanoramicAodHideStatus directly", "SystemUi--Aod");
            }
            updatePanoramicAodHideStatus();
        }
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(2);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(anonymousClass22);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void hideClock(int i) {
        if (!getDreamingStarted()) {
            String tag = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->hideClock return because not in dreaming!", "SystemUi--Aod");
                return;
            }
            return;
        }
        if (i == 3) {
            getAodData().setHideFromReset(true);
        }
        if (!getAodData().mAodIsInShow) {
            String tag2 = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag2, "-->hideClock return because aod is not displayed", "SystemUi--Aod");
                return;
            }
            return;
        }
        AodUpdateManager aodUpdateManager = AodUpdateManager.getInstance(getContext());
        PendingIntent pendingIntent = aodUpdateManager.mWakeupIntent;
        if (pendingIntent != null) {
            aodUpdateManager.mAlarmManager.cancel(pendingIntent);
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "hideClock, hideReason: "), null, 8);
        handlePanoramicAodWhenDisplayStateChange(i, false);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final boolean needUpdateClock() {
        if (!getSmoothTransitionController().isSupportPanoramicAllDay) {
            String tag = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->needUpdateClock: not support panoramic all day, can update.", "SystemUi--Aod");
                return true;
            }
        } else {
            if (!super.needUpdateClock()) {
                return false;
            }
            if (!getAodData().mAodOptionsMgr.isCurrentAodSwitchEnable()) {
                String tag2 = getTAG();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag2, "-->needUpdateClock: no need to update aod because aod is closed", "SystemUi--Aod");
                }
                hideClock(105);
                return false;
            }
            if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(getContext())) {
                AodUpdateManager.getInstance(getContext()).setWakeupAlarm();
                hideClock(11);
                getAodSensorManager().unRegisterSensor();
                BaseAodController.AodControllerUpdateReceiver updateReceiver = getUpdateReceiver();
                if (updateReceiver != null) {
                    AodUpdateReceiver.getInstance().removeListener(updateReceiver);
                }
                LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "needUpdateClock: exceed aod time range!, no need to update aodclock", null, 8);
                return false;
            }
            if (!AodUpdateManager.getInstance(getContext()).isDisplayModeAllowUpdateClock()) {
                LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "needUpdateClock: display mode not allow update, no need to update aodclock", null, 8);
                hideClock(12);
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    public final void onDreamingStopped() {
        KeyguardViewMediator keyguardViewMediator;
        super.onDreamingStopped();
        clearAnimation();
        if (getAodData().mAodIsInShow) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp() && getAodDisplayUtil().isPanoramicProcessType() && (keyguardViewMediator = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx().getKeyguardViewMediator()) != null) {
                if (keyguardViewMediator.mDeviceInteractive) {
                    keyguardViewMediator = null;
                }
                if (keyguardViewMediator != null) {
                    AODDisplayUtil.getInstance(getContext()).setPendingWakingUpAnimForNoneLocalHbmDevice(true);
                    LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onDreamingStopped setPendingWakingUpAnimForNoneLocalHbmDevice true", null, 8);
                }
            }
        }
        AodUpdateManager aodUpdateManager = getAodUpdateManager();
        aodUpdateManager.unregisterWakeupBroadcast();
        aodUpdateManager.unregisterHideBroadcast();
        aodUpdateManager.resetAodAlwaysDisplayTime();
        aodUpdateManager.resetAllUpdateCounter();
        aodUpdateManager.setShowClockFromAwake(false);
        aodUpdateManager.setIsHideBySpecialRule(false);
        AodData aodData = getAodData();
        aodData.setHideFromReset(false);
        aodData.setAodIsInShow(false);
        aodData.updateTodayDisplayTimeForUpload(false);
        aodData.mCurrentAodDisplayKey = "aod_duration_none";
        aodData.setCurrentHideTime(0L);
        getAodManager().setCurrentNearState(false);
        BaseAodController.AodControllerUpdateReceiver updateReceiver = getUpdateReceiver();
        if (updateReceiver != null) {
            AodUpdateReceiver.getInstance().removeListener(updateReceiver);
        }
        getAodSensorManager().unregisterHideBroadcast();
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onEnergySavingNotifyHide() {
        if (!getOplusOsAodManager().mAodIsShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide: return for aod is not displayed", null, 8);
            return;
        }
        if (!getAodData().mAodOptionsMgr.isCurrentEnergySavingOpen() && !getAodDisplayUtil().isPanoramicProcessTypeInEnergySaveSituation()) {
            AodFeatureOption.INSTANCE.getClass();
            if (!AodFeatureOption.isVideoModeAodSupport()) {
                LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide: energySaving mode is closed", null, 8);
                return;
            }
        }
        if (getAodDisplayUtil().getKeepAodOn() == 1) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide: keep aod on for test!", null, 8);
        } else {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide", null, 8);
            getDisplayStateChangeHandler().sendEmptyMessage(3);
        }
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onNearStateChange(int i) {
        if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(getContext()) && SmoothTransitionController.Companion.getInstance(getContext()).isSupportPanoramicAllDay) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onNearStateChange: checkInDuration false", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onNearStateChange: state = "), null, 8);
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 6, 1, 4, 107}).contains(Integer.valueOf(i))) {
            getDisplayStateChangeHandler().sendEmptyMessage(i);
        }
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onOrientationUpsideDown(int i) {
        if (getOplusWakeUpController().getProxNear()) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onOrientationUpsideDown: return for proximity sensor is on near state", null, 8);
            return;
        }
        if (!getOplusOsAodManager().mAodIsShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onOrientationUpsideDown: return for aod is not displayed", null, 8);
            return;
        }
        if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(getContext())) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onOrientationUpsideDown: checkInDuration false", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onOrientationUpsideDown: state = "), null, 8);
        if (i == 13 || i == 14) {
            getDisplayStateChangeHandler().sendEmptyMessage(i);
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void onWakingUpAnimationStart() {
        ValueAnimator valueAnimator = this.runningAppearAnimation;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        ValueAnimator valueAnimator2 = this.runningAppearAnimation;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.runningAppearAnimation = null;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void performAodUpdate() {
        AodUpdateManager.getInstance(getContext()).mCurrentDisplayTime += 60000;
        if (!needUpdateClock()) {
            String tag = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->performAodUpdate, return because not need to update!", "SystemUi--Aod");
                return;
            }
            return;
        }
        if (getAodData().mAodIsInShow) {
            String tag2 = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag2, "-->performAodUpdate, update panoramic aod when it is in show", "SystemUi--Aod");
            }
            getAodDisplayUtil().requestScreenState(1, 100, "Panoramic-Aod-Update");
            getAodData().showAodClock();
            AodUpdateManager.getInstance(getContext()).setExactTimeForUpdateAlarm(getTimeToAlarm());
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPanoramicAODUIDeBurnController().performAodUpdate();
        }
    }

    public final void startPanoramicAodShowAnim() {
        ValueAnimator valueAnimator = this.runningAppearAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        getAodDisplayUtil().requestScreenState(3, 2000, "Panoramic-Aod-Show");
        int i = 0;
        ValueAnimator panoramicMaskOutAnim = OplusAODMaskAnimController.Companion.getInstance(getContext()).getPanoramicMaskOutAnim(false);
        this.runningAppearAnimation = panoramicMaskOutAnim;
        if (panoramicMaskOutAnim != null) {
            panoramicMaskOutAnim.addListener(new PanoramicAodController$startPanoramicAodShowAnim$1$1(this, i));
            panoramicMaskOutAnim.setStartDelay(AODDisplayUtil.getInstance(getContext()).getDeviceDisplayState() == 3 ? 0L : 300L);
            panoramicMaskOutAnim.start();
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void startShow(boolean z) {
        DreamHelper.getInstance().mDreamPolicy = this;
        clearAnimation();
        getAodUpdateManager().registerWakeupBroadcast();
        getAodUpdateManager().resetAllUpdateCounter();
        int i = 0;
        getAodUpdateManager().setShowClockFromAwake(false);
        if (!needUpdateClock()) {
            String tag = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->startShow, return because not need to update!", "SystemUi--Aod");
            }
            if (AODDisplayUtil.getInstance(getContext()).reshowDreamWhileDreaming) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                AodThreadUtil.runOnWorkThread(anonymousClass2);
                return;
            }
            return;
        }
        BaseAodController.AodControllerUpdateReceiver updateReceiver = getUpdateReceiver();
        if (updateReceiver != null) {
            AodUpdateReceiver.getInstance().addListener(updateReceiver);
        }
        getAodSensorManager().registerSensor();
        String tag2 = getTAG();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag2, "-->startShow", "SystemUi--Aod");
        }
        getAodData().setAodDelayState(false);
        AodData aodData = getAodData();
        if (aodData.mNeedUpdateAodSetting) {
            aodData.updateAodEnergyData();
            aodData.mNeedUpdateAodSetting = false;
        }
        AodData aodData2 = getAodData();
        aodData2.mCurrentDayTotalHideTime = aodData2.mContext.getSharedPreferences("aod_prevent_burn_settings", 0).getLong("aod_current_day_hide_time", 0L);
        getAodData().updateCurrentAODDisplayKey();
        getAodData().updateCurrentDayDisplayTime();
        getAodData().updateTodayDisplayTimeForUpload(true);
        getOplusOsAodManager().mAodDisplayStateChange = this;
        boolean zIsUpsideDownEnable = isUpsideDownEnable();
        if (zIsUpsideDownEnable) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), KeyguardLogger$$ExternalSyntheticOutline0.m("startShow Build.IS_DEBUGGABLE:", Build.IS_DEBUGGABLE), null, 8);
            AodSensorManager aodSensorManager = getAodSensorManager();
            aodSensorManager.getClass();
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "registerOrientationObserver");
            ObserverDispatcher.getInstance().registerObserver(AodSensorManager.DEVICE_ORIENTATION_URI, aodSensorManager.mOrientationObserver);
        }
        getAodSensorManager().setNeedOrientationListener(zIsUpsideDownEnable);
        if (z) {
            if (SmoothTransitionController.Companion.getInstance(getContext()).getLargeFoldDeviceInPanoramicEnergyState()) {
                LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "startShow, return because large fold devices not in folding state.", null, 8);
                return;
            }
            String tag3 = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag3, "-->startShow, by waking up!", "SystemUi--Aod");
            }
            PanoramicAodGestureController.Companion.getInstance(getContext()).registerPanoramicAodGestureMonitor(false);
            OplusAODMaskAnimController.Companion.getInstance(getContext()).setAodMaskVisibleWhileNotInDuration();
            AODDisplayUtil.getInstance(getContext()).refreshRealPowerBlock(Boolean.FALSE, "panoramic-aod-start-show-by-wake-up");
            startPanoramicAodShowAnim();
        }
        getAodData().setAodIsInShow(true);
        if (getAodDisplayUtil().getDeviceDisplayState() == 3) {
            SmoothTransitionController.Companion.getInstance(getContext()).updatePanoramicAodUiState(true);
        }
        if (!getAodDisplayUtil().isPanoramicOffWhileDreaming()) {
            AODDisplayUtil.getInstance(getContext()).refreshRealPowerBlock(Boolean.FALSE, "panoramic-aod-startshow");
        }
        AODDisplayUtil aodDisplayUtil = getAodDisplayUtil();
        aodDisplayUtil.getClass();
        aodDisplayUtil.requestScreenState(3, Math.max(2000, OplusPanoramicAODLightController.Companion.getBackLightDuration() + 1200), "Panoramic-Aod-Show");
        getAodData().showAodClock();
        getAodUpdateManager().resetAodAlwaysDisplayTime();
        getAodUpdateManager().setExactTimeForUpdateAlarm(getTimeToAlarm());
        if ((SmoothTransitionController.Companion.getInstance(getContext()).isSupportPanoramicAllDay && getAodData().mAodOptionsMgr.isCurrentEnergySavingOpen()) || AODDisplayUtil.getInstance(getContext()).isPanoramicProcessTypeInEnergySaveSituation()) {
            AodUpdateManager.getInstance(getContext()).setHideAlarm();
        }
        PanoramicAodGestureController.Companion companion = PanoramicAodGestureController.Companion;
        if (companion.getBlurGone().get()) {
            return;
        }
        Object dependency = DependencyEx.sDependency.getDependency(ScrimControllerEx.class);
        ScrimControllerExImp scrimControllerExImp = dependency instanceof ScrimControllerExImp ? (ScrimControllerExImp) dependency : null;
        if (scrimControllerExImp != null) {
            scrimControllerExImp.shouldShowBehindScrim("showBehindScrimDelay");
        }
        companion.setBlurGone(true);
    }

    public final void updatePanoramicAodHideStatus() {
        OplusAODLightController oplusAODLightController = getAodSensorManager().mAodLightController;
        if (oplusAODLightController != null) {
            oplusAODLightController.cancelBrightnessAnimation();
        }
        getAodDisplayUtil().removeScreenStateVirtualClient("AOD-mask-trigger-in-anim");
        if (!getAodData().mAodIsInShow) {
            String tag = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->startPanoramicAodHideAnim, request OFF state for aod hiding", "SystemUi--Aod");
            }
            getAodDisplayUtil().requestScreenState(1, 100, "Panoramic-Aod-Show");
        }
        this.runningDisAppearAnimator = null;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void updateRootBgColor() {
        PanoramicAodController$$ExternalSyntheticLambda0 panoramicAodController$$ExternalSyntheticLambda0 = new PanoramicAodController$$ExternalSyntheticLambda0();
        panoramicAodController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            panoramicAodController$$ExternalSyntheticLambda0.invoke();
            return;
        }
        Handler displayStateChangeHandler = getDisplayStateChangeHandler();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(3);
        anonymousClass2.this$0 = panoramicAodController$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        displayStateChangeHandler.post(anonymousClass2);
    }
}
