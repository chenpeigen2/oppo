package com.android.systemui.statusbar.chips.mediaprojection.domain.model;

import android.content.DialogInterface;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionStopDialogModel$Shown$createAndShowDialog$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ MediaProjectionStopDialogModel.Shown this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.this$0.onDismissAction.invoke();
    }
}
