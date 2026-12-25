package com.android.systemui.qs.logging;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QSLogger$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str1;
        String str;
        int i = this.$r8$classId;
        String str2 = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        switch (i) {
            case 0:
                str1 = logMessage.getStr1();
                str = IssueRecordingState.TAG_TITLE_DELIMITER;
                break;
            case 1:
                str1 = logMessage.getStr1();
                str = IssueRecordingState.TAG_TITLE_DELIMITER;
                break;
            default:
                str1 = logMessage.getStr1();
                str = IssueRecordingState.TAG_TITLE_DELIMITER;
                break;
        }
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str2, str, str1);
    }
}
