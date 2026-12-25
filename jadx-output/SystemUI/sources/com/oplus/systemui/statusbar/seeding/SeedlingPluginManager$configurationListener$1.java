package com.oplus.systemui.statusbar.seeding;

import android.app.Service;
import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SeedlingPluginManager$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        Object seedlingPlugin = this.this$0.getSeedlingPlugin();
        Service service = seedlingPlugin instanceof Service ? (Service) seedlingPlugin : null;
        if (configuration == null || service == null) {
            return;
        }
        service.onConfigurationChanged(configuration);
    }
}
