package com.android.systemui.keyguard;

import android.app.AlarmManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardSliceProvider$$ExternalSyntheticLambda3 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ KeyguardSliceProvider f$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        this.f$0.updateNextAlarm();
    }
}
