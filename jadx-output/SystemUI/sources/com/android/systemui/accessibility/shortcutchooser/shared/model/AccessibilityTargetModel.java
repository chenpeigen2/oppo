package com.android.systemui.accessibility.shortcutchooser.shared.model;

import android.graphics.drawable.Drawable;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityTargetModel {
    private final String featureName;
    private final Drawable icon;
    public final boolean isAssigned;
    public final boolean isStateOn;
    public final boolean isToggleable;
    public final int shortcutType;
    private final String targetName;

    public AccessibilityTargetModel(int i, String str, String str2, Drawable drawable, boolean z, boolean z2, boolean z3) {
        this.shortcutType = i;
        this.targetName = str;
        this.featureName = str2;
        this.icon = drawable;
        this.isAssigned = z;
        this.isToggleable = z2;
        this.isStateOn = z3;
    }

    public final String component2() {
        return this.targetName;
    }

    public final String component3() {
        return this.featureName;
    }

    public final Drawable component4() {
        return this.icon;
    }

    public final AccessibilityTargetModel copy(int i, String str, String str2, Drawable drawable, boolean z, boolean z2, boolean z3) {
        return new AccessibilityTargetModel(i, str, str2, drawable, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityTargetModel)) {
            return false;
        }
        AccessibilityTargetModel accessibilityTargetModel = (AccessibilityTargetModel) obj;
        return this.shortcutType == accessibilityTargetModel.shortcutType && Intrinsics.areEqual(this.targetName, accessibilityTargetModel.targetName) && Intrinsics.areEqual(this.featureName, accessibilityTargetModel.featureName) && Intrinsics.areEqual(this.icon, accessibilityTargetModel.icon) && this.isAssigned == accessibilityTargetModel.isAssigned && this.isToggleable == accessibilityTargetModel.isToggleable && this.isStateOn == accessibilityTargetModel.isStateOn;
    }

    public final String getFeatureName() {
        return this.featureName;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getShortcutType() {
        return this.shortcutType;
    }

    public final String getTargetName() {
        return this.targetName;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isStateOn) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.icon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.shortcutType) * 31, 31, this.targetName), 31, this.featureName)) * 31, 31, this.isAssigned), 31, this.isToggleable);
    }

    public String toString() {
        String str = this.targetName;
        String str2 = this.featureName;
        Drawable drawable = this.icon;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.shortcutType, "AccessibilityTargetModel(shortcutType=", ", targetName=", str, ", featureName=");
        sbM.append(str2);
        sbM.append(", icon=");
        sbM.append(drawable);
        sbM.append(", isAssigned=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isToggleable=", ", isStateOn=", sbM, this.isAssigned, this.isToggleable);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.isStateOn);
    }
}
