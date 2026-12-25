package com.android.systemui.volume.ui.compose.slider;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AccessibilityParams {
    private final String contentDescription;
    private final String stateDescription;

    public AccessibilityParams(String str, String str2) {
        this.contentDescription = str;
        this.stateDescription = str2;
    }

    public final String component1() {
        return this.contentDescription;
    }

    public final String component2() {
        return this.stateDescription;
    }

    public final AccessibilityParams copy(String str, String str2) {
        return new AccessibilityParams(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityParams)) {
            return false;
        }
        AccessibilityParams accessibilityParams = (AccessibilityParams) obj;
        return Intrinsics.areEqual(this.contentDescription, accessibilityParams.contentDescription) && Intrinsics.areEqual(this.stateDescription, accessibilityParams.stateDescription);
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getStateDescription() {
        return this.stateDescription;
    }

    public final int hashCode() {
        int iHashCode = this.contentDescription.hashCode() * 31;
        String str = this.stateDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("AccessibilityParams(contentDescription=", this.contentDescription, ", stateDescription=", this.stateDescription, ")");
    }
}
