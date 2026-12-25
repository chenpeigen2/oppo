package com.android.systemui.accessibility.domain.interactor;

import com.android.systemui.accessibility.data.repository.AccessibilityRepository;
import com.android.systemui.accessibility.data.repository.AccessibilityRepositoryImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AccessibilityInteractor {
    private final AccessibilityRepository a11yRepo;
    private final Flow isEnabled;
    private final StateFlow isEnabledFiltered;
    private final Flow isTouchExplorationEnabled;

    public AccessibilityInteractor(AccessibilityRepository accessibilityRepository) {
        this.a11yRepo = accessibilityRepository;
        this.isTouchExplorationEnabled = accessibilityRepository.isTouchExplorationEnabled();
        this.isEnabled = accessibilityRepository.isEnabled();
        this.isEnabledFiltered = accessibilityRepository.isEnabledFiltered();
    }

    /* renamed from: getRecommendedTimeout-UqaQ4Hc, reason: not valid java name */
    public final long m5436getRecommendedTimeoutUqaQ4Hc(long j) {
        return ((AccessibilityRepositoryImpl) this.a11yRepo).m5435getRecommendedTimeoutUqaQ4Hc(2, j);
    }

    public final Flow isEnabled() {
        return this.isEnabled;
    }

    public final StateFlow isEnabledFiltered() {
        return this.isEnabledFiltered;
    }

    public final Flow isTouchExplorationEnabled() {
        return this.isTouchExplorationEnabled;
    }
}
