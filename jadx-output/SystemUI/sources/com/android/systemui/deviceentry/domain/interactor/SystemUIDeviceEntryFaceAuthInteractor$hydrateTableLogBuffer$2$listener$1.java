package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.FaceDetectionStatus;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1 implements FaceAuthenticationListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor this$0;

    @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
    public final void onAuthEnrollmentStateChanged() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(this.this$0.isFaceAuthEnabledAndEnrolled()));
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
    public /* bridge */ /* synthetic */ void onAuthenticationStatusChanged(FaceAuthenticationStatus faceAuthenticationStatus) {
        super.onAuthenticationStatusChanged(faceAuthenticationStatus);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.FaceAuthenticationListener
    public /* bridge */ /* synthetic */ void onDetectionStatusChanged(FaceDetectionStatus faceDetectionStatus) {
        super.onDetectionStatusChanged(faceDetectionStatus);
    }
}
