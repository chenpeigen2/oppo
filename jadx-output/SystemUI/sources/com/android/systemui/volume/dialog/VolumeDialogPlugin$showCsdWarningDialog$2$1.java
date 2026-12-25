package com.android.systemui.volume.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogPlugin$showCsdWarningDialog$2$1 implements Function1 {
    public /* synthetic */ SystemUIDialog $dialog;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.$dialog.dismiss();
                break;
            default:
                this.$dialog.dismiss();
                break;
        }
        return Unit.INSTANCE;
    }
}
