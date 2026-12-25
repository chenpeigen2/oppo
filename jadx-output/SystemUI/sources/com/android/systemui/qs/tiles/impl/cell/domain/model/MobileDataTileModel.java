package com.android.systemui.qs.tiles.impl.cell.domain.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileDataTileModel {
    public final boolean isEnabled;
    public final boolean isSimActive;
    private final CharSequence secondaryLabel;

    public MobileDataTileModel(boolean z, boolean z2, CharSequence charSequence) {
        this.isSimActive = z;
        this.isEnabled = z2;
        this.secondaryLabel = charSequence;
    }

    public final CharSequence component3() {
        return this.secondaryLabel;
    }

    public final MobileDataTileModel copy(boolean z, boolean z2, CharSequence charSequence) {
        return new MobileDataTileModel(z, z2, charSequence);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobileDataTileModel)) {
            return false;
        }
        MobileDataTileModel mobileDataTileModel = (MobileDataTileModel) obj;
        return this.isSimActive == mobileDataTileModel.isSimActive && this.isEnabled == mobileDataTileModel.isEnabled && Intrinsics.areEqual(this.secondaryLabel, mobileDataTileModel.secondaryLabel);
    }

    public final CharSequence getSecondaryLabel() {
        return this.secondaryLabel;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isSimActive) * 31, 31, this.isEnabled);
        CharSequence charSequence = this.secondaryLabel;
        return iM + (charSequence == null ? 0 : charSequence.hashCode());
    }

    public String toString() {
        CharSequence charSequence = this.secondaryLabel;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("MobileDataTileModel(isSimActive=", ", isEnabled=", ", secondaryLabel=", this.isSimActive, this.isEnabled);
        sbM.append((Object) charSequence);
        sbM.append(")");
        return sbM.toString();
    }
}
