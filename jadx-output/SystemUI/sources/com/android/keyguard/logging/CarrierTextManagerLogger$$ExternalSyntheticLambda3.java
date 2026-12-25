package com.android.keyguard.logging;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CarrierTextManagerLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CarrierTextManagerLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                return CursorUtil$$ExternalSyntheticOutline0.m("Stop listening for satellite carrier text. Location=", str1 != null ? str1 : "(unknown)", " Reason=", logMessage.getStr2());
            case 1:
                return "onSimStateChangedCallback: subId=" + logMessage.getLong1() + " slotId=" + logMessage.getInt1() + " simState=" + logMessage.getInt2();
            case 2:
                return "┣ updateCarrierText: found WFC state";
            case 3:
                String str12 = logMessage.getStr1();
                return KeyguardLogger$$ExternalSyntheticOutline0.m("updateCarrierText: location=", str12 != null ? str12 : "(unknown)", " numSubs=", logMessage.getInt1());
            case 4:
                String str13 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Marquee carrier hasFocus: ", str13, ", isSelected: ", str2, ", stack: ");
                sbM.append(str3);
                return sbM.toString();
            case 5:
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", KeyguardLogger$$ExternalSyntheticOutline0.m("┗ updateCarrierText: result=(carrierText=", logMessage.getStr1(), ", anySimReady=", logMessage.getBool1(), ", airplaneMode="), logMessage.getBool2());
            case 6:
                return CursorUtil$$ExternalSyntheticOutline0.m("┣ updateCarrierText: getting PLMN/SPN sticky brdcst. plmn=", logMessage.getStr1(), ", spn=", logMessage.getStr1());
            case 7:
                return FileProvider$$ExternalSyntheticOutline0.m("New satellite text = ", logMessage.getStr1());
            case 8:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str14 = logMessage.getStr1();
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("┣ updateCarrierText: updating sub=", int1, int2, " simState=", " carrierName=");
                sbM2.append(str14);
                return sbM2.toString();
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("┣ updateCarrierText: using satellite text. text=", logMessage.getStr1());
        }
    }
}
