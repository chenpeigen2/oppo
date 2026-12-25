package com.android.wm.shell.pip2.phone;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipMenuView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipMenuView f$0;

    public /* synthetic */ PipMenuView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        PipMenuView pipMenuView = this.f$0;
        switch (i) {
            case 0:
                pipMenuView.lambda$new$0(view);
                break;
            case 1:
                pipMenuView.lambda$new$1(view);
                break;
            default:
                pipMenuView.lambda$new$2(view);
                break;
        }
    }
}
