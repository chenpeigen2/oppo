package com.oplus.systemui.statusbar.pipeline.mobile.data;

import android.util.Log;
import com.android.systemui.statusbar.policy.PolicyObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1 implements PolicyObserver.IconBlockCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.policy.PolicyObserver.IconBlockCallback
    public final void onChanged(List list) {
        OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl = this.this$0;
        oplusMobileConnectionsRepositoryImpl.blockListIcons.clear();
        oplusMobileConnectionsRepositoryImpl.blockListIcons.addAll(list);
        boolean zContains = oplusMobileConnectionsRepositoryImpl.blockListIcons.contains(oplusMobileConnectionsRepositoryImpl.slotMobile);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusMobileConnectionsRepository-->".concat("isSatelliteForbid:" + zContains + " blockList:" + oplusMobileConnectionsRepositoryImpl.blockListIcons));
        }
        oplusMobileConnectionsRepositoryImpl.logger.logOnIconBlockCallbackChanged(zContains, oplusMobileConnectionsRepositoryImpl.blockListIcons);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(zContains));
    }
}
