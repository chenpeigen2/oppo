package androidx.compose.foundation.lazy.layout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Averages {
    public long applyTimeNanos;
    public long compositionTimeNanos;
    public long measureTimeNanos;
    public int nestedPrefetchCount;
    public long pauseTimeNanos;
    public long resumeTimeNanos;

    public static long calculateAverageTime(long j, long j2) {
        if (j2 == 0) {
            return j;
        }
        return (j / 4) + ((j2 / 4) * 3);
    }

    public final long getApplyTimeNanos() {
        return this.applyTimeNanos;
    }

    public final long getCompositionTimeNanos() {
        return this.compositionTimeNanos;
    }

    public final long getMeasureTimeNanos() {
        return this.measureTimeNanos;
    }

    public final int getNestedPrefetchCount() {
        return this.nestedPrefetchCount;
    }

    public final long getPauseTimeNanos() {
        return this.pauseTimeNanos;
    }

    public final long getResumeTimeNanos() {
        return this.resumeTimeNanos;
    }

    public final void setApplyTimeNanos(long j) {
        this.applyTimeNanos = j;
    }

    public final void setCompositionTimeNanos(long j) {
        this.compositionTimeNanos = j;
    }

    public final void setMeasureTimeNanos(long j) {
        this.measureTimeNanos = j;
    }

    public final void setNestedPrefetchCount(int i) {
        this.nestedPrefetchCount = i;
    }

    public final void setPauseTimeNanos(long j) {
        this.pauseTimeNanos = j;
    }

    public final void setResumeTimeNanos(long j) {
        this.resumeTimeNanos = j;
    }
}
