package com.android.systemui.screencapture.record.smallscreen.ui;

import android.content.Intent;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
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
final class SmallScreenPostRecordingActivity$Content$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenRecording $recording;
    final /* synthetic */ boolean $shouldShowVideoSaved;
    int label;
    final /* synthetic */ SmallScreenPostRecordingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenPostRecordingActivity$Content$1$1(boolean z, ScreenRecording screenRecording, SmallScreenPostRecordingActivity smallScreenPostRecordingActivity, Continuation continuation) {
        super(2, continuation);
        this.$shouldShowVideoSaved = z;
        this.$recording = screenRecording;
        this.this$0 = smallScreenPostRecordingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenPostRecordingActivity$Content$1$1(this.$shouldShowVideoSaved, this.$recording, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmallScreenPostRecordingActivity$Content$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$shouldShowVideoSaved && (this.$recording instanceof ScreenRecording.Saved)) {
            SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
            Intent intent = this.this$0.getIntent();
            companion.getClass();
            intent.removeExtra("should_show_video_saved");
            this.this$0.postRecordSnackbarDialogs.showVideoSaved();
        }
        return Unit.INSTANCE;
    }
}
