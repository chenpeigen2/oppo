package com.android.systemui.statusbar.policy.vpn.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VpnState {
    public final boolean isBranded;
    public final boolean isEnabled;
    public final boolean isValidated;

    public VpnState(boolean z, boolean z2, boolean z3) {
        this.isEnabled = z;
        this.isBranded = z2;
        this.isValidated = z3;
    }

    public final VpnState copy(boolean z, boolean z2, boolean z3) {
        return new VpnState(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VpnState)) {
            return false;
        }
        VpnState vpnState = (VpnState) obj;
        return this.isEnabled == vpnState.isEnabled && this.isBranded == vpnState.isBranded && this.isValidated == vpnState.isValidated;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isValidated) + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isEnabled) * 31, 31, this.isBranded);
    }

    public String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", TextFieldImplKt$$ExternalSyntheticOutline0.m("VpnState(isEnabled=", ", isBranded=", ", isValidated=", this.isEnabled, this.isBranded), this.isValidated);
    }
}
