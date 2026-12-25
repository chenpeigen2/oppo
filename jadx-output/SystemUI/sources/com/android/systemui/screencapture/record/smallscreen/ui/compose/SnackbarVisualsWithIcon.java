package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarVisuals;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SnackbarVisualsWithIcon implements SnackbarVisuals {
    private final String actionLabel;
    private final SnackbarDuration duration;
    public final int iconRes;
    private final String message;
    public final boolean withDismissAction;

    public /* synthetic */ SnackbarVisualsWithIcon(String str, int i, String str2, int i2) {
        this(str, i, (i2 & 4) != 0 ? null : str2, true, SnackbarDuration.Short);
    }

    public final String component1() {
        return this.message;
    }

    public final String component3() {
        return this.actionLabel;
    }

    public final SnackbarDuration component5() {
        return this.duration;
    }

    public final SnackbarVisualsWithIcon copy(String str, int i, String str2, boolean z, SnackbarDuration snackbarDuration) {
        return new SnackbarVisualsWithIcon(str, i, str2, z, snackbarDuration);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SnackbarVisualsWithIcon)) {
            return false;
        }
        SnackbarVisualsWithIcon snackbarVisualsWithIcon = (SnackbarVisualsWithIcon) obj;
        return Intrinsics.areEqual(this.message, snackbarVisualsWithIcon.message) && this.iconRes == snackbarVisualsWithIcon.iconRes && Intrinsics.areEqual(this.actionLabel, snackbarVisualsWithIcon.actionLabel) && this.withDismissAction == snackbarVisualsWithIcon.withDismissAction && this.duration == snackbarVisualsWithIcon.duration;
    }

    @Override // androidx.compose.material3.SnackbarVisuals
    public String getActionLabel() {
        return this.actionLabel;
    }

    @Override // androidx.compose.material3.SnackbarVisuals
    public SnackbarDuration getDuration() {
        return this.duration;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    @Override // androidx.compose.material3.SnackbarVisuals
    public String getMessage() {
        return this.message;
    }

    @Override // androidx.compose.material3.SnackbarVisuals
    public boolean getWithDismissAction() {
        return this.withDismissAction;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.iconRes, this.message.hashCode() * 31, 31);
        String str = this.actionLabel;
        return this.duration.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.withDismissAction);
    }

    public String toString() {
        String str = this.message;
        String str2 = this.actionLabel;
        SnackbarDuration snackbarDuration = this.duration;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.iconRes, "SnackbarVisualsWithIcon(message=", str, ", iconRes=", ", actionLabel=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str2, ", withDismissAction=", ", duration=", sbM4621m, this.withDismissAction);
        sbM4621m.append(snackbarDuration);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }

    public SnackbarVisualsWithIcon(String str, int i, String str2, boolean z, SnackbarDuration snackbarDuration) {
        this.message = str;
        this.iconRes = i;
        this.actionLabel = str2;
        this.withDismissAction = z;
        this.duration = snackbarDuration;
    }
}
