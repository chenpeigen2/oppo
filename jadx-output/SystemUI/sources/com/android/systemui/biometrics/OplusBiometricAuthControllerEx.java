package com.android.systemui.biometrics;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.keyguard.tips.IOplusKeyguardTipsShowCallback;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusBiometricAuthControllerEx {
    public static final Companion Companion = new Companion();
    public static final String DEFAULT_FINGERPRINT_STYLE_NAME = "anim_199";
    public boolean screenOffFaceUnlock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface IFingerprintTouchListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface IFpSizeCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnFingerprintVisibilityListener {
        void onFingerprintVisibilityChange(boolean z);
    }

    public void addFpSizeCallback(IFpSizeCallback iFpSizeCallback) {
    }

    public void addVisibilityListener(OnFingerprintVisibilityListener onFingerprintVisibilityListener) {
    }

    public void aodConfigChanged() {
    }

    public boolean areAllAuthenticatorsRegistered(int i) {
        return false;
    }

    public void cancelBiometric(String str, int i) {
    }

    public void checkFeatureAndInit(int i) {
    }

    public void faceAuthCancel() {
    }

    public Object faceAuthStart(FaceAuthUiEvent faceAuthUiEvent, Continuation continuation) {
        return Unit.INSTANCE;
    }

    public void faceAuthWhenRunning(FaceAuthUiEvent faceAuthUiEvent, boolean z, boolean z2) {
    }

    public int getFaceFailedAttempts() {
        return 0;
    }

    public long getFaceLockoutAttemptDeadline() {
        return 0L;
    }

    public View getFingerprintIcon() {
        return null;
    }

    public View getFingerprintPressedIcon() {
        return null;
    }

    public int getFpFailedAttempts() {
        return 0;
    }

    public long getFpLockoutAttemptDeadline() {
        return 0L;
    }

    public int getFpType() {
        return getFpType(false);
    }

    public boolean getNeedRetryFaceAuth() {
        return false;
    }

    public boolean getPendingFpState() {
        return false;
    }

    public boolean getPrimaryBouncerShowing() {
        return false;
    }

    public final boolean getScreenOffFaceUnlock() {
        return this.screenOffFaceUnlock;
    }

    public boolean getShouldBiometricLockoutAttemptDeadline() {
        return false;
    }

    public boolean getShouldStrongBiometricLockoutAttemptDeadline() {
        return false;
    }

    public Boolean getSupportDarkDesResult() {
        return Boolean.FALSE;
    }

    public float getUdfpsIconBottomPadding() {
        return 0.0f;
    }

    public float getUdfpsIconBottomPaddingStatic() {
        return 0.0f;
    }

    public float getUdfpsIconPadding() {
        return 0.0f;
    }

    public float getUdfpsIconPaddingStatic() {
        return 0.0f;
    }

    public void handleFingerprintSideFpError() {
    }

    public void hideUdfpsOverlay() {
    }

    public void highlightControl(Context context, boolean z, String str) {
    }

    public boolean isBiometricPromptShowing() {
        return false;
    }

    public boolean isBypass(BiometricSourceType biometricSourceType, KeyguardBypassController keyguardBypassController, AuthController authController) {
        if (biometricSourceType == BiometricSourceType.FACE || biometricSourceType == BiometricSourceType.IRIS) {
            if (keyguardBypassController.getBypassEnabled()) {
                return true;
            }
            UdfpsController udfpsController = authController.mUdfpsController;
            if (udfpsController == null ? false : udfpsController.mOnFingerDown) {
                return true;
            }
        }
        return false;
    }

    public boolean isFaceAuthStayOnKeyguard(boolean z) {
        return false;
    }

    public boolean isFaceGoingToSleep() {
        return false;
    }

    public boolean isFingerprintAuthenticated() {
        return false;
    }

    public boolean isFingerprintIconReallyVisible() {
        return false;
    }

    public boolean isFpClientStop() {
        return false;
    }

    public boolean isHandleFingerprintSideFpError(int i) {
        return false;
    }

    public boolean isHiddenOrganizationMsg() {
        return false;
    }

    public boolean isImmersedState() {
        return false;
    }

    public boolean isInFingerViewArea(int i, int i2) {
        return false;
    }

    public boolean isNoFaceDetected() {
        return false;
    }

    public boolean isScreenOff() {
        return false;
    }

    public boolean isShowInScreenOff() {
        return false;
    }

    public boolean isTouchDownNow() {
        return false;
    }

    public void loadAnimDrawables() {
    }

    public boolean needRetryFaceAuth() {
        return false;
    }

    public void notifyMagazineShowing(boolean z) {
    }

    public void obtainFpIconForView(Context context, Resources resources, ImageView imageView) {
    }

    public void registerKeyguardTipsCallback(IOplusKeyguardTipsShowCallback iOplusKeyguardTipsShowCallback) {
    }

    public void removeFpSizeCallback(IFpSizeCallback iFpSizeCallback) {
    }

    public void removeKeyguardTipsCallback(IOplusKeyguardTipsShowCallback iOplusKeyguardTipsShowCallback) {
    }

    public void removeVisibilityListener(OnFingerprintVisibilityListener onFingerprintVisibilityListener) {
    }

    public void resetShowStateInAod() {
    }

    public void setAlarmExitOnKeyguard(boolean z) {
    }

    public void setFaceStartType(FaceAuthUiEvent faceAuthUiEvent) {
    }

    public void setFingerprintAuthenticated(boolean z) {
    }

    public void setFpIconVisibilityInAOD(int i) {
    }

    public void setIsOverlayReplacingValue(int i) {
    }

    public void setIsSupportDarkResValue(boolean z) {
    }

    public void setKeyguardEnabled(boolean z) {
    }

    public void setNeedRetryFaceAuth(boolean z) {
    }

    public void setPendingFpState(boolean z) {
    }

    public void setPendingLock(boolean z) {
    }

    public void setPowerOffForFaceUnlock(boolean z) {
    }

    public void setPowerOnForFaceUnlock(boolean z) {
    }

    public final void setScreenOffFaceUnlock(boolean z) {
        this.screenOffFaceUnlock = z;
    }

    public boolean shouldListenForFace(int i, FaceAuthUiEvent faceAuthUiEvent) {
        return false;
    }

    public boolean shouldListenForFingerprint(int i) {
        return false;
    }

    public void showOrHideFingerprintIconTemporarily(boolean z, String str) {
    }

    public void showUdfpsOverlay(int i) {
    }

    public void showUdfpsOverlayReset() {
    }

    public void startFaceAuthUnoccludedChangeToFalse() {
    }

    public void startToAnimInDream() {
    }

    public void updateDisplayIRISAndColorMode(Context context, boolean z, String str) {
    }

    public void updateHighlightState(Context context, String str) {
    }

    public void updateIsShowFpWhenBouncer(boolean z) {
    }

    public boolean isInFingerViewArea(Context context, MotionEvent motionEvent, Boolean bool, SysuiStatusBarStateController sysuiStatusBarStateController) {
        return false;
    }

    public int getFpType(boolean z) {
        return 0;
    }
}
