package com.android.systemui.statusbar.pipeline.mobile.ui;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MobileViewLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Collection stopped. viewId=", str1, ", viewModelId=", str2, ", viewModelLocation=");
                sbM.append(str3);
                return sbM.toString();
            case 1:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                String str32 = logMessage.getStr3();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("New view binding. viewId=", str12, ", viewModelId=", str22, ", viewModelLocation=");
                sbM2.append(str32);
                return sbM2.toString();
            case 2:
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                String str33 = logMessage.getStr3();
                StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("Collection stopped. viewId=", str13, ", viewModelId=", str23, ", viewModelLocation=");
                sbM3.append(str33);
                return sbM3.toString();
            case 3:
                String str14 = logMessage.getStr1();
                String str24 = logMessage.getStr2();
                String str34 = logMessage.getStr3();
                StringBuilder sbM4 = ExifInterface$$ExternalSyntheticOutline1.m("Collection started. viewId=", str14, ", viewModelId=", str24, ", viewModelLocation=");
                sbM4.append(str34);
                return sbM4.toString();
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Sub IDs in MobileUiAdapter being sent to icon controller: ", logMessage.getStr1(), ", isStackable=", logMessage.getBool1());
            default:
                String str15 = logMessage.getStr1();
                String str25 = logMessage.getStr2();
                String str35 = logMessage.getStr3();
                StringBuilder sbM5 = ExifInterface$$ExternalSyntheticOutline1.m("Collection started. viewId=", str15, ", viewModelId=", str25, ", viewModelLocation=");
                sbM5.append(str35);
                return sbM5.toString();
        }
    }
}
