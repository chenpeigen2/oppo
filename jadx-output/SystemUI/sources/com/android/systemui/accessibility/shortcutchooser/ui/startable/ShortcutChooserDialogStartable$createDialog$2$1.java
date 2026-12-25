package com.android.systemui.accessibility.shortcutchooser.ui.startable;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutChooserDialogStartable$createDialog$2$1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutChooserDialogStartable this$0;

    public /* synthetic */ ShortcutChooserDialogStartable$createDialog$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.viewModel.dismissDialog();
                break;
            default:
                this.this$0.viewModel.dismissWarningDialog();
                break;
        }
    }
}
