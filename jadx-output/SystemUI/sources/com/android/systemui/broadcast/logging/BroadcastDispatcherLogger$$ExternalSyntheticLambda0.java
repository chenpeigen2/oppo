package com.android.systemui.broadcast.logging;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BroadcastDispatcherLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BroadcastDispatcherLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int int1 = logMessage.getInt1();
                String str2 = logMessage.getStr2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(int1, "\n                Receiver registered with Context for user ", ". Flags=", str2, "\n                ");
                sbM.append(str1);
                sbM.append("\n            ");
                return StringsKt__IndentKt.trimIndent(sbM.toString());
            case 1:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Receiver unregistered with Context for user ", logMessage.getInt1(), ", action ", logMessage.getStr1());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Receiver ", logMessage.getStr1(), " has been completely removed for user ", logMessage.getInt1());
            case 3:
                String str12 = logMessage.getStr1();
                String str22 = logMessage.getStr2();
                int int12 = logMessage.getInt1();
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("Receiver ", str12, " (", str22, ") registered for user ");
                sbM2.append(int12);
                return sbM2.toString();
            case 4:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Receiver ", logMessage.getStr1(), " tagged for removal from user ", logMessage.getInt1());
            case 5:
                int int13 = logMessage.getInt1();
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                StringBuilder sbM3 = KeyguardLogger$$ExternalSyntheticOutline0.m(int13, "Broadcast ", " (", str13, ") dispatched to ");
                sbM3.append(str23);
                return sbM3.toString();
            case 6:
                int int14 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str14 = logMessage.getStr1();
                StringBuilder sbM4 = FloatList$$ExternalSyntheticOutline0.m("[", int14, int2, "] Broadcast received for user ", IssueRecordingState.TAG_TITLE_DELIMITER);
                sbM4.append(str14);
                return sbM4.toString();
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Receiver ", logMessage.getStr1(), " unregistered for user ", logMessage.getInt1());
        }
    }
}
