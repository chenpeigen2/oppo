package com.android.systemui.media.muteawait;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaMuteAwaitLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Muted device added: address=", str1, " name=", str2, " hasMediaUsage=");
                sbM.append(bool1);
                return sbM.toString();
            default:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                return KeyguardLogger$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Muted device removed: address=", str12, " name=", str22, " hasMediaUsage="), logMessage.getBool1(), " isMostRecentDevice=", logMessage.getBool2());
        }
    }
}
