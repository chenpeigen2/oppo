package com.android.systemui.screencapture.ui;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PostRecordingShelf$dialog$2$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ PostRecordingShelf this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.this$0.visibleState.setTargetState$animation_core(Boolean.FALSE);
    }
}
