package com.android.keyguard.logging;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SimLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                return Fragment$5$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("action ", str1, " state: ", str2, " slotId: "), logMessage.getInt1(), logMessage.getInt2(), " subid: ");
            case 1:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                return DebugInfo$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("handleSimStateChange(subId=", int1, int2, ", slotId=", ", state="), logMessage.getStr1(), ")");
            case 2:
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "reportSimUnlocked(subId=", ")");
            case 3:
                return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "handleServiceStateChange(subId=", ", serviceState=", logMessage.getStr1(), ")");
            case 4:
                return FileProvider$$ExternalSyntheticOutline0.m("SubInfo:", logMessage.getStr1());
            case 5:
                int int12 = logMessage.getInt1();
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(int12, "action SERVICE_PROVIDERS_UPDATED subId=", " spn=", str12, " plmn=");
                sbM.append(str22);
                return sbM.toString();
            case 6:
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                int int13 = logMessage.getInt1();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("action ", str13, " serviceState=", str23, " subId=");
                sbM2.append(int13);
                return sbM2.toString();
            default:
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Previously active subId: ", logMessage.getInt1(), logMessage.getInt2(), ", slotId: ", " is now invalid, will remove");
        }
    }
}
