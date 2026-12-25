package com.android.systemui.screencapture.ui;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.NotCompleted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$dialog$1$2$1 implements Function0 {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ SystemUIDialog $dialog;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        if (cancellableContinuationImpl.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof NotCompleted) {
            cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Boolean.TRUE));
        }
        this.$dialog.dismiss();
        return Unit.INSTANCE;
    }
}
