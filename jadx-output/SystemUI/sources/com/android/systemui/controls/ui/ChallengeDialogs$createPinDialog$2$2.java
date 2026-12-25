package com.android.systemui.controls.ui;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChallengeDialogs$createPinDialog$2$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ Function0 $onCancel;
    public final /* synthetic */ int $r8$classId;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                this.$onCancel.invoke();
                dialogInterface.cancel();
                break;
            default:
                this.$onCancel.invoke();
                dialogInterface.cancel();
                break;
        }
    }
}
