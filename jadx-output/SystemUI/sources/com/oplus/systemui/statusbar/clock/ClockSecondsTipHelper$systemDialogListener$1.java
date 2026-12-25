package com.oplus.systemui.statusbar.clock;

import android.content.Context;
import android.content.Intent;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockSecondsTipHelper$systemDialogListener$1 implements IReceiverListener {
    public /* synthetic */ ClockSecondsTipHelper this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
            ClockSecondsTipHelper.access$dismissShowingDialog(this.this$0, intent.getStringExtra("reason"));
        }
    }
}
