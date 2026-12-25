package com.oplus.systemui.separate;

import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSSpecialModeUpdateMonitorImpl$keyguardStateCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ QSSpecialModeUpdateMonitorImpl this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        Iterator it = this.this$0.listeners.iterator();
        while (it.hasNext()) {
            ((QSSpecialModeUpdateMonitor.IQSSpecialModeChangeListener) it.next()).onKeyguardShowingChanged();
        }
    }
}
