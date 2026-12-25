package com.oplus.systemui.notification.envelope;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AutoOpenNotificationHandler {
    public final Object mLock;

    public AutoOpenNotificationHandler(Context context) {
        new BroadcastReceiver() { // from class: com.oplus.systemui.notification.envelope.AutoOpenNotificationHandler.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "AutoOpenNotificationHandler", "receive action: " + action + " start");
                }
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                synchronized (AutoOpenNotificationHandler.this.mLock) {
                    action.equals("android.intent.action.SCREEN_ON");
                }
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "AutoOpenNotificationHandler", "receive action: " + action + " end");
                }
            }
        };
        this.mLock = new Object();
    }
}
