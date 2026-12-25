package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotifCollectionLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NotifCollectionLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LogMessage logMessage = (LogMessage) obj;
                return TimerSpan$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "/", ")", ExifInterface$$ExternalSyntheticOutline1.m("LOCALLY DISMISS Already Parent-Dismissed Child ", logMessage.getStr1(), " of parent ", logMessage.getStr2(), " ("));
            case 1:
                LogMessage logMessage2 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage2.getInt2(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage2.getInt1(), "CLEAR ALL DISMISSAL INTERCEPTED ", logMessage2.getStr1(), " (", "/"));
            case 2:
                LogMessage logMessage3 = (LogMessage) obj;
                return TimerSpan$$ExternalSyntheticOutline0.m(logMessage3.getInt1(), logMessage3.getInt2(), "/", ")", ExifInterface$$ExternalSyntheticOutline1.m("LOCALLY DISMISS Already Dismissed Child ", logMessage3.getStr1(), " of parent ", logMessage3.getStr2(), " ("));
            case 3:
                LogMessage logMessage4 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage4.getInt2(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage4.getInt1(), "LOCALLY DISMISS Non Existent ", logMessage4.getStr1(), " (", "/"));
            case 4:
                LogMessage logMessage5 = (LogMessage) obj;
                return SurfaceContainer$$ExternalSyntheticOutline0.m(logMessage5.getInt2(), ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(logMessage5.getInt1(), "DISMISS INTERCEPTED ", logMessage5.getStr1(), " (", "/"));
            case 5:
                return FileProvider$$ExternalSyntheticOutline0.m("Registered: ", ((LogMessage) obj).getStr1());
            case 6:
                LogMessage logMessage6 = (LogMessage) obj;
                String str1 = logMessage6.getStr1();
                String str2 = logMessage6.getStr2();
                String str3 = logMessage6.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("UPDATED INTERNALLY ", str1, " BY ", str2, " BECAUSE ");
                sbM.append(str3);
                return sbM.toString();
            case 7:
                return Bundler$$ExternalSyntheticOutline0.m("LOCALLY DISMISSED Already Canceled ", ((LogMessage) obj).getStr1(), ". Trying to remove.");
            case 8:
                return FileProvider$$ExternalSyntheticOutline0.m("Double run: ", ((LogMessage) obj).getStr1());
            case 9:
                LogMessage logMessage7 = (LogMessage) obj;
                String str12 = logMessage7.getStr1();
                String str22 = logMessage7.getStr2();
                String str32 = logMessage7.getStr3();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("FAILED INTERNAL UPDATE ", str12, " BY ", str22, " BECAUSE ");
                sbM2.append(str32);
                return sbM2.toString();
            case 10:
                return FileProvider$$ExternalSyntheticOutline0.m("RELEASED ", ((LogMessage) obj).getStr1());
            case 11:
                LogMessage logMessage8 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("Dismissing ", logMessage8.getStr2(), " for: ", logMessage8.getStr1());
            case 12:
                LogMessage logMessage9 = (LogMessage) obj;
                String str13 = logMessage9.getStr1();
                int int1 = logMessage9.getInt1();
                int int2 = logMessage9.getInt2();
                String str23 = logMessage9.getStr2();
                String str33 = logMessage9.getStr3();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int1, "LOCALLY DISMISS Mismatch ", str13, " (", "/");
                BluetoothUtils$$ExternalSyntheticOutline0.m(int2, "): dismissing @", str23, " but stored @", sbM4621m);
                sbM4621m.append(str33);
                return sbM4621m.toString();
            case 13:
                LogMessage logMessage10 = (LogMessage) obj;
                int int12 = logMessage10.getInt1();
                int int22 = logMessage10.getInt2();
                String str14 = logMessage10.getStr1();
                StringBuilder sbM3 = FloatList$$ExternalSyntheticOutline0.m("Ranking update is missing ranking for ", int12, int22, " entries (", " new): ");
                sbM3.append(str14);
                return sbM3.toString();
            case 14:
                String logKeyNonNull = NotificationUtilsKt.getLogKeyNonNull((NotificationEntry) obj);
                return logKeyNonNull != null ? logKeyNonNull : "null";
            case 15:
                return FileProvider$$ExternalSyntheticOutline0.m("Ranking map contents: ", ((LogMessage) obj).getStr1());
            case 16:
                LogMessage logMessage11 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("No notification to remove with key ", logMessage11.getStr1(), " reason=", NotifCollectionLoggerKt.cancellationReasonDebugString(logMessage11.getInt1()));
            case 17:
                return FileProvider$$ExternalSyntheticOutline0.m("UPDATED ", ((LogMessage) obj).getStr1());
            case 18:
                return FileProvider$$ExternalSyntheticOutline0.m("Reusing existing registration: ", ((LogMessage) obj).getStr1());
            case 19:
                LogMessage logMessage12 = (LogMessage) obj;
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Ranking update now contains rankings for ", logMessage12.getInt1(), " previously inconsistent entries: ", logMessage12.getStr1());
            case 20:
                String strLogKey = NotificationUtilsKt.logKey((String) obj);
                return strLogKey != null ? strLogKey : "null";
            case 21:
                LogMessage logMessage13 = (LogMessage) obj;
                String str15 = logMessage13.getStr1();
                int int13 = logMessage13.getInt1();
                int int23 = logMessage13.getInt2();
                String str24 = logMessage13.getStr2();
                StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(int13, "RemoteException while attempting to clear ", str15, " (", "/");
                sbM4621m2.append(int23);
                sbM4621m2.append("):\n");
                sbM4621m2.append(str24);
                return sbM4621m2.toString();
            case 22:
                return FileProvider$$ExternalSyntheticOutline0.m("POSTED ", ((LogMessage) obj).getStr1());
            case 23:
                return FileProvider$$ExternalSyntheticOutline0.m("System server double cancelled: ", ((LogMessage) obj).getStr1());
            case 24:
                LogMessage logMessage14 = (LogMessage) obj;
                return TimerSpan$$ExternalSyntheticOutline0.m(logMessage14.getInt1(), logMessage14.getInt2(), "/", ")", ExifInterface$$ExternalSyntheticOutline1.m("LOCALLY DISMISSED CHILD (inferred): ", logMessage14.getStr1(), " of parent ", logMessage14.getStr2(), " ("));
            case 25:
                return FileProvider$$ExternalSyntheticOutline0.m("Ignoring: entry already cancelled by server: ", ((LogMessage) obj).getStr1());
            case 26:
                LogMessage logMessage15 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("REMOVED ", logMessage15.getStr1(), " reason=", NotifCollectionLoggerKt.cancellationReasonDebugString(logMessage15.getInt1()));
            case 27:
                LogMessage logMessage16 = (LogMessage) obj;
                String str25 = logMessage16.getStr2();
                String str16 = logMessage16.getStr1();
                String str34 = logMessage16.getStr3();
                StringBuilder sbM4 = ExifInterface$$ExternalSyntheticOutline1.m("While ending lifetime extension by ", str25, " of ", str16, ", entry in collection is ");
                sbM4.append(str34);
                return sbM4.toString();
            case 28:
                LogMessage logMessage17 = (LogMessage) obj;
                return CursorUtil$$ExternalSyntheticOutline0.m("LIFETIME EXTENDED: ", logMessage17.getStr1(), " by ", logMessage17.getStr2());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("Registered: ", ((LogMessage) obj).getStr1());
        }
    }
}
