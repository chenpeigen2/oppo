package com.oplus.keyguard.config;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ClockColor implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);
    private final int color;
    private final float[] colorHSL;
    private final int colorMode;

    public /* synthetic */ ClockColor(int i, int i2, float[] fArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 3 : i, (i3 & 2) != 0 ? -1 : i2, (i3 & 4) != 0 ? new float[]{0.0f, 0.0f, 0.0f} : fArr);
    }

    public static /* synthetic */ ClockColor copy$default(ClockColor clockColor, int i, int i2, float[] fArr, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = clockColor.colorMode;
        }
        if ((i3 & 2) != 0) {
            i2 = clockColor.color;
        }
        if ((i3 & 4) != 0) {
            fArr = clockColor.colorHSL;
        }
        return clockColor.copy(i, i2, fArr);
    }

    public final int component1() {
        return this.colorMode;
    }

    public final int component2() {
        return this.color;
    }

    public final float[] component3() {
        return this.colorHSL;
    }

    public final ClockColor copy(int i, int i2, float[] fArr) {
        return new ClockColor(i, i2, fArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ClockColor.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        ClockColor clockColor = (ClockColor) obj;
        return this.colorMode == clockColor.colorMode && this.color == clockColor.color && Arrays.equals(this.colorHSL, clockColor.colorHSL);
    }

    public final int getColor() {
        return this.color;
    }

    public final float[] getColorHSL() {
        return this.colorHSL;
    }

    public final int getColorMode() {
        return this.colorMode;
    }

    public int hashCode() {
        return Arrays.hashCode(this.colorHSL) + (((this.colorMode * 31) + this.color) * 31);
    }

    public String toString() {
        int i = this.colorMode;
        int i2 = this.color;
        return DebugInfo$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("ClockColor(colorMode=", i, i2, ", color=", ", colorHSL="), Arrays.toString(this.colorHSL), ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.colorMode);
        parcel.writeInt(this.color);
        parcel.writeFloatArray(this.colorHSL);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator<ClockColor> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClockColor createFromParcel(Parcel parcel) {
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            float[] fArrCreateFloatArray = parcel.createFloatArray();
            if (fArrCreateFloatArray == null) {
                fArrCreateFloatArray = new float[0];
            }
            return new ClockColor(i, i2, fArrCreateFloatArray);
        }

        private CREATOR() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClockColor[] newArray(int i) {
            return new ClockColor[i];
        }
    }

    public ClockColor(int i, int i2, float[] fArr) {
        this.colorMode = i;
        this.color = i2;
        this.colorHSL = fArr;
    }

    public ClockColor() {
        this(0, 0, null, 7, null);
    }
}
