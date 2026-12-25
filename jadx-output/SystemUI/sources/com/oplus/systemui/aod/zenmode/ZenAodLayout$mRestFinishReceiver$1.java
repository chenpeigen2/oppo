package com.oplus.systemui.aod.zenmode;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.oplus.systemui.aod.zenmode.ZenAodLayout;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ZenAodLayout$mRestFinishReceiver$1 implements IReceiverListener {
    public /* synthetic */ ZenAodLayout this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "ZenAodLayout-->mRestFinishReceiver, rest aod finished");
        }
        ZenAodLayout zenAodLayout = this.this$0;
        ZenAodLayout.Companion companion = ZenAodLayout.Companion;
        zenAodLayout.changeStateTo(1, true);
    }
}
