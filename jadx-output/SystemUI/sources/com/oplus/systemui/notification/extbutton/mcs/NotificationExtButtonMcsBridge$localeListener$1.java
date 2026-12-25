package com.oplus.systemui.notification.extbutton.mcs;

import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.notification.extbutton.debug.ExtButtonDebug;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationExtButtonMcsBridge$localeListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ NotificationExtButtonMcsBridge this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        ExtButtonDebug.INSTANCE.logMcsBridge(new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda3(3));
        NotificationExtButtonMcsBridge.access$requestLocaleNameRefresh(this.this$0);
    }
}
