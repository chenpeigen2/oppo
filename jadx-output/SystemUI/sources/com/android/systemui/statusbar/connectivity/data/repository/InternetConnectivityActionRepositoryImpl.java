package com.android.systemui.statusbar.connectivity.data.repository;

import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InternetConnectivityActionRepositoryImpl implements InternetConnectivityActionRepository {
    private final Flow internetConnectivityActionEvent;

    public InternetConnectivityActionRepositoryImpl(BroadcastDispatcher broadcastDispatcher) {
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.settings.panel.action.INTERNET_CONNECTIVITY"), (UserHandle) null, 0, (String) null, 14);
        InternetConnectivityActionRepositoryImpl$special$$inlined$map$1 internetConnectivityActionRepositoryImpl$special$$inlined$map$1 = new InternetConnectivityActionRepositoryImpl$special$$inlined$map$1();
        internetConnectivityActionRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        VarHandle.storeStoreFence();
        this.internetConnectivityActionEvent = internetConnectivityActionRepositoryImpl$special$$inlined$map$1;
    }

    @Override // com.android.systemui.statusbar.connectivity.data.repository.InternetConnectivityActionRepository
    public Flow getInternetConnectivityActionEvent() {
        return this.internetConnectivityActionEvent;
    }
}
