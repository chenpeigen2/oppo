package com.android.systemui.temporarydisplay;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TemporaryViewLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "View's appearance animation failed. Forcing view display manually.";
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("View with id=", logMessage.getStr2(), " is removed due to: ", logMessage.getStr1());
            case 2:
                return "View's disappearance animation failed.";
            case 3:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("View timeout has already expired; removing. id=", str1, " window=", str2, " priority=");
                sbM.append(str3);
                return sbM.toString();
            case 4:
                return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Adding view to window manager. id=", logMessage.getStr1(), " window=", logMessage.getStr2(), " view="), logMessage.getStr3(), "(id=", Integer.toHexString(logMessage.getInt1()), ")");
            case 5:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                String str32 = logMessage.getStr3();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("New view can't be displayed because higher priority view is currently displayed. New view id=", str12, " window=", str22, " priority=");
                sbM2.append(str32);
                return sbM2.toString();
            case 6:
                String str = logMessage.getBool1() ? " due to reinflation" : "";
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                String str33 = logMessage.getStr3();
                String hexString = Integer.toHexString(logMessage.getInt1());
                StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("Removing view from window manager", str, ". id=", str13, " window=");
                ConstraintWidget$$ExternalSyntheticOutline0.m(sbM3, str23, " view=", str33, "(id=");
                return DebugInfo$$ExternalSyntheticOutline0.m(sbM3, hexString, ")");
            case 7:
                String str14 = logMessage.getStr1();
                String str24 = logMessage.getStr2();
                String str34 = logMessage.getStr3();
                StringBuilder sbM4 = ExifInterface$$ExternalSyntheticOutline1.m("View hidden in favor of newer view. Hidden view id=", str14, " window=", str24, " priority=");
                sbM4.append(str34);
                return sbM4.toString();
            case 8:
                String str15 = logMessage.getStr1();
                String str25 = logMessage.getStr2();
                String str35 = logMessage.getStr3();
                StringBuilder sbM5 = ExifInterface$$ExternalSyntheticOutline1.m("Existing view updated with new data. id=", str15, " window=", str25, " priority=");
                sbM5.append(str35);
                return sbM5.toString();
            case 9:
                return CursorUtil$$ExternalSyntheticOutline0.m("Removal of view with id=", logMessage.getStr2(), " is ignored because ", logMessage.getStr1());
            default:
                String str16 = logMessage.getStr1();
                String str26 = logMessage.getStr2();
                String str36 = logMessage.getStr3();
                StringBuilder sbM6 = ExifInterface$$ExternalSyntheticOutline1.m("View added. id=", str16, " window=", str26, " priority=");
                sbM6.append(str36);
                return sbM6.toString();
        }
    }
}
