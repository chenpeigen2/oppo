package com.android.keyguard;

import com.android.internal.colorextraction.ColorExtractor;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$colorsChangedListener$1 implements ColorExtractor.OnColorsChangedListener {
    public /* synthetic */ ClockEventController this$0;

    public final void onColorsChanged(ColorExtractor colorExtractor, int i) {
        ClockEvents events;
        ClockController clock = this.this$0.getClock();
        if (clock == null || (events = clock.getEvents()) == null) {
            return;
        }
        events.onColorChange();
    }
}
