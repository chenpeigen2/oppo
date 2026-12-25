package com.oplus.systemui.subdisplay.aod.fullscreen;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSubFullscreenPolicy$mHideAodReceiver$1 implements IReceiverListener {
    public /* synthetic */ AodSubFullscreenPolicy this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        AodSubFullscreenPolicy aodSubFullscreenPolicy = this.this$0;
        LogUtil.i$default(LogUtil.TAG_AOD, "AodSubFullscreenPolicy", ListPopupWindow$$ExternalSyntheticOutline0.m(aodSubFullscreenPolicy.mHideReceiveCount.get(), "onReceive mHideAodReceiver count: "), null, 8);
        if (!AodData.getInstance(aodSubFullscreenPolicy.getMContext()).mIsTriggerByUser || aodSubFullscreenPolicy.mHideReceiveCount.get() >= 3) {
            AodData.getInstance(aodSubFullscreenPolicy.getMContext()).setHideFromReset(true);
            AodSubFullscreenPolicy.access$hideAod(aodSubFullscreenPolicy);
        } else {
            aodSubFullscreenPolicy.mHideReceiveCount.addAndGet(1);
            aodSubFullscreenPolicy.cancelHideAlarm();
            aodSubFullscreenPolicy.setHideAlarm();
        }
    }
}
