package com.oplus.systemui.notification.headsup.dagger;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.oplus.systemui.notification.log.OplusNotificationEchoTracker;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class HeadsUpModule_Companion_ProvideOplusHeadsUpLogBufferFactory implements Factory {
    public static LogBuffer provideOplusHeadsUpLogBuffer(DumpManager dumpManager, OplusNotificationEchoTracker oplusNotificationEchoTracker) {
        LogBuffer logBufferProvideOplusHeadsUpLogBuffer = HeadsUpModule.Companion.provideOplusHeadsUpLogBuffer(dumpManager, oplusNotificationEchoTracker);
        logBufferProvideOplusHeadsUpLogBuffer.getClass();
        return logBufferProvideOplusHeadsUpLogBuffer;
    }
}
