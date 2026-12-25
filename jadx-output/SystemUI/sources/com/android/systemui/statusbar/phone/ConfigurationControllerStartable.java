package com.android.systemui.statusbar.phone;

import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConfigurationControllerStartable implements CoreStartable {
    private final ConfigurationController configurationController;
    private final Set<ConfigurationController.ConfigurationListener> listeners;

    public ConfigurationControllerStartable(ConfigurationController configurationController, Set<ConfigurationController.ConfigurationListener> set) {
        this.configurationController = configurationController;
        this.listeners = set;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            this.configurationController.addCallback((ConfigurationController.ConfigurationListener) it.next());
        }
    }
}
