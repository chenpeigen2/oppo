package com.oplus.systemui.notification.headsup.dagger;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogcatEchoTracker;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpContainerWindow;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout;
import com.oplus.systemui.notification.log.OplusNotificationEchoTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class HeadsUpModule {
    private static final String BUFFER_NAME = "OplusHeadsUpLogBuffer";
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final HeadsUpLayout bindHeadsUpLayout(HeadsUpContainerWindow headsUpContainerWindow) {
            return headsUpContainerWindow.providerHeadsUpLayout();
        }

        public final LogBuffer provideOplusHeadsUpLogBuffer(DumpManager dumpManager, OplusNotificationEchoTracker oplusNotificationEchoTracker) {
            LogBuffer logBuffer = new LogBuffer(HeadsUpModule.BUFFER_NAME, 2000, (LogcatEchoTracker) oplusNotificationEchoTracker, false, 16);
            dumpManager.registerBuffer(HeadsUpModule.BUFFER_NAME, logBuffer);
            return logBuffer;
        }
    }
}
