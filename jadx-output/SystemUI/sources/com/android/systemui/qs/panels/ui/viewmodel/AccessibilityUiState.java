package com.android.systemui.qs.panels.ui.viewmodel;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AccessibilityUiState {
    public final int accessibilityRole;
    private final String clickLabel;
    private final String contentDescription;
    private final String stateDescription;
    private final ToggleableState toggleableState;

    public AccessibilityUiState(String str, String str2, int i, ToggleableState toggleableState, String str3) {
        this.contentDescription = str;
        this.stateDescription = str2;
        this.accessibilityRole = i;
        this.toggleableState = toggleableState;
        this.clickLabel = str3;
    }

    public final String component1() {
        return this.contentDescription;
    }

    public final String component2() {
        return this.stateDescription;
    }

    public final ToggleableState component4() {
        return this.toggleableState;
    }

    public final String component5() {
        return this.clickLabel;
    }

    /* renamed from: copy-0MYt0_A, reason: not valid java name */
    public final AccessibilityUiState m6508copy0MYt0_A(String str, String str2, int i, ToggleableState toggleableState, String str3) {
        return new AccessibilityUiState(str, str2, i, toggleableState, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityUiState)) {
            return false;
        }
        AccessibilityUiState accessibilityUiState = (AccessibilityUiState) obj;
        return Intrinsics.areEqual(this.contentDescription, accessibilityUiState.contentDescription) && Intrinsics.areEqual(this.stateDescription, accessibilityUiState.stateDescription) && this.accessibilityRole == accessibilityUiState.accessibilityRole && this.toggleableState == accessibilityUiState.toggleableState && Intrinsics.areEqual(this.clickLabel, accessibilityUiState.clickLabel);
    }

    /* renamed from: getAccessibilityRole-o7Vup1c, reason: not valid java name */
    public final int m6509getAccessibilityRoleo7Vup1c() {
        return this.accessibilityRole;
    }

    public final String getClickLabel() {
        return this.clickLabel;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getStateDescription() {
        return this.stateDescription;
    }

    public final ToggleableState getToggleableState() {
        return this.toggleableState;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.accessibilityRole, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.contentDescription.hashCode() * 31, 31, this.stateDescription), 31);
        ToggleableState toggleableState = this.toggleableState;
        int iHashCode = (iM + (toggleableState == null ? 0 : toggleableState.hashCode())) * 31;
        String str = this.clickLabel;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.contentDescription;
        String str2 = this.stateDescription;
        String strM4073toStringimpl = Role.m4073toStringimpl(this.accessibilityRole);
        ToggleableState toggleableState = this.toggleableState;
        String str3 = this.clickLabel;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("AccessibilityUiState(contentDescription=", str, ", stateDescription=", str2, ", accessibilityRole=");
        sbM.append(strM4073toStringimpl);
        sbM.append(", toggleableState=");
        sbM.append(toggleableState);
        sbM.append(", clickLabel=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str3, ")");
    }
}
