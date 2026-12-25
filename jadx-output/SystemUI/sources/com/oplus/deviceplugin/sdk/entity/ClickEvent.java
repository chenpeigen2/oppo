package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.deviceplugin.sdk.utils.PrivacyMaskUtils;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes6.dex */
public final class ClickEvent {
    private final String action;
    private final String dataUri;
    private final int flags;
    private final String method;
    private final String packageName;
    private final List<ClickParam> params;
    private final String type;
    private final String uri;

    public /* synthetic */ ClickEvent(String str, String str2, String str3, int i, String str4, String str5, String str6, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, list);
    }

    public static /* synthetic */ ClickEvent copy$default(ClickEvent clickEvent, String str, String str2, String str3, int i, String str4, String str5, String str6, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = clickEvent.type;
        }
        if ((i2 & 2) != 0) {
            str2 = clickEvent.packageName;
        }
        if ((i2 & 4) != 0) {
            str3 = clickEvent.action;
        }
        if ((i2 & 8) != 0) {
            i = clickEvent.flags;
        }
        if ((i2 & 16) != 0) {
            str4 = clickEvent.dataUri;
        }
        if ((i2 & 32) != 0) {
            str5 = clickEvent.uri;
        }
        if ((i2 & 64) != 0) {
            str6 = clickEvent.method;
        }
        if ((i2 & 128) != 0) {
            list = clickEvent.params;
        }
        String str7 = str6;
        List list2 = list;
        String str8 = str4;
        String str9 = str5;
        return clickEvent.copy(str, str2, str3, i, str8, str9, str7, list2);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.packageName;
    }

    public final String component3() {
        return this.action;
    }

    public final int component4() {
        return this.flags;
    }

    public final String component5() {
        return this.dataUri;
    }

    public final String component6() {
        return this.uri;
    }

    public final String component7() {
        return this.method;
    }

    public final List<ClickParam> component8() {
        return this.params;
    }

    public final ClickEvent copy(String str, String str2, String str3, int i, String str4, String str5, String str6, List<ClickParam> list) {
        return new ClickEvent(str, str2, str3, i, str4, str5, str6, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickEvent)) {
            return false;
        }
        ClickEvent clickEvent = (ClickEvent) obj;
        return Intrinsics.areEqual(this.type, clickEvent.type) && Intrinsics.areEqual(this.packageName, clickEvent.packageName) && Intrinsics.areEqual(this.action, clickEvent.action) && this.flags == clickEvent.flags && Intrinsics.areEqual(this.dataUri, clickEvent.dataUri) && Intrinsics.areEqual(this.uri, clickEvent.uri) && Intrinsics.areEqual(this.method, clickEvent.method) && Intrinsics.areEqual(this.params, clickEvent.params);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getDataUri() {
        return this.dataUri;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final List<ClickParam> getParams() {
        return this.params;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return this.params.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.flags, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.packageName), 31, this.action), 31), 31, this.dataUri), 31, this.uri), 31, this.method);
    }

    public String toString() {
        String str = this.type;
        String strMaskPkg = PrivacyMaskUtils.maskPkg(this.packageName);
        String strMaskPkg2 = PrivacyMaskUtils.maskPkg(this.action);
        int i = this.flags;
        String str2 = this.dataUri;
        String str3 = this.uri;
        String str4 = this.method;
        List<ClickParam> list = this.params;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ClickEvent(type=", str, ", packageName=", strMaskPkg, ", action=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i, strMaskPkg2, ", flags=", ", dataUri='", sbM);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str2, "', uri='", str3, "', method='");
        sbM.append(str4);
        sbM.append("', params=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }

    public ClickEvent(String str, String str2, String str3, int i, String str4, String str5, String str6, List<ClickParam> list) {
        this.type = str;
        this.packageName = str2;
        this.action = str3;
        this.flags = i;
        this.dataUri = str4;
        this.uri = str5;
        this.method = str6;
        this.params = list;
    }
}
