package com.android.systemui.statusbar.lockscreen;

import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.ExecutionImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenSmartspaceController$configChangeListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
        ((ExecutionImpl) lockscreenSmartspaceController.execution).assertIsMainThread();
        LockscreenSmartspaceController.access$updateTextColorFromWallpaper(lockscreenSmartspaceController);
    }
}
