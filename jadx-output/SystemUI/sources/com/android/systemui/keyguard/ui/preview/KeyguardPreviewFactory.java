package com.android.systemui.keyguard.ui.preview;

import android.os.Bundle;
import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository;
import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepositoryFactory;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractorFactory;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModelFactory;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewSmartspaceViewModelFactory;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModelFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardPreviewFactory {
    private final KeyguardPreviewClockViewModelFactory clockModelFactory;
    private final KeyguardPreviewInteractorFactory interactorFactory;
    private final KeyguardPreviewRendererFactory rendererFactory;
    private final KeyguardPreviewRepositoryFactory repositoryFactory;
    private final KeyguardPreviewSmartspaceViewModelFactory smartspaceModelFactory;
    private final KeyguardPreviewViewModelFactory viewModelFactory;

    public KeyguardPreviewFactory(KeyguardPreviewRepositoryFactory keyguardPreviewRepositoryFactory, KeyguardPreviewInteractorFactory keyguardPreviewInteractorFactory, KeyguardPreviewViewModelFactory keyguardPreviewViewModelFactory, KeyguardPreviewClockViewModelFactory keyguardPreviewClockViewModelFactory, KeyguardPreviewSmartspaceViewModelFactory keyguardPreviewSmartspaceViewModelFactory, KeyguardPreviewRendererFactory keyguardPreviewRendererFactory) {
        this.repositoryFactory = keyguardPreviewRepositoryFactory;
        this.interactorFactory = keyguardPreviewInteractorFactory;
        this.viewModelFactory = keyguardPreviewViewModelFactory;
        this.clockModelFactory = keyguardPreviewClockViewModelFactory;
        this.smartspaceModelFactory = keyguardPreviewSmartspaceViewModelFactory;
        this.rendererFactory = keyguardPreviewRendererFactory;
    }

    public final KeyguardPreview create(Bundle bundle) {
        KeyguardPreviewRepository keyguardPreviewRepositoryCreate = this.repositoryFactory.create(bundle);
        KeyguardPreviewInteractor keyguardPreviewInteractorCreate = this.interactorFactory.create(keyguardPreviewRepositoryCreate);
        KeyguardPreviewViewModel keyguardPreviewViewModelCreate = this.viewModelFactory.create(keyguardPreviewInteractorCreate);
        KeyguardPreviewClockViewModel keyguardPreviewClockViewModelCreate = this.clockModelFactory.create(keyguardPreviewInteractorCreate);
        KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModelCreate = this.smartspaceModelFactory.create(keyguardPreviewInteractorCreate, keyguardPreviewClockViewModelCreate);
        return new KeyguardPreview(keyguardPreviewRepositoryCreate, keyguardPreviewInteractorCreate, keyguardPreviewViewModelCreate, keyguardPreviewClockViewModelCreate, keyguardPreviewSmartspaceViewModelCreate, this.rendererFactory.create(keyguardPreviewViewModelCreate, keyguardPreviewClockViewModelCreate, keyguardPreviewSmartspaceViewModelCreate));
    }
}
