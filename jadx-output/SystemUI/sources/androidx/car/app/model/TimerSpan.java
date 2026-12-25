package androidx.car.app.model;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.car.app.annotations.CarProtocol;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public final class TimerSpan extends CarSpan {
    private static final long TWENTY_YEARS_IN_MS = 630720000000L;
    private final long mElapsedRealtimeMillis;

    private TimerSpan() {
        this.mElapsedRealtimeMillis = 0L;
    }

    public static TimerSpan create(long j) {
        long j2 = TWENTY_YEARS_IN_MS;
        if (j <= j2) {
            return new TimerSpan(j);
        }
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "The given start time [", "] cannot be larger than ");
        sbM.append(j2);
        throw new IllegalArgumentException(sbM.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TimerSpan) && this.mElapsedRealtimeMillis == ((TimerSpan) obj).mElapsedRealtimeMillis;
    }

    public long getElapsedRealtimeMillis() {
        return this.mElapsedRealtimeMillis;
    }

    public int hashCode() {
        return Long.hashCode(this.mElapsedRealtimeMillis);
    }

    public String toString() {
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.mElapsedRealtimeMillis, "]", new StringBuilder("[start: "));
    }

    private TimerSpan(long j) {
        this.mElapsedRealtimeMillis = j;
    }
}
