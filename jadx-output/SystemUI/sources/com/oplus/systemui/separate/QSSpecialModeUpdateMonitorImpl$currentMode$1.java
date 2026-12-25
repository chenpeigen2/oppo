package com.oplus.systemui.separate;

import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.shared.system.QuickStepContract;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSSpecialModeUpdateMonitorImpl$currentMode$1 implements NavigationModeController.ModeChangedListener {
    public /* synthetic */ QSSpecialModeUpdateMonitorImpl this$0;

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        QSSpecialModeUpdateMonitorImpl qSSpecialModeUpdateMonitorImpl = this.this$0;
        qSSpecialModeUpdateMonitorImpl.isGestureNavigation = QuickStepContract.isGesturalMode(i);
        Iterator it = qSSpecialModeUpdateMonitorImpl.listeners.iterator();
        while (it.hasNext()) {
            ((QSSpecialModeUpdateMonitor.IQSSpecialModeChangeListener) it.next()).onGestureModeChange();
        }
    }
}
