package com.android.systemui.util.policy;

import android.content.Context;
import com.android.settingslib.RestrictedLockUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface UserRestrictionChecker {
    RestrictedLockUtils.EnforcedAdmin checkIfRestrictionEnforced(Context context, String str, int i);

    boolean hasBaseUserRestriction(Context context, String str, int i);
}
