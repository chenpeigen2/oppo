package com.android.keyguard;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$connectClock$10 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ClockController $clock;
    public Integer pastVisibility;
    public /* synthetic */ ClockEventController this$0;

    public final Integer getPastVisibility() {
        return this.pastVisibility;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$clock.getEvents().onTimeFormatChanged(this.this$0.getTimeFormatKind(null));
        ClockEventController clockEventController = this.this$0;
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        ClockEventController clockEventController2 = this.this$0;
        this.pastVisibility = Integer.valueOf(viewGroup.getVisibility());
        ClockEventController$connectClock$10$onViewAttachedToWindow$1$1 clockEventController$connectClock$10$onViewAttachedToWindow$1$1 = new ClockEventController$connectClock$10$onViewAttachedToWindow$1$1();
        clockEventController$connectClock$10$onViewAttachedToWindow$1$1.$frame = viewGroup;
        clockEventController$connectClock$10$onViewAttachedToWindow$1$1.this$0 = this;
        clockEventController$connectClock$10$onViewAttachedToWindow$1$1.this$1 = clockEventController2;
        VarHandle.storeStoreFence();
        clockEventController2.onGlobalLayoutListener = clockEventController$connectClock$10$onViewAttachedToWindow$1$1;
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(clockEventController2.onGlobalLayoutListener);
        clockEventController.smallClockFrame = viewGroup;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver;
        ViewGroup viewGroup = this.this$0.smallClockFrame;
        if (viewGroup == null || (viewTreeObserver = viewGroup.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this.this$0.onGlobalLayoutListener);
    }

    public final void setPastVisibility(Integer num) {
        this.pastVisibility = num;
    }
}
