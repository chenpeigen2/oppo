package com.oplus.systemui.separate;

import android.view.Display;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.settings.DisplayTracker;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSSpecialModeUpdateMonitorImpl$displayChangeListener$1 implements DisplayTracker.Callback {
    public /* synthetic */ QSSpecialModeUpdateMonitorImpl this$0;

    @Override // com.android.systemui.settings.DisplayTracker.Callback
    public final void onDisplayChanged(int i) {
        int rotation;
        QSSpecialModeUpdateMonitorImpl qSSpecialModeUpdateMonitorImpl = this.this$0;
        Display display = qSSpecialModeUpdateMonitorImpl.context.getDisplay();
        if (i != display.getDisplayId() || qSSpecialModeUpdateMonitorImpl.lastRotation == (rotation = display.getRotation())) {
            return;
        }
        qSSpecialModeUpdateMonitorImpl.lastRotation = rotation;
        Iterator it = qSSpecialModeUpdateMonitorImpl.listeners.iterator();
        while (it.hasNext()) {
            ((QSSpecialModeUpdateMonitor.IQSSpecialModeChangeListener) it.next()).onDisplayRotationChanged(rotation);
        }
    }
}
