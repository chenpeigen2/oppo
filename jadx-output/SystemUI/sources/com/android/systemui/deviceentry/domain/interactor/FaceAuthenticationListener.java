package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.FaceDetectionStatus;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FaceAuthenticationListener {
    void onAuthEnrollmentStateChanged();

    default void onAuthenticatedChanged(boolean z) {
    }

    default void onAuthenticationStatusChanged(FaceAuthenticationStatus faceAuthenticationStatus) {
    }

    default void onDetectionStatusChanged(FaceDetectionStatus faceDetectionStatus) {
    }

    default void onLockoutStateChanged() {
    }

    default void onRunningStateChanged() {
    }
}
