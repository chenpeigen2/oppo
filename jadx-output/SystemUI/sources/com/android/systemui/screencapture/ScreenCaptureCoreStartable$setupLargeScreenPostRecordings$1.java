package com.android.systemui.screencapture;

import android.view.Display;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureCoreStartable$setupLargeScreenPostRecordings$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenCaptureCoreStartable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureCoreStartable$setupLargeScreenPostRecordings$1(ScreenCaptureCoreStartable screenCaptureCoreStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureCoreStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureCoreStartable$setupLargeScreenPostRecordings$1 screenCaptureCoreStartable$setupLargeScreenPostRecordings$1 = new ScreenCaptureCoreStartable$setupLargeScreenPostRecordings$1(this.this$0, continuation);
        screenCaptureCoreStartable$setupLargeScreenPostRecordings$1.L$0 = obj;
        return screenCaptureCoreStartable$setupLargeScreenPostRecordings$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureCoreStartable$setupLargeScreenPostRecordings$1) create((ScreenRecording.Saved) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenRecording.Saved saved = (ScreenRecording.Saved) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow targetDisplay = this.this$0.screenCaptureTargetDisplayInteractor.getTargetDisplay();
            this.L$0 = saved;
            this.label = 1;
            obj = FlowKt.first(targetDisplay, this);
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
        this.this$0.postRecordingShelfFactory.create(saved.getUri(), saved.getThumbnail(), (Display) obj, saved.getNotificationId()).show();
        return Unit.INSTANCE;
    }
}
