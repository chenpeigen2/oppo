package com.oplus.systemui.subdisplay.aod.fullscreen;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSubFullscreenPolicy$timeUpdateReceiver$2$1 implements IReceiverListener {
    public /* synthetic */ AodSubFullscreenPolicy this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "AodSubFullscreenPolicy-->AOD_SUB_FULLSCREEN_UPDATE_TIME_ACTION received.");
        }
        if (AodData.getInstance(this.this$0.getMContext()).mAodIsInShow) {
            Consumer consumer = this.this$0.mUpdateCallback;
            if (consumer != null) {
                consumer.accept(4);
            }
            this.this$0.startAlarmTimeUpdate();
        }
    }
}
