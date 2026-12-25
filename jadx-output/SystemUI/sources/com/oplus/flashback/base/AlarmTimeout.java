package com.oplus.flashback.base;

import android.app.AlarmManager;
import android.os.Handler;
import android.os.SystemClock;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AlarmTimeout implements AlarmManager.OnAlarmListener {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AlarmTimeout";
    private final AlarmManager mAlarmManager;
    private final Handler mHandler;
    private final AlarmManager.OnAlarmListener mOnAlarmListener;
    public boolean mScheduled;
    private final String mTag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public AlarmTimeout(AlarmManager alarmManager, AlarmManager.OnAlarmListener onAlarmListener, String str, Handler handler) {
        this.mAlarmManager = alarmManager;
        this.mOnAlarmListener = onAlarmListener;
        this.mTag = str;
        this.mHandler = handler;
    }

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        if (this.mScheduled) {
            this.mScheduled = false;
            this.mOnAlarmListener.onAlarm();
        }
    }

    public final boolean schedule(long j) {
        IllegalStateException illegalStateException;
        AlarmTimeout alarmTimeout;
        if (this.mScheduled) {
            try {
                this.mAlarmManager.cancel(this);
                this.mScheduled = false;
                try {
                    alarmTimeout = this;
                    try {
                        this.mAlarmManager.setExact(2, SystemClock.elapsedRealtime() + j, this.mTag, alarmTimeout, this.mHandler);
                        alarmTimeout.mScheduled = true;
                    } catch (IllegalStateException e) {
                        e = e;
                        illegalStateException = e;
                        alarmTimeout.mScheduled = false;
                        LogUtils.e(TAG, "schedule get an exception : " + illegalStateException.getMessage());
                        return alarmTimeout.mScheduled;
                    }
                } catch (IllegalStateException e2) {
                    e = e2;
                    alarmTimeout = this;
                }
            } catch (IllegalStateException e3) {
                illegalStateException = e3;
                alarmTimeout = this;
                alarmTimeout.mScheduled = false;
                LogUtils.e(TAG, "schedule get an exception : " + illegalStateException.getMessage());
                return alarmTimeout.mScheduled;
            }
        } else {
            alarmTimeout = this;
            this.mAlarmManager.setExact(2, SystemClock.elapsedRealtime() + j, this.mTag, alarmTimeout, this.mHandler);
            alarmTimeout.mScheduled = true;
        }
        return alarmTimeout.mScheduled;
    }

    public final boolean scheduleAtTime(long j) {
        IllegalStateException illegalStateException;
        AlarmTimeout alarmTimeout;
        if (this.mScheduled) {
            try {
                this.mAlarmManager.cancel(this);
                this.mScheduled = false;
                try {
                    alarmTimeout = this;
                    try {
                        this.mAlarmManager.setExact(2, j, this.mTag, alarmTimeout, this.mHandler);
                        alarmTimeout.mScheduled = true;
                    } catch (IllegalStateException e) {
                        e = e;
                        illegalStateException = e;
                        alarmTimeout.mScheduled = false;
                        LogUtils.e(TAG, "scheduleAtTime get an exception : " + illegalStateException.getMessage());
                        return alarmTimeout.mScheduled;
                    }
                } catch (IllegalStateException e2) {
                    e = e2;
                    alarmTimeout = this;
                }
            } catch (IllegalStateException e3) {
                illegalStateException = e3;
                alarmTimeout = this;
                alarmTimeout.mScheduled = false;
                LogUtils.e(TAG, "scheduleAtTime get an exception : " + illegalStateException.getMessage());
                return alarmTimeout.mScheduled;
            }
        } else {
            alarmTimeout = this;
            this.mAlarmManager.setExact(2, j, this.mTag, alarmTimeout, this.mHandler);
            alarmTimeout.mScheduled = true;
        }
        return alarmTimeout.mScheduled;
    }
}
