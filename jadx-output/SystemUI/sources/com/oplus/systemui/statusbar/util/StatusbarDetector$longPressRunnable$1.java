package com.oplus.systemui.statusbar.util;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StatusbarDetector$longPressRunnable$1 implements Runnable {
    public /* synthetic */ StatusbarDetector this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MotionEvent motionEvent = this.this$0.downEvent;
        if (motionEvent == null) {
            return;
        }
        StatusbarDetector statusbarDetector = this.this$0;
        statusbarDetector.tracking = false;
        statusbarDetector.listener.onLongPress(motionEvent);
    }
}
