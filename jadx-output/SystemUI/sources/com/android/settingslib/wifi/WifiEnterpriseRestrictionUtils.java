package com.android.settingslib.wifi;

import android.content.Context;
import android.os.UserManager;
import com.android.internal.annotations.VisibleForTesting;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class WifiEnterpriseRestrictionUtils {
    @VisibleForTesting
    public static boolean hasUserRestrictionFromT(Context context, String str) {
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        if (userManager == null) {
            return false;
        }
        return userManager.hasUserRestriction(str);
    }
}
