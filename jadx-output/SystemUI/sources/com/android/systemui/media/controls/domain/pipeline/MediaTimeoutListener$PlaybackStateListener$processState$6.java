package com.android.systemui.media.controls.domain.pipeline;

import android.os.SystemClock;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;
import com.android.systemui.util.AlarmTimeout;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaTimeoutListener$PlaybackStateListener$processState$6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaTimeoutListener.PlaybackStateListener this$0;
    public /* synthetic */ MediaTimeoutListener this$1;

    public /* synthetic */ MediaTimeoutListener$PlaybackStateListener$processState$6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (!this.this$0.isPlaying$1()) {
                    ((SystemClockImpl) this.this$1.systemClock).getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime > this.this$0.getExpiration()) {
                        OplusNotificationLogger.logAodMediaPanel("MediaTimeoutListener", "timeout by cancellation (post delay)");
                        AlarmTimeout timeTicker = this.this$0.getTimeTicker();
                        if (timeTicker != null) {
                            timeTicker.cancel();
                        }
                        this.this$0.doTimeout();
                        break;
                    } else {
                        MediaTimeoutListener.PlaybackStateListener playbackStateListener = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            long expiration = playbackStateListener.getExpiration();
                            String key = playbackStateListener.getKey();
                            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jElapsedRealtime, "timeout by cancellation ignored: not expired yet, nowTime=", ", expiration=");
                            sbM.append(expiration);
                            sbM.append(", key=");
                            sbM.append(key);
                            sbM.append(", this=");
                            sbM.append(playbackStateListener);
                            Log.d("SystemUi--Notification", "MediaTimeoutListener-->".concat(sbM.toString()));
                            break;
                        }
                    }
                } else {
                    MediaTimeoutListener.PlaybackStateListener playbackStateListener2 = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "MediaTimeoutListener-->".concat("timeout by cancellation ignored: media is playing, key=" + playbackStateListener2.getKey() + ", this=" + playbackStateListener2));
                        break;
                    }
                }
                break;
            case 1:
                this.this$1.getSessionCallback().invoke(this.this$0.getKey());
                break;
            default:
                this.this$1.getTimeoutCallback().invoke(this.this$0.getKey(), Boolean.valueOf(this.this$0.getTimedOut()));
                break;
        }
    }
}
