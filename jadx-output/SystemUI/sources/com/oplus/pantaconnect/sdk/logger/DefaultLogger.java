package com.oplus.pantaconnect.sdk.logger;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplus.pantaconnect.sdk.logger.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultLogger implements Logger {
    @Override // com.oplus.pantaconnect.sdk.logger.Logger
    public void log(Logger.Level level, String str, String str2) {
        System.out.println((Object) CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, IssueRecordingState.TAG_TITLE_DELIMITER, str2));
    }
}
