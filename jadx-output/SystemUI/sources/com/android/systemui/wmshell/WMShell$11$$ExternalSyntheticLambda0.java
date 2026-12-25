package com.android.systemui.wmshell;

import android.view.KeyEvent;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.wmshell.WMShell;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WMShell$11$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                WMShell wMShell = ((WMShell.AnonymousClass11) obj).this$0;
                ((SysUiStateImpl) wMShell.mSysUiState.setFlag(65536L, false)).commitUpdate(wMShell.mDisplayTracker.getDefaultDisplayId());
                break;
            case 1:
                WMShell wMShell2 = ((WMShell.AnonymousClass11) obj).this$0;
                ((SysUiStateImpl) wMShell2.mSysUiState.setFlag(65536L, true)).commitUpdate(wMShell2.mDisplayTracker.getDefaultDisplayId());
                break;
            case 2:
                WMShell wMShell3 = ((WMShell.AnonymousClass11) obj).this$0;
                ((SysUiStateImpl) wMShell3.mSysUiState.setFlag(65536L, true)).commitUpdate(wMShell3.mDisplayTracker.getDefaultDisplayId());
                break;
            default:
                ((WMShell.AnonymousClass10) obj).this$0.mCommandQueue.handleSystemKey(new KeyEvent(0, 281));
                break;
        }
    }
}
