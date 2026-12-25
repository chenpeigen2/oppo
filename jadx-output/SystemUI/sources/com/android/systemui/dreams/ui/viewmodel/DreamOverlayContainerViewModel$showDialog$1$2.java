package com.android.systemui.dreams.ui.viewmodel;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayContainerViewModel$showDialog$1$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ DreamOverlayContainerViewModel this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.this$0.setDialogShowing(false);
        this.this$0.currentDialog = null;
    }
}
