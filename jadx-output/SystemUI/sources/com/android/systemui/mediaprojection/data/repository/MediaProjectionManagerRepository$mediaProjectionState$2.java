package com.android.systemui.mediaprojection.data.repository;

import android.media.projection.MediaProjectionInfo;
import android.view.ContentRecordingSession;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class MediaProjectionManagerRepository$mediaProjectionState$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MediaProjectionManagerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaProjectionManagerRepository$mediaProjectionState$2(MediaProjectionManagerRepository mediaProjectionManagerRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaProjectionManagerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaProjectionManagerRepository$mediaProjectionState$2 mediaProjectionManagerRepository$mediaProjectionState$2 = new MediaProjectionManagerRepository$mediaProjectionState$2(this.this$0, continuation);
        mediaProjectionManagerRepository$mediaProjectionState$2.L$0 = obj;
        return mediaProjectionManagerRepository$mediaProjectionState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaProjectionManagerRepository$mediaProjectionState$2) create((MediaProjectionManagerRepository.CallbackEvent) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaProjectionManagerRepository.CallbackEvent callbackEvent = (MediaProjectionManagerRepository.CallbackEvent) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (callbackEvent instanceof MediaProjectionManagerRepository.CallbackEvent.OnStart) {
                MediaProjectionManagerRepository.CallbackEvent.OnStart onStart = (MediaProjectionManagerRepository.CallbackEvent.OnStart) callbackEvent;
                return onStart.getInfo() != null ? onStart.getInfo().getType() == 3 ? new MediaProjectionState.Projecting.AppContent(onStart.getInfo().getPackageName(), null) : new MediaProjectionState.Projecting.NoScreen(onStart.getInfo().getPackageName(), null) : MediaProjectionState.NotProjecting.INSTANCE;
            }
            if (callbackEvent instanceof MediaProjectionManagerRepository.CallbackEvent.OnStop) {
                return MediaProjectionState.NotProjecting.INSTANCE;
            }
            if (!(callbackEvent instanceof MediaProjectionManagerRepository.CallbackEvent.OnRecordingSessionSet)) {
                if (callbackEvent instanceof MediaProjectionManagerRepository.CallbackEvent.OnMediaProjectionEvent) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Unexpected OnMediaProjectionEvent in mediaProjectionState flow. It should have been filtered out.");
                    return null;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            MediaProjectionManagerRepository mediaProjectionManagerRepository = this.this$0;
            MediaProjectionManagerRepository.CallbackEvent.OnRecordingSessionSet onRecordingSessionSet = (MediaProjectionManagerRepository.CallbackEvent.OnRecordingSessionSet) callbackEvent;
            MediaProjectionInfo info = onRecordingSessionSet.getInfo();
            ContentRecordingSession session = onRecordingSessionSet.getSession();
            this.L$0 = SpillingKt.nullOutSpilledVariable(callbackEvent);
            this.label = 1;
            obj = MediaProjectionManagerRepository.access$stateForSession(mediaProjectionManagerRepository, info, session, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return (MediaProjectionState) obj;
    }
}
