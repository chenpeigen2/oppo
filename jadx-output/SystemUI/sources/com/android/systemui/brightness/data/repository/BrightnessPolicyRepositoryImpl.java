package com.android.systemui.brightness.data.repository;

import android.content.Context;
import android.content.pm.UserInfo;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.policy.PolicyRestriction;
import com.android.systemui.util.policy.UserRestrictionChecker;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessPolicyRepositoryImpl implements BrightnessPolicyRepository {
    private final Context applicationContext;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow restrictionPolicy;
    private final UserRestrictionChecker userRestrictionChecker;

    public static PolicyRestriction $r8$lambda$4Npfgp2nTv5QGrYiHUxJTIeozag(BrightnessPolicyRepositoryImpl brightnessPolicyRepositoryImpl, UserInfo userInfo) {
        RestrictedLockUtils.EnforcedAdmin enforcedAdminCheckIfRestrictionEnforced = brightnessPolicyRepositoryImpl.userRestrictionChecker.checkIfRestrictionEnforced(brightnessPolicyRepositoryImpl.applicationContext, "no_config_brightness", userInfo.id);
        return enforcedAdminCheckIfRestrictionEnforced != null ? new PolicyRestriction.Restricted(enforcedAdminCheckIfRestrictionEnforced) : brightnessPolicyRepositoryImpl.userRestrictionChecker.hasBaseUserRestriction(brightnessPolicyRepositoryImpl.applicationContext, "no_config_brightness", userInfo.id) ? new PolicyRestriction.Restricted(new RestrictedLockUtils.EnforcedAdmin()) : PolicyRestriction.NoRestriction.INSTANCE;
    }

    public BrightnessPolicyRepositoryImpl(UserRepository userRepository, UserRestrictionChecker userRestrictionChecker, Context context, CoroutineDispatcher coroutineDispatcher) {
        this.userRestrictionChecker = userRestrictionChecker;
        this.applicationContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        BrightnessPolicyRepositoryImpl$$ExternalSyntheticLambda0 brightnessPolicyRepositoryImpl$$ExternalSyntheticLambda0 = new BrightnessPolicyRepositoryImpl$$ExternalSyntheticLambda0();
        brightnessPolicyRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(flowSelectedUserInfo);
        BrightnessPolicyRepositoryImpl$special$$inlined$mapDirect$1 brightnessPolicyRepositoryImpl$special$$inlined$mapDirect$1 = new BrightnessPolicyRepositoryImpl$special$$inlined$mapDirect$1();
        brightnessPolicyRepositoryImpl$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        brightnessPolicyRepositoryImpl$special$$inlined$mapDirect$1.$callee$inlined = brightnessPolicyRepositoryImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.restrictionPolicy = FlowKt.flowOn(brightnessPolicyRepositoryImpl$special$$inlined$mapDirect$1, coroutineDispatcher);
    }

    private static /* synthetic */ void getApplicationContext$annotations() {
    }

    private static /* synthetic */ void getBackgroundDispatcher$annotations() {
    }

    @Override // com.android.systemui.brightness.data.repository.BrightnessPolicyRepository
    public Flow getRestrictionPolicy() {
        return this.restrictionPolicy;
    }
}
