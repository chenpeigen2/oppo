package com.android.systemui.util;

import android.app.AlarmManager;
import android.os.Handler;
import android.os.SystemClock;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AlarmTimeout implements AlarmManager.OnAlarmListener {
    public final AlarmManager mAlarmManager;
    public final Handler mHandler;
    public final AlarmManager.OnAlarmListener mListener;
    public boolean mScheduled;
    public final String mTag;

    public AlarmTimeout(AlarmManager alarmManager, AlarmManager.OnAlarmListener onAlarmListener, String str, Handler handler) {
        this.mAlarmManager = alarmManager;
        this.mListener = onAlarmListener;
        this.mTag = str;
        this.mHandler = handler;
    }

    public final void cancel() {
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NOTIFICATION, com.oplus.flashback.base.AlarmTimeout.TAG, new StringBuilder("cancel mScheduled = "), this.mScheduled);
        }
        if (this.mScheduled) {
            Handler workHandler = KeyguardThreadUtil.getWorkHandler();
            AlarmTimeout$$ExternalSyntheticLambda0 alarmTimeout$$ExternalSyntheticLambda0 = new AlarmTimeout$$ExternalSyntheticLambda0();
            alarmTimeout$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            workHandler.post(alarmTimeout$$ExternalSyntheticLambda0);
            this.mScheduled = false;
        }
    }

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NOTIFICATION, com.oplus.flashback.base.AlarmTimeout.TAG, new StringBuilder("onAlarm mScheduled = "), this.mScheduled);
        }
        if (this.mScheduled) {
            this.mScheduled = false;
            this.mListener.onAlarm();
        }
    }

    public final boolean schedule(int i, int i2, long j) {
        if (i != 1) {
            if (i != 2) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Illegal mode: "));
                return false;
            }
            if (this.mScheduled) {
                cancel();
            }
        } else if (this.mScheduled) {
            return false;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, com.oplus.flashback.base.AlarmTimeout.TAG, "set exact alarm");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Handler workHandler = KeyguardThreadUtil.getWorkHandler();
        AlarmTimeout$$ExternalSyntheticLambda1 alarmTimeout$$ExternalSyntheticLambda1 = new AlarmTimeout$$ExternalSyntheticLambda1();
        alarmTimeout$$ExternalSyntheticLambda1.f$0 = this;
        alarmTimeout$$ExternalSyntheticLambda1.f$1 = i2;
        alarmTimeout$$ExternalSyntheticLambda1.f$2 = jElapsedRealtime;
        alarmTimeout$$ExternalSyntheticLambda1.f$3 = j;
        VarHandle.storeStoreFence();
        workHandler.post(alarmTimeout$$ExternalSyntheticLambda1);
        this.mScheduled = true;
        return true;
    }
}
