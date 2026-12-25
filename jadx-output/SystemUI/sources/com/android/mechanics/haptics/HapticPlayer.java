package com.android.mechanics.haptics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface HapticPlayer {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final HapticPlayer NoPlayer = new HapticPlayer$Companion$NoPlayer$1();

        public final HapticPlayer getNoPlayer() {
            return NoPlayer;
        }
    }

    default long getPlaybackIntervalNanos() {
        return 0L;
    }

    void playBreakpointHaptics(BreakpointHaptics breakpointHaptics, float f, float f2);

    void playSegmentHaptics(SegmentHaptics segmentHaptics, float f, float f2);
}
