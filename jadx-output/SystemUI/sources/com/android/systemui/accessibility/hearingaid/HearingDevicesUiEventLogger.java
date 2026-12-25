package com.android.systemui.accessibility.hearingaid;

import com.android.internal.logging.UiEventLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HearingDevicesUiEventLogger {
    public static final Companion Companion = new Companion();
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HearingDevicesUiEventLogger(UiEventLogger uiEventLogger) {
        this.uiEventLogger = uiEventLogger;
    }

    public final void log(UiEventLogger.UiEventEnum uiEventEnum, int i, String str) {
        this.uiEventLogger.log(uiEventEnum, i, str);
    }

    public final void log(UiEventLogger.UiEventEnum uiEventEnum, int i) {
        log(uiEventEnum, i, null);
    }
}
