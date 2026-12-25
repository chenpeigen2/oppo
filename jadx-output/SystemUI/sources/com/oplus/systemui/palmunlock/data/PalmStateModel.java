package com.oplus.systemui.palmunlock.data;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PalmStateModel {
    public final boolean fillLightSwitchEnable;
    public final boolean handUpSwitchEnabled;
    public final boolean hasEnrolled;
    public final boolean stayOnSwitchEnable;
    public final boolean unlockSwitchEnabled;

    public PalmStateModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.unlockSwitchEnabled = z;
        this.handUpSwitchEnabled = z2;
        this.stayOnSwitchEnable = z3;
        this.fillLightSwitchEnable = z4;
        this.hasEnrolled = z5;
    }

    public static /* synthetic */ PalmStateModel copy$default(PalmStateModel palmStateModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        if ((i & 1) != 0) {
            z = palmStateModel.unlockSwitchEnabled;
        }
        boolean z6 = z;
        if ((i & 2) != 0) {
            z2 = palmStateModel.handUpSwitchEnabled;
        }
        boolean z7 = z2;
        if ((i & 4) != 0) {
            z3 = palmStateModel.stayOnSwitchEnable;
        }
        boolean z8 = z3;
        if ((i & 8) != 0) {
            z4 = palmStateModel.fillLightSwitchEnable;
        }
        boolean z9 = z4;
        if ((i & 16) != 0) {
            z5 = palmStateModel.hasEnrolled;
        }
        return palmStateModel.copy(z6, z7, z8, z9, z5);
    }

    public final PalmStateModel copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new PalmStateModel(z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PalmStateModel)) {
            return false;
        }
        PalmStateModel palmStateModel = (PalmStateModel) obj;
        return this.unlockSwitchEnabled == palmStateModel.unlockSwitchEnabled && this.handUpSwitchEnabled == palmStateModel.handUpSwitchEnabled && this.stayOnSwitchEnable == palmStateModel.stayOnSwitchEnable && this.fillLightSwitchEnable == palmStateModel.fillLightSwitchEnable && this.hasEnrolled == palmStateModel.hasEnrolled;
    }

    public final boolean getFillLightSwitchEnable() {
        return this.fillLightSwitchEnable;
    }

    public final boolean getHandUpSwitchEnabled() {
        return this.handUpSwitchEnabled;
    }

    public final boolean getHasEnrolled() {
        return this.hasEnrolled;
    }

    public final boolean getStayOnSwitchEnable() {
        return this.stayOnSwitchEnable;
    }

    public final boolean getUnlockSwitchEnabled() {
        return this.unlockSwitchEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasEnrolled) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.unlockSwitchEnabled) * 31, 31, this.handUpSwitchEnabled), 31, this.stayOnSwitchEnable), 31, this.fillLightSwitchEnable);
    }

    public String toString() {
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("PalmStateModel(unlockSwitchEnabled=", ", handUpSwitchEnabled=", ", stayOnSwitchEnable=", this.unlockSwitchEnabled, this.handUpSwitchEnabled);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", fillLightSwitchEnable=", ", hasEnrolled=", sbM, this.stayOnSwitchEnable, this.fillLightSwitchEnable);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.hasEnrolled);
    }
}
