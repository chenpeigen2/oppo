package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BuildCompat {
    public static final BuildCompat INSTANCE = new BuildCompat();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Api30Impl {
        public static final Api30Impl INSTANCE = new Api30Impl();
    }

    static {
        Api30Impl api30Impl = Api30Impl.INSTANCE;
        api30Impl.getClass();
        SdkExtensions.getExtensionVersion(30);
        api30Impl.getClass();
        SdkExtensions.getExtensionVersion(31);
        api30Impl.getClass();
        SdkExtensions.getExtensionVersion(33);
        api30Impl.getClass();
        SdkExtensions.getExtensionVersion(1000000);
    }

    public static final boolean isAtLeastB_1() {
        return Build.VERSION.SDK_INT_FULL >= 3600001;
    }

    public static final boolean isAtLeastPreReleaseCodename(String str, String str2) {
        if (!"REL".equals(str2)) {
            Locale locale = Locale.ROOT;
            Integer num = Intrinsics.areEqual(str2.toUpperCase(locale), "BAKLAVA") ? num : null;
            num = Intrinsics.areEqual(str.toUpperCase(locale), "BAKLAVA") ? 0 : null;
            if (num == null || num == null) {
                if (num == null && num == null) {
                    if (str2.toUpperCase(locale).compareTo(str.toUpperCase(locale)) >= 0) {
                        return true;
                    }
                } else if (num != null) {
                    return true;
                }
            } else if (num.intValue() >= num.intValue()) {
                return true;
            }
        }
        return false;
    }
}
