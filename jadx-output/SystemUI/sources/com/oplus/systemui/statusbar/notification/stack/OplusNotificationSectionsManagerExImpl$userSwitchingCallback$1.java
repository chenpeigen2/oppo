package com.oplus.systemui.statusbar.notification.stack;

import android.os.Bundle;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationSectionsManagerExImpl$userSwitchingCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusNotificationSectionsManagerExImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("state", "onUserIdChanged");
        bundle.putInt("onUserIdChanged", i);
        SeedlingPlugin seedlingPlugin = this.this$0.plugin;
        if (seedlingPlugin != null) {
            seedlingPlugin.onStateChange(bundle);
        }
    }
}
