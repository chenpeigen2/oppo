package com.android.systemui.statusbar.notification.collection.coordinator;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("New notif is top heads up: ", logMessage.getStr1(), " wasUnseen=", logMessage.getBool1());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Unseen notif added: ", logMessage.getStr1());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("Unseen notif removed: ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("Unseen notif updated: ", logMessage.getStr1());
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Heads up notif has been seen: ", logMessage.getStr1(), " wasUnseen=", logMessage.getBool1());
            case 5:
                return (logMessage.getBool1() ? "Start" : "Stop").concat(" tracking unseen notifications because of settings change.");
            default:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Shade expanded. Notifications marked as seen: ");
        }
    }
}
