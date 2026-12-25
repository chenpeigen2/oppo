package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.log.table.TableLogBuffer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoopDeviceEntryFaceAuthInteractor implements DeviceEntryFaceAuthInteractor {
    private final Flow authenticationStatus = FlowKt.emptyFlow();
    private final Flow detectionStatus = FlowKt.emptyFlow();
    private final StateFlow isAuthenticated;
    private final Flow isBypassEnabled;
    private final StateFlow isCameraPrivacyInterfering;
    private final StateFlow isLockedOut;

    public NoopDeviceEntryFaceAuthInteractor() {
        Boolean bool = Boolean.FALSE;
        this.isLockedOut = StateFlowKt.MutableStateFlow(bool);
        this.isAuthenticated = StateFlowKt.MutableStateFlow(bool);
        this.isBypassEnabled = FlowKt.flowOf(bool);
        this.isCameraPrivacyInterfering = StateFlowKt.MutableStateFlow(bool);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean canFaceAuthRun() {
        return false;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void cancelFaceAuth() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public /* bridge */ /* synthetic */ boolean getAuthenticatedValue() {
        return super.getAuthenticatedValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public /* bridge */ /* synthetic */ int getAuthenticationStatus() {
        return super.getAuthenticationStatus();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public Flow getDetectionStatus() {
        return this.detectionStatus;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isAuthRunning() {
        return false;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public StateFlow isAuthenticated() {
        return this.isAuthenticated;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public Flow isBypassEnabled() {
        return this.isBypassEnabled;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public StateFlow isCameraPrivacyInterfering() {
        return this.isCameraPrivacyInterfering;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isDetectRunning() {
        return false;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceAuthEnabledAndEnrolled() {
        return false;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceAuthStrong() {
        return false;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceClass3() {
        return false;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public StateFlow isLockedOut() {
        return this.isLockedOut;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isOplusFaceLockedOutPermanent() {
        return false;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onAccessibilityAction() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onAssistantTriggeredOnLockScreen() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onDeviceLifted() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onNotificationPanelClicked() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onPrimaryBouncerUserInput() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onShadeExpansionStarted() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onSwipeUpOnBouncer() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onUdfpsSensorTouched() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onWalletLaunched() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public void registerListener(FaceAuthenticationListener faceAuthenticationListener) {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public void requestFaceAuth(FaceAuthUiEvent faceAuthUiEvent) {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public /* bridge */ /* synthetic */ void setFaceAuthenticatedValue(boolean z) {
        super.setFaceAuthenticatedValue(z);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public void unregisterListener(FaceAuthenticationListener faceAuthenticationListener) {
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    /* renamed from: getAuthenticationStatus */
    public Flow mo5710getAuthenticationStatus() {
        return this.authenticationStatus;
    }
}
