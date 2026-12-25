package com.oplus.vfxsdk.rsview;

import android.os.SystemClock;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpsControl {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FpsControl";
    private Long invalidateGap;
    public long lastInvalidateTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final boolean needInvalidate() {
        if (this.invalidateGap == null) {
            return true;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        Long l = this.invalidateGap;
        boolean z = false;
        if (l != null) {
            z = jElapsedRealtimeNanos - this.lastInvalidateTime >= l.longValue();
        }
        if (z) {
            this.lastInvalidateTime = jElapsedRealtimeNanos;
        }
        return z;
    }

    public final void setFPS(Integer num) {
        if (num == null || num.intValue() <= 0) {
            this.invalidateGap = null;
            Log.d(TAG, "invalidateGap null");
            return;
        }
        Long lValueOf = Long.valueOf(960000000 / num.intValue());
        this.invalidateGap = lValueOf;
        Log.d(TAG, "fps:" + num + ", invalidateGap:" + lValueOf);
    }
}
