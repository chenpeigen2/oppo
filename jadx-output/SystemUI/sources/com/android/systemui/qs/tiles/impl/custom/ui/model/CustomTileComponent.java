package com.android.systemui.qs.tiles.impl.custom.ui.model;

import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.ui.model.QSTileComponent;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTilePackageUpdatesRepository;
import com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor;
import com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileServiceInteractor;
import com.android.systemui.qs.tiles.impl.custom.shared.model.QSTileConfigModule;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CustomTileComponent extends QSTileComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        CustomTileComponent build();

        Builder qsTileConfigModule(QSTileConfigModule qSTileConfigModule);
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileComponent
    /* synthetic */ CoroutineScope coroutineScope();

    CustomTileInteractor customTileInteractor();

    CustomTileServiceInteractor customTileInterfaceInteractor();

    CustomTilePackageUpdatesRepository customTilePackageUpdatesRepository();

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileComponent
    /* synthetic */ QSTileDataInteractor dataInteractor();

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileComponent
    /* synthetic */ QSTileDataToStateMapper dataToStateMapper();

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileComponent
    /* synthetic */ QSTileUserActionInteractor userActionInteractor();
}
