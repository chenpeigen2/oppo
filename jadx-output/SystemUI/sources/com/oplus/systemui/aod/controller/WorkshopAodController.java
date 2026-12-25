package com.oplus.systemui.aod.controller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.display.SmoothTransitionController$updateCurrentAODType$2$1;
import com.oplus.systemui.aod.receiver.AodUpdateReceiver;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.aod.mediapanel.AodMediaViewStateController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WorkshopAodController extends BaseAodClockLayoutController implements AodMediaViewStateController.AodMediaViewStateListener {
    public WorkshopAodController(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final boolean needUpdateClock() {
        if (super.needUpdateClock()) {
            if (!getAodData().mAodOptionsMgr.isCurrentAodSwitchEnable()) {
                String tag = getTAG();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->needUpdateClock: no need to update aodbecause aod is closed", "SystemUi--Aod");
                }
                AodClockLayout aodClockLayout = getAodClockLayout();
                if (aodClockLayout != null) {
                    aodClockLayout.hideClock(105);
                    return false;
                }
            } else {
                if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(getContext())) {
                    AodUpdateManager.getInstance(getContext()).setWakeupAlarm();
                    AodClockLayout aodClockLayout2 = getAodClockLayout();
                    if (aodClockLayout2 != null) {
                        aodClockLayout2.hideClock(11);
                    }
                    AodClockLayout aodClockLayout3 = getAodClockLayout();
                    if (aodClockLayout3 != null) {
                        aodClockLayout3.mFirstShowFromSleep = true;
                    }
                    AodSensorManager.getInstance(getContext()).unRegisterSensor();
                    BaseAodController.AodControllerUpdateReceiver updateReceiver = getUpdateReceiver();
                    if (updateReceiver != null) {
                        AodUpdateReceiver.getInstance().removeListener(updateReceiver);
                    }
                    LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "needUpdateClock: exceed aod time range!, no need to update aodclock", null, 8);
                    return false;
                }
                if (AodUpdateManager.getInstance(getContext()).isDisplayModeAllowUpdateClock()) {
                    return true;
                }
                LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "needUpdateClock: display mode not allow update, no need to update aodclock", null, 8);
                AodClockLayout aodClockLayout4 = getAodClockLayout();
                if (aodClockLayout4 != null) {
                    aodClockLayout4.hideClock(12);
                }
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodClockLayoutController, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    public final void onStateChanged(final int i) {
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "AodMediaViewStateListener onStateChanged:"), null, 8);
        synchronized (this) {
            if (SmoothTransitionController.Companion.getInstance(getContext()).isWorkShopAod()) {
                updateRootBgColor(true, new AnimatorListenerAdapter() { // from class: com.oplus.systemui.aod.controller.WorkshopAodController$onStateChanged$1$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (i == 1) {
                            SmoothTransitionController companion = SmoothTransitionController.Companion.getInstance(this.getContext());
                            if (companion.isWorkShopAod()) {
                                KeyguardThreadUtil.Companion companion2 = KeyguardThreadUtil.Companion;
                                SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(5);
                                smoothTransitionController$updateCurrentAODType$2$1.this$0 = companion;
                                VarHandle.storeStoreFence();
                                companion2.postOnMainThreadImmediately(smoothTransitionController$updateCurrentAODType$2$1);
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final boolean shouldBlockAodStartShow() {
        SmoothTransitionController.Companion.getClass();
        if (SmoothTransitionController.isGoingToSleep || ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().getFpFailedAttempts() != 4) {
            return super.shouldBlockAodStartShow();
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "shouldBlockAodStartShow: is scree on and finger failed time is four, no need show aod", null, 8);
        return true;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void shouldHideRootLayoutOrNot(boolean z) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding()) {
            BaseRootLayout rootLayout = getRootLayout();
            if (rootLayout != null) {
                rootLayout.hideAllViewOrNot(z);
            } else {
                LogUtil.e$default(LogUtil.TAG_AOD, getTAG(), "shouldHideRootLayoutOrNot rootLayout is null", null, 8);
            }
        }
    }
}
