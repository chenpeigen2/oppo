package com.android.systemui.qs.tiles.base.domain.interactor;

import android.content.Context;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.RestrictedLockUtilsInternal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RestrictedLockProxy {
    private final Context context;

    public RestrictedLockProxy(Context context) {
        this.context = context;
    }

    public final RestrictedLockUtils.EnforcedAdmin getEnforcedAdmin(int i, String str) {
        return RestrictedLockUtilsInternal.checkIfRestrictionEnforced(this.context, str, i);
    }

    public final boolean hasBaseUserRestriction(int i, String str) {
        return RestrictedLockUtilsInternal.hasBaseUserRestriction(this.context, str, i);
    }
}
