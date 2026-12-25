package androidx.media3.common;

import androidx.media3.common.Timeline;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final Timeline timeline;
    public final int windowIndex = -1;
    public final long positionMs = -9223372036854775807L;

    public IllegalSeekPositionException(Timeline.RemotableTimeline remotableTimeline) {
        this.timeline = remotableTimeline;
    }
}
