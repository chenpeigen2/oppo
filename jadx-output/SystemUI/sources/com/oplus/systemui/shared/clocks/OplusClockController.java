package com.oplus.systemui.shared.clocks;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.widget.FrameLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusClockController implements ClockController {
    private final Context context;
    private final OplusClockFaceController largeClock = new OplusClockFaceController() { // from class: com.oplus.systemui.shared.clocks.OplusClockController$largeClock$1
        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
        public OplusClockFaceEvents getEvents() {
            return new OplusClockController$largeClock$1$events$1();
        }

        @Override // com.oplus.systemui.shared.clocks.OplusClockFaceController, com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
        public View getView() {
            return new FrameLayout(this.this$0.getContext());
        }
    };

    public OplusClockController(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void dump(PrintWriter printWriter) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public int getClockOffsetY() {
        return 0;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public abstract ClockConfig getConfig();

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public abstract ClockEvents getEvents();

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public abstract OplusClockFaceController getSmallClock();

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void initialize(boolean z, float f, float f2) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void updateContext(Configuration configuration) {
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public OplusClockFaceController getLargeClock() {
        return this.largeClock;
    }
}
