package com.oplus.systemui.keyguard.data.widgetinfo;

import android.app.AlarmManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WidgetInfoUploadHelper$initDailyAlarm$1 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ WidgetInfoUploadHelper this$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        WidgetInfoUploadHelper.access$uploadDailyWidgetInfoData(this.this$0);
    }
}
