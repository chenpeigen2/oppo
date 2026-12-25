package com.android.keyguard;

import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$clockListener$1 implements ClockEventListener {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
    /* renamed from: onBoundsChanged-6Tt3RLE, reason: not valid java name */
    public final void mo5122onBoundsChanged6Tt3RLE(long j, boolean z) {
        ClockEventController clockEventController = this.this$0;
        (z ? clockEventController.getLargeClockBounds() : clockEventController.getSmallClockBounds()).setValue(VRectF.m6343boximpl(j));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
    public final void onChangeComplete() {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
    /* renamed from: onMaxSizeChanged-wKagnMU, reason: not valid java name */
    public final void mo5123onMaxSizeChangedwKagnMU(long j, boolean z) {
        ClockEventController clockEventController = this.this$0;
        (z ? clockEventController.getLargeClockMaxSize() : clockEventController.getSmallClockMaxSize()).setValue(VPointF.m6258boximpl(j));
    }
}
