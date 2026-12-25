package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((BuildScope) obj).toEvents(BroadcastDispatcher.broadcastFlow$default((BroadcastDispatcher) obj2, new IntentFilter("android.telephony.action.CARRIER_CONFIG_CHANGED"), (UserHandle) null, 0, (String) null, 14), TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.carrierConfigChangedEvent"));
            case 1:
                return ((BuildScope) obj).toEvents(BroadcastDispatcher.broadcastFlow$default((BroadcastDispatcher) obj2, new IntentFilter("android.intent.action.SERVICE_STATE"), (UserHandle) null, 0, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(7), 14), TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.serviceStateChangedEvent"));
            default:
                return ((BuildScope) obj).toState(((ConnectivityRepository) obj2).getDefaultConnections(), TaggingKt.nameTag("MobileConnectionsRepositoryKairos.defaultConnections"));
        }
    }
}
