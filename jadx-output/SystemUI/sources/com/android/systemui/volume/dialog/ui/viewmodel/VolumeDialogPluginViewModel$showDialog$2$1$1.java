package com.android.systemui.volume.dialog.ui.viewmodel;

import android.content.DialogInterface;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogPluginViewModel$showDialog$2$1$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ SafeContinuation $continuation;
    public /* synthetic */ VolumeDialogPluginViewModel this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.this$0.dialogVisibilityInteractor.dismissDialog(0);
        this.$continuation.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
    }
}
