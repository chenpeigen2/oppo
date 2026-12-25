package com.oplus.systemui.qs.pipeline.data.event;

import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomizeModifyQsTilesEvent$modifyTilesSignal$1$observer$1 implements OplusDevicepolicyManager.OplusDevicePolicyObserver {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onOplusDevicePolicyUpdate(String str, List list) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "CustomizeModifyQsTilesEvent-->".concat("list: " + list));
        }
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(list);
    }

    public final void onOplusDevicePolicyUpdate(String str, String str2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("value: ", str2, "CustomizeModifyQsTilesEvent-->", "SystemUi--Statusbar");
        }
    }
}
