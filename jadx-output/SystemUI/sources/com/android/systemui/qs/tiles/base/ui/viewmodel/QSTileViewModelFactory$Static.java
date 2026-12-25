package com.android.systemui.qs.tiles.base.ui.viewmodel;

import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import com.android.systemui.qs.tiles.base.shared.model.QSTileCoroutineScopeFactory;
import com.android.systemui.qs.tiles.base.ui.analytics.QSTileAnalytics;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileViewModelFactory$Static {
    private final CoroutineDispatcher backgroundDispatcher;
    private final QSTileCoroutineScopeFactory coroutineScopeFactory;
    private final DisabledByPolicyInteractor disabledByPolicyInteractor;
    private final FalsingManager falsingManager;
    private final QSTileAnalytics qsTileAnalytics;
    private final QSTileConfigProvider qsTileConfigProvider;
    private final QSTileLogger qsTileLogger;
    private final SystemClock systemClock;
    private final CoroutineDispatcher uiBackgroundDispatcher;
    private final UserRepository userRepository;

    public QSTileViewModelFactory$Static(DisabledByPolicyInteractor disabledByPolicyInteractor, UserRepository userRepository, FalsingManager falsingManager, QSTileAnalytics qSTileAnalytics, QSTileLogger qSTileLogger, QSTileConfigProvider qSTileConfigProvider, SystemClock systemClock, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, QSTileCoroutineScopeFactory qSTileCoroutineScopeFactory) {
        this.disabledByPolicyInteractor = disabledByPolicyInteractor;
        this.userRepository = userRepository;
        this.falsingManager = falsingManager;
        this.qsTileAnalytics = qSTileAnalytics;
        this.qsTileLogger = qSTileLogger;
        this.qsTileConfigProvider = qSTileConfigProvider;
        this.systemClock = systemClock;
        this.backgroundDispatcher = coroutineDispatcher;
        this.uiBackgroundDispatcher = coroutineDispatcher2;
        this.coroutineScopeFactory = qSTileCoroutineScopeFactory;
    }

    public final QSTileViewModelImpl create(TileSpec tileSpec, QSTileUserActionInteractor qSTileUserActionInteractor, QSTileDataInteractor qSTileDataInteractor, QSTileDataToStateMapper qSTileDataToStateMapper, TileDetailsViewModel tileDetailsViewModel) {
        QSTileConfig config = this.qsTileConfigProvider.getConfig(tileSpec.getSpec());
        QSTileViewModelFactory$Static$$ExternalSyntheticLambda0 qSTileViewModelFactory$Static$$ExternalSyntheticLambda0 = new QSTileViewModelFactory$Static$$ExternalSyntheticLambda0(0);
        qSTileViewModelFactory$Static$$ExternalSyntheticLambda0.f$0 = qSTileUserActionInteractor;
        VarHandle.storeStoreFence();
        QSTileViewModelFactory$Static$$ExternalSyntheticLambda0 qSTileViewModelFactory$Static$$ExternalSyntheticLambda02 = new QSTileViewModelFactory$Static$$ExternalSyntheticLambda0(1);
        qSTileViewModelFactory$Static$$ExternalSyntheticLambda02.f$0 = qSTileDataInteractor;
        VarHandle.storeStoreFence();
        QSTileViewModelFactory$Static$$ExternalSyntheticLambda0 qSTileViewModelFactory$Static$$ExternalSyntheticLambda03 = new QSTileViewModelFactory$Static$$ExternalSyntheticLambda0(2);
        qSTileViewModelFactory$Static$$ExternalSyntheticLambda03.f$0 = qSTileDataToStateMapper;
        VarHandle.storeStoreFence();
        return new QSTileViewModelImpl(config, qSTileViewModelFactory$Static$$ExternalSyntheticLambda0, qSTileViewModelFactory$Static$$ExternalSyntheticLambda02, qSTileViewModelFactory$Static$$ExternalSyntheticLambda03, this.disabledByPolicyInteractor, this.userRepository, this.falsingManager, this.qsTileAnalytics, this.qsTileLogger, this.systemClock, this.backgroundDispatcher, this.uiBackgroundDispatcher, this.coroutineScopeFactory.create(), tileDetailsViewModel);
    }
}
