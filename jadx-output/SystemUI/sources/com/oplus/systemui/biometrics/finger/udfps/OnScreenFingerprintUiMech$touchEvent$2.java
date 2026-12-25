package com.oplus.systemui.biometrics.finger.udfps;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManagerGlobal;
import android.os.Handler;
import android.util.Log;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFingerprintUiMech$touchEvent$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OnScreenFingerprintUiMech$touchEvent$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OnScreenFingerprintIcon onScreenFingerprintIcon;
        OnScreenFingerprintIcon onScreenFingerprintIcon2;
        OnScreenFingerOverlayUtils overlayUtils;
        int i = 1;
        int i2 = 0;
        switch (this.$r8$classId) {
            case 0:
                OnScreenFingerprintUiMech.shouldResetDisplayPowerOnAuthFailure.set(true);
                AODDisplayUtil.getInstance(((OnScreenFingerprintUiMech) this.this$0).context).setFpBlockRequestState(true);
                DisplayManagerGlobal.getInstance().requestDisplayPower(0, 2);
                break;
            case 1:
                OplusWakeUpController.Companion.getInstance(((OnScreenFingerprintUiMech) this.this$0).context).setHideAlarm();
                AODDisplayUtil.getInstance(((OnScreenFingerprintUiMech) this.this$0).context).updateDisplayState();
                break;
            case 2:
                OnScreenFingerprintUiMech onScreenFingerprintUiMech = (OnScreenFingerprintUiMech) this.this$0;
                if (!onScreenFingerprintUiMech.isTouchDownNow) {
                    if (onScreenFingerprintUiMech.showForEnroll) {
                        KeyguardFeatureOption.INSTANCE.getClass();
                        if (KeyguardFeatureOption.isSupportOpticalFps() && (onScreenFingerprintIcon = ((OnScreenFingerprintUiMech) this.this$0).fpIcon) != null) {
                            OnScreenFingerprintIcon onScreenFingerprintIcon3 = ((OnScreenFingerprintUiMech) this.this$0).fpIcon;
                            onScreenFingerprintIcon.setAlpha(onScreenFingerprintIcon3 != null ? onScreenFingerprintIcon3.getBrightnessAlpha() : 1.0f);
                        }
                    }
                    if (!OnScreenFingerprintUiMech.Companion.getFINGERPRINT_BLOCK_POLICY_ENABLED() && ((OnScreenFingerprintUiMech) this.this$0).getOnDreamingStart() && AODDisplayUtil.getInstance(((OnScreenFingerprintUiMech) this.this$0).context).isDreaming()) {
                        KgdLogUtil.i("OnScreenFingerprintUiMech", "setHideAlarm and updateDisplayState in touch up");
                        OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = (OnScreenFingerprintUiMech) this.this$0;
                        OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(i);
                        onScreenFingerprintUiMech$touchEvent$2.this$0 = onScreenFingerprintUiMech2;
                        VarHandle.storeStoreFence();
                        KeyguardFingerprintUtils.runOnWorkThread(onScreenFingerprintUiMech$touchEvent$2);
                    }
                    KgdLogUtil.i("OnScreenFingerprintUiMech", "touchUp");
                    if (OnScreenFingerprintUiMech.access$needInterruptAnim((OnScreenFingerprintUiMech) this.this$0)) {
                        ((OnScreenFingerprintUiMech) this.this$0).stopPressedAnimation();
                    }
                    ((OnScreenFingerprintUiMech) this.this$0).getClass();
                    OnScreenFingerprintUiMech.updateFpIconAlpha$default((OnScreenFingerprintUiMech) this.this$0);
                    break;
                } else {
                    KgdLogUtil.i("OnScreenFingerprintUiMech", "touchDown");
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isPlatformMTK() && ((OnScreenFingerprintUiMech) this.this$0).getScreenTurnedOff()) {
                        AODDisplayUtil.getInstance(((OnScreenFingerprintUiMech) this.this$0).context).requestScreenState(1, 1000, "FP_ICON_TOUCH_DOWN");
                    }
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech3 = (OnScreenFingerprintUiMech) this.this$0;
                    if (onScreenFingerprintUiMech3.showForEnroll) {
                        KeyguardFeatureOption.INSTANCE.getClass();
                        if (KeyguardFeatureOption.isSupportOpticalFps() && (onScreenFingerprintIcon2 = ((OnScreenFingerprintUiMech) this.this$0).fpIcon) != null) {
                            onScreenFingerprintIcon2.setAlpha(0.0f);
                        }
                    } else {
                        onScreenFingerprintUiMech3.stopOpticalAnimation();
                        OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(25);
                        anonymousClass1.this$0 = onScreenFingerprintUiMech3;
                        VarHandle.storeStoreFence();
                        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
                        ((OnScreenFingerprintUiMech) this.this$0).getClass();
                        OnScreenFpSwitchHelper onScreenFpSwitchHelper = ((OnScreenFingerprintUiMech) this.this$0).switchHelper;
                        if (onScreenFpSwitchHelper != null && onScreenFpSwitchHelper.soundEnable && (overlayUtils = ((OnScreenFingerprintUiMech) this.this$0).getOverlayUtils()) != null) {
                            if (overlayUtils.mOpticalTouchSound != -1) {
                                Handler workHandler = KeyguardFingerprintUtils.INSTANCE.getWorkHandler();
                                if (workHandler != null) {
                                    OnScreenFingerOverlayUtils$playSound$2 onScreenFingerOverlayUtils$playSound$2 = new OnScreenFingerOverlayUtils$playSound$2(i2);
                                    onScreenFingerOverlayUtils$playSound$2.this$0 = overlayUtils;
                                    VarHandle.storeStoreFence();
                                    workHandler.post(onScreenFingerOverlayUtils$playSound$2);
                                }
                            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "OnScreenFingerOverlayUtils-->playSound ring id is -1");
                            }
                        }
                    }
                    ((OnScreenFingerprintUiMech) this.this$0).getClass();
                    break;
                }
                break;
            case 3:
                OnScreenFingerprintIcon onScreenFingerprintIcon4 = ((OnScreenFingerprintUiMech) this.this$0).fpIcon;
                if (onScreenFingerprintIcon4 != null) {
                    onScreenFingerprintIcon4.invalidate();
                    break;
                }
                break;
            case 4:
                OnScreenFingerprintIcon onScreenFingerprintIcon5 = ((OnScreenFingerprintUiMech) this.this$0).fpIcon;
                if (onScreenFingerprintIcon5 != null) {
                    onScreenFingerprintIcon5.invalidate();
                    break;
                }
                break;
            case 5:
                Drawable drawable = ((OnScreenFingerprintUiMech) this.this$0).imMobileDrawable;
                if (drawable != null) {
                    drawable.clearColorFilter();
                    break;
                }
                break;
            case 6:
                OnScreenFingerprintIcon onScreenFingerprintIcon6 = ((OnScreenFingerprintUiMech) this.this$0).fpIcon;
                if (onScreenFingerprintIcon6 != null) {
                    onScreenFingerprintIcon6.invalidate();
                    break;
                }
                break;
            case 7:
                if (((OnScreenFingerprintUiMech) this.this$0).fpIcon != null) {
                    OnScreenFingerprintUiMech.updateFpIconAlpha$default((OnScreenFingerprintUiMech) this.this$0);
                    break;
                }
                break;
            case 8:
                OnScreenFpStatistic.INSTANCE.collectDataOfFingerprintUnlockFailed(((OnScreenFingerprintUiMech) this.this$0).context, ((OnScreenFingerprintUiMech) this.this$0).isScreenOn(), Integer.valueOf(((OnScreenFingerprintUiMech) this.this$0).mFingerprintFailCode));
                break;
            case 9:
                OnScreenFpStatistic.INSTANCE.collectDataOfFingerprintUnlockSucceed(((OnScreenFingerprintUiMech) this.this$0).isScreenOn(), ((OnScreenFingerprintUiMech) this.this$0).context);
                break;
            case 10:
                OnScreenFpStatistic.INSTANCE.collectDataOfFingerprintUnlockFailed(((OnScreenFingerprintUiMech) this.this$0).context, ((OnScreenFingerprintUiMech) this.this$0).isScreenOn(), Integer.valueOf(((OnScreenFingerprintUiMech) this.this$0).mFingerprintFailCode));
                break;
            case 11:
                OnScreenHighLightControl onScreenHighLightControl = ((OnScreenFingerprintUiMech) this.this$0).highLightControl;
                if (onScreenHighLightControl != null) {
                    onScreenHighLightControl.updateHighlightState(((OnScreenFingerprintUiMech) this.this$0).context, "onKeyguardVisibilityChanged");
                    break;
                }
                break;
            default:
                AODDisplayUtil.getInstance((Context) this.this$0).setFpBlockRequestState(false);
                break;
        }
    }
}
