package com.oplus.systemui.common.service;

import android.os.Handler;
import android.os.Message;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RecoveryService$ServerHandler extends Handler {
    public RecoveryService$RecoveryTask mTask;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        RecoveryService$RecoveryTask recoveryService$RecoveryTask = this.mTask;
        if (recoveryService$RecoveryTask != null) {
            try {
                recoveryService$RecoveryTask.execute(message.replyTo);
            } catch (IllegalStateException e) {
                LogUtil.e(LogUtil.TAG_COMMON, "RecoveryService", "mTask execute failed, e:" + e);
            }
        }
    }
}
