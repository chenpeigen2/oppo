package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.KeyguardSmartspaceRepository;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSmartspaceInteractor {
    private final StateFlow bcSmartspaceVisibility;
    private final StateFlow isWeatherEnabled;
    private final KeyguardSmartspaceRepository keyguardSmartspaceRepository;

    public KeyguardSmartspaceInteractor(KeyguardSmartspaceRepository keyguardSmartspaceRepository) {
        this.keyguardSmartspaceRepository = keyguardSmartspaceRepository;
        this.bcSmartspaceVisibility = keyguardSmartspaceRepository.getBcSmartspaceVisibility();
        this.isWeatherEnabled = keyguardSmartspaceRepository.isWeatherEnabled();
    }

    public final StateFlow getBcSmartspaceVisibility() {
        return this.bcSmartspaceVisibility;
    }

    public final StateFlow isWeatherEnabled() {
        return this.isWeatherEnabled;
    }

    public final void setBcSmartspaceVisibility(int i) {
        this.keyguardSmartspaceRepository.setBcSmartspaceVisibility(i);
    }
}
