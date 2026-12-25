package com.android.systemui.controls.management;

import android.content.DialogInterface;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PanelConfirmationDialogFactory$createConfirmationDialog$listener$1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Consumer $response;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                this.$response.accept(Boolean.valueOf(i == -1));
                break;
            default:
                this.$response.accept(Boolean.valueOf(i == -1));
                break;
        }
    }
}
