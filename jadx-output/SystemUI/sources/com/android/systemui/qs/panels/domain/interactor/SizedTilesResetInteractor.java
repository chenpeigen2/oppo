package com.android.systemui.qs.panels.domain.interactor;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SizedTilesResetInteractor implements EditTilesResetInteractor {
    private final CurrentTilesInteractor currentTilesInteractor;
    private final IconTilesInteractor iconTilesInteractor;
    private final UiEventLogger uiEventLogger;

    public SizedTilesResetInteractor(CurrentTilesInteractor currentTilesInteractor, IconTilesInteractor iconTilesInteractor, UiEventLogger uiEventLogger) {
        this.currentTilesInteractor = currentTilesInteractor;
        this.iconTilesInteractor = iconTilesInteractor;
        this.uiEventLogger = uiEventLogger;
    }

    public final void reset() {
        this.uiEventLogger.log(QSEditEvent.QS_EDIT_RESET);
        ((CurrentTilesInteractorImpl) this.currentTilesInteractor).resetTiles();
        this.iconTilesInteractor.resetToDefault();
    }
}
