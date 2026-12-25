package com.android.systemui.display.domain.interactor;

import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository;
import com.android.systemui.display.shared.model.DisplayWindowProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DisplayWindowPropertiesInteractorImpl implements DisplayWindowPropertiesInteractor {
    private final DisplayWindowPropertiesRepository repo;

    public DisplayWindowPropertiesInteractorImpl(DisplayWindowPropertiesRepository displayWindowPropertiesRepository) {
        this.repo = displayWindowPropertiesRepository;
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayWindowPropertiesInteractor
    public DisplayWindowProperties getForBaseApplication(int i) {
        return this.repo.get(i, 1);
    }

    @Override // com.android.systemui.display.domain.interactor.DisplayWindowPropertiesInteractor
    public DisplayWindowProperties getForStatusBar(int i) {
        return this.repo.get(i, 2000);
    }
}
