package com.android.systemui.media.controls.ui.viewmodel;

import android.media.session.PlaybackState;
import android.os.SystemClock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SeekBarViewModelKt {
    private static final String TAG = "SeekBarViewModel";
    private static final String TRACE_POSITION_NAME = "SeekBarPollingPosition";
    public static long mOldUpdateTime;

    public static final long access$computePosition(PlaybackState playbackState, long j) {
        long position = playbackState.getPosition();
        if (playbackState.getState() != 3 && playbackState.getState() != 4 && playbackState.getState() != 5) {
            return position;
        }
        long lastPositionUpdateTime = playbackState.getLastPositionUpdateTime();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (lastPositionUpdateTime <= 0) {
            return position;
        }
        long position2 = playbackState.getPosition() + ((long) (playbackState.getPlaybackSpeed() * (jElapsedRealtime - lastPositionUpdateTime)));
        if (j >= 0 && position2 > j) {
            return j;
        }
        if (position2 < 0) {
            return 0L;
        }
        return position2;
    }
}
