package com.android.systemui.statusbar.core;

import com.android.systemui.statusbar.AutoHideUiElement;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarOrchestrator$setUpAutoHide$1 implements StatusBarInitializer.OnStatusBarViewUpdatedListener, AutoHideUiElement {
    public /* synthetic */ StatusBarOrchestrator this$0;

    @Override // com.android.systemui.statusbar.AutoHideUiElement
    public boolean isVisible() {
        return ((Boolean) this.this$0.statusBarModeRepository.isTransientShown().getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.OnStatusBarViewUpdatedListener
    public void onStatusBarViewUpdated(PhoneStatusBarViewController phoneStatusBarViewController, PhoneStatusBarTransitions phoneStatusBarTransitions) {
        StatusBarOrchestrator statusBarOrchestrator = this.this$0;
        statusBarOrchestrator.phoneStatusBarViewController.setValue(phoneStatusBarViewController);
        statusBarOrchestrator.phoneStatusBarTransitions.setValue(phoneStatusBarTransitions);
        if (statusBarOrchestrator.displayId != 0) {
            return;
        }
        statusBarOrchestrator.shadeSurface.updateExpansionAndVisibility("initializeStatusBarRootView");
    }

    @Override // com.android.systemui.statusbar.AutoHideUiElement
    public boolean shouldHideOnTouch() {
        return !this.this$0.remoteInputManager.isRemoteInputActive();
    }

    @Override // com.android.systemui.statusbar.AutoHideUiElement
    public void synchronizeState() {
    }
}
