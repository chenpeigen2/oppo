package com.android.systemui.keyguard.data.repository;

import android.graphics.Point;
import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.keyguard.shared.model.DismissAction;
import com.android.systemui.keyguard.shared.model.KeyguardDone;
import kotlin.Deprecated;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardRepository {
    @Deprecated
    static /* synthetic */ void getKeyguardDoneAnimationsFinished$annotations() {
    }

    MutableStateFlow getAmbientIndicationVisible();

    StateFlow getAnimateBottomAreaDozingTransitions();

    StateFlow getAodIsShow();

    StateFlow getBiometricUnlockState();

    StateFlow getCanIgnoreAuthAndReturnToGone();

    StateFlow getDismissAction();

    Flow getDozeTimeTick();

    StateFlow getDozeTransitionModel();

    Flow getFaceSensorLocation();

    Flow getFingerprintSensorLocation();

    StateFlow getHasTrust();

    StateFlow getKeyguardAlpha();

    Flow getKeyguardDone();

    Flow getKeyguardDoneAnimationsFinished();

    StateFlow getLastDozeTapToWakePosition();

    MutableStateFlow getLastRootViewTapPosition();

    MutableStateFlow getLockAfterDelayState();

    MutableStateFlow getOnCameraLaunchDetected();

    MutableStateFlow getPanelAlpha();

    MutableStateFlow getShowDismissibleKeyguard();

    StateFlow getStatusBarState();

    MutableStateFlow getTopClippingBounds();

    StateFlow getZoomOut();

    StateFlow isAodAvailable();

    StateFlow isDozing();

    MutableStateFlow isDreaming();

    Flow isDreamingWithOverlay();

    Flow isEncryptedOrLockdown();

    StateFlow isKeyguardDismissible();

    StateFlow isKeyguardEnabled();

    MutableSharedFlow isKeyguardGoingAway();

    StateFlow isKeyguardOccluded();

    StateFlow isKeyguardShowing();

    Flow isQuickSettingsVisible();

    void setAnimateDozingTransitions(boolean z);

    void setAodAvailable(boolean z);

    void setAodIsShow(boolean z);

    void setBiometricUnlockState(BiometricUnlockMode biometricUnlockMode, BiometricUnlockSource biometricUnlockSource);

    void setCanIgnoreAuthAndReturnToGone(boolean z);

    DismissAction setDismissAction(DismissAction dismissAction);

    void setDreaming(boolean z);

    void setIsDozing(boolean z);

    void setKeyguardAlpha(float f);

    Object setKeyguardDone(KeyguardDone keyguardDone, Continuation continuation);

    void setKeyguardEnabled(boolean z);

    void setLastDozeTapToWakePosition(Point point);

    void setPanelAlpha(float f);

    void setQuickSettingsVisible(boolean z);

    void setZoomOut(float f);
}
