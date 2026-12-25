package com.android.systemui.statusbar.domain.interactor;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.uimode.data.repository.ForceInvertRepository;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarRegionSamplingInteractorImpl implements StatusBarRegionSamplingInteractor {
    private final PerDisplayRepository displaySubcomponentRepo;
    private final Flow isRegionSamplingEnabled;

    public StatusBarRegionSamplingInteractorImpl(PerDisplayRepository perDisplayRepository, ForceInvertRepository forceInvertRepository) {
        this.displaySubcomponentRepo = perDisplayRepository;
        this.isRegionSamplingEnabled = forceInvertRepository.isForceInvertDark();
    }

    @Override // com.android.systemui.statusbar.domain.interactor.StatusBarRegionSamplingInteractor
    public Flow isRegionSamplingEnabled() {
        return this.isRegionSamplingEnabled;
    }

    @Override // com.android.systemui.statusbar.domain.interactor.StatusBarRegionSamplingInteractor
    public void setSampledAppearanceRegions(int i, List<? extends AppearanceRegion> list) {
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.displaySubcomponentRepo.get(i);
        StatusBarModePerDisplayRepository statusBarModeRepo = systemUIDisplaySubcomponent != null ? systemUIDisplaySubcomponent.getStatusBarModeRepo() : null;
        if (statusBarModeRepo != null) {
            statusBarModeRepo.setSampledAppearanceRegions(CollectionsKt___CollectionsKt.filterNotNull(list));
        }
    }
}
