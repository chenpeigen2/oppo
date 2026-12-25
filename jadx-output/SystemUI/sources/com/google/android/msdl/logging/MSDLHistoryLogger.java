package com.google.android.msdl.logging;

import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MSDLHistoryLogger {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT, Locale.US);

        public final SimpleDateFormat getDATE_FORMAT() {
            return DATE_FORMAT;
        }
    }

    void addEvent(MSDLEvent mSDLEvent);

    List<MSDLEvent> getHistory();
}
