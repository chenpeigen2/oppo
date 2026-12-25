package com.android.systemui.temporarydisplay.chipbar;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ChipbarLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Chipbar updated. window=", str1, " text=", str2, " endItem=");
                sbM.append(str3);
                return sbM.toString();
            default:
                return CursorUtil$$ExternalSyntheticOutline0.m("Chipbar swipe gesture detected for incorrect state. id=", logMessage.getStr1(), " error=", logMessage.getStr2());
        }
    }
}
