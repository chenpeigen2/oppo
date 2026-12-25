package com.android.systemui.statusbar.policy;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ConfigurationControllerDelegate implements ConfigurationController {
    public ConfigurationController delegate;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(ConfigurationController.ConfigurationListener configurationListener) {
        ConfigurationController configurationController = this.delegate;
        if (configurationController == null) {
            configurationController = null;
        }
        configurationController.addCallback(configurationListener);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController, com.android.systemui.statusbar.phone.ConfigurationForwarder
    public void dispatchOnMovedToDisplay(int i, Configuration configuration) {
        ConfigurationController configurationController = this.delegate;
        if (configurationController == null) {
            configurationController = null;
        }
        configurationController.dispatchOnMovedToDisplay(i, configuration);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public String getNightModeName() {
        ConfigurationController configurationController = this.delegate;
        if (configurationController == null) {
            configurationController = null;
        }
        return configurationController.getNightModeName();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final boolean isLayoutRtl() {
        ConfigurationController configurationController = this.delegate;
        if (configurationController == null) {
            configurationController = null;
        }
        return configurationController.isLayoutRtl();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final void notifyThemeChanged() {
        ConfigurationController configurationController = this.delegate;
        if (configurationController == null) {
            configurationController = null;
        }
        configurationController.notifyThemeChanged();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController, com.android.systemui.statusbar.phone.ConfigurationForwarder
    public void onConfigurationChanged(Configuration configuration) {
        ConfigurationController configurationController = this.delegate;
        if (configurationController == null) {
            configurationController = null;
        }
        configurationController.onConfigurationChanged(configuration);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(ConfigurationController.ConfigurationListener configurationListener) {
        ConfigurationController configurationController = this.delegate;
        if (configurationController == null) {
            configurationController = null;
        }
        configurationController.removeCallback(configurationListener);
    }

    public final void setDelegate(ConfigurationController configurationController) {
        this.delegate = configurationController;
    }
}
