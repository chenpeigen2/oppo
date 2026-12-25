package com.android.keyguard;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.android.systemui.shared.regionsampling.RegionSampler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClockEventController$connectClock$10$onViewAttachedToWindow$1$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ ViewGroup $frame;
    public /* synthetic */ ClockEventController$connectClock$10 this$0;
    public /* synthetic */ ClockEventController this$1;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int visibility = this.$frame.getVisibility();
        Integer pastVisibility = this.this$0.getPastVisibility();
        if (pastVisibility != null && pastVisibility.intValue() == visibility) {
            return;
        }
        this.this$0.setPastVisibility(Integer.valueOf(visibility));
        if (visibility == 0) {
            RegionSampler smallRegionSampler = this.this$1.getSmallRegionSampler();
            if (smallRegionSampler != null) {
                smallRegionSampler.stopRegionSampler();
            }
            RegionSampler smallRegionSampler2 = this.this$1.getSmallRegionSampler();
            if (smallRegionSampler2 != null) {
                smallRegionSampler2.startRegionSampler();
            }
        }
    }
}
