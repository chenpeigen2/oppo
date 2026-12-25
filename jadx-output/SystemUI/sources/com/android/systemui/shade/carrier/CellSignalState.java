package com.android.systemui.shade.carrier;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CellSignalState {
    public final String contentDescription;
    public final int mobileSignalIconId;
    public final boolean roaming;
    public final String typeContentDescription;
    public final boolean visible;

    public CellSignalState(boolean z, int i, String str, String str2, boolean z2) {
        this.visible = z;
        this.mobileSignalIconId = i;
        this.contentDescription = str;
        this.typeContentDescription = str2;
        this.roaming = z2;
    }

    public final CellSignalState changeVisibility(boolean z) {
        if (this.visible == z) {
            return this;
        }
        return copy(z, this.mobileSignalIconId, this.contentDescription, this.typeContentDescription, this.roaming);
    }

    public final String component3() {
        return this.contentDescription;
    }

    public final String component4() {
        return this.typeContentDescription;
    }

    public final CellSignalState copy(boolean z, int i, String str, String str2, boolean z2) {
        return new CellSignalState(z, i, str, str2, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CellSignalState)) {
            return false;
        }
        CellSignalState cellSignalState = (CellSignalState) obj;
        return this.visible == cellSignalState.visible && this.mobileSignalIconId == cellSignalState.mobileSignalIconId && Intrinsics.areEqual(this.contentDescription, cellSignalState.contentDescription) && Intrinsics.areEqual(this.typeContentDescription, cellSignalState.typeContentDescription) && this.roaming == cellSignalState.roaming;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.mobileSignalIconId, Boolean.hashCode(this.visible) * 31, 31);
        String str = this.contentDescription;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.typeContentDescription;
        return Boolean.hashCode(this.roaming) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.contentDescription;
        String str2 = this.typeContentDescription;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("CellSignalState(visible=", this.mobileSignalIconId, ", mobileSignalIconId=", ", contentDescription=", this.visible);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str, ", typeContentDescription=", str2, ", roaming=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.roaming);
    }
}
