package com.oplus.keyguard.config;

import android.text.TextUtils;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardStyleConfig extends Config {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "KeyguardStyleConfig";
    private final String baseUiStyleConfig;
    private final String clockStyleConfig;
    private final String pkg;
    private final String widgetStyleConfig;

    public /* synthetic */ KeyguardStyleConfig(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "com.oplus.keyguard.clock.digital" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ KeyguardStyleConfig copy$default(KeyguardStyleConfig keyguardStyleConfig, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: copy");
            return null;
        }
        if ((i & 1) != 0) {
            str = keyguardStyleConfig.pkg;
        }
        if ((i & 2) != 0) {
            str2 = keyguardStyleConfig.clockStyleConfig;
        }
        if ((i & 4) != 0) {
            str3 = keyguardStyleConfig.widgetStyleConfig;
        }
        if ((i & 8) != 0) {
            str4 = keyguardStyleConfig.baseUiStyleConfig;
        }
        return keyguardStyleConfig.copy(str, str2, str3, str4);
    }

    public final KeyguardStyleConfig copy(String str, String str2, String str3, String str4) {
        return new KeyguardStyleConfig(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardStyleConfig)) {
            return false;
        }
        KeyguardStyleConfig keyguardStyleConfig = (KeyguardStyleConfig) obj;
        return Intrinsics.areEqual(this.pkg, keyguardStyleConfig.pkg) && TextUtils.equals(this.clockStyleConfig, keyguardStyleConfig.clockStyleConfig) && TextUtils.equals(this.widgetStyleConfig, keyguardStyleConfig.widgetStyleConfig) && TextUtils.equals(this.baseUiStyleConfig, keyguardStyleConfig.baseUiStyleConfig);
    }

    public final String getBaseUiStyleConfig() {
        return this.baseUiStyleConfig;
    }

    public final String getClockStyleConfig() {
        return this.clockStyleConfig;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getWidgetStyleConfig() {
        return this.widgetStyleConfig;
    }

    public int hashCode() {
        int iHashCode = this.pkg.hashCode() * 31;
        String str = this.clockStyleConfig;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.widgetStyleConfig;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.baseUiStyleConfig;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.pkg;
        String str2 = this.clockStyleConfig;
        return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("KeyguardStyleConfig(pkg=", str, ", clockStyleConfig=", str2, ", widgetStyleConfig="), this.widgetStyleConfig, ", baseUiStyleConfig=", this.baseUiStyleConfig, ")");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public KeyguardStyleConfig() {
        this(null, null, null, null, 15, null);
    }

    public KeyguardStyleConfig(String str, String str2, String str3, String str4) {
        this.pkg = str;
        this.clockStyleConfig = str2;
        this.widgetStyleConfig = str3;
        this.baseUiStyleConfig = str4;
    }
}
