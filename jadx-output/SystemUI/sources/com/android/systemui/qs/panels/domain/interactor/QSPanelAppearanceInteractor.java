package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.QSPanelAppearanceRepository;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSPanelAppearanceInteractor {
    private final StateFlow qsPanelShape;
    private final QSPanelAppearanceRepository repository;

    public QSPanelAppearanceInteractor(QSPanelAppearanceRepository qSPanelAppearanceRepository) {
        this.repository = qSPanelAppearanceRepository;
        this.qsPanelShape = qSPanelAppearanceRepository.getQsPanelShape();
    }

    public final StateFlow getQsPanelShape() {
        return this.qsPanelShape;
    }

    public final void setQsPanelShape(ShadeScrimShape shadeScrimShape) {
        this.repository.setQsPanelShape(shadeScrimShape);
    }
}
