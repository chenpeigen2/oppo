package com.android.systemui.media.controls.domain.pipeline;

import android.os.SystemClock;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;
import com.android.systemui.util.AlarmTimeout;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Pair;
import kotlin.collections.MapsKt___MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaTimeoutListener$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ MediaTimeoutListener this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        MediaTimeoutListener mediaTimeoutListener = this.this$0;
        mediaTimeoutListener.isScreenOn = false;
        if (mediaTimeoutListener.mediaTimeoutNeedAlarm) {
            for (Pair pair : MapsKt___MapsKt.toList(mediaTimeoutListener.mediaListeners)) {
                String str = (String) pair.component1();
                MediaTimeoutListener.PlaybackStateListener playbackStateListener = (MediaTimeoutListener.PlaybackStateListener) pair.component2();
                if (playbackStateListener.getTimeTicker() != null) {
                    long expiration = playbackStateListener.getExpiration();
                    ((SystemClockImpl) mediaTimeoutListener.systemClock).getClass();
                    if (expiration > SystemClock.elapsedRealtime()) {
                        long expiration2 = playbackStateListener.getExpiration();
                        ((SystemClockImpl) mediaTimeoutListener.systemClock).getClass();
                        long jElapsedRealtime = expiration2 - SystemClock.elapsedRealtime();
                        if (jElapsedRealtime > 0) {
                            long j = jElapsedRealtime + 10000;
                            OplusNotificationLogger.logAodMediaPanel("MediaTimeoutListener", "schedule " + j + " ms timeout ticker. screen off. key=" + str);
                            AlarmTimeout timeTicker = playbackStateListener.getTimeTicker();
                            if (timeTicker != null) {
                                timeTicker.schedule(1, 2, j);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        MediaTimeoutListener mediaTimeoutListener = this.this$0;
        mediaTimeoutListener.isScreenOn = true;
        for (Pair pair : MapsKt___MapsKt.toList(mediaTimeoutListener.mediaListeners)) {
            String str = (String) pair.component1();
            MediaTimeoutListener.PlaybackStateListener playbackStateListener = (MediaTimeoutListener.PlaybackStateListener) pair.component2();
            if (playbackStateListener.getCancellation() != null) {
                long expiration = playbackStateListener.getExpiration();
                ((SystemClockImpl) mediaTimeoutListener.systemClock).getClass();
                if (expiration <= SystemClock.elapsedRealtime()) {
                    OplusNotificationLogger.logAodMediaPanel("MediaTimeoutListener", "doTimeout into sreen on");
                    AlarmTimeout timeTicker = playbackStateListener.getTimeTicker();
                    if (timeTicker != null) {
                        timeTicker.cancel();
                    }
                    playbackStateListener.expireMediaTimeout(str, "timeout happened while screen off");
                    playbackStateListener.doTimeout();
                }
            }
        }
    }
}
