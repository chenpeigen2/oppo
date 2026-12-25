package com.android.systemui.qs;

import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.logging.testing.UiEventLoggerFake;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSEvents {
    public static final QSEvents INSTANCE = new QSEvents();
    private static UiEventLogger qsUiEventsLogger = new UiEventLoggerImpl();

    public final UiEventLogger getQsUiEventsLogger() {
        return qsUiEventsLogger;
    }

    public final UiEventLoggerFake setLoggerForTesting() {
        UiEventLoggerFake uiEventLoggerFake = new UiEventLoggerFake();
        qsUiEventsLogger = uiEventLoggerFake;
        return uiEventLoggerFake;
    }
}
