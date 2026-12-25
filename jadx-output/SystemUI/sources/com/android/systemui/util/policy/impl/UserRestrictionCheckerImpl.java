package com.android.systemui.util.policy.impl;

import android.content.Context;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.RestrictedLockUtilsInternal;
import com.android.systemui.util.policy.UserRestrictionChecker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserRestrictionCheckerImpl implements UserRestrictionChecker {
    @Override // com.android.systemui.util.policy.UserRestrictionChecker
    public RestrictedLockUtils.EnforcedAdmin checkIfRestrictionEnforced(Context context, String str, int i) {
        return RestrictedLockUtilsInternal.checkIfRestrictionEnforced(context, str, i);
    }

    @Override // com.android.systemui.util.policy.UserRestrictionChecker
    public boolean hasBaseUserRestriction(Context context, String str, int i) {
        return RestrictedLockUtilsInternal.hasBaseUserRestriction(context, str, i);
    }
}
