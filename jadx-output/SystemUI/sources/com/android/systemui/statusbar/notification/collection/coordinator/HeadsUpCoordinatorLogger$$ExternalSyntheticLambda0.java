package com.android.systemui.statusbar.notification.collection.coordinator;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CursorUtil$$ExternalSyntheticOutline0.m("NotificationEntry mismatch in ", logMessage.getStr1(), " for key ", logMessage.getStr2());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("requesting promoted entry to show heads up: ", logMessage.getStr1());
            case 2:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "evaluating groups for alert transfer: ");
            case 3:
                return CursorUtil$$ExternalSyntheticOutline0.m("updated entry no longer qualifies for full screen intent: ", logMessage.getStr1(), " because ", logMessage.getStr2());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("could not find promoted entry, so not showing heads up: ", logMessage.getStr1());
            case 5:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                String str2 = logMessage.getStr2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("updating entry via ranking applied: ", str1, " updated shouldHeadsUp=", bool1, " because ");
                sbM.append(str2);
                return sbM.toString();
            case 6:
                return CursorUtil$$ExternalSyntheticOutline0.m("will not evaluate posted entry ", logMessage.getStr1(), ": reason=", logMessage.getStr2());
            case 7:
                return CursorUtil$$ExternalSyntheticOutline0.m("updating entry to launch full screen intent: ", logMessage.getStr1(), " because ", logMessage.getStr2());
            case 8:
                return FileProvider$$ExternalSyntheticOutline0.m("requesting promoted entry to hide heads up: ", logMessage.getStr1());
            case 9:
                String str12 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "evaluating group for alert transfer: ", str12, " numPostedEntries=", " logicalGroupSize=");
                sbM4621m.append(int2);
                return sbM4621m.toString();
            case 10:
                String str13 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("will evaluate posted entry ", str13, ": reason=", str22, " shouldHeadsUpEver="), logMessage.getBool1(), " shouldHeadsUpAgain=", logMessage.getBool2());
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("marked group summary as interrupted: ", logMessage.getStr1(), " for alert transfer to child: ", logMessage.getStr2());
        }
    }
}
