package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingVideoViewModel;
import com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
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
final class SmallScreenPostRecordingActivity$Content$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PostRecordingActionsViewModel $actionsViewModel;
    final /* synthetic */ MutableState $isShowingDeletionDialog$delegate;
    final /* synthetic */ ScreenRecording $recording;
    final /* synthetic */ PostRecordingVideoViewModel $videoViewModel;
    int label;
    final /* synthetic */ SmallScreenPostRecordingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenPostRecordingActivity$Content$2$1(ScreenRecording screenRecording, SmallScreenPostRecordingActivity smallScreenPostRecordingActivity, PostRecordingActionsViewModel postRecordingActionsViewModel, PostRecordingVideoViewModel postRecordingVideoViewModel, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$recording = screenRecording;
        this.this$0 = smallScreenPostRecordingActivity;
        this.$actionsViewModel = postRecordingActionsViewModel;
        this.$videoViewModel = postRecordingVideoViewModel;
        this.$isShowingDeletionDialog$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenPostRecordingActivity$Content$2$1(this.$recording, this.this$0, this.$actionsViewModel, this.$videoViewModel, this.$isShowingDeletionDialog$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmallScreenPostRecordingActivity$Content$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState mutableState = this.$isShowingDeletionDialog$delegate;
            SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
            if (((Boolean) mutableState.getValue()).booleanValue() && (this.$recording instanceof ScreenRecording.Saved)) {
                SystemUIDialogFactory systemUIDialogFactory = this.this$0.systemUIDialogFactory;
                SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.this$0;
                PostRecordingActionsViewModel postRecordingActionsViewModel = this.$actionsViewModel;
                this.label = 1;
                obj = ConfirmDeletionDialogKt.postRecordingConfirmDeletion(systemUIDialogFactory, smallScreenPostRecordingActivity, postRecordingActionsViewModel, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            this.this$0.postRecordSnackbarDialogs.showVideoDeleted(((ScreenRecording.Saved) this.$recording).getUri(), this.$videoViewModel.getNotificationId(), null, ((ScreenRecording.Saved) this.$recording).getThumbnail());
            this.this$0.finishAndRemoveTask();
        }
        MutableState mutableState2 = this.$isShowingDeletionDialog$delegate;
        SmallScreenPostRecordingActivity.Companion companion2 = SmallScreenPostRecordingActivity.Companion;
        mutableState2.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }
}
