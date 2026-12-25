package com.oplusos.keyguard.utils;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KgdLogUtil {
    public static final KgdLogUtil INSTANCE = new KgdLogUtil();
    public static final String LIMIT_TYPE_FINGERPRINT_UI_MECH = "OnScreenFingerprintUiMechLimit";
    private static final Map<String, Integer> limitTypeCntMap;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        limitTypeCntMap = linkedHashMap;
        linkedHashMap.put(LIMIT_TYPE_FINGERPRINT_UI_MECH, 0);
    }

    public static final void d(String str, String str2, int i, boolean z, Function0 function0) {
        if (LogUtil.getNormalDebug() && isAllowLimitPrint(i, str2, z) && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            String str3 = (String) function0.invoke();
            if (str3 == null) {
                str3 = "";
            }
            ExifInterface$$ExternalSyntheticOutline1.m(sbM16m, str3, "SystemUi--Keyguard");
        }
    }

    public static /* synthetic */ void d$default(String str, String str2, int i, boolean z, Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            i = 8;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        d(str, str2, i, z, function0);
    }

    public static final void e(String str, String str2) {
        LogUtil.e$default("Keyguard", str, str2, null, 8);
    }

    public static final void i(String str, String str2, int i, boolean z, Function0 function0) {
        if (isAllowLimitPrint(i, str2, z)) {
            LogUtil.i$default("Keyguard", str, (String) function0.invoke(), null, 8);
        }
    }

    public static /* synthetic */ void i$default(String str, String str2, int i, boolean z, Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            i = 8;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        i(str, str2, i, z, function0);
    }

    public static final boolean isAllowLimitPrint(int i, String str, boolean z) {
        if (z) {
            return true;
        }
        Map<String, Integer> map = limitTypeCntMap;
        Integer num = map.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue == 0) {
            map.put(str, 1);
            return true;
        }
        int i2 = iIntValue + 1;
        if (i2 > i) {
            map.put(str, 0);
        } else {
            map.put(str, Integer.valueOf(i2));
        }
        return false;
    }

    public static final void w(String str, String str2) {
        LogUtil.w$default("Keyguard", str, str2, null, 8);
    }

    public static final void e(String str, String str2, Throwable th) {
        LogUtil.e("Keyguard", str, str2, th);
    }

    public static final void i(String str, String str2, Function0 function0) {
        i$default(str, str2, 0, false, function0, 12);
    }

    public static final void i(String str, String str2) {
        LogUtil.i$default("Keyguard", str, str2, null, 8);
    }

    public static final void i(String str, String str2, int i, Function0 function0) {
        i$default(str, str2, i, false, function0, 8);
    }

    public static final void d(String str, String str2, Function0 function0) {
        d$default(str, str2, 0, false, function0, 12);
    }

    public static final void d(String str, String str2) {
        LogUtil.d$default(8, "Keyguard", str, str2);
    }

    public static final void d(String str, String str2, int i, Function0 function0) {
        d$default(str, str2, i, false, function0, 8);
    }

    public static final void d(String str, Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            String str2 = (String) function0.invoke();
            if (str2 == null) {
                str2 = "";
            }
            ExifInterface$$ExternalSyntheticOutline1.m(sbM16m, str2, "SystemUi--Keyguard");
        }
    }
}
