package com.oplus.pantanal.seedling.update;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingUpdateData {
    public final int cardId;
    public final int compress;
    private final String data;
    public final boolean forceUpdate;

    public SeedlingUpdateData(int i, String str, int i2, boolean z) {
        this.cardId = i;
        this.data = str;
        this.compress = i2;
        this.forceUpdate = z;
    }

    public final String component2() {
        return this.data;
    }

    public final SeedlingUpdateData copy(int i, String str, int i2, boolean z) {
        return new SeedlingUpdateData(i, str, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeedlingUpdateData)) {
            return false;
        }
        SeedlingUpdateData seedlingUpdateData = (SeedlingUpdateData) obj;
        return this.cardId == seedlingUpdateData.cardId && Intrinsics.areEqual(this.data, seedlingUpdateData.data) && this.compress == seedlingUpdateData.compress && this.forceUpdate == seedlingUpdateData.forceUpdate;
    }

    public final int getCardId() {
        return this.cardId;
    }

    public final int getCompress() {
        return this.compress;
    }

    public final String getData() {
        return this.data;
    }

    public final boolean getForceUpdate() {
        return this.forceUpdate;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.forceUpdate) + MonoSpline$$ExternalSyntheticOutline0.m(this.compress, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.cardId) * 31, 31, this.data), 31);
    }

    public String toString() {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.cardId, "SeedlingUpdateData(cardId=", ", data=", this.data, ", compress=");
        sbM.append(this.compress);
        sbM.append(", forceUpdate=");
        sbM.append(this.forceUpdate);
        sbM.append(")");
        return sbM.toString();
    }
}
