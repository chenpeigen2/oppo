package com.heytap.mcs.extend.hangviews.core;

import com.heytap.mcs.extend.hangviews.config.HangViewsConfigRepository;
import com.heytap.mcs.extend.hangviews.history.HangViewsHistoryStore;
import com.heytap.mcs.extend.hangviews.util.HangViewsLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GroupNotificationHangViewsManager$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ GroupNotificationHangViewsManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        GroupNotificationHangViewsManager groupNotificationHangViewsManager = this.f$0;
        groupNotificationHangViewsManager.historyStore = new HangViewsHistoryStore(groupNotificationHangViewsManager.appContext);
        groupNotificationHangViewsManager.configRepository = new HangViewsConfigRepository(groupNotificationHangViewsManager.appContext);
        HangViewsLog.d("init done");
    }
}
