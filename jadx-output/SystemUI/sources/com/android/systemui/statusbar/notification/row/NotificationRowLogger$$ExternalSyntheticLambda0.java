package com.android.systemui.statusbar.notification.row;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Magnetic state changed from ", str2, " to ", str3, " for notification: ");
                sbM.append(str1);
                return sbM.toString();
            case 1:
                return CarZone$$ExternalSyntheticOutline0.m("Skipping to attach ", logMessage.getStr1(), " to ", logMessage.getStr2(), ", because it still flagged to keep in parent");
            case 2:
                return CarZone$$ExternalSyntheticOutline0.m("Failed to set magnetic and roundable targets for ", logMessage.getStr1(), " on state ", logMessage.getStr2(), ".");
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("startAppearAnimation childKey: ", logMessage.getStr1(), " isAppear:", logMessage.getBool1());
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("Skip resetAllContentAlphas: ", logMessage.getStr1());
            case 5:
                return CarZone$$ExternalSyntheticOutline0.m("Failed to set magnetic row translation for ", logMessage.getStr1(), " on state ", logMessage.getStr2(), ".");
            case 6:
                return CarZone$$ExternalSyntheticOutline0.m("Magnetic state changed from ", logMessage.getStr1(), " to ", logMessage.getStr2(), " on a null swiped listener, or the logging key of the listener is null");
            case 7:
                return CursorUtil$$ExternalSyntheticOutline0.m("Detach child ", logMessage.getStr1(), " kept in parent ", logMessage.getStr2());
            case 8:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Skipped an appear animation childKey: ", logMessage.getStr1(), " isAppear:", logMessage.getBool1());
            case 9:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("addTransientRow to row: childKey: ", str12, " -- containerKey: ", str22, " -- index: ");
                sbM2.append(int1);
                return sbM2.toString();
            case 10:
                return CursorUtil$$ExternalSyntheticOutline0.m("RemoveTransientRow from ChildrenContainer: childKey: ", logMessage.getStr1(), " -- containerKey: ", logMessage.getStr2());
            case 11:
                return FileProvider$$ExternalSyntheticOutline0.m("resetAllContentAlphas: ", logMessage.getStr1());
            case 12:
                return FileProvider$$ExternalSyntheticOutline0.m("RemoveTransientRow from Nssl: childKey: ", logMessage.getStr1());
            case 13:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onAppearAnimationStarted childKey: ", logMessage.getStr1(), " isAppear:", logMessage.getBool1());
            case 14:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("cancelAppearDrawing childKey: ", logMessage.getStr1(), " wasDrawing:", logMessage.getBool1());
            case 15:
                return CursorUtil$$ExternalSyntheticOutline0.m("RemoveTransientRow from other ViewGroup: childKey: ", logMessage.getStr1(), " -- ViewGroup: ", logMessage.getStr2());
            case 16:
                String str13 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM3 = KeyguardLogger$$ExternalSyntheticOutline0.m("onAppearAnimationFinished childKey: ", str13, " isAppear:", bool1, " cancelled:");
                sbM3.append(bool2);
                return sbM3.toString();
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("removeTransientRow from row: childKey: ", logMessage.getStr1(), " -- containerKey: ", logMessage.getStr2());
        }
    }
}
