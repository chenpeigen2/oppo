package com.android.systemui.accessibility.keygesture.ui;

import android.content.DialogInterface;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyGestureDialogStartable$createDialog$2$1 implements DialogInterface.OnCancelListener {
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate $delegate;
    public /* synthetic */ KeyGestureConfirmInfo $keyGestureConfirmInfo;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.$delegate.onDialogCanceled(this.$keyGestureConfirmInfo);
    }
}
