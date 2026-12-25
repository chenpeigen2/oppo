package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.deviceplugin.sdk.utils.PrivacyMaskUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes6.dex */
public final class ClickParam {
    public static final Companion Companion = new Companion();
    private static final String DEVICE_MAC = "device_mac_info";
    private static final String DEVICE_TITLE = "device_title";
    private final ParamFormat format;
    private final String key;
    private final String value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ClickParam(String str, String str2, ParamFormat paramFormat) {
        this.key = str;
        this.value = str2;
        this.format = paramFormat;
    }

    public static /* synthetic */ ClickParam copy$default(ClickParam clickParam, String str, String str2, ParamFormat paramFormat, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clickParam.key;
        }
        if ((i & 2) != 0) {
            str2 = clickParam.value;
        }
        if ((i & 4) != 0) {
            paramFormat = clickParam.format;
        }
        return clickParam.copy(str, str2, paramFormat);
    }

    public final String component1() {
        return this.key;
    }

    public final String component2() {
        return this.value;
    }

    public final ParamFormat component3() {
        return this.format;
    }

    public final ClickParam copy(String str, String str2, ParamFormat paramFormat) {
        return new ClickParam(str, str2, paramFormat);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickParam)) {
            return false;
        }
        ClickParam clickParam = (ClickParam) obj;
        return Intrinsics.areEqual(this.key, clickParam.key) && Intrinsics.areEqual(this.value, clickParam.value) && this.format == clickParam.format;
    }

    public final ParamFormat getFormat() {
        return this.format;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.format.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, 31, this.value);
    }

    public String toString() {
        String strMaskMacAddress;
        String str = this.key;
        if (Intrinsics.areEqual(str, DEVICE_TITLE)) {
            strMaskMacAddress = PrivacyMaskUtils.maskName(this.value);
        } else {
            boolean zAreEqual = Intrinsics.areEqual(str, DEVICE_MAC);
            String str2 = this.value;
            strMaskMacAddress = zAreEqual ? PrivacyMaskUtils.maskMacAddress(str2) : str2;
        }
        String str3 = this.key;
        ParamFormat paramFormat = this.format;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ClickParam(key='", str3, "', value='", strMaskMacAddress, "', format='");
        sbM.append(paramFormat);
        sbM.append("')");
        return sbM.toString();
    }
}
