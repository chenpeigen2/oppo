package com.android.systemui.media.controls.domain.pipeline;

import android.app.AlarmManager;
import android.media.session.PlaybackState;
import android.os.SystemClock;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTimeoutListener$PlaybackStateListener$processState$7 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ MediaTimeoutListener.PlaybackStateListener this$0;
    public /* synthetic */ MediaTimeoutListener this$1;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        MediaTimeoutListener.PlaybackStateListener playbackStateListener = this.this$0;
        OplusNotificationLogger.logAodMediaPanel("MediaTimeoutListener", "timeout by timeTicker (alarm) this=" + playbackStateListener + " key=" + playbackStateListener.getKey());
        MediaTimeoutListener mediaTimeoutListener = this.this$1;
        MediaTimeoutListener.PlaybackStateListener playbackStateListener2 = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            ((SystemClockImpl) mediaTimeoutListener.systemClock).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long expiration = playbackStateListener2.getExpiration();
            PlaybackState lastState = playbackStateListener2.getLastState();
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jElapsedRealtime, "invoke alarm nowTime = ", ", expiration = ");
            sbM.append(expiration);
            sbM.append(" lastState = ");
            sbM.append(lastState);
            sbM.append(" this=");
            sbM.append(playbackStateListener2);
            Log.d("SystemUi--Notification", "MediaTimeoutListener-->".concat(sbM.toString()));
        }
        ((SystemClockImpl) this.this$1.systemClock).getClass();
        if (SystemClock.elapsedRealtime() > this.this$0.getExpiration()) {
            this.this$0.doTimeout();
        }
    }
}
