package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IconTilesViewModelImpl implements IconTilesViewModel {
    private final IconTilesInteractor interactor;
    private final StateFlow largeTiles;

    public IconTilesViewModelImpl(IconTilesInteractor iconTilesInteractor) {
        this.interactor = iconTilesInteractor;
        this.largeTiles = iconTilesInteractor.getLargeTilesSpecs();
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public StateFlow getLargeTiles() {
        return this.largeTiles;
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public boolean isIconTile(TileSpec tileSpec) {
        return this.interactor.isIconTile(tileSpec);
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public void resize(TileSpec tileSpec, boolean z) {
        this.interactor.resize(tileSpec, z);
    }
}
