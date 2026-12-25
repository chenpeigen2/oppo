package com.android.keyguard;

import android.view.View;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$connectClock$11 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ClockController $clock;
    public /* synthetic */ ClockEventController this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$clock.getEvents().onTimeFormatChanged(this.this$0.getTimeFormatKind(null));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
