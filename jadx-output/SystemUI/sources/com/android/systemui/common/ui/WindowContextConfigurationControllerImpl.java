package com.android.systemui.common.ui;

import android.content.res.Configuration;
import android.window.WindowContext;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerDelegate;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowContextConfigurationControllerImpl implements WindowContextConfigurationController, ConfigurationController {
    private final WindowContextConfigurationControllerImpl$componentCallback$1 componentCallback;
    private final ConfigurationForwarder configurationForwarder;
    private final ConfigurationControllerDelegate delegate;
    private final WindowContext windowContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        WindowContextConfigurationControllerImpl create(WindowContext windowContext, ConfigurationControllerDelegate configurationControllerDelegate);
    }

    public WindowContextConfigurationControllerImpl(WindowContext windowContext, ConfigurationControllerDelegate configurationControllerDelegate, ConfigurationControllerImpl.Factory factory) {
        this.windowContext = windowContext;
        this.delegate = configurationControllerDelegate;
        configurationControllerDelegate.setDelegate(factory.create(windowContext));
        this.configurationForwarder = configurationControllerDelegate;
        WindowContextConfigurationControllerImpl$componentCallback$1 windowContextConfigurationControllerImpl$componentCallback$1 = new WindowContextConfigurationControllerImpl$componentCallback$1();
        windowContextConfigurationControllerImpl$componentCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.componentCallback = windowContextConfigurationControllerImpl$componentCallback$1;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(ConfigurationController.ConfigurationListener configurationListener) {
        this.delegate.addCallback(configurationListener);
    }

    @Override // com.android.systemui.common.ui.WindowContextConfigurationController, com.android.systemui.statusbar.policy.ConfigurationController, com.android.systemui.statusbar.phone.ConfigurationForwarder
    public void dispatchOnMovedToDisplay(int i, Configuration configuration) {
        this.delegate.dispatchOnMovedToDisplay(i, configuration);
    }

    @Override // com.android.systemui.common.ui.WindowContextConfigurationController, com.android.systemui.statusbar.policy.ConfigurationController
    public String getNightModeName() {
        return this.delegate.getNightModeName();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final boolean isLayoutRtl() {
        return this.delegate.isLayoutRtl();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final void notifyThemeChanged() {
        this.delegate.notifyThemeChanged();
    }

    @Override // com.android.systemui.common.ui.WindowContextConfigurationController, com.android.systemui.statusbar.policy.ConfigurationController, com.android.systemui.statusbar.phone.ConfigurationForwarder
    public void onConfigurationChanged(Configuration configuration) {
        this.delegate.onConfigurationChanged(configuration);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(ConfigurationController.ConfigurationListener configurationListener) {
        this.delegate.removeCallback(configurationListener);
    }

    public final void start() {
        this.windowContext.registerComponentCallbacks(this.componentCallback);
    }

    public final void stop() {
        this.windowContext.unregisterComponentCallbacks(this.componentCallback);
    }
}
