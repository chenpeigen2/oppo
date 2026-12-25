package com.android.systemui.log.core;

import android.icu.text.SimpleDateFormat;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import java.io.PrintWriter;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogMessageKt {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT, Locale.US);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void printLikeLogcat(PrintWriter printWriter, String str, String str2, String str3, String str4) {
        printWriter.print(str);
        printWriter.print(" ");
        printWriter.print(str2);
        printWriter.print(" ");
        printWriter.print(str3);
        printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
        printWriter.println(str4);
    }
}
