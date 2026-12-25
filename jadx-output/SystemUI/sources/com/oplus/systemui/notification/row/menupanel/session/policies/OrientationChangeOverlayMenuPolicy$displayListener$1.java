package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.hardware.display.DisplayManager;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OrientationChangeOverlayMenuPolicy$displayListener$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ OrientationChangeOverlayMenuPolicy this$0;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        int iDefaultDisplayRotation;
        OrientationChangeOverlayMenuPolicy orientationChangeOverlayMenuPolicy;
        int i2;
        OverlayMenuInterruptSink overlayMenuInterruptSink;
        if (i == 0 && (iDefaultDisplayRotation = this.this$0.defaultDisplayRotation()) != (i2 = (orientationChangeOverlayMenuPolicy = this.this$0).lastRotation)) {
            orientationChangeOverlayMenuPolicy.lastRotation = iDefaultDisplayRotation;
            if (i2 < 0 || iDefaultDisplayRotation < 0 || ((iDefaultDisplayRotation - i2) + 4) % 4 != 2 || (overlayMenuInterruptSink = orientationChangeOverlayMenuPolicy.sink) == null) {
                return;
            }
            ((OverlayMenuSessionController$startWatching$sink$1) overlayMenuInterruptSink).interrupt(this.this$0.getId());
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
