package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.data.repository.CommunalSettingsRepository;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HubOnboardingInteractor {
    private final CommunalPrefsInteractor communalPrefsInteractor;
    private final Flow shouldShowHubOnboarding;

    public HubOnboardingInteractor(CommunalSceneInteractor communalSceneInteractor, CommunalSettingsRepository communalSettingsRepository, CommunalPrefsInteractor communalPrefsInteractor) {
        this.communalPrefsInteractor = communalPrefsInteractor;
        this.shouldShowHubOnboarding = communalSettingsRepository.getV2FlagEnabled() ? BooleanFlowOperators.allOf(BooleanFlowOperators.not(communalPrefsInteractor.isHubOnboardingDismissed()), communalSceneInteractor.isIdleOnCommunal()) : FlowKt.flowOf(Boolean.FALSE);
    }

    public final Flow getShouldShowHubOnboarding() {
        return this.shouldShowHubOnboarding;
    }

    public final Job setHubOnboardingDismissed() {
        CommunalPrefsInteractor communalPrefsInteractor = this.communalPrefsInteractor;
        return communalPrefsInteractor.setHubOnboardingDismissed(communalPrefsInteractor.userTracker.getUserInfo());
    }
}
