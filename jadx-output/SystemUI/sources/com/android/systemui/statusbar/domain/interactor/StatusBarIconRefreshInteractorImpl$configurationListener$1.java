package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarIconRefreshInteractorImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ StatusBarIconRefreshInteractorImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        StatusBarIconRefreshInteractorImpl statusBarIconRefreshInteractorImpl = this.this$0;
        ((StatusBarIconControllerImpl) statusBarIconRefreshInteractorImpl.statusBarIconController).refreshIconGroupsExcludeKeyGuard(statusBarIconRefreshInteractorImpl.displayId);
    }
}
