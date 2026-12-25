package com.android.systemui.biometrics.domain.model;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SideFpsSensorLocation {
    public final boolean isSensorVerticalInDefaultOrientation;
    public final int left;
    public final int length;
    public final int top;

    public SideFpsSensorLocation(int i, int i2, int i3, boolean z) {
        this.left = i;
        this.top = i2;
        this.length = i3;
        this.isSensorVerticalInDefaultOrientation = z;
    }

    public final SideFpsSensorLocation copy(int i, int i2, int i3, boolean z) {
        return new SideFpsSensorLocation(i, i2, i3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SideFpsSensorLocation)) {
            return false;
        }
        SideFpsSensorLocation sideFpsSensorLocation = (SideFpsSensorLocation) obj;
        return this.left == sideFpsSensorLocation.left && this.top == sideFpsSensorLocation.top && this.length == sideFpsSensorLocation.length && this.isSensorVerticalInDefaultOrientation == sideFpsSensorLocation.isSensorVerticalInDefaultOrientation;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getLength() {
        return this.length;
    }

    public final int getTop() {
        return this.top;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSensorVerticalInDefaultOrientation) + MonoSpline$$ExternalSyntheticOutline0.m(this.length, MonoSpline$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("SideFpsSensorLocation(left=", this.left, this.top, ", top=", ", length=");
        sbM.append(this.length);
        sbM.append(", isSensorVerticalInDefaultOrientation=");
        sbM.append(this.isSensorVerticalInDefaultOrientation);
        sbM.append(")");
        return sbM.toString();
    }
}
