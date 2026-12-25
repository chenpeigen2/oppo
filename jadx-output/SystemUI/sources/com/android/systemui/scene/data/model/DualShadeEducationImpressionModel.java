package com.android.systemui.scene.data.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DualShadeEducationImpressionModel {
    public final boolean everShownNotificationsShade;
    public final boolean everShownNotificationsTooltip;
    public final boolean everShownQuickSettingsShade;
    public final boolean everShownQuickSettingsTooltip;

    public DualShadeEducationImpressionModel(boolean z, boolean z2, boolean z3, boolean z4) {
        this.everShownNotificationsShade = z;
        this.everShownQuickSettingsShade = z2;
        this.everShownNotificationsTooltip = z3;
        this.everShownQuickSettingsTooltip = z4;
    }

    public final DualShadeEducationImpressionModel copy(boolean z, boolean z2, boolean z3, boolean z4) {
        return new DualShadeEducationImpressionModel(z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DualShadeEducationImpressionModel)) {
            return false;
        }
        DualShadeEducationImpressionModel dualShadeEducationImpressionModel = (DualShadeEducationImpressionModel) obj;
        return this.everShownNotificationsShade == dualShadeEducationImpressionModel.everShownNotificationsShade && this.everShownQuickSettingsShade == dualShadeEducationImpressionModel.everShownQuickSettingsShade && this.everShownNotificationsTooltip == dualShadeEducationImpressionModel.everShownNotificationsTooltip && this.everShownQuickSettingsTooltip == dualShadeEducationImpressionModel.everShownQuickSettingsTooltip;
    }

    public final boolean getEverShownNotificationsShade() {
        return this.everShownNotificationsShade;
    }

    public final boolean getEverShownNotificationsTooltip() {
        return this.everShownNotificationsTooltip;
    }

    public final boolean getEverShownQuickSettingsShade() {
        return this.everShownQuickSettingsShade;
    }

    public final boolean getEverShownQuickSettingsTooltip() {
        return this.everShownQuickSettingsTooltip;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.everShownQuickSettingsTooltip) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.everShownNotificationsShade) * 31, 31, this.everShownQuickSettingsShade), 31, this.everShownNotificationsTooltip);
    }

    public String toString() {
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", everShownQuickSettingsTooltip=", ")", TextFieldImplKt$$ExternalSyntheticOutline0.m("DualShadeEducationImpressionModel(everShownNotificationsShade=", ", everShownQuickSettingsShade=", ", everShownNotificationsTooltip=", this.everShownNotificationsShade, this.everShownQuickSettingsShade), this.everShownNotificationsTooltip, this.everShownQuickSettingsTooltip);
    }
}
