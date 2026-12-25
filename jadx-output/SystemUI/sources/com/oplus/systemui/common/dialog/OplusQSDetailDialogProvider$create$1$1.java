package com.oplus.systemui.common.dialog;

import android.content.DialogInterface;
import com.oplusos.systemui.common.util.GlobalUtils;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSDetailDialogProvider$create$1$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ Function0 $dismissAction;
    public /* synthetic */ OplusQSDetailDialogProvider this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.this$0.setBehindViewAlpha(1.0f);
        GlobalUtils.sIsMediaOutputFromOutside = false;
        Function0 function0 = this.$dismissAction;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
