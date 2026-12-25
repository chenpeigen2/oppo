package com.android.systemui.dreams.ui.viewmodel;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayContainerViewModel$showDialog$1$1 implements DialogInterface.OnShowListener {
    public /* synthetic */ DreamOverlayContainerViewModel this$0;

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        this.this$0.setDialogShowing(true);
    }
}
