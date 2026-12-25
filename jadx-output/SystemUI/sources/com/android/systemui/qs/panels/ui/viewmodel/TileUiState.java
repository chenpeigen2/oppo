package com.android.systemui.qs.panels.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileUiState {
    private final AccessibilityUiState accessibilityUiState;
    public final boolean handlesMainClick;
    public final boolean handlesSettingsClick;
    public final boolean handlesToggleClick;
    private final String label;
    private final String secondaryLabel;
    private final Drawable sideDrawable;
    public final int visualState;

    public TileUiState(String str, String str2, int i, boolean z, boolean z2, boolean z3, Drawable drawable, AccessibilityUiState accessibilityUiState) {
        this.label = str;
        this.secondaryLabel = str2;
        this.visualState = i;
        this.handlesMainClick = z;
        this.handlesSettingsClick = z2;
        this.handlesToggleClick = z3;
        this.sideDrawable = drawable;
        this.accessibilityUiState = accessibilityUiState;
    }

    public final String component1() {
        return this.label;
    }

    public final String component2() {
        return this.secondaryLabel;
    }

    public final Drawable component7() {
        return this.sideDrawable;
    }

    public final AccessibilityUiState component8() {
        return this.accessibilityUiState;
    }

    public final TileUiState copy(String str, String str2, int i, boolean z, boolean z2, boolean z3, Drawable drawable, AccessibilityUiState accessibilityUiState) {
        return new TileUiState(str, str2, i, z, z2, z3, drawable, accessibilityUiState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileUiState)) {
            return false;
        }
        TileUiState tileUiState = (TileUiState) obj;
        return Intrinsics.areEqual(this.label, tileUiState.label) && Intrinsics.areEqual(this.secondaryLabel, tileUiState.secondaryLabel) && this.visualState == tileUiState.visualState && this.handlesMainClick == tileUiState.handlesMainClick && this.handlesSettingsClick == tileUiState.handlesSettingsClick && this.handlesToggleClick == tileUiState.handlesToggleClick && Intrinsics.areEqual(this.sideDrawable, tileUiState.sideDrawable) && Intrinsics.areEqual(this.accessibilityUiState, tileUiState.accessibilityUiState);
    }

    public final AccessibilityUiState getAccessibilityUiState() {
        return this.accessibilityUiState;
    }

    public final boolean getHandlesMainClick() {
        return this.handlesMainClick;
    }

    public final boolean getHandlesSettingsClick() {
        return this.handlesSettingsClick;
    }

    public final boolean getHandlesToggleClick() {
        return this.handlesToggleClick;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSecondaryLabel() {
        return this.secondaryLabel;
    }

    public final Drawable getSideDrawable() {
        return this.sideDrawable;
    }

    public final int getVisualState() {
        return this.visualState;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.visualState, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.label.hashCode() * 31, 31, this.secondaryLabel), 31), 31, this.handlesMainClick), 31, this.handlesSettingsClick), 31, this.handlesToggleClick);
        Drawable drawable = this.sideDrawable;
        return this.accessibilityUiState.hashCode() + ((iM + (drawable == null ? 0 : drawable.hashCode())) * 31);
    }

    public final boolean isToggleable() {
        return this.accessibilityUiState.getToggleableState() != null;
    }

    public String toString() {
        String str = this.label;
        String str2 = this.secondaryLabel;
        Drawable drawable = this.sideDrawable;
        AccessibilityUiState accessibilityUiState = this.accessibilityUiState;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("TileUiState(label=", str, ", secondaryLabel=", str2, ", visualState=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.visualState, ", handlesMainClick=", ", handlesSettingsClick=", sbM, this.handlesMainClick);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", handlesToggleClick=", ", sideDrawable=", sbM, this.handlesSettingsClick, this.handlesToggleClick);
        sbM.append(drawable);
        sbM.append(", accessibilityUiState=");
        sbM.append(accessibilityUiState);
        sbM.append(")");
        return sbM.toString();
    }
}
