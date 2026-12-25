package com.android.systemui.statusbar.window;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarWindowControllerImpl$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "ForcedVisible set to " + logMessage.getBool1();
            case 1:
                return "OngoingProcessRequiresVisible set to " + logMessage.getBool1();
            case 2:
                return "Status bar window state(display=" + logMessage.getInt1() + ").  ForcedVisible=" + logMessage.getBool1() + " LaunchAnimRunning=" + logMessage.getBool2() + " OngoingProcessRequiresVisible=" + logMessage.getBool3();
            default:
                return "LaunchAnimRunning set to " + logMessage.getBool1();
        }
    }
}
