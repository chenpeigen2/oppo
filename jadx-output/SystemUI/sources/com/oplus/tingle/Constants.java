package com.oplus.tingle;

import com.oplus.tingle.ipc.utils.VersionUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class Constants {
    public static String getAppPlatformPackageName() {
        if (VersionUtils.isOsVersion11_3()) {
            return "com.oplus.appplatform";
        }
        String str = (String) getAppPlatformPackageNameCompat();
        return str == null ? "" : str;
    }

    private static Object getAppPlatformPackageNameCompat() {
        return null;
    }

    public static String getBinderDescriptor() {
        return VersionUtils.isOsVersion11_3() ? "com.oplus.epona.binder" : (String) getBinderDescriptorCompat();
    }

    private static Object getBinderDescriptorCompat() {
        return null;
    }

    public static String getExtraBinder() {
        return VersionUtils.isOsVersion11_3() ? "com.oplus.epona.ext_binder" : (String) getExtraBinderCompat();
    }

    private static Object getExtraBinderCompat() {
        return null;
    }

    private static Object getMasterProviderCompat() {
        return null;
    }

    public static String getMasterProviderUri() {
        return VersionUtils.isOsVersion11_3() ? "com.oplus.appplatform.master.provider" : (String) getMasterProviderCompat();
    }
}
