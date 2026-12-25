package com.android.systemui.dump;

import android.icu.text.SimpleDateFormat;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import com.oplus.compatui.FantasyWindowDBConstants;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DumpHandlerKt {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT, Locale.US);
    private static final String[] PRIORITY_OPTIONS = {DumpHandler.PRIORITY_ARG_CRITICAL, DumpHandler.PRIORITY_ARG_NORMAL};
    private static final String[] COMMANDS = {"bugreport-critical", "bugreport-normal", "buffers", "dumpables", "tables", FantasyWindowDBConstants.ClientField.CONFIG, "help"};
}
