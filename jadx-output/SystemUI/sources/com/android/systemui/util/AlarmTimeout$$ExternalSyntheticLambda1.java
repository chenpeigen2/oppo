package com.android.systemui.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AlarmTimeout$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AlarmTimeout f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;

    @Override // java.lang.Runnable
    public final void run() {
        AlarmTimeout alarmTimeout = this.f$0;
        alarmTimeout.mAlarmManager.setExact(this.f$1, this.f$2 + this.f$3, alarmTimeout.mTag, alarmTimeout, alarmTimeout.mHandler);
    }
}
