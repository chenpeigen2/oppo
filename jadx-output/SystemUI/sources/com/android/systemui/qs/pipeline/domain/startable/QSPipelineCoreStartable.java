package com.android.systemui.qs.pipeline.domain.startable;

import com.android.systemui.CoreStartable;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.AccessibilityTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor;
import com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSPipelineCoreStartable implements CoreStartable {
    private final AccessibilityTilesInteractor accessibilityTilesInteractor;
    private final AutoAddInteractor autoAddInteractor;
    private final CurrentTilesInteractor currentTilesInteractor;
    private final CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader;
    private final IconTilesInteractor iconTilesInteractor;
    private final RestoreReconciliationInteractor restoreReconciliationInteractor;
    private final QSSettingsPackageRepository settingsPackageRepository;

    public QSPipelineCoreStartable(CurrentTilesInteractor currentTilesInteractor, AccessibilityTilesInteractor accessibilityTilesInteractor, AutoAddInteractor autoAddInteractor, QSSettingsPackageRepository qSSettingsPackageRepository, RestoreReconciliationInteractor restoreReconciliationInteractor, CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader, IconTilesInteractor iconTilesInteractor) {
        this.currentTilesInteractor = currentTilesInteractor;
        this.accessibilityTilesInteractor = accessibilityTilesInteractor;
        this.autoAddInteractor = autoAddInteractor;
        this.settingsPackageRepository = qSSettingsPackageRepository;
        this.restoreReconciliationInteractor = restoreReconciliationInteractor;
        this.customTileAddedRepositoryUpgrader = customTileAddedRepositoryUpgrader;
        this.iconTilesInteractor = iconTilesInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.accessibilityTilesInteractor.init(this.currentTilesInteractor);
        this.autoAddInteractor.init(this.currentTilesInteractor, this.iconTilesInteractor);
        this.settingsPackageRepository.init();
        this.restoreReconciliationInteractor.start();
        this.customTileAddedRepositoryUpgrader.start(this.currentTilesInteractor.getUserId());
    }
}
