package com.oplus.keyguard.compat.content.pm;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.oplus.keyguard.compat.ColorOSCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatPackageManager {
    public static final CompatPackageManager INSTANCE = new CompatPackageManager();

    public static final ApplicationInfo getApplicationInfoAsUser(Context context, String str, PackageManager.ApplicationInfoFlags applicationInfoFlags, int i) {
        ColorOSCompat.INSTANCE.getClass();
        return ColorOSCompat.check(37, 21) ? com.oplus.wrapper.content.pm.PackageManager.getApplicationInfoAsUser(context.getPackageManager(), str, applicationInfoFlags, i) : new com.oplus.wrapper.content.pm.PackageManager(context.getPackageManager()).getApplicationInfoAsUser(str, applicationInfoFlags, i);
    }

    public static final ApplicationInfo getApplicationInfoAsUser(Context context, String str, int i, int i2) {
        return getApplicationInfoAsUser(context, str, PackageManager.ApplicationInfoFlags.of(i), i2);
    }
}
