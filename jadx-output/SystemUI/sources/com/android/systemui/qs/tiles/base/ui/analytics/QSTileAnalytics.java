package com.android.systemui.qs.tiles.base.ui.analytics;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileAnalytics {
    private final UiEventLogger uiEventLogger;

    public QSTileAnalytics(UiEventLogger uiEventLogger) {
        this.uiEventLogger = uiEventLogger;
    }

    public final void trackUserAction(QSTileConfig qSTileConfig, QSTileUserAction qSTileUserAction) {
        QSEvent qSEvent;
        UiEventLogger uiEventLogger = this.uiEventLogger;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            qSEvent = QSEvent.QS_ACTION_CLICK;
        } else if (qSTileUserAction instanceof QSTileUserAction.ToggleClick) {
            qSEvent = QSEvent.QS_ACTION_SECONDARY_CLICK;
        } else {
            if (!(qSTileUserAction instanceof QSTileUserAction.LongClick)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            qSEvent = QSEvent.QS_ACTION_LONG_PRESS;
        }
        uiEventLogger.logWithInstanceId(qSEvent, 0, qSTileConfig.getMetricsSpec(), qSTileConfig.getInstanceId());
    }
}
