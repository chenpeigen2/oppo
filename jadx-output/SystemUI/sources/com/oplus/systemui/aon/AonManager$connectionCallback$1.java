package com.oplus.systemui.aon;

import android.os.Handler;
import android.util.Log;
import com.aiunit.aon.common.ConnectionCallback;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AonManager$connectionCallback$1 implements ConnectionCallback {
    public /* synthetic */ AonManager this$0;

    @Override // com.aiunit.aon.common.ConnectionCallback
    public final void onServiceConnect() {
        AonManager aonManager = this.this$0;
        Handler handler = aonManager.backgroundHandler;
        if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "AonManager-->onServiceConnect");
        }
        if (aonManager.aonActivatedControllers.isEmpty()) {
            return;
        }
        if ((handler == null ? null : handler).hasCallbacks(aonManager.startUpAction)) {
            return;
        }
        if (handler == null) {
            handler = null;
        }
        handler.post(aonManager.startUpAction);
    }

    @Override // com.aiunit.aon.common.ConnectionCallback
    public final void onServiceDisconnect() {
        if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "AonManager-->onServiceDisconnect");
        }
        this.this$0.destroyAon();
    }
}
