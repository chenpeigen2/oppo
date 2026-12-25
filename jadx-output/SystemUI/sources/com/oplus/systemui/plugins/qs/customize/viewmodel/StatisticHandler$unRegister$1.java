package com.oplus.systemui.plugins.qs.customize.viewmodel;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatisticHandler$unRegister$1 implements Runnable {
    public /* synthetic */ StatisticHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.this$0.getContextInstance().getSysUiContext().unregisterReceiver(this.this$0.receiver);
        } catch (IllegalArgumentException e) {
            LogUtil.i$default("StatisticHandler", "Receiver not registered::" + e, null, null, 12);
        }
    }
}
