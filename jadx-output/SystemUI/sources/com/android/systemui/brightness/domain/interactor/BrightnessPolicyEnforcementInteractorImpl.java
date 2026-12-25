package com.android.systemui.brightness.domain.interactor;

import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.brightness.data.repository.BrightnessPolicyRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.util.policy.PolicyRestriction;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessPolicyEnforcementInteractorImpl implements BrightnessPolicyEnforcementInteractor {
    private final ActivityStarter activityStarter;
    private final Flow brightnessPolicyRestriction;

    public BrightnessPolicyEnforcementInteractorImpl(BrightnessPolicyRepository brightnessPolicyRepository, ActivityStarter activityStarter) {
        this.activityStarter = activityStarter;
        this.brightnessPolicyRestriction = brightnessPolicyRepository.getRestrictionPolicy();
    }

    @Override // com.android.systemui.brightness.domain.interactor.BrightnessPolicyEnforcementInteractor
    public Flow getBrightnessPolicyRestriction() {
        return this.brightnessPolicyRestriction;
    }

    @Override // com.android.systemui.brightness.domain.interactor.BrightnessPolicyEnforcementInteractor
    public void startAdminSupportDetailsDialog(PolicyRestriction.Restricted restricted) {
        this.activityStarter.postStartActivityDismissingKeyguard(RestrictedLockUtils.getShowAdminSupportDetailsIntent$1(restricted.getAdmin()), 0);
    }
}
