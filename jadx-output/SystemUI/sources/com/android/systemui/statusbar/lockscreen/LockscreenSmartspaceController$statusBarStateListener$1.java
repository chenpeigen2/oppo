package com.android.systemui.statusbar.lockscreen;

import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.util.concurrency.ExecutionImpl;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenSmartspaceController$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ LockscreenSmartspaceController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozeAmountChanged(float f, float f2) {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
        ((ExecutionImpl) lockscreenSmartspaceController.execution).assertIsMainThread();
        Iterator<T> it = lockscreenSmartspaceController.getSmartspaceViews().iterator();
        while (it.hasNext()) {
            ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setDozeAmount(f2);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
        ((ExecutionImpl) lockscreenSmartspaceController.execution).assertIsMainThread();
        Iterator<T> it = lockscreenSmartspaceController.getSmartspaceViews().iterator();
        while (it.hasNext()) {
            ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setDozing(z);
        }
    }
}
