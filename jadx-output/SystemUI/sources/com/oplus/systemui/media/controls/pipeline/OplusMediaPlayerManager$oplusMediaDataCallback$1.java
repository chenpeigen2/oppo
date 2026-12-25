package com.oplus.systemui.media.controls.pipeline;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.media.OplusMediaPlayerInfo;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaPlayerManager$oplusMediaDataCallback$1 implements OplusMediaDataManagerEx.OplusMediaDataCallBack {
    public /* synthetic */ OplusMediaPlayerManager this$0;

    @Override // com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx.OplusMediaDataCallBack
    public final void onPlayerInfoChange(List list) {
        boolean zIsEmpty = list.isEmpty();
        OplusMediaPlayerManager oplusMediaPlayerManager = this.this$0;
        if (zIsEmpty) {
            OplusMediaPlayerManager$logMedia$1 oplusMediaPlayerManager$logMedia$1 = new OplusMediaPlayerManager$logMedia$1();
            oplusMediaPlayerManager$logMedia$1.$info = "onPlayerInfoChange mediaPlayerInfos is empty";
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug(OplusMediaPlayerManager.TAG, oplusMediaPlayerManager$logMedia$1);
            oplusMediaPlayerManager.getOplusMediaDataModelImpl().startObserveEvent();
            return;
        }
        oplusMediaPlayerManager.oplusMediaPlayerDataInfoList.clear();
        for (OplusMediaPlayerInfo oplusMediaPlayerInfo : CollectionsKt___CollectionsKt.reversed(list)) {
            String strM = CursorUtil$$ExternalSyntheticOutline0.m("onPlayerInfoChange mediaPlayerInfos:", oplusMediaPlayerInfo.getPlayerId(), ", ", oplusMediaPlayerInfo.getPackageName());
            OplusMediaPlayerManager$logMedia$1 oplusMediaPlayerManager$logMedia$12 = new OplusMediaPlayerManager$logMedia$1();
            oplusMediaPlayerManager$logMedia$12.$info = strM;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug(OplusMediaPlayerManager.TAG, oplusMediaPlayerManager$logMedia$12);
            oplusMediaPlayerManager.oplusMediaPlayerDataInfoList.add(oplusMediaPlayerInfo);
            oplusMediaPlayerManager.getOplusMediaDataModelImpl().requestMediaMetadata(oplusMediaPlayerInfo.getPlayerId());
        }
        oplusMediaPlayerManager.notifyMediaPlayerDataInfoChanged(OsBinderCacheUtils.getCurrentUserId(), oplusMediaPlayerManager.oplusMediaPlayerDataInfoList);
        oplusMediaPlayerManager.getOplusMediaDataModelImpl().startObserveEvent();
    }
}
