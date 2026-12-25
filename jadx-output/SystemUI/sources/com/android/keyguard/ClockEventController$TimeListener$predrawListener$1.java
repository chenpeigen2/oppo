package com.android.keyguard;

import android.view.ViewTreeObserver;
import com.android.keyguard.ClockEventController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$TimeListener$predrawListener$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ ClockEventController.TimeListener this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.this$0.getClockFace().getEvents().onTimeTick();
        return true;
    }
}
