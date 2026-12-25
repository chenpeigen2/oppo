package com.android.systemui.log.table;

import android.icu.text.SimpleDateFormat;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TableLogBufferImplKt {
    private static final String FOOTER_PREFIX = "SystemUI StateChangeTableSection END: ";
    private static final String HEADER_PREFIX = "SystemUI StateChangeTableSection START: ";
    private static final String SEPARATOR = "|";
    private static final SimpleDateFormat TABLE_LOG_DATE_FORMAT = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT, Locale.US);
    private static final String VERSION = "1";

    public static final SimpleDateFormat getTABLE_LOG_DATE_FORMAT() {
        return TABLE_LOG_DATE_FORMAT;
    }
}
