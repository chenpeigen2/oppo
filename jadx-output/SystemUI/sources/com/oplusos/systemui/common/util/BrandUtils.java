package com.oplusos.systemui.common.util;

import android.text.TextUtils;
import com.oplus.wrapper.os.SystemProperties;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BrandUtils {
    public static final BrandUtils INSTANCE = new BrandUtils();
    public static boolean isOneplus;
    public static boolean isOppo;
    public static boolean isRealme;

    static {
        String lowerCase = SystemProperties.get("ro.oplus.image.system_ext.brand", "oppo").toLowerCase(Locale.getDefault());
        isOppo = TextUtils.equals(lowerCase, "oppo");
        isOneplus = TextUtils.equals(lowerCase, "oneplus");
        isRealme = TextUtils.equals(lowerCase, "realme");
    }

    public static final int getBrandProductCode() {
        if (isRealme) {
            return 1;
        }
        return isOneplus ? 2 : 0;
    }

    public final void setOneplus(boolean z) {
        isOneplus = z;
    }

    public final void setOppo(boolean z) {
        isOppo = z;
    }

    public final void setRealme(boolean z) {
        isRealme = z;
    }
}
