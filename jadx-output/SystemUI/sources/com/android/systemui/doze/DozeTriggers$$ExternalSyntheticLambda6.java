package com.android.systemui.doze;

import android.os.SystemClock;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda6 implements Consumer {
    public /* synthetic */ DozeTriggers f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Consumer f$3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeTriggers dozeTriggers = this.f$0;
        long j = this.f$1;
        int i = this.f$2;
        Consumer consumer = this.f$3;
        Boolean bool = (Boolean) obj;
        boolean z = DozeTriggers.sWakeDisplaySensorState;
        long jUptimeMillis = SystemClock.uptimeMillis();
        DozeLog dozeLog = dozeTriggers.mDozeLog;
        boolean z2 = (bool == null || !bool.booleanValue()) ? 0 : 1;
        dozeLog.mLogger.logProximityResult(i, jUptimeMillis - j, z2);
        dozeLog.mProxStats[i][!z2].mCount++;
        consumer.accept(bool);
        dozeTriggers.mWakeLock.release("DozeTriggers");
    }
}
