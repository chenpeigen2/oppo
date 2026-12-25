package com.oplus.synergynotificationsdk.util;

import android.database.ContentObserver;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LogUtil$initLogSwitchObserver$1 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Log.d("OplusLog_SynergyNotificationSync_", "selfChange = " + z + "  oplusDebug = " + LogUtil.oplusDebug);
        LogUtil.oplusDebug = LogUtil.isOplusDebugEnable();
    }
}
