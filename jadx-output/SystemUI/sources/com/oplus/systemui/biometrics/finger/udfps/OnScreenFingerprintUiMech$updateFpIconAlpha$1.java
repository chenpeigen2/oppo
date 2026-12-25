package com.oplus.systemui.biometrics.finger.udfps;

import android.os.Handler;
import android.widget.ImageView;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenFingerprintUiMech$updateFpIconAlpha$1 implements Runnable {
    public /* synthetic */ boolean $focus;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    public /* synthetic */ OnScreenFingerprintUiMech$updateFpIconAlpha$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        COUISpringAnimation fpAlphaSpringAnimation;
        Handler handler;
        COUISpringAnimation fpAlphaSpringAnimation2;
        COUISpringForce spring;
        OplusAnimationDrawable oplusAnimationDrawable;
        OnScreenFpSwitchHelper onScreenFpSwitchHelper;
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                if (this.this$0.fpIcon != null && FingerSwitchHelper.Companion.getInstance(this.this$0.context).isFingerprintUnlockEnable() && this.this$0.oplusBiometricAuthController.isNeedNotificationOverlayFingerPrint()) {
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
                    if (!onScreenFingerprintUiMech.isShowFpWhenBouncer && !onScreenFingerprintUiMech.keyguardUpdateMonitor.mIsDreaming && this.this$0.isFingerprintIconReallyVisible() && this.this$0.keyguardUpdateMonitor.isKeyguardVisible$1()) {
                        if (!this.$focus) {
                            Handler handler2 = this.this$0.opticalUiUpdateHandler;
                            if (handler2 == null || !handler2.hasCallbacks(this.this$0.updateFpIconAlphaRunnable)) {
                                boolean zIsNotificationOverlayFingerPrint = this.this$0.isNotificationOverlayFingerPrint();
                                OnScreenFingerprintIcon onScreenFingerprintIcon = this.this$0.fpIcon;
                                Float fValueOf = onScreenFingerprintIcon != null ? Float.valueOf(onScreenFingerprintIcon.getAlpha()) : null;
                                fValueOf.getClass();
                                float fFloatValue = fValueOf.floatValue();
                                float fFloatValue2 = -1.0f;
                                if (zIsNotificationOverlayFingerPrint && fFloatValue > -1.0f) {
                                    fFloatValue2 = 0.5f;
                                } else if (!zIsNotificationOverlayFingerPrint) {
                                    OnScreenFingerprintIcon onScreenFingerprintIcon2 = this.this$0.fpIcon;
                                    Float fValueOf2 = onScreenFingerprintIcon2 != null ? Float.valueOf(onScreenFingerprintIcon2.getAlpha()) : null;
                                    fValueOf2.getClass();
                                    float fFloatValue3 = fValueOf2.floatValue();
                                    OnScreenFingerprintIcon onScreenFingerprintIcon3 = this.this$0.fpIcon;
                                    Float fValueOf3 = onScreenFingerprintIcon3 != null ? Float.valueOf(onScreenFingerprintIcon3.getBrightnessAlpha()) : null;
                                    fValueOf3.getClass();
                                    if (fFloatValue3 < fValueOf3.floatValue()) {
                                        OnScreenFingerprintIcon onScreenFingerprintIcon4 = this.this$0.fpIcon;
                                        Float fValueOf4 = onScreenFingerprintIcon4 != null ? Float.valueOf(onScreenFingerprintIcon4.getBrightnessAlpha()) : null;
                                        fValueOf4.getClass();
                                        fFloatValue2 = fValueOf4.floatValue();
                                    }
                                }
                                if (fFloatValue2 > 0.0f) {
                                    COUISpringAnimation fpAlphaSpringAnimation3 = this.this$0.getFpAlphaSpringAnimation();
                                    if (fpAlphaSpringAnimation3 != null && fpAlphaSpringAnimation3.mRunning) {
                                        COUISpringAnimation fpAlphaSpringAnimation4 = this.this$0.getFpAlphaSpringAnimation();
                                        if (fpAlphaSpringAnimation4 != null && (spring = fpAlphaSpringAnimation4.getSpring()) != null) {
                                            fValueOf = Float.valueOf(spring.getFinalPosition());
                                        }
                                        if (!Intrinsics.areEqual(fFloatValue2, fValueOf) && (fpAlphaSpringAnimation2 = this.this$0.getFpAlphaSpringAnimation()) != null) {
                                            fpAlphaSpringAnimation2.cancel();
                                        }
                                    }
                                    COUISpringAnimation fpAlphaSpringAnimation5 = this.this$0.getFpAlphaSpringAnimation();
                                    if (fpAlphaSpringAnimation5 != null) {
                                    }
                                    KgdLogUtil.i("OnScreenFingerprintUiMech", "updateFpIconAlpha start");
                                    COUISpringAnimation fpAlphaSpringAnimation6 = this.this$0.getFpAlphaSpringAnimation();
                                    if (fpAlphaSpringAnimation6 != null) {
                                        fpAlphaSpringAnimation6.animateToFinalPosition(fFloatValue2);
                                        break;
                                    }
                                }
                            }
                        } else {
                            KgdLogUtil.i("OnScreenFingerprintUiMech", "updateFpIconAlpha focus");
                            COUISpringAnimation fpAlphaSpringAnimation7 = this.this$0.getFpAlphaSpringAnimation();
                            if (fpAlphaSpringAnimation7 != null) {
                                fpAlphaSpringAnimation7.cancel();
                            }
                            OnScreenFingerprintIcon onScreenFingerprintIcon5 = this.this$0.fpIcon;
                            if (onScreenFingerprintIcon5 != null) {
                                OnScreenFingerprintIcon onScreenFingerprintIcon6 = this.this$0.fpIcon;
                                fValueOf = onScreenFingerprintIcon6 != null ? Float.valueOf(onScreenFingerprintIcon6.getBrightnessAlpha()) : null;
                                fValueOf.getClass();
                                onScreenFingerprintIcon5.setAlpha(fValueOf.floatValue());
                            }
                            this.this$0.updateFpIconAlphaDelay();
                            break;
                        }
                    } else {
                        KgdLogUtil.i("OnScreenFingerprintUiMech", "updateFpIconAlpha skip");
                        Handler handler3 = this.this$0.opticalUiUpdateHandler;
                        if (handler3 != null && handler3.hasCallbacks(this.this$0.updateFpIconAlphaRunnable) && (handler = this.this$0.opticalUiUpdateHandler) != null) {
                            handler.removeCallbacks(this.this$0.updateFpIconAlphaRunnable);
                        }
                        COUISpringAnimation fpAlphaSpringAnimation8 = this.this$0.getFpAlphaSpringAnimation();
                        if (fpAlphaSpringAnimation8 != null && fpAlphaSpringAnimation8.mRunning && (fpAlphaSpringAnimation = this.this$0.getFpAlphaSpringAnimation()) != null) {
                            fpAlphaSpringAnimation.cancel();
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (this.this$0.fpIcon != null) {
                    this.this$0.updateFpIconColor();
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0;
                    onScreenFingerprintUiMech2.fadeOutFlag = false;
                    if (!this.$focus) {
                        if ((onScreenFingerprintUiMech2.fadeInAnimDrawable == null || (oplusAnimationDrawable = this.this$0.fadeInAnimDrawable) == null || !oplusAnimationDrawable.isRunning()) && this.this$0.getOnDreamingStart()) {
                            Handler handler4 = this.this$0.opticalUiUpdateHandler;
                            if (handler4 != null) {
                                handler4.removeCallbacks(this.this$0.hideFingerprintIconRunnable);
                            }
                            OnScreenFingerprintIcon onScreenFingerprintIcon7 = this.this$0.fpIcon;
                            if (onScreenFingerprintIcon7 != null) {
                                onScreenFingerprintIcon7.setVisibility(0, "restoreIconDrawable");
                            }
                            ImageView imageView = this.this$0.pressedIcon;
                            if (imageView != null) {
                                imageView.setVisibility(0);
                            }
                            OnScreenFingerprintIcon onScreenFingerprintIcon8 = this.this$0.fpIcon;
                            if (onScreenFingerprintIcon8 != null) {
                                onScreenFingerprintIcon8.setImageDrawable(this.this$0.imMobileDrawable);
                                break;
                            }
                        }
                    } else {
                        onScreenFingerprintUiMech2.stopOpticalAnimation();
                        OnScreenFingerprintIcon onScreenFingerprintIcon9 = this.this$0.fpIcon;
                        if (onScreenFingerprintIcon9 != null) {
                            onScreenFingerprintIcon9.setImageDrawable(this.this$0.imMobileDrawable);
                            break;
                        }
                    }
                }
                break;
            case 2:
                if (this.this$0.fpIcon != null) {
                    this.this$0.updateFpIconColor();
                    OlockStateUtil$$ExternalSyntheticOutline0.m("keyguardUpdateMonitor.isFingerprintDetectionRunning:", ";!oplusBiometricAuthController.isFpClientStop:", "OnScreenFingerprintUiMech", this.this$0.keyguardUpdateMonitor.isFingerprintDetectionRunning(), !this.this$0.oplusBiometricAuthController.isFpClientStop());
                    int i = 2;
                    if (this.this$0.keyguardUpdateMonitor.isFingerprintDetectionRunning() && !this.this$0.oplusBiometricAuthController.isFpClientStop()) {
                        boolean z2 = (this.this$0.getScreenTurnedOff() || this.this$0.getOnDreamingStart() || (this.this$0.keyguardUpdateMonitor.mGoingToSleep && AODDisplayUtil.getInstance(this.this$0.context).isPanoramicProcessWithBackLightAnimation())) && !this.$focus;
                        boolean z3 = this.this$0.getOnDreamingStart() && this.this$0.fpShowReason == 4 && AODDisplayUtil.getInstance(this.this$0.context).getDeviceDisplayState() == 1;
                        boolean z4 = AODDisplayUtil.getInstance(this.this$0.context).mAODFpShown;
                        boolean z5 = this.this$0.getOnDreamingStart() && this.this$0.fpShowReason == 4 && (AODDisplayUtil.getInstance(this.this$0.context).getDeviceDisplayState() == 3 || AODDisplayUtil.getInstance(this.this$0.context).getDeviceDisplayState() == 4) && !this.this$0.needDoFadeInAnimation;
                        boolean z6 = AODDisplayUtil.getInstance(this.this$0.context).isFpDelayUntilDozeAodProcessType() && !((!this.this$0.isGoingToSleep && !this.this$0.getOnDozeState()) || z4 || this.this$0.isTouchDownNow);
                        boolean z7 = KeyguardFingerprintUtils.getDreamingDelay(this.this$0.context) > 0 && this.this$0.isGoingToSleep && !this.this$0.getOnDozeState();
                        OnScreenFingerprintUiMech onScreenFingerprintUiMech3 = this.this$0;
                        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(";needDoFadeInAnimation:", "OnScreenFingerprintUiMech", TextFieldImplKt$$ExternalSyntheticOutline0.m("needShowAODFp:", "; isAODFpShown:", "; isTouchDown:", z2, z4), onScreenFingerprintUiMech3.isTouchDownNow, onScreenFingerprintUiMech3.needDoFadeInAnimation);
                        boolean z8 = AODDisplayUtil.getInstance(this.this$0.context).isPanoramicProcessType() && (((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) this.this$0.lockScreenExtStateControllerLazy.get()).getExtStateEvent().getValue()).getNewState() == 2 || this.this$0.oplusBiometricAuthController.isPendingFpShow) && !((KeyguardStateControllerImpl) this.this$0.keyguardStateController).mPrimaryBouncerShowing;
                        if ((z2 && ((onScreenFpSwitchHelper = this.this$0.switchHelper) == null || !onScreenFpSwitchHelper.showInScreenOff)) || z8 || ((z7 && !z4) || z6 || z3 || z5)) {
                            boolean z9 = this.this$0.isGoingToSleep;
                            boolean onDozeState = this.this$0.getOnDozeState();
                            boolean screenTurnedOff = this.this$0.getScreenTurnedOff();
                            boolean onDreamingStart = this.this$0.getOnDreamingStart();
                            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("do not show when screen off or before dream start isPanoramaImmersed:", "; needDelayDreaming:", "; needDelayUntilDoze:", z8, z7);
                            KeyguardLogger$$ExternalSyntheticOutline0.m("; authWhileOff:", "; authDuplicated:", sbM, z6, z3);
                            KeyguardLogger$$ExternalSyntheticOutline0.m(" isGoingToSleep:", " onDozeState:", sbM, z5, z9);
                            KeyguardLogger$$ExternalSyntheticOutline0.m(" screenTurnedOff:", " onDreamingStart:", sbM, onDozeState, screenTurnedOff);
                            sbM.append(onDreamingStart);
                            KgdLogUtil.w("OnScreenFingerprintUiMech", sbM.toString());
                            OnScreenFingerprintIcon onScreenFingerprintIcon10 = this.this$0.fpIcon;
                            if (onScreenFingerprintIcon10 != null) {
                                onScreenFingerprintIcon10.setVisibility(8);
                                break;
                            }
                        }
                    }
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech4 = this.this$0;
                    if (onScreenFingerprintUiMech4.isServiceRequest) {
                        onScreenFingerprintUiMech4.cancelRealHideRunnable();
                        Handler handler5 = this.this$0.opticalUiUpdateHandler;
                        if (handler5 != null) {
                            handler5.removeCallbacks(this.this$0.hideFingerprintIconRunnable);
                        }
                        OnScreenFingerprintIcon onScreenFingerprintIcon11 = this.this$0.fpIcon;
                        if (onScreenFingerprintIcon11 != null) {
                            onScreenFingerprintIcon11.setVisibility(0, "showFingerprintIconAnimation");
                        }
                        ImageView imageView2 = this.this$0.pressedIcon;
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                        }
                        OnScreenFingerprintUiMech.access$updateScreenBrightness(this.this$0, true);
                        this.this$0.stopFadeOutAnimation();
                        OnScreenFingerprintUiMech onScreenFingerprintUiMech5 = this.this$0;
                        OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(22);
                        anonymousClass1.this$0 = onScreenFingerprintUiMech5;
                        VarHandle.storeStoreFence();
                        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
                        OnScreenFingerprintUiMech onScreenFingerprintUiMech6 = this.this$0;
                        OnScreenFingerprintUiMech.AnonymousClass3 anonymousClass3 = new OnScreenFingerprintUiMech.AnonymousClass3(i);
                        anonymousClass3.this$0 = onScreenFingerprintUiMech6;
                        anonymousClass3.$filter = "showFingerprintIconAnimation";
                        VarHandle.storeStoreFence();
                        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass3);
                        if (this.this$0.fpShowReason == 4 && ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().isDozing()) {
                            OplusWakeUpController.Companion.getInstance(this.this$0.context).setHideAlarm();
                        }
                    }
                    boolean z10 = this.this$0.isServiceRequest;
                    AodFeatureOption.INSTANCE.getClass();
                    if (!AodFeatureOption.isSupportRamLessAod() && this.this$0.needDoFadeInAnimation) {
                        z = true;
                    }
                    OlockStateUtil$$ExternalSyntheticOutline0.m("showFingerprintIconAnimation, service request=", " , needFadeIn=", "OnScreenFingerprintUiMech", z10, z);
                    break;
                } else {
                    KgdLogUtil.w("OnScreenFingerprintUiMech", "fpIcon is null");
                    break;
                }
                break;
            default:
                boolean z11 = this.$focus;
                OnScreenFingerprintUiMech onScreenFingerprintUiMech7 = this.this$0;
                if (!z11) {
                    Handler handler6 = onScreenFingerprintUiMech7.opticalUiUpdateHandler;
                    if (handler6 != null) {
                        handler6.removeCallbacks(this.this$0.dreamingRunnable);
                    }
                    OnScreenFingerprintUiMech.access$onDreamingStopped(this.this$0);
                    this.this$0.updateFpIconColor();
                    break;
                } else {
                    onScreenFingerprintUiMech7.startToAnimInDream();
                    break;
                }
        }
    }
}
