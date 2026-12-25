package com.oplus.deviceplugin.sdk.utils;

import com.oplus.wrapper.os.SystemProperties;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SystemPropertiesUtils {
    private static final String OPLUS_INIT_DENSITY = "persist.sys.display.density";
    private static final String RO_CONFIG_AREA = "ro.oplus.image.my_stock.type";
    private static final String RO_CONFIG_BRAND = "ro.oplus.image.system_ext.brand";
    private static final String RO_CONFIG_DEVICE_TYPE = "ro.oplus.image.system_ext.device_type";
    public static final SystemPropertiesUtils INSTANCE = new SystemPropertiesUtils();
    private static final Lazy area$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils$area$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SystemProperties.get("ro.oplus.image.my_stock.type");
        }
    });
    private static final Lazy brand$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils$brand$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SystemProperties.get("ro.oplus.image.system_ext.brand");
        }
    });
    private static final Lazy deviceType$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils$deviceType$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SystemProperties.get("ro.oplus.image.system_ext.device_type");
        }
    });

    private final String getArea() {
        return (String) area$delegate.getValue();
    }

    private final String getBrand() {
        return (String) brand$delegate.getValue();
    }

    private final String getDeviceType() {
        return (String) deviceType$delegate.getValue();
    }

    public final int getGetInitDensity() {
        Integer intOrNull;
        String str = SystemProperties.get(OPLUS_INIT_DENSITY);
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public final boolean isBrandOnePlus() {
        String brand = getBrand();
        if (brand != null) {
            return StringsKt__StringsKt.contains((CharSequence) brand, (CharSequence) "oneplus", true);
        }
        return false;
    }

    public final boolean isBrandRealMe() {
        String brand = getBrand();
        if (brand != null) {
            return StringsKt__StringsKt.contains((CharSequence) brand, (CharSequence) "realme", true);
        }
        return false;
    }

    public final boolean isRegionDomestic() {
        String area = getArea();
        if (area != null) {
            return StringsKt__StringsKt.contains((CharSequence) area, (CharSequence) "domestic", true);
        }
        return false;
    }
}
