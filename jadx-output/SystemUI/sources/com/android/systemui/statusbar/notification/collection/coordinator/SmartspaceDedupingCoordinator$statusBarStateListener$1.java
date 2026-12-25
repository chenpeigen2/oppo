package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmartspaceDedupingCoordinator$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ SmartspaceDedupingCoordinator this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        this.this$0.recordStatusBarState(i);
    }
}
