package com.android.systemui.accessibility.keygesture.ui;

import android.content.DialogInterface;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyGestureDialogStartable$createDialog$2$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate $delegate;
    public /* synthetic */ KeyGestureConfirmInfo $keyGestureConfirmInfo;
    public /* synthetic */ KeyGestureDialogStartable this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.$delegate.onDialogDismissed(this.$keyGestureConfirmInfo);
        this.this$0.setCurrentDialog(null);
    }
}
