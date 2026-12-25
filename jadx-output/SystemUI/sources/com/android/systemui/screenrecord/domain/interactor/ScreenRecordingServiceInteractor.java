package com.android.systemui.screenrecord.domain.interactor;

import com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordingServiceInteractor {
    private final ScreenRecordingServiceRepository repository;
    private final Flow screenRecordings;
    private final StateFlow status;

    public ScreenRecordingServiceInteractor(ScreenRecordingServiceRepository screenRecordingServiceRepository) {
        this.repository = screenRecordingServiceRepository;
        this.status = screenRecordingServiceRepository.getStatus();
        this.screenRecordings = screenRecordingServiceRepository.getScreenRecordings();
    }

    public final Flow getScreenRecordings() {
        return this.screenRecordings;
    }

    public final StateFlow getStatus() {
        return this.status;
    }

    public final void startRecording(ScreenRecordingParameters screenRecordingParameters) {
        this.repository.startRecording(screenRecordingParameters);
    }

    /* renamed from: startRecordingDelayed-HG0u8IE, reason: not valid java name */
    public final void m6629startRecordingDelayedHG0u8IE(ScreenRecordingParameters screenRecordingParameters, long j) {
        this.repository.m6628startRecordingDelayedHG0u8IE(screenRecordingParameters, j);
    }

    public final void stopRecording(int i) {
        this.repository.stopRecording(i);
    }

    public final void updateShouldShowTaps(boolean z) {
        ScreenRecordingServiceRepository screenRecordingServiceRepository = this.repository;
        ScreenRecordingServiceInteractor$$ExternalSyntheticLambda0 screenRecordingServiceInteractor$$ExternalSyntheticLambda0 = new ScreenRecordingServiceInteractor$$ExternalSyntheticLambda0();
        screenRecordingServiceInteractor$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        screenRecordingServiceRepository.updateParameters(screenRecordingServiceInteractor$$ExternalSyntheticLambda0);
    }
}
