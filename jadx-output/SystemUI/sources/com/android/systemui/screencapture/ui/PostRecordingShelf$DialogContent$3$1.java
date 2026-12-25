package com.android.systemui.screencapture.ui;

import androidx.compose.runtime.MutableState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PostRecordingShelf$DialogContent$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableState $isConfirmDeletionDialogShowing$delegate;
    final /* synthetic */ MutableState $timeoutJob$delegate;
    int label;
    final /* synthetic */ PostRecordingShelf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostRecordingShelf$DialogContent$3$1(PostRecordingShelf postRecordingShelf, MutableState mutableState, CoroutineScope coroutineScope, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = postRecordingShelf;
        this.$isConfirmDeletionDialogShowing$delegate = mutableState;
        this.$coroutineScope = coroutineScope;
        this.$timeoutJob$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PostRecordingShelf$DialogContent$3$1(this.this$0, this.$isConfirmDeletionDialogShowing$delegate, this.$coroutineScope, this.$timeoutJob$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PostRecordingShelf$DialogContent$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!((Boolean) this.this$0.visibleState.getTargetState()).booleanValue() || ((Boolean) this.$isConfirmDeletionDialogShowing$delegate.getValue()).booleanValue()) {
            Job job = (Job) this.$timeoutJob$delegate.getValue();
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
        } else {
            CoroutineScope coroutineScope = this.$coroutineScope;
            MutableState mutableState = this.$timeoutJob$delegate;
            PostRecordingShelf postRecordingShelf = this.this$0;
            Job job2 = (Job) mutableState.getValue();
            if (job2 != null) {
                Job.Key key2 = Job.Key;
                job2.cancel(null);
            }
            mutableState.setValue(BuildersKt.launch$default(coroutineScope, null, null, new PostRecordingShelf$DialogContent$resetTimeout$1(postRecordingShelf, null), 3));
        }
        return Unit.INSTANCE;
    }
}
