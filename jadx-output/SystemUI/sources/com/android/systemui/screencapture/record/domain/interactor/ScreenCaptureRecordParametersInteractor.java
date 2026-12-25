package com.android.systemui.screencapture.record.domain.interactor;

import com.android.systemui.screencapture.record.data.repository.ScreenCaptureRecordParametersRepository;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRecordParametersInteractor {
    private final StateFlow canChangeAudioSource;
    private final ScreenCaptureRecordParametersRepository repository;
    private final ScreenRecordingServiceInteractor serviceInteractor;

    public ScreenCaptureRecordParametersInteractor(CoroutineScope coroutineScope, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureRecordParametersRepository screenCaptureRecordParametersRepository) {
        this.serviceInteractor = screenRecordingServiceInteractor;
        this.repository = screenCaptureRecordParametersRepository;
        StateFlow status = screenRecordingServiceInteractor.getStatus();
        ScreenCaptureRecordParametersInteractor$special$$inlined$map$1 screenCaptureRecordParametersInteractor$special$$inlined$map$1 = new ScreenCaptureRecordParametersInteractor$special$$inlined$map$1();
        screenCaptureRecordParametersInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = status;
        VarHandle.storeStoreFence();
        this.canChangeAudioSource = FlowKt.stateIn(screenCaptureRecordParametersInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.valueOf(((ScreenRecordingStatus) screenRecordingServiceInteractor.getStatus().getValue()) instanceof ScreenRecordingStatus.Stopped));
    }

    public final ScreenRecordingAudioSource getAudioSource() {
        return this.repository.getAudioSource();
    }

    public final StateFlow getCanChangeAudioSource() {
        return this.canChangeAudioSource;
    }

    public final boolean getShouldShowFrontCamera() {
        return this.repository.getShouldShowFrontCamera();
    }

    public final boolean getShouldShowTaps() {
        return this.repository.getShouldShowTaps();
    }

    public final void setAudioSource(ScreenRecordingAudioSource screenRecordingAudioSource) {
        if (((Boolean) this.canChangeAudioSource.getValue()).booleanValue()) {
            this.repository.setAudioSource(screenRecordingAudioSource);
        }
    }

    public final void setShouldShowFrontCamera(boolean z) {
        if (z) {
            ScreenRecordingAudioSource audioSource = getAudioSource();
            int iOrdinal = audioSource.ordinal();
            if (iOrdinal == 0) {
                audioSource = ScreenRecordingAudioSource.MIC;
            } else if (iOrdinal == 1) {
                audioSource = ScreenRecordingAudioSource.MIC_AND_INTERNAL;
            } else if (iOrdinal != 2 && iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            setAudioSource(audioSource);
        }
        this.repository.setShouldShowFrontCamera(z);
    }

    public final void setShouldShowTaps(boolean z) {
        this.serviceInteractor.updateShouldShowTaps(z);
        this.repository.setShouldShowTaps(z);
    }
}
