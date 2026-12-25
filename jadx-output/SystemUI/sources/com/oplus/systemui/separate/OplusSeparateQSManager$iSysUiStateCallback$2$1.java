package com.oplus.systemui.separate;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.statusbar.SysUiStateController;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSeparateQSManager$iSysUiStateCallback$2$1 implements SysUiStateController.ISysUiStateListener {
    public /* synthetic */ OplusSeparateQSManager this$0;

    @Override // com.android.systemui.plugins.statusbar.SysUiStateController.ISysUiStateListener
    public final void onFullscreenStateChanged(boolean z) {
        Iterator it = this.this$0.iSysUiStateCallbacks.iterator();
        while (it.hasNext()) {
            ((OplusSeparateQSPlugin.ISysUiStateListener) it.next()).onFullscreenStateChanged(z);
        }
    }
}
