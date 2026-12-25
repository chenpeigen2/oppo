package com.android.systemui.statusbar.phone;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarterLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("(3/5) handleNotificationClickAfterPanelCollapsed: ", logMessage.getStr1());
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("Notification ", logMessage.getStr1(), " has fullScreenIntent; sending fullScreenIntent ", logMessage.getStr2());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("No Fullscreen intent: suppressed by VR mode: ", logMessage.getStr1());
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("onNotificationClicked called for non-clickable notification! ", logMessage.getStr1());
            case 4:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("(1/5) onNotificationClicked: ", str1, " isHeadsUpState: ", bool1, " isKeyguardVisible: "), logMessage.getBool2(), " isPanelExpanded: ", logMessage.getBool3());
            case 5:
                String str2 = logMessage.getStr2();
                String str12 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("(5/5) Started intent ", str2, " for notification ", str12, " with result code ");
                sbM.append(int1);
                return sbM.toString();
            case 6:
                return FileProvider$$ExternalSyntheticOutline0.m("(4/5) startNotificationIntent: ", logMessage.getStr1());
            case 7:
                return FileProvider$$ExternalSyntheticOutline0.m("Closing remote input for ", logMessage.getStr1());
            case 8:
                return Bundler$$ExternalSyntheticOutline0.m("Expanding bubble for ", logMessage.getStr1(), " (rather than firing intent)");
            case 9:
                return FileProvider$$ExternalSyntheticOutline0.m("Sending contentIntentFailed: ", logMessage.getStr1());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("(2/5) handleNotificationClickAfterKeyguardDismissed: ", logMessage.getStr1());
        }
    }
}
