package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.CoreStartable;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.log.table.TableLogBuffer;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DeviceEntryFaceAuthInteractor extends CoreStartable {
    boolean canFaceAuthRun();

    void cancelFaceAuth();

    default boolean getAuthenticatedValue() {
        return false;
    }

    default int getAuthenticationStatus() {
        return -1;
    }

    /* renamed from: getAuthenticationStatus, reason: collision with other method in class */
    Flow mo5710getAuthenticationStatus();

    Flow getDetectionStatus();

    Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation);

    boolean isAuthRunning();

    StateFlow isAuthenticated();

    Flow isBypassEnabled();

    StateFlow isCameraPrivacyInterfering();

    boolean isDetectRunning();

    boolean isFaceAuthEnabledAndEnrolled();

    default boolean isFaceAuthRunning() {
        return false;
    }

    boolean isFaceAuthStrong();

    boolean isFaceClass3();

    StateFlow isLockedOut();

    boolean isOplusFaceLockedOutPermanent();

    void onAccessibilityAction();

    void onAssistantTriggeredOnLockScreen();

    void onDeviceLifted();

    void onNotificationPanelClicked();

    void onPrimaryBouncerUserInput();

    void onShadeExpansionStarted();

    void onSwipeUpOnBouncer();

    void onUdfpsSensorTouched();

    void onWalletLaunched();

    void registerListener(FaceAuthenticationListener faceAuthenticationListener);

    void requestFaceAuth(FaceAuthUiEvent faceAuthUiEvent);

    default void setFaceAuthenticatedValue(boolean z) {
    }

    void unregisterListener(FaceAuthenticationListener faceAuthenticationListener);
}
