package com.android.systemui.navigation.domain.interactor;

import com.android.systemui.navigation.data.repository.NavigationRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NavigationInteractor {
    private final Flow isGesturalMode;

    public NavigationInteractor(NavigationRepository navigationRepository) {
        this.isGesturalMode = navigationRepository.isGesturalMode();
    }

    public final Flow isGesturalMode() {
        return this.isGesturalMode;
    }
}
