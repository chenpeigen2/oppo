package com.oplus.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.domain.interactor.OplusStatusBarIconRefreshInteractorEx;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusStatusBarIconRefreshInteractorExImpl extends OplusStatusBarIconRefreshInteractorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusStatusBarIconRefreshInteractorExImpl";
    private final OplusStatusBarIconRefreshInteractorExImpl$configurationListener$1 configurationListener;
    public final int displayId;
    public int oplusThemeChanged;
    private final StatusBarConfigurationController statusBarConfigurationController;
    private final StatusBarIconController statusBarIconController;
    public int uiMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusStatusBarIconRefreshInteractorExImpl(int i, StatusBarConfigurationController statusBarConfigurationController, StatusBarIconController statusBarIconController) {
        this.displayId = i;
        this.statusBarConfigurationController = statusBarConfigurationController;
        this.statusBarIconController = statusBarIconController;
        OplusStatusBarIconRefreshInteractorExImpl$configurationListener$1 oplusStatusBarIconRefreshInteractorExImpl$configurationListener$1 = new OplusStatusBarIconRefreshInteractorExImpl$configurationListener$1();
        oplusStatusBarIconRefreshInteractorExImpl$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = oplusStatusBarIconRefreshInteractorExImpl$configurationListener$1;
    }

    @Override // com.android.systemui.statusbar.domain.interactor.OplusStatusBarIconRefreshInteractorEx
    public final void start() {
        ((ConfigurationControllerImpl) this.statusBarConfigurationController).addCallback((Object) this.configurationListener);
    }

    @Override // com.android.systemui.statusbar.domain.interactor.OplusStatusBarIconRefreshInteractorEx
    public final void stop() {
        ((ConfigurationControllerImpl) this.statusBarConfigurationController).removeCallback((Object) this.configurationListener);
    }
}
