package com.oplus.systemui.aod.display;

import android.hardware.biometrics.BiometricSourceType;
import android.util.Log;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController$mKeyguardUpdateMonitorCB$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ SmoothTransitionController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        if (biometricSourceType != BiometricSourceType.FINGERPRINT) {
            return;
        }
        this.this$0.setBiometricAuthenticated(true);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->onBiometricAuthenticated");
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDeviceProvisioned() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->onDeviceProvisioned.");
        }
        SmoothTransitionController.access$setDefaultOpenAodStyleAndMode(this.this$0);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onDreamingStateChanged:", "SmoothTransitionController-->", "SystemUi--Aod", z);
        }
        SmoothTransitionController.Companion.setDreaming(z);
        if (!z) {
            if (SmoothTransitionController.duringSmtProcessing || !SmoothTransitionController.isWakingByFingerprint()) {
                this.this$0.notifyStartedWakingUpUiStateOfSmoothTransition(true);
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->ignore onDreamingStateChangedwaking by fingerprint");
            }
        }
        if (z) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isLargeScreenFolding() || this.this$0.getAodDisplayUtil().hasBeenDreamingAfterFolded()) {
                return;
            }
            LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", "first dreaming after fold, update ui state", null, 8);
            this.this$0.resetBurnPositionAndUpdateIfNeeded();
            SmoothTransitionController.notifyPowerOffUiStateOfSmoothTransition$default(this.this$0);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardOccludeChange(boolean z, boolean z2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onKeyguardOccludeChange occluded = ", " animRunning=", "SmoothTransitionController-->", z, z2));
        }
        if (z && z2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->ignore occluded change when animating");
                return;
            }
            return;
        }
        if (SmoothTransitionController.isOccludedState == z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->ignore occluded! cause same status");
                return;
            }
            return;
        }
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        SmoothTransitionController.isOccludedState = z;
        if (z && !z2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionController-->refresh keyguard visibility changed when occlude animation end.");
            }
            SmoothTransitionController.access$notifyKeyguardVisibilityChanged(this.this$0);
        }
        SmoothTransitionController smoothTransitionController = this.this$0;
        if (z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("ignore occluded change, isOccluded:", "SmoothTransitionController-->", "SystemUi--Aod", z);
                return;
            }
            return;
        }
        if (SmoothTransitionController.isGoingToSleep || SmoothTransitionController.isDreaming) {
            LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", "aod mode, ignore occluded change", null, 8);
            return;
        }
        SmoothTransitionController.SmoothTransitionUiState powerOnUiState = smoothTransitionController.getPowerOnUiState();
        LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", "notifyKeyguardOccludeChanged，targetState:" + powerOnUiState, null, 8);
        smoothTransitionController.updateCurrentUistateWorkThread(powerOnUiState, false);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        KeyguardViewMediator keyguardViewMediator;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged visible:", "SmoothTransitionController-->", "SystemUi--Aod", z);
        }
        if (SmoothTransitionController.isKeyGuardVisible == z) {
            return;
        }
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        SmoothTransitionController.isKeyGuardVisible = z;
        if (z || (keyguardViewMediator = this.this$0.keyguardViewMediator) == null || !keyguardViewMediator.mOccludeAnimationPlaying) {
            SmoothTransitionController.access$notifyKeyguardVisibilityChanged(this.this$0);
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->onKeyguardVisibilityChanged isOccludeAnimationPlaying, ignore notify change");
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSystemReady() {
        SmoothTransitionController smoothTransitionController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->onSystemReady.");
        }
        smoothTransitionController.getAodDisplayUtil().initUserUnlock();
        if (smoothTransitionController.isInit) {
            boolean z = smoothTransitionController.isSupportSmoothTransition;
            if (z && smoothTransitionController.isSupportPanoramicByPanelFeature) {
                return;
            }
            LogUtil.w$default(LogUtil.TAG_AOD, "SmoothTransitionController", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("checkSmoothTransitionState: re-init, isSupportSmoothTransition=", ", isSupportPanoramicByPanelFeature=", z, smoothTransitionController.isSupportPanoramicByPanelFeature), null, 8);
            smoothTransitionController.initSmoothTransitionState();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        this.this$0.deferredWorkshopKeyguard = false;
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        SmoothTransitionController.currentUserId = i;
    }
}
