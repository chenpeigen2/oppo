package com.android.systemui.statusbar.notification.collection.coordinator;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("Tracking new notification for lockscreen seen duration threshold: ", ((LogMessage) obj).getStr1());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("Unseen notif removed: ", ((LogMessage) obj).getStr1());
            case 2:
                return (((LogMessage) obj).getBool1() ? "Start" : "Stop").concat(" tracking unseen notifications.");
            case 3:
                LogMessage logMessage = (LogMessage) obj;
                return logMessage.getInt1() + " Notifications have been marked as seen now that device is unlocked. " + logMessage.getInt2() + " notifications remain unseen.";
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("UI showing unseen filter treatment: ", ((LogMessage) obj).getBool1());
            case 5:
                LogMessage logMessage2 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Tracking ", logMessage2.getInt1(), " unseen notifications for lockscreen seen duration threshold: ", logMessage2.getStr1());
            case 6:
                return ((NotificationEntry) obj).getKey();
            case 7:
                return FileProvider$$ExternalSyntheticOutline0.m("Notification marked as seen on lockscreen removed: ", ((LogMessage) obj).getStr1());
            case 8:
                return FileProvider$$ExternalSyntheticOutline0.m("Reset tracking updated notification for lockscreen seen duration threshold: ", ((LogMessage) obj).getStr1());
            case 9:
                LogMessage logMessage3 = (LogMessage) obj;
                String str1 = logMessage3.getStr1();
                String str2 = logMessage3.getStr2();
                long long1 = logMessage3.getLong1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Unseen notif updated: ", str1, ", source: ", str2, ", postTime: ");
                sbM.append(long1);
                return sbM.toString();
            case 10:
                LogMessage logMessage4 = (LogMessage) obj;
                return "Unseen notif added: " + logMessage4.getStr1() + ", postTime: " + logMessage4.getLong1();
            case 11:
                return FileProvider$$ExternalSyntheticOutline0.m("Unseen notif has become heads up: ", ((LogMessage) obj).getStr1());
            case 12:
                return Bundler$$ExternalSyntheticOutline0.m("Notification [", ((LogMessage) obj).getStr1(), "] on lockscreen will be marked as seen when unlocked.");
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Stop tracking removed notification for lockscreen seen duration threshold: ", ((LogMessage) obj).getStr1());
        }
    }
}
