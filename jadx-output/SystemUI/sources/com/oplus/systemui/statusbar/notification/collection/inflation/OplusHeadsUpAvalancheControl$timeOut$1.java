package com.oplus.systemui.statusbar.notification.collection.inflation;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHeadsUpAvalancheControl$timeOut$1 implements Runnable {
    public /* synthetic */ OplusHeadsUpAvalancheControl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.getNext() != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusHeadsUpAvalancheControl-->time out: but has next");
            }
            this.this$0.showNext();
        }
    }
}
