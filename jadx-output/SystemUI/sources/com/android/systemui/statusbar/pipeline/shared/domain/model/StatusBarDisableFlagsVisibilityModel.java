package com.android.systemui.statusbar.pipeline.shared.domain.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarDisableFlagsVisibilityModel {
    public final boolean animate;
    public final boolean areNotificationIconsAllowed;
    public final boolean isClockAllowed;
    public final boolean isSystemInfoAllowed;

    public StatusBarDisableFlagsVisibilityModel(boolean z, boolean z2, boolean z3, boolean z4) {
        this.isClockAllowed = z;
        this.areNotificationIconsAllowed = z2;
        this.isSystemInfoAllowed = z3;
        this.animate = z4;
    }

    public final StatusBarDisableFlagsVisibilityModel copy(boolean z, boolean z2, boolean z3, boolean z4) {
        return new StatusBarDisableFlagsVisibilityModel(z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusBarDisableFlagsVisibilityModel)) {
            return false;
        }
        StatusBarDisableFlagsVisibilityModel statusBarDisableFlagsVisibilityModel = (StatusBarDisableFlagsVisibilityModel) obj;
        return this.isClockAllowed == statusBarDisableFlagsVisibilityModel.isClockAllowed && this.areNotificationIconsAllowed == statusBarDisableFlagsVisibilityModel.areNotificationIconsAllowed && this.isSystemInfoAllowed == statusBarDisableFlagsVisibilityModel.isSystemInfoAllowed && this.animate == statusBarDisableFlagsVisibilityModel.animate;
    }

    public final boolean getAnimate() {
        return this.animate;
    }

    public final boolean getAreNotificationIconsAllowed() {
        return this.areNotificationIconsAllowed;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.animate) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isClockAllowed) * 31, 31, this.areNotificationIconsAllowed), 31, this.isSystemInfoAllowed);
    }

    public String toString() {
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", animate=", ")", TextFieldImplKt$$ExternalSyntheticOutline0.m("StatusBarDisableFlagsVisibilityModel(isClockAllowed=", ", areNotificationIconsAllowed=", ", isSystemInfoAllowed=", this.isClockAllowed, this.areNotificationIconsAllowed), this.isSystemInfoAllowed, this.animate);
    }
}
