package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotifCollectionLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotifCollectionLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LogMessage logMessage = (LogMessage) obj;
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str2 = logMessage.getStr2();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "DISMISS Already Parent-Dismissed ", str1, " (", "/");
                sbM4621m.append(int2);
                sbM4621m.append(") with summary ");
                sbM4621m.append(str2);
                return sbM4621m.toString();
            case 1:
                LogMessage logMessage2 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage2.getInt2(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage2.getInt1(), "DISMISS Already Dismissed ", logMessage2.getStr1(), " (", "/"));
            case 2:
                LogMessage logMessage3 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("SystemServer cancelled: ", logMessage3.getStr1(), " reason=", NotifCollectionLoggerKt.cancellationReasonDebugString(logMessage3.getInt1()));
            case 3:
                return FileProvider$$ExternalSyntheticOutline0.m("ERROR suppressed due to initialization forgiveness: ", ((LogMessage) obj).getStr1());
            case 4:
                LogMessage logMessage4 = (LogMessage) obj;
                String str22 = logMessage4.getStr2();
                String str3 = logMessage4.getStr3();
                String str12 = logMessage4.getStr1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Dismissing ", str22, " (key=", str3, ") for: ");
                sbM.append(str12);
                return sbM.toString();
            case 5:
                LogMessage logMessage5 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage5.getInt2(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage5.getInt1(), "LOCALLY DISMISSED ", logMessage5.getStr1(), " (", "/"));
            case 6:
                LogMessage logMessage6 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("CANCEL LOCAL DISMISS (was ", logMessage6.getStr2(), ") ", logMessage6.getStr1());
            case 7:
                LogMessage logMessage7 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage7.getInt2(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage7.getInt1(), "LOCALLY DISMISS Already Dismissed ", logMessage7.getStr1(), " (", "/"));
            case 8:
                LogMessage logMessage8 = (LogMessage) obj;
                int int12 = logMessage8.getInt1();
                int int22 = logMessage8.getInt2();
                String str13 = logMessage8.getStr1();
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("Collection missing ", int12, int22, " entries in ranking update. Just found ", IssueRecordingState.TAG_TITLE_DELIMITER);
                sbM2.append(str13);
                return sbM2.toString();
            case 9:
                String strLogKey = NotificationUtilsKt.logKey((String) obj);
                return strLogKey != null ? strLogKey : "null";
            case 10:
                return FileProvider$$ExternalSyntheticOutline0.m("RemoteException while attempting to clear all notifications:\n", ((LogMessage) obj).getStr1());
            case 11:
                LogMessage logMessage9 = (LogMessage) obj;
                String str23 = logMessage9.getStr2();
                String str32 = logMessage9.getStr3();
                String str14 = logMessage9.getStr1();
                StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("Mismatch: current ", str23, " is ", str32, " for: ");
                sbM3.append(str14);
                return sbM3.toString();
            case 12:
                return ListPopupWindow$$ExternalSyntheticOutline0.m(((LogMessage) obj).getInt1(), "DISMISS ALL notifications for user ");
            case 13:
                LogMessage logMessage10 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage10.getInt1(), " remaining extensions", ExifInterface$$ExternalSyntheticOutline1.m("LIFETIME EXTENSION ENDED for ", logMessage10.getStr1(), " by '", logMessage10.getStr2(), "'; "));
            case 14:
                LogMessage logMessage11 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage11.getInt2(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage11.getInt1(), "DISMISS Non Existent ", logMessage11.getStr1(), " (", "/"));
            case 15:
                LogMessage logMessage12 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage12.getInt2(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage12.getInt1(), "LOCALLY DISMISS Already Dismissed ", logMessage12.getStr1(), " (", "/"));
            case 16:
                LogMessage logMessage13 = (LogMessage) obj;
                return ConstraintSet$$ExternalSyntheticOutline0.m(logMessage13.getInt1(), "POSTED GROUP ", logMessage13.getStr1(), " (", " events)");
            case 17:
                LogMessage logMessage14 = (LogMessage) obj;
                int int13 = logMessage14.getInt1();
                int int23 = logMessage14.getInt2();
                String str15 = logMessage14.getStr1();
                StringBuilder sbM4 = FloatList$$ExternalSyntheticOutline0.m("Collection missing ", int13, int23, " entries in ranking update. Just lost ", IssueRecordingState.TAG_TITLE_DELIMITER);
                sbM4.append(str15);
                return sbM4.toString();
            default:
                String strLogKey2 = NotificationUtilsKt.logKey((String) obj);
                return strLogKey2 != null ? strLogKey2 : "null";
        }
    }
}
