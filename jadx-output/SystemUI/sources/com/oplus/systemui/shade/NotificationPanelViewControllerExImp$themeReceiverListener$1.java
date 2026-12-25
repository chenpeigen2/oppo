package com.oplus.systemui.shade;

import android.content.Context;
import android.content.Intent;
import com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl;
import com.oplusos.systemui.common.receiver.IReceiverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPanelViewControllerExImp$themeReceiverListener$1 implements IReceiverListener {
    public /* synthetic */ NotificationPanelViewControllerExImp this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        if (OplusKeyguardUpdateMonitorExImpl.ACTION_SKIN_CHANGED.equals(intent.getAction())) {
            this.this$0.clearAllController.getClass();
        }
    }
}
