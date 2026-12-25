package com.android.systemui.doze;

import android.app.AlarmManager;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.Formatter;
import android.util.Log;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeUi$$ExternalSyntheticLambda0 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ DozeUi f$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        DozeUi dozeUi = this.f$0;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - dozeUi.mLastTimeTickElapsed;
        if (jElapsedRealtime > 90000) {
            String shortElapsedTime = Formatter.formatShortElapsedTime(dozeUi.mContext, jElapsedRealtime);
            dozeUi.mDozeLog.mLogger.logMissedTick(shortElapsedTime);
            Log.e("DozeMachine", "Missed AOD time tick by " + shortElapsedTime);
        }
        Handler handler = dozeUi.mHandler;
        WakeLock wakeLock = dozeUi.mWakeLock;
        DozeHost dozeHost = dozeUi.mHost;
        Objects.requireNonNull(dozeHost);
        DozeUi$$ExternalSyntheticLambda1 dozeUi$$ExternalSyntheticLambda1 = new DozeUi$$ExternalSyntheticLambda1();
        dozeUi$$ExternalSyntheticLambda1.f$0 = dozeHost;
        VarHandle.storeStoreFence();
        handler.post(wakeLock.wrap(dozeUi$$ExternalSyntheticLambda1));
        dozeUi.mTimeTickScheduled = false;
        dozeUi.scheduleTimeTick();
    }
}
