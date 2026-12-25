package com.android.systemui.qs.tiles.base.ui.model;

import com.android.systemui.plugins.qs.QSFactory;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.pipeline.shared.QSPipelineFlagsRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Component;
import com.android.systemui.qs.tiles.base.ui.viewmodel.StubQSTileViewModel;
import java.util.Map;
import javax.inject.Provider;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NewQSTileFactory implements QSFactory {
    private final QSTileViewModelAdapter.Factory adapterFactory;
    private final QSTileViewModelFactory$Component customTileViewModelFactory;
    private final Map<String, Provider> tileMap;

    public NewQSTileFactory(QSTileConfigProvider qSTileConfigProvider, QSTileViewModelAdapter.Factory factory, Map<String, Provider> map, QSTileViewModelFactory$Component qSTileViewModelFactory$Component) {
        this.adapterFactory = factory;
        this.tileMap = map;
        this.customTileViewModelFactory = qSTileViewModelFactory$Component;
        QSPipelineFlagsRepository.Utils.getClass();
        throw new IllegalStateException("New code path not supported when com.android.systemui.qs_new_tiles is disabled.");
    }

    @Override // com.android.systemui.plugins.qs.QSFactory
    public QSTile createTile(String str) {
        QSTileViewModel qSTileViewModel;
        TileSpec tileSpecCreate = TileSpec.Companion.create(str);
        if (tileSpecCreate instanceof TileSpec.CustomTileSpec) {
            qSTileViewModel = null;
        } else {
            if (tileSpecCreate instanceof TileSpec.PlatformTileSpec) {
                Provider provider = this.tileMap.get(str);
                if (provider == null || (qSTileViewModel = (QSTileViewModel) provider.get()) == null || (qSTileViewModel instanceof StubQSTileViewModel)) {
                }
            } else if (!(tileSpecCreate instanceof TileSpec.Invalid)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            qSTileViewModel = null;
        }
        if (qSTileViewModel == null) {
            return null;
        }
        return this.adapterFactory.create(qSTileViewModel);
    }
}
