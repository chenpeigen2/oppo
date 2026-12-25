package com.android.systemui.communal.ui.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AccessibilityResizeAction {
    private final String description;
    private final ImageVector icon;
    public final boolean isVisible;
    private final Function0 onClick;

    public AccessibilityResizeAction(boolean z, ImageVector imageVector, String str, Function0 function0) {
        this.isVisible = z;
        this.icon = imageVector;
        this.description = str;
        this.onClick = function0;
    }

    public final ImageVector component2() {
        return this.icon;
    }

    public final String component3() {
        return this.description;
    }

    public final Function0 component4() {
        return this.onClick;
    }

    public final AccessibilityResizeAction copy(boolean z, ImageVector imageVector, String str, Function0 function0) {
        return new AccessibilityResizeAction(z, imageVector, str, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityResizeAction)) {
            return false;
        }
        AccessibilityResizeAction accessibilityResizeAction = (AccessibilityResizeAction) obj;
        return this.isVisible == accessibilityResizeAction.isVisible && Intrinsics.areEqual(this.icon, accessibilityResizeAction.icon) && Intrinsics.areEqual(this.description, accessibilityResizeAction.description) && Intrinsics.areEqual(this.onClick, accessibilityResizeAction.onClick);
    }

    public final String getDescription() {
        return this.description;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        return this.onClick.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.icon.hashCode() + (Boolean.hashCode(this.isVisible) * 31)) * 31, 31, this.description);
    }

    public String toString() {
        return "AccessibilityResizeAction(isVisible=" + this.isVisible + ", icon=" + this.icon + ", description=" + this.description + ", onClick=" + this.onClick + ")";
    }
}
