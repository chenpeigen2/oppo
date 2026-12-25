package com.android.systemui.statusbar.events;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PrivacyDotViewControllerImpl$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onExpandedChanged(boolean z) {
        PrivacyDotViewControllerImpl.access$updateStatusBarState(this.this$0);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        PrivacyDotViewControllerImpl.access$updateStatusBarState(this.this$0);
    }
}
