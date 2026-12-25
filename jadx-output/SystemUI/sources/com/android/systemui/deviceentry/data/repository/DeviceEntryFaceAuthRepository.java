package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DeviceEntryFaceAuthRepository {
    default boolean getAuthenticatedValue() {
        return false;
    }

    default int getAuthenticationStatus() {
        return -1;
    }

    /* renamed from: getAuthenticationStatus, reason: collision with other method in class */
    Flow mo5709getAuthenticationStatus();

    StateFlow getCanRunFaceAuth();

    Flow getDetectionStatus();

    StateFlow isAuthRunning();

    StateFlow isBypassEnabled();

    StateFlow isCurrentUserAuthenticated();

    StateFlow isDetectRunning();

    StateFlow isLockedOut();

    StateFlow isLockedOutPermanent();

    void requestAuthenticate(FaceAuthUiEvent faceAuthUiEvent, boolean z);

    void setCanFaceRun(boolean z);

    default void setIsAuthenticated(boolean z) {
    }

    void setLockedOut(boolean z);

    void setLockedOutPermanent(boolean z);
}
