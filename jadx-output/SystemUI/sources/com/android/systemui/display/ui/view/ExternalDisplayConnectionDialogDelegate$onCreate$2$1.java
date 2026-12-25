package com.android.systemui.display.ui.view;

import android.view.View;
import android.widget.Button;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ExternalDisplayConnectionDialogDelegate$onCreate$2$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ ExternalDisplayConnectionDialogDelegate this$0;

    public /* synthetic */ ExternalDisplayConnectionDialogDelegate$onCreate$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ExternalDisplayConnectionDialogDelegate externalDisplayConnectionDialogDelegate = this.this$0;
                externalDisplayConnectionDialogDelegate.optionSelected = true;
                externalDisplayConnectionDialogDelegate.onStartDesktopClickListener.onClick(this.$this_apply);
                break;
            default:
                ExternalDisplayConnectionDialogDelegate externalDisplayConnectionDialogDelegate2 = this.this$0;
                externalDisplayConnectionDialogDelegate2.optionSelected = true;
                externalDisplayConnectionDialogDelegate2.onStartMirroringClickListener.onClick(this.$this_apply);
                break;
        }
    }
}
