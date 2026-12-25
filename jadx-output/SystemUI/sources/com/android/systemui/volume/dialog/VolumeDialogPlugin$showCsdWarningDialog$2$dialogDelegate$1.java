package com.android.systemui.volume.dialog;

import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogPlugin$showCsdWarningDialog$2$dialogDelegate$1 implements Runnable {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 $onDismissed;

    @Override // java.lang.Runnable
    public final void run() {
        this.$onDismissed.invoke();
        if (this.$continuation.isCompleted()) {
            return;
        }
        this.$continuation.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
    }
}
