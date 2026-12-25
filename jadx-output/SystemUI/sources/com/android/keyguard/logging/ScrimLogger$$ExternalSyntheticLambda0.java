package com.android.keyguard.logging;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.ScrimLogger;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ScrimLogger$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        ScrimLogger.Companion companion = ScrimLogger.Companion;
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(logMessage.getStr1(), IssueRecordingState.TAG_TITLE_DELIMITER, logMessage.getStr2());
    }
}
