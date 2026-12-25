package com.oplus.systemui.notification.statistic;

import android.app.AlarmManager;
import android.content.Context;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomRowTrackLinkHelper$startScheduleAlarm$1 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ Context $context;
    public /* synthetic */ CustomRowTrackLinkHelper this$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        CustomRowTrackLinkHelper customRowTrackLinkHelper = this.this$0;
        Context context = this.$context;
        ThreadManager companion = ThreadManager.Companion.getInstance();
        CustomRowTrackLinkHelper$$ExternalSyntheticLambda1 customRowTrackLinkHelper$$ExternalSyntheticLambda1 = new CustomRowTrackLinkHelper$$ExternalSyntheticLambda1();
        customRowTrackLinkHelper$$ExternalSyntheticLambda1.f$0 = customRowTrackLinkHelper;
        customRowTrackLinkHelper$$ExternalSyntheticLambda1.f$1 = context;
        VarHandle.storeStoreFence();
        companion.postInThread(customRowTrackLinkHelper$$ExternalSyntheticLambda1);
        this.this$0.scheduleAlarm();
    }
}
