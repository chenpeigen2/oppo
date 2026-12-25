package com.android.systemui.shade;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DispatchTouchLogger$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DispatchTouchLogger f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        String str1 = logMessage.getStr1();
        int int1 = logMessage.getInt1();
        String str = int1 != 0 ? int1 != 1 ? int1 != 2 ? int1 != 3 ? int1 != 5 ? int1 != 6 ? "OTHER" : "POINTER_UP" : "POINTER_DOWN" : "CANCEL" : "MOVE" : "UP" : "DOWN";
        long long1 = logMessage.getLong1();
        boolean bool1 = logMessage.getBool1();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Touch: view=", str1, ", type=", str, ", downtime=");
        sbM.append(long1);
        sbM.append(", result=");
        sbM.append(bool1);
        return sbM.toString();
    }
}
