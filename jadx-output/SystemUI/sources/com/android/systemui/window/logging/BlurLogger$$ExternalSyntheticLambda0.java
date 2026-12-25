package com.android.systemui.window.logging;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BlurLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Skip applying blur (same as last applied): radius=" + logMessage.getDouble1() + ", scale=" + logMessage.getStr3() + " (scheduled=" + logMessage.getBool1() + ", lastScheduled=" + logMessage.getStr1() + ")";
            default:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                double double1 = logMessage.getDouble1();
                String str3 = logMessage.getStr3();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("requestWindowBackgroundBlur: scene=", str1, ", overlays=", str2, ", blur=(radius=");
                sbM.append(double1);
                sbM.append(", scale=");
                sbM.append(str3);
                sbM.append("), supported=");
                sbM.append(bool1);
                return sbM.toString();
        }
    }
}
