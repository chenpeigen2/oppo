package com.android.systemui.log;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BouncerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("state changed: ", logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getBool1());
            default:
                int int1 = logMessage.getInt1();
                String str1 = logMessage.getStr1();
                int int2 = logMessage.getInt2();
                String str2 = logMessage.getStr2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(int1, "Bouncer message update received: ", ", ", str1, ", ");
                sbM.append(int2);
                sbM.append(", ");
                sbM.append(str2);
                return sbM.toString();
        }
    }
}
