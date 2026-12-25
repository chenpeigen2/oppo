package com.oplus.systemui.shutdown.subdisplay;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay;
import com.oplus.systemui.shutdown.subdisplay.ShutdownView;
import com.oplus.systemui.shutdown.subdisplay.ShutdownWindowView;
import com.oplus.systemui.util.OplusEmergencySosUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownWindowView$onRebootListener$1 implements ShutdownView.OnRebootListener, ShutdownView.OnShutdownListener, ShutdownView.OperationListener, ShutdownView.TouchEventListener {
    public /* synthetic */ ShutdownWindowView this$0;

    public void emergency() {
        ShutdownWindowView.OnEmergencyListener onEmergencyListener = this.this$0.onEmergencyListener;
        if (onEmergencyListener != null) {
            OplusGlobalActionsDialogSubDisplay oplusGlobalActionsDialogSubDisplay = (OplusGlobalActionsDialogSubDisplay) onEmergencyListener;
            Intent intentCreateEmergencyDialerIntent = OplusEmergencySosUtils.createEmergencyDialerIntent(oplusGlobalActionsDialogSubDisplay.mContext, "from_power_page");
            Context context = oplusGlobalActionsDialogSubDisplay.mContext;
            if (context != null) {
                context.startActivityAsUser(intentCreateEmergencyDialerIntent, new UserHandle(OsBinderCacheUtils.getCurrentUserId()));
                oplusGlobalActionsDialogSubDisplay.dismissDialog();
            }
        }
    }
}
