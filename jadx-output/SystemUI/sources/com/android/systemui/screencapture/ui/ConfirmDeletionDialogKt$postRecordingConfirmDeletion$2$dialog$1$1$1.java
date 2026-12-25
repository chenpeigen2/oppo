package com.android.systemui.screencapture.ui;

import android.content.DialogInterface;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CancellableContinuation $continuation;
    final /* synthetic */ SystemUIDialog $dialog;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ui.ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnDismissListener {
        public /* synthetic */ CancellableContinuation $continuation;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            if (this.$continuation.isActive()) {
                this.$continuation.resumeWith(Result.m10817constructorimpl(Boolean.FALSE));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$1$1(SystemUIDialog systemUIDialog, CancellableContinuation cancellableContinuation, Continuation continuation) {
        super(2, continuation);
        this.$dialog = systemUIDialog;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$1$1(this.$dialog, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        SystemUIDialog systemUIDialog = this.$dialog;
        CancellableContinuation cancellableContinuation = this.$continuation;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$continuation = cancellableContinuation;
        VarHandle.storeStoreFence();
        systemUIDialog.setOnDismissListener(anonymousClass1);
        return Unit.INSTANCE;
    }
}
