package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.QSPreferencesRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TilesUpgradePath;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSPreferencesInteractor {
    private final Flow editTooltipShown;
    private final Flow largeTilesSpecs;
    private final QSPreferencesRepository repo;

    public QSPreferencesInteractor(QSPreferencesRepository qSPreferencesRepository) {
        this.repo = qSPreferencesRepository;
        this.largeTilesSpecs = qSPreferencesRepository.getLargeTilesSpecs();
        this.editTooltipShown = qSPreferencesRepository.getEditTooltipShown();
    }

    public final Flow getEditTooltipShown() {
        return this.editTooltipShown;
    }

    public final Flow getLargeTilesSpecs() {
        return this.largeTilesSpecs;
    }

    public final void removeLargeTilesSpecs(Set<? extends TileSpec> set) {
        this.repo.removeLargeTileSpecs(set);
    }

    public final void setEditTooltipShown(boolean z) {
        this.repo.writeEditTooltipShown(z);
    }

    public final void setInitialOrUpgradeLargeTilesSpecs(TilesUpgradePath tilesUpgradePath, int i) {
        this.repo.setInitialOrUpgradeLargeTiles(tilesUpgradePath, i);
    }

    public final void setLargeTilesSpecs(Set<? extends TileSpec> set) {
        this.repo.writeLargeTileSpecs(set, true);
    }
}
