package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractorKt;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PreCaptureViewModel$beginRecording$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaProjectionCaptureTarget $recordingTarget;
    int label;
    final /* synthetic */ PreCaptureViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreCaptureViewModel$beginRecording$1(PreCaptureViewModel preCaptureViewModel, MediaProjectionCaptureTarget mediaProjectionCaptureTarget, Continuation continuation) {
        super(2, continuation);
        this.this$0 = preCaptureViewModel;
        this.$recordingTarget = mediaProjectionCaptureTarget;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreCaptureViewModel$beginRecording$1(this.this$0, this.$recordingTarget, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PreCaptureViewModel$beginRecording$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ScreenRecordingServiceInteractor screenRecordingServiceInteractor = this.this$0.screenRecordingServiceInteractor;
        MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.$recordingTarget;
        ScreenRecordingAudioSource audioSource = this.this$0.getToolbarViewModel().getRecordParametersViewModel().getAudioSource();
        PreCaptureViewModel preCaptureViewModel = this.this$0;
        screenRecordingServiceInteractor.m6629startRecordingDelayedHG0u8IE(new ScreenRecordingParameters(mediaProjectionCaptureTarget, audioSource, preCaptureViewModel.displayId, preCaptureViewModel.getToolbarViewModel().getRecordParametersViewModel().getShouldShowTaps(), false, 48, 0), ScreenRecordingServiceInteractorKt.defaultRecordingRelay);
        return Unit.INSTANCE;
    }
}
