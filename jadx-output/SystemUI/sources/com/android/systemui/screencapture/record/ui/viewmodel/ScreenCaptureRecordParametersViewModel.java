package com.android.systemui.screencapture.record.ui.viewmodel;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenCaptureCameraHintInteractor;
import com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordParametersInteractor;
import com.android.systemui.screencapture.record.shared.model.ScreenRecordEvent;
import com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRecordParametersViewModel extends HydratedActivatable {
    private final State canChangeAudioSource$delegate;
    private final State canUseFrontCamera$delegate;
    private final ScreenCaptureRecordParametersInteractor interactor;
    private final ScreenCaptureCameraHintInteractor screenCaptureCameraHintInteractor;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    private final State shouldShowHint$delegate;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ScreenCaptureRecordParametersViewModel create();
    }

    public ScreenCaptureRecordParametersViewModel(ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor, ScreenRecordCameraInteractor screenRecordCameraInteractor, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, RecordDetailsTargetInteractor recordDetailsTargetInteractor, ScreenCaptureCameraHintInteractor screenCaptureCameraHintInteractor, UiEventLogger uiEventLogger) {
        super(3, null, false);
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.interactor = screenCaptureRecordParametersInteractor;
        this.screenCaptureCameraHintInteractor = screenCaptureCameraHintInteractor;
        this.uiEventLogger = uiEventLogger;
        this.canChangeAudioSource$delegate = hydratedStateOf(screenCaptureRecordParametersInteractor.getCanChangeAudioSource(), "ScreenCaptureAudioSourceViewModel#canChangeAudioSource");
        screenCaptureRecordFeaturesInteractor.getClass();
        StateFlow model = recordDetailsTargetInteractor.getModel();
        ScreenCaptureRecordParametersViewModel$special$$inlined$map$1 screenCaptureRecordParametersViewModel$special$$inlined$map$1 = new ScreenCaptureRecordParametersViewModel$special$$inlined$map$1();
        screenCaptureRecordParametersViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = model;
        VarHandle.storeStoreFence();
        this.canUseFrontCamera$delegate = hydratedStateOf(FlowKt.combine(screenCaptureRecordParametersViewModel$special$$inlined$map$1, screenRecordCameraInteractor.isCameraSupported(), new ScreenCaptureRecordParametersViewModel$canUseFrontCamera$3(3, null)), "ScreenCaptureAudioSourceViewModel#canUseFrontCamera", Boolean.TRUE);
        ScreenCaptureRecordParametersViewModel$$ExternalSyntheticLambda0 screenCaptureRecordParametersViewModel$$ExternalSyntheticLambda0 = new ScreenCaptureRecordParametersViewModel$$ExternalSyntheticLambda0();
        screenCaptureRecordParametersViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldShowHint$delegate = SnapshotStateKt.derivedStateOf(screenCaptureRecordParametersViewModel$$ExternalSyntheticLambda0);
    }

    public final ScreenRecordingAudioSource getAudioSource() {
        return this.interactor.getAudioSource();
    }

    public final boolean getCanChangeAudioSource() {
        return ((Boolean) this.canChangeAudioSource$delegate.getValue()).booleanValue();
    }

    public final boolean getCanUseFrontCamera() {
        return ((Boolean) this.canUseFrontCamera$delegate.getValue()).booleanValue();
    }

    public final boolean getShouldRecordDevice() {
        ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor = this.interactor;
        return screenCaptureRecordParametersInteractor.getAudioSource() == ScreenRecordingAudioSource.MIC_AND_INTERNAL || screenCaptureRecordParametersInteractor.getAudioSource() == ScreenRecordingAudioSource.INTERNAL;
    }

    public final boolean getShouldRecordMicrophone() {
        ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor = this.interactor;
        return screenCaptureRecordParametersInteractor.getAudioSource() == ScreenRecordingAudioSource.MIC_AND_INTERNAL || screenCaptureRecordParametersInteractor.getAudioSource() == ScreenRecordingAudioSource.MIC;
    }

    public final boolean getShouldShowFrontCamera() {
        return this.interactor.getShouldShowFrontCamera();
    }

    public final boolean getShouldShowHint() {
        return ((Boolean) this.shouldShowHint$delegate.getValue()).booleanValue();
    }

    public final boolean getShouldShowTaps() {
        return this.interactor.getShouldShowTaps();
    }

    public final Object onCameraHintShown(Continuation continuation) {
        Object objOnHintShown = this.screenCaptureCameraHintInteractor.onHintShown(continuation);
        return objOnHintShown == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnHintShown : Unit.INSTANCE;
    }

    public final void setShouldRecordDevice(boolean z) {
        ScreenRecordingAudioSource screenRecordingAudioSource;
        ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor = this.interactor;
        UiEventLogger uiEventLogger = this.uiEventLogger;
        if (z) {
            uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_AUDIO_DEVICE_ENABLED);
            screenRecordingAudioSource = getShouldRecordMicrophone() ? ScreenRecordingAudioSource.MIC_AND_INTERNAL : ScreenRecordingAudioSource.INTERNAL;
        } else {
            uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_AUDIO_DEVICE_DISABLED);
            screenRecordingAudioSource = getShouldRecordMicrophone() ? ScreenRecordingAudioSource.MIC : ScreenRecordingAudioSource.NONE;
        }
        screenCaptureRecordParametersInteractor.setAudioSource(screenRecordingAudioSource);
    }

    public final void setShouldRecordMicrophone(boolean z) {
        ScreenRecordingAudioSource screenRecordingAudioSource;
        ScreenCaptureRecordParametersInteractor screenCaptureRecordParametersInteractor = this.interactor;
        UiEventLogger uiEventLogger = this.uiEventLogger;
        if (z) {
            uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_AUDIO_MIC_ENABLED);
            screenRecordingAudioSource = getShouldRecordDevice() ? ScreenRecordingAudioSource.MIC_AND_INTERNAL : ScreenRecordingAudioSource.MIC;
        } else {
            uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_AUDIO_MIC_DISABLED);
            screenRecordingAudioSource = getShouldRecordDevice() ? ScreenRecordingAudioSource.INTERNAL : ScreenRecordingAudioSource.NONE;
        }
        screenCaptureRecordParametersInteractor.setAudioSource(screenRecordingAudioSource);
    }

    public final void setShouldShowFrontCamera(boolean z) {
        UiEventLogger uiEventLogger = this.uiEventLogger;
        if (((ScreenRecordingStatus) this.screenRecordingServiceInteractor.getStatus().getValue()).isRecording()) {
            if (z) {
                uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_CAMERA_ENABLED_MID_RECORDING);
            } else {
                uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_CAMERA_DISABLED_MID_RECORDING);
            }
        } else if (z) {
            uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_CAMERA_ENABLED_PRE_RECORDING);
        } else {
            uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_CAMERA_DISABLED_PRE_RECORDING);
        }
        this.interactor.setShouldShowFrontCamera(z);
    }

    public final void setShouldShowTaps(boolean z) {
        UiEventLogger uiEventLogger = this.uiEventLogger;
        if (((ScreenRecordingStatus) this.screenRecordingServiceInteractor.getStatus().getValue()).isRecording()) {
            if (z) {
                uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_SHOW_TOUCHES_ENABLED_MID_RECORDING);
            } else {
                uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_SHOW_TOUCHES_DISABLED_MID_RECORDING);
            }
        } else if (z) {
            uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_SHOW_TOUCHES_ENABLED_PRE_RECORDING);
        } else {
            uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_SHOW_TOUCHES_DISABLED_PRE_RECORDING);
        }
        this.interactor.setShouldShowTaps(z);
    }
}
