package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarIconRefreshInteractorImpl implements StatusBarIconRefreshInteractor {
    private final StatusBarIconRefreshInteractorImpl$configurationListener$1 configurationListener;
    public final int displayId;
    private final OplusStatusBarIconRefreshInteractorEx oplusRefreshInteractorEx;
    private final StatusBarConfigurationController statusBarConfigurationController;
    private final StatusBarIconController statusBarIconController;

    public StatusBarIconRefreshInteractorImpl(int i, StatusBarConfigurationController statusBarConfigurationController, StatusBarIconController statusBarIconController, OplusStatusBarIconRefreshInteractorEx oplusStatusBarIconRefreshInteractorEx) {
        this.displayId = i;
        this.statusBarConfigurationController = statusBarConfigurationController;
        this.statusBarIconController = statusBarIconController;
        this.oplusRefreshInteractorEx = oplusStatusBarIconRefreshInteractorEx;
        StatusBarIconRefreshInteractorImpl$configurationListener$1 statusBarIconRefreshInteractorImpl$configurationListener$1 = new StatusBarIconRefreshInteractorImpl$configurationListener$1();
        statusBarIconRefreshInteractorImpl$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = statusBarIconRefreshInteractorImpl$configurationListener$1;
    }

    public final void start() {
        this.oplusRefreshInteractorEx.start();
        StatusBarConfigurationController statusBarConfigurationController = this.statusBarConfigurationController;
        StatusBarIconRefreshInteractorImpl$configurationListener$1 statusBarIconRefreshInteractorImpl$configurationListener$1 = this.configurationListener;
        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) statusBarConfigurationController;
        configurationControllerImpl.getClass();
        configurationControllerImpl.addCallback((ConfigurationController.ConfigurationListener) statusBarIconRefreshInteractorImpl$configurationListener$1);
    }

    public final void stop() {
        this.oplusRefreshInteractorEx.stop();
        StatusBarConfigurationController statusBarConfigurationController = this.statusBarConfigurationController;
        StatusBarIconRefreshInteractorImpl$configurationListener$1 statusBarIconRefreshInteractorImpl$configurationListener$1 = this.configurationListener;
        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) statusBarConfigurationController;
        configurationControllerImpl.getClass();
        configurationControllerImpl.removeCallback((ConfigurationController.ConfigurationListener) statusBarIconRefreshInteractorImpl$configurationListener$1);
    }
}
