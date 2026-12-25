package com.oplus.systemui.shared.clocks;

import android.os.SystemClock;
import com.oplus.systemui.shared.clocks.RedTextClock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RedTextClock$mTicker$1 implements Runnable {
    public /* synthetic */ RedTextClock this$0;

    @Override // java.lang.Runnable
    public final void run() {
        RedTextClock redTextClock = this.this$0;
        RedTextClock.Companion companion = RedTextClock.Companion;
        redTextClock.onTimeChanged();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.this$0.getHandler().postAtTime(this, (1000 - (jUptimeMillis % 1000)) + jUptimeMillis);
    }
}
