package com.oplusos.systemui.common.utils;

import com.oplus.multiapp.OplusMultiAppManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMultiAppUtils {
    public static final OplusMultiAppUtils INSTANCE = new OplusMultiAppUtils();

    public static final String getMultiAppName(Integer num, String str) {
        if (num == null || str == null || str.length() == 0) {
            return null;
        }
        return OplusMultiAppManager.getInstance().getMultiAppAlias(str, num.intValue());
    }

    public static final boolean isClonedForPkg(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !OplusMultiAppManager.getInstance().getMultiAppUids(str).isEmpty();
    }

    public static final boolean isOplusMultiAppUser(Integer num) {
        if (num == null) {
            return false;
        }
        return OplusMultiAppManager.getInstance().isMultiAppUserId(num.intValue());
    }
}
