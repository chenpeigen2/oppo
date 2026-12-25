package com.android.systemui.qs.tiles.base.ui.viewmodel;

import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractor;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import com.android.systemui.qs.tiles.base.ui.analytics.QSTileAnalytics;
import com.android.systemui.qs.tiles.impl.custom.shared.model.QSTileConfigModule;
import com.android.systemui.qs.tiles.impl.custom.ui.model.CustomTileComponent;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.time.SystemClock;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileViewModelFactory$Component {
    private final CoroutineDispatcher backgroundDispatcher;
    private final CustomTileComponent.Builder customTileComponentBuilder;
    private final DisabledByPolicyInteractor disabledByPolicyInteractor;
    private final FalsingManager falsingManager;
    private final QSTileAnalytics qsTileAnalytics;
    private final QSTileConfigProvider qsTileConfigProvider;
    private final QSTileLogger qsTileLogger;
    private final SystemClock systemClock;
    private final CoroutineDispatcher uiBackgroundDispatcher;
    private final UserRepository userRepository;

    public QSTileViewModelFactory$Component(DisabledByPolicyInteractor disabledByPolicyInteractor, UserRepository userRepository, FalsingManager falsingManager, QSTileAnalytics qSTileAnalytics, QSTileLogger qSTileLogger, QSTileConfigProvider qSTileConfigProvider, SystemClock systemClock, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CustomTileComponent.Builder builder) {
        this.disabledByPolicyInteractor = disabledByPolicyInteractor;
        this.userRepository = userRepository;
        this.falsingManager = falsingManager;
        this.qsTileAnalytics = qSTileAnalytics;
        this.qsTileLogger = qSTileLogger;
        this.qsTileConfigProvider = qSTileConfigProvider;
        this.systemClock = systemClock;
        this.backgroundDispatcher = coroutineDispatcher;
        this.uiBackgroundDispatcher = coroutineDispatcher2;
        this.customTileComponentBuilder = builder;
    }

    public final QSTileViewModel create(TileSpec tileSpec) {
        QSTileConfig config = this.qsTileConfigProvider.getConfig(tileSpec.getSpec());
        CustomTileComponent customTileComponentBuild = this.customTileComponentBuilder.qsTileConfigModule(new QSTileConfigModule(config)).build();
        return new QSTileViewModelImpl(config, new QSTileViewModelFactory$Component$create$1(0, customTileComponentBuild, CustomTileComponent.class, "userActionInteractor", "userActionInteractor()Lcom/android/systemui/qs/tiles/base/domain/interactor/QSTileUserActionInteractor;", 0), new QSTileViewModelFactory$Component$create$2(0, customTileComponentBuild, CustomTileComponent.class, "dataInteractor", "dataInteractor()Lcom/android/systemui/qs/tiles/base/domain/interactor/QSTileDataInteractor;", 0), new QSTileViewModelFactory$Component$create$3(0, customTileComponentBuild, CustomTileComponent.class, "dataToStateMapper", "dataToStateMapper()Lcom/android/systemui/qs/tiles/base/ui/model/QSTileDataToStateMapper;", 0), this.disabledByPolicyInteractor, this.userRepository, this.falsingManager, this.qsTileAnalytics, this.qsTileLogger, this.systemClock, this.backgroundDispatcher, this.uiBackgroundDispatcher, customTileComponentBuild.coroutineScope(), null);
    }
}
