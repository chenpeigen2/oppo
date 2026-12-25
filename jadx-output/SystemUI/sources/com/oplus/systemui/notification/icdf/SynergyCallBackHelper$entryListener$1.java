package com.oplus.systemui.notification.icdf;

import android.os.Handler;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.oplus.systemui.notification.icdf.SynergyCallBackHelper$updateRanking$1;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SynergyCallBackHelper$entryListener$1 implements NotifCollectionListener {
    public /* synthetic */ SynergyCallBackHelper this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "PC_Synergy-->onEntryRemoved");
        }
        synergyCallBackHelper.getMInflationStatesHelper().removeEntryInflationState(notificationEntry);
        Handler workHandler = synergyCallBackHelper.getWorkHandler();
        SynergyCallBackHelper$updateRanking$1.AnonymousClass1 anonymousClass1 = new SynergyCallBackHelper$updateRanking$1.AnonymousClass1(1);
        anonymousClass1.this$0 = synergyCallBackHelper;
        anonymousClass1.$rankingMap = notificationEntry;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onRankingApplied() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "PC_Synergy-->onRankingApplied");
        }
        SynergyCallBackHelper.access$updateRanking(this.this$0);
    }
}
