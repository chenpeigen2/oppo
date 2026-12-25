package com.oplus.systemui.aod.controller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemProperties;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.aod.OplusPanoramicAODUIDeBurnInControllerEx;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PanoramicAODUIDeBurnInControllerImpl extends OplusPanoramicAODUIDeBurnInControllerEx {
    private static final String TAG = "PanoramicAODUIDeBurnInControllerImpl";
    private final Lazy centralSurfaces;
    private ClockSize clockSize;
    private final Context context;
    public float currentPanoramicElementY = -1.0f;
    private SmoothTransitionController.SmoothTransitionUiState currentUiState;
    public float deepSceneContainerTranslationY;
    public float deepSceneContainerTranslationYBase;
    public int index;
    private final Lazy keyguardStyleClockControllerImpl;
    private SmoothTransitionController.SmoothTransitionUiState lastUIState;
    public boolean needUpdatePositionNextTime;
    private SharedNotificationContainer notificationContainer;
    public float notificationScrollLayoutTranslationY;
    private final Lazy oneShotAnimStateLazy;
    private CustomOplusKeyguardStyleClock oplusKeyguardStyleClockLayout;
    public float styleClockTranslationY;
    private ValueAnimator valueAnimator;
    public static final Companion Companion = new Companion();
    public static final boolean debugDeBurnInInterpolator = SystemProperties.getBoolean("persist.debug.deburnin.interpolator", false);
    private static final List<Integer> positionValueList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 10, 20, 30, 40, 30, 20, 10, 0, -10, -20, -30, -40, -30, -20, -10});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PanoramicAODUIDeBurnInControllerImpl(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3) {
        this.context = context;
        this.centralSurfaces = lazy;
        this.keyguardStyleClockControllerImpl = lazy2;
        this.oneShotAnimStateLazy = lazy3;
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState = SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE;
        this.lastUIState = smoothTransitionUiState;
        this.currentUiState = smoothTransitionUiState;
        this.needUpdatePositionNextTime = true;
        this.clockSize = ClockSize.LARGE;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "PanoramicAODUIDeBurnInControllerImpl-->init");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Float getDeepSceneTranslationY() {
        return ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).getDeepSceneViewContainerTranslationY();
    }

    private final int getNextPositionOffset() {
        int i = this.index;
        List<Integer> list = positionValueList;
        if (i >= list.size() || this.index < 0) {
            this.index = 0;
        }
        int iIntValue = list.get(this.index).intValue();
        int i2 = this.index + 1;
        this.index = i2;
        if (i2 >= list.size()) {
            this.index = 0;
        }
        return iIntValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDeepSceneTranslationY(float f) {
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardStyleForegroundTranslationY(f);
    }

    public final void doUIStateChangeUIDeBurnInAnim(final SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState) {
        int iIntValue;
        TimeInterpolator panoramicScaleSpringInterpolator;
        float translationY;
        final float nextPositionOffset;
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState2 = this.currentUiState;
        this.lastUIState = smoothTransitionUiState2;
        this.currentUiState = smoothTransitionUiState;
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "doUIStateChangeUIDeBurnInAnim, stateChanged:" + smoothTransitionUiState2 + " --> " + smoothTransitionUiState, null, 8);
        if (shouldDoPanoramicAodUIDeBurnIn()) {
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState3 = this.lastUIState;
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState4 = SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE;
            if (smoothTransitionUiState3 == smoothTransitionUiState4) {
                LogUtil.w$default(LogUtil.TAG_AOD, TAG, "initial state change ignore", null, 8);
                return;
            }
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState5 = this.currentUiState;
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState6 = SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD;
            if (smoothTransitionUiState5 == smoothTransitionUiState6) {
                CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = this.oplusKeyguardStyleClockLayout;
                translationY = customOplusKeyguardStyleClock != null ? customOplusKeyguardStyleClock.getTranslationY() : 0.0f;
                nextPositionOffset = this.styleClockTranslationY + getNextPositionOffset();
                SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState7 = this.lastUIState;
                iIntValue = (smoothTransitionUiState7 == SmoothTransitionController.SmoothTransitionUiState.UNLOCK || smoothTransitionUiState7 == smoothTransitionUiState4 || smoothTransitionUiState7 == SmoothTransitionController.SmoothTransitionUiState.AOD_OFF) ? 0 : OplusKgdAnimParams.PanelPanoramic.INSTANCE.getLOCKSCREEN_TO_PANORAMIC_AOD_DURATION().get().intValue();
                panoramicScaleSpringInterpolator = OplusPanelKeyguardAnimControllerImpl.Companion.getPanoramicScaleSpringInterpolator(false);
                AodData.getInstance(this.context).getClass();
                this.needUpdatePositionNextTime = AodData.needUpdateNextTime();
            } else {
                if (smoothTransitionUiState3 != smoothTransitionUiState6 || (smoothTransitionUiState5 != SmoothTransitionController.SmoothTransitionUiState.KEYGUARD && smoothTransitionUiState5 != SmoothTransitionController.SmoothTransitionUiState.UNLOCK && smoothTransitionUiState5 != SmoothTransitionController.SmoothTransitionUiState.OCCLUDED)) {
                    if (smoothTransitionUiState3 != SmoothTransitionController.SmoothTransitionUiState.KEYGUARD || smoothTransitionUiState5 != SmoothTransitionController.SmoothTransitionUiState.UNLOCK) {
                        LogUtil.w$default(LogUtil.TAG_AOD, TAG, "doUIStateChangeUIDeBurnInAnim, no need do anim, state=" + smoothTransitionUiState + ", lastState=" + smoothTransitionUiState3, null, 8);
                        return;
                    }
                    if (this.deepSceneContainerTranslationY == 0.0f) {
                        return;
                    }
                    LogUtil.w$default(LogUtil.TAG_AOD, TAG, "doUIStateChangeUIDeBurnInAnim, wrong position, reset", null, 8);
                    CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock2 = this.oplusKeyguardStyleClockLayout;
                    if (customOplusKeyguardStyleClock2 != null) {
                        customOplusKeyguardStyleClock2.setTranslationY(0.0f);
                    }
                    SharedNotificationContainer sharedNotificationContainer = this.notificationContainer;
                    if (sharedNotificationContainer != null) {
                        sharedNotificationContainer.setTranslationY(0.0f);
                    }
                    setDeepSceneTranslationY(0.0f);
                    this.currentPanoramicElementY = 0.0f;
                    notifyLiveClockMirrorRedraw();
                    return;
                }
                CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock3 = this.oplusKeyguardStyleClockLayout;
                float translationY2 = customOplusKeyguardStyleClock3 != null ? customOplusKeyguardStyleClock3.getTranslationY() : this.currentPanoramicElementY;
                iIntValue = OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_AOD_TO_LOCKSCREEN_DURATION().get().intValue();
                panoramicScaleSpringInterpolator = OplusPanelKeyguardAnimControllerImpl.Companion.getPanoramicScaleSpringInterpolator(true);
                translationY = translationY2;
                nextPositionOffset = 0.0f;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                float f = this.currentPanoramicElementY;
                int i = this.index;
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("doUIStateChangeUIDeBurnInAnim, startTransitionY=", translationY, ", endTransitionY=", nextPositionOffset, ", duration=");
                IconProvider$$ExternalSyntheticOutline0.m(f, iIntValue, ", currentPanoramicElementY=", ", moveCount=", sbM);
                MobileInputLogger$$ExternalSyntheticOutline0.m(i, "PanoramicAODUIDeBurnInControllerImpl-->", "SystemUi--Aod", sbM);
            }
            ValueAnimator valueAnimator = this.valueAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(iIntValue);
            if (smoothTransitionUiState != SmoothTransitionController.SmoothTransitionUiState.UNLOCK || ((OneShotAnimState) this.oneShotAnimStateLazy.get()).getOneShotState() != OneShotState.IDLE || debugDeBurnInInterpolator) {
                valueAnimatorOfFloat.setInterpolator(panoramicScaleSpringInterpolator);
            }
            PanoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$1 panoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$1 = new PanoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$1();
            panoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$1.$startTranslationY = translationY;
            panoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$1.$endTranslationY = nextPositionOffset;
            panoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(panoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.aod.controller.PanoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState8 = smoothTransitionUiState;
                    SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState9 = SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD;
                    PanoramicAODUIDeBurnInControllerImpl panoramicAODUIDeBurnInControllerImpl = this;
                    if (smoothTransitionUiState8 == smoothTransitionUiState9) {
                        float f2 = nextPositionOffset;
                        panoramicAODUIDeBurnInControllerImpl.currentPanoramicElementY = f2;
                        ((KeyguardStyleClockControllerImpl) panoramicAODUIDeBurnInControllerImpl.keyguardStyleClockControllerImpl.get()).notifyPanoramicUiDeBurnInTranslationY(f2);
                    } else {
                        panoramicAODUIDeBurnInControllerImpl.setDeepSceneTranslationY(0.0f);
                        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock4 = this.oplusKeyguardStyleClockLayout;
                        if (customOplusKeyguardStyleClock4 != null) {
                            customOplusKeyguardStyleClock4.setTranslationY(0.0f);
                        }
                        SharedNotificationContainer sharedNotificationContainer2 = this.notificationContainer;
                        if (sharedNotificationContainer2 != null) {
                            sharedNotificationContainer2.setTranslationY(0.0f);
                        }
                        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).notifyPanoramicUiDeBurnInTranslationY(0.0f);
                        this.notifyLiveClockMirrorRedraw();
                    }
                    PanoramicAODUIDeBurnInControllerImpl panoramicAODUIDeBurnInControllerImpl2 = this;
                    float f3 = panoramicAODUIDeBurnInControllerImpl2.currentPanoramicElementY;
                    Float deepSceneTranslationY = panoramicAODUIDeBurnInControllerImpl2.getDeepSceneTranslationY();
                    CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock5 = this.oplusKeyguardStyleClockLayout;
                    Float fValueOf = customOplusKeyguardStyleClock5 != null ? Float.valueOf(customOplusKeyguardStyleClock5.getTranslationY()) : null;
                    SharedNotificationContainer sharedNotificationContainer3 = this.notificationContainer;
                    LogUtil.i$default(LogUtil.TAG_AOD, "PanoramicAODUIDeBurnInControllerImpl", "doPanoramicUIDeBurnInTranslationAnim end:currentPanoramicElementY:" + f3 + ", deepSceneViewContainerY:" + deepSceneTranslationY + ", oplusKeyguardStyleClockLayoutY:" + fValueOf + ",notificationContainerY:" + (sharedNotificationContainer3 != null ? Float.valueOf(sharedNotificationContainer3.getTranslationY()) : null), null, 8);
                }
            });
            valueAnimatorOfFloat.start();
            this.valueAnimator = valueAnimatorOfFloat;
        }
    }

    public final ClockSize getClockSize() {
        return this.clockSize;
    }

    @Override // com.android.systemui.aod.OplusPanoramicAODUIDeBurnInControllerEx
    public float getCurrentStyleClockDeBurnInTranslationY() {
        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = this.oplusKeyguardStyleClockLayout;
        if (customOplusKeyguardStyleClock != null) {
            return customOplusKeyguardStyleClock.getTranslationY();
        }
        float f = this.currentPanoramicElementY;
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    public final void initUIForUIDeBurnIn() {
        NotificationShadeWindowView notificationShadeWindowView = ((CentralSurfaces) this.centralSurfaces.get()).getNotificationShadeWindowView();
        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = (CustomOplusKeyguardStyleClock) notificationShadeWindowView.findViewById(R.id.keyguard_style_clock);
        this.oplusKeyguardStyleClockLayout = customOplusKeyguardStyleClock;
        float translationY = customOplusKeyguardStyleClock != null ? customOplusKeyguardStyleClock.getTranslationY() : 0.0f;
        this.styleClockTranslationY = translationY;
        this.currentPanoramicElementY = translationY;
        SharedNotificationContainer sharedNotificationContainer = (SharedNotificationContainer) notificationShadeWindowView.findViewById(R.id.shared_notification_container);
        this.notificationContainer = sharedNotificationContainer;
        this.notificationScrollLayoutTranslationY = sharedNotificationContainer != null ? sharedNotificationContainer.getTranslationY() : 0.0f;
        Float deepSceneViewContainerTranslationY = ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).getDeepSceneViewContainerTranslationY();
        float fFloatValue = deepSceneViewContainerTranslationY != null ? deepSceneViewContainerTranslationY.floatValue() : 0.0f;
        this.deepSceneContainerTranslationY = fFloatValue;
        this.deepSceneContainerTranslationYBase = fFloatValue;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            float f = this.styleClockTranslationY;
            float f2 = this.notificationScrollLayoutTranslationY;
            float f3 = this.deepSceneContainerTranslationY;
            CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock2 = this.oplusKeyguardStyleClockLayout;
            SharedNotificationContainer sharedNotificationContainer2 = this.notificationContainer;
            Float deepSceneTranslationY = getDeepSceneTranslationY();
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("initUIForUIDeBurnIn, styleClockY:", f, ", notificationY:", f2, ", deepSceneViewContainerY:");
            sbM.append(f3);
            sbM.append(", styleClock:");
            sbM.append(customOplusKeyguardStyleClock2);
            sbM.append(", notification:");
            sbM.append(sharedNotificationContainer2);
            sbM.append(", deepSceneViewContainerY:");
            sbM.append(deepSceneTranslationY);
            Log.d("SystemUi--Aod", "PanoramicAODUIDeBurnInControllerImpl-->".concat(sbM.toString()));
        }
    }

    public final void notifyLiveClockMirrorRedraw() {
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).requestLiveClockMirrorRedraw();
    }

    @Override // com.android.systemui.aod.OplusPanoramicAODUIDeBurnInControllerEx
    public final void onSmoothTransitionUIStateChanged(int i) {
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState = SmoothTransitionController.SmoothTransitionUiState.UNLOCK;
        if (i == 1) {
            doUIStateChangeUIDeBurnInAnim(smoothTransitionUiState);
            return;
        }
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState2 = SmoothTransitionController.SmoothTransitionUiState.KEYGUARD;
        if (i == 2) {
            doUIStateChangeUIDeBurnInAnim(smoothTransitionUiState2);
            return;
        }
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState3 = SmoothTransitionController.SmoothTransitionUiState.OCCLUDED;
        if (i == 7) {
            doUIStateChangeUIDeBurnInAnim(smoothTransitionUiState3);
            return;
        }
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState4 = SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD;
        if (i == 5) {
            doUIStateChangeUIDeBurnInAnim(smoothTransitionUiState4);
            return;
        }
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState5 = SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE;
        if (i == 0) {
            doUIStateChangeUIDeBurnInAnim(smoothTransitionUiState5);
            return;
        }
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState6 = SmoothTransitionController.SmoothTransitionUiState.AOD_OFF;
        if (i == 6) {
            doUIStateChangeUIDeBurnInAnim(smoothTransitionUiState6);
            return;
        }
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState7 = SmoothTransitionController.SmoothTransitionUiState.NORMAL_AOD;
        if (i == 4) {
            doUIStateChangeUIDeBurnInAnim(smoothTransitionUiState7);
            return;
        }
        SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState8 = SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD;
        if (i == 3) {
            doUIStateChangeUIDeBurnInAnim(smoothTransitionUiState8);
        } else {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onSmoothTransitionUIStateChanged not support state="), null, 8);
        }
    }

    @Override // com.android.systemui.aod.OplusPanoramicAODUIDeBurnInControllerEx
    public final void performAodUpdate() {
        if (shouldDoPanoramicAodUIDeBurnIn() && AodData.getInstance(this.context).mAodIsInShow) {
            if (!this.needUpdatePositionNextTime) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("performAodUpdate, no need update:", "PanoramicAODUIDeBurnInControllerImpl-->", "SystemUi--Aod", this.needUpdatePositionNextTime);
                }
                this.needUpdatePositionNextTime = true;
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "PanoramicAODUIDeBurnInControllerImpl-->performAodUpdate");
            }
            float nextPositionOffset = this.styleClockTranslationY + getNextPositionOffset();
            CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = this.oplusKeyguardStyleClockLayout;
            if (customOplusKeyguardStyleClock != null) {
                customOplusKeyguardStyleClock.setTranslationY(nextPositionOffset);
            }
            SharedNotificationContainer sharedNotificationContainer = this.notificationContainer;
            if (sharedNotificationContainer != null) {
                sharedNotificationContainer.setTranslationY(nextPositionOffset);
            }
            this.currentPanoramicElementY = nextPositionOffset;
            notifyLiveClockMirrorRedraw();
            float f = (-1.0f) * nextPositionOffset;
            setDeepSceneTranslationY(f);
            this.deepSceneContainerTranslationY = f;
            float f2 = this.currentPanoramicElementY;
            float f3 = this.styleClockTranslationY;
            float f4 = this.notificationScrollLayoutTranslationY;
            Float deepSceneTranslationY = getDeepSceneTranslationY();
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("performAodUpdate, current:", f2, ", styleClockY:", f3, ", notificationY:");
            sbM.append(f4);
            sbM.append(", deepSceneY:");
            sbM.append(deepSceneTranslationY);
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, sbM.toString(), null, 8);
        }
    }

    public final void setClockSize(ClockSize clockSize) {
        this.clockSize = clockSize;
    }

    public final boolean shouldDoPanoramicAodUIDeBurnIn() {
        if (this.clockSize != ClockSize.IMMERSED) {
            SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
            if (companion.getInstance(this.context).getEnableAnimForPanoramicDeBurnIn()) {
                return companion.getInstance(this.context).isSupportPanoramicAllDay && (AodData.getInstance(this.context).mAodOptionsMgr.isCurrentAodEnableImmediateOpen() || (AodData.getInstance(this.context).mAodOptionsMgr.isCurrentAodEnableTimeOpen() && CommonUtils.checkInDuration(this.context))) && !companion.getInstance(this.context).getLargeFoldDeviceInPanoramicEnergyState();
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "PanoramicAODUIDeBurnInControllerImpl-->performAodUpdate, disable anim by enableAnimForPanoramicDeBurnIn");
            }
            return false;
        }
        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = this.oplusKeyguardStyleClockLayout;
        if (customOplusKeyguardStyleClock != null) {
            customOplusKeyguardStyleClock.setTranslationY(this.styleClockTranslationY);
        }
        SharedNotificationContainer sharedNotificationContainer = this.notificationContainer;
        if (sharedNotificationContainer != null) {
            sharedNotificationContainer.setTranslationY(this.notificationScrollLayoutTranslationY);
        }
        setDeepSceneTranslationY(this.deepSceneContainerTranslationYBase);
        notifyLiveClockMirrorRedraw();
        this.currentPanoramicElementY = this.styleClockTranslationY;
        this.deepSceneContainerTranslationY = this.deepSceneContainerTranslationYBase;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("resetDeBurnInOffsetToBase, reason=immersed_ext_state, styleClock=", this.styleClockTranslationY, ", notification=", this.notificationScrollLayoutTranslationY, ", deepScene="), this.deepSceneContainerTranslationYBase, "PanoramicAODUIDeBurnInControllerImpl-->", "SystemUi--Aod");
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "PanoramicAODUIDeBurnInControllerImpl-->performAodUpdate, disable deBurnIn in immersed ext state");
        }
        return false;
    }
}
