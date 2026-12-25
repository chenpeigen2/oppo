package com.android.systemui.screenrecord.service;

import android.net.Uri;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import java.io.IOException;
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
final class ScreenRecordingService$saveRecording$savedRecording$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenRecordingService.RecordingContext $this_saveRecording;
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ ScreenRecordingService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingService$saveRecording$savedRecording$1(ScreenRecordingService.RecordingContext recordingContext, Uri uri, ScreenRecordingService screenRecordingService, Continuation continuation) {
        super(2, continuation);
        this.$this_saveRecording = recordingContext;
        this.$uri = uri;
        this.this$0 = screenRecordingService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenRecordingService$saveRecording$savedRecording$1(this.$this_saveRecording, this.$uri, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecordingService$saveRecording$savedRecording$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ScreenMediaRecorder.SavedRecording savedRecordingSave = this.$this_saveRecording.getRecorder().save(this.$uri);
        ScreenRecordingService screenRecordingService = this.this$0;
        Uri uri = this.$uri;
        ScreenRecordingService.RecordingContext recordingContext = this.$this_saveRecording;
        IScreenRecordingServiceCallback iScreenRecordingServiceCallback = screenRecordingService.callback;
        if (iScreenRecordingServiceCallback != null) {
            iScreenRecordingServiceCallback.onRecordingSaved(uri, savedRecordingSave.getThumbnail(), recordingContext.getNotificationId());
        }
        return savedRecordingSave;
    }
}
