package com.oplus.systemui.shared.clocks;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RedHorizontalSingleClockController$RedHorizontalSingleClockFaceController$events$1 extends OplusClockFaceEvents {
    public /* synthetic */ RedHorizontalSingleClockController this$0;

    @Override // com.oplus.systemui.shared.clocks.OplusClockFaceEvents, com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onTimeTick() throws NumberFormatException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "RedHorizontalSingleClockController-->onTimeTick");
        }
        RedHorizontalSingleClockView redHorizontalSingleClockView = this.this$0.mLockClockContainer;
        if (redHorizontalSingleClockView != null) {
            redHorizontalSingleClockView.refresh();
        }
    }
}
