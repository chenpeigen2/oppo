package com.android.systemui.screencapture.ui;

import android.content.Context;
import android.view.Display;
import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingImmediateVideoViewModel;
import com.android.systemui.screencapture.ui.PostRecordingShelf;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PostRecordingShelf$DialogContent$actionButtonItems$1$1$3$1 implements Runnable {
    public /* synthetic */ PostRecordingActionsViewModel $actionsViewModel;
    public /* synthetic */ CoroutineScope $coroutineScope;
    public /* synthetic */ MutableState $isConfirmDeletionDialogShowing$delegate;
    public /* synthetic */ PostRecordingImmediateVideoViewModel $videoViewModel;
    public /* synthetic */ PostRecordingShelf this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ui.PostRecordingShelf$DialogContent$actionButtonItems$1$1$3$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ PostRecordingActionsViewModel $actionsViewModel;
        final /* synthetic */ MutableState $isConfirmDeletionDialogShowing$delegate;
        final /* synthetic */ PostRecordingImmediateVideoViewModel $videoViewModel;
        int label;
        final /* synthetic */ PostRecordingShelf this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PostRecordingShelf postRecordingShelf, PostRecordingActionsViewModel postRecordingActionsViewModel, PostRecordingImmediateVideoViewModel postRecordingImmediateVideoViewModel, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.this$0 = postRecordingShelf;
            this.$actionsViewModel = postRecordingActionsViewModel;
            this.$videoViewModel = postRecordingImmediateVideoViewModel;
            this.$isConfirmDeletionDialogShowing$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$actionsViewModel, this.$videoViewModel, this.$isConfirmDeletionDialogShowing$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableState mutableState = this.$isConfirmDeletionDialogShowing$delegate;
                PostRecordingShelf.Companion companion = PostRecordingShelf.Companion;
                mutableState.setValue(Boolean.TRUE);
                SystemUIDialogFactory systemUIDialogFactory = this.this$0.dialogFactory;
                Context context = this.this$0.context;
                PostRecordingActionsViewModel postRecordingActionsViewModel = this.$actionsViewModel;
                Display display = this.this$0.display;
                this.label = 1;
                obj = ConfirmDeletionDialogKt.postRecordingConfirmDeletion(systemUIDialogFactory, context, postRecordingActionsViewModel, display, this);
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
            if (((Boolean) obj).booleanValue()) {
                this.this$0.hide();
                this.this$0.postRecordSnackbarDialogs.showVideoDeleted(this.$videoViewModel.getRecording().getUri(), this.$videoViewModel.getNotificationId(), this.this$0.display, this.$videoViewModel.getRecording().getThumbnail());
            }
            MutableState mutableState2 = this.$isConfirmDeletionDialogShowing$delegate;
            PostRecordingShelf.Companion companion2 = PostRecordingShelf.Companion;
            mutableState2.setValue(Boolean.FALSE);
            return Unit.INSTANCE;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        BuildersKt.launch$default(this.$coroutineScope, null, null, new AnonymousClass1(this.this$0, this.$actionsViewModel, this.$videoViewModel, this.$isConfirmDeletionDialogShowing$delegate, null), 3);
    }
}
