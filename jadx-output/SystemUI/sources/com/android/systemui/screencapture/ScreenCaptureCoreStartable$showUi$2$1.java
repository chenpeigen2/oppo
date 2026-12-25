package com.android.systemui.screencapture;

import android.content.DialogInterface;
import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.NotCompleted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCoreStartable$showUi$2$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ CancellableContinuationImpl $invocation;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.$invocation.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof NotCompleted) {
            this.$invocation.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
        }
    }
}
