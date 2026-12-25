package com.android.systemui.communal.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.HubOnboardingInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HubOnboardingViewModel extends ExclusiveActivatable {
    private final HubOnboardingInteractor hubOnboardingInteractor;
    private final Flow shouldShowHubOnboarding;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        HubOnboardingViewModel create();
    }

    public HubOnboardingViewModel(HubOnboardingInteractor hubOnboardingInteractor) {
        this.hubOnboardingInteractor = hubOnboardingInteractor;
        this.shouldShowHubOnboarding = hubOnboardingInteractor.getShouldShowHubOnboarding();
    }

    public final Flow getShouldShowHubOnboarding() {
        return this.shouldShowHubOnboarding;
    }

    public final void onDismissed() {
        this.hubOnboardingInteractor.setHubOnboardingDismissed();
    }
}
