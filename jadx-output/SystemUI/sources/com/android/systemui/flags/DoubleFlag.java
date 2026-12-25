package com.android.systemui.flags;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DoubleFlag implements ParcelableFlag {

    /* renamed from: default, reason: not valid java name */
    public final double f63default;
    private final String name;
    private final String namespace;
    public final boolean overridden;
    public final boolean teamfood;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<DoubleFlag> CREATOR = new DoubleFlag$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DoubleFlag(String str, String str2, double d, boolean z, boolean z2) {
        this.name = str;
        this.namespace = str2;
        this.f63default = d;
        this.teamfood = z;
        this.overridden = z2;
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.namespace;
    }

    public final DoubleFlag copy(String str, String str2, double d, boolean z, boolean z2) {
        return new DoubleFlag(str, str2, d, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoubleFlag)) {
            return false;
        }
        DoubleFlag doubleFlag = (DoubleFlag) obj;
        return Intrinsics.areEqual(this.name, doubleFlag.name) && Intrinsics.areEqual(this.namespace, doubleFlag.namespace) && Double.compare(this.f63default, doubleFlag.f63default) == 0 && this.teamfood == doubleFlag.teamfood && this.overridden == doubleFlag.overridden;
    }

    @Override // com.android.systemui.flags.ParcelableFlag
    public Double getDefault() {
        return Double.valueOf(this.f63default);
    }

    @Override // com.android.systemui.flags.ParcelableFlag, com.android.systemui.flags.Flag
    public String getName() {
        return this.name;
    }

    @Override // com.android.systemui.flags.ParcelableFlag, com.android.systemui.flags.Flag
    public String getNamespace() {
        return this.namespace;
    }

    @Override // com.android.systemui.flags.ParcelableFlag
    public boolean getOverridden() {
        return this.overridden;
    }

    @Override // com.android.systemui.flags.ParcelableFlag, com.android.systemui.flags.Flag
    public boolean getTeamfood() {
        return this.teamfood;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.overridden) + ChangeSize$$ExternalSyntheticOutline0.m((Double.hashCode(this.f63default) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.namespace)) * 31, 31, this.teamfood);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DoubleFlag(name=");
        sb.append(this.name);
        sb.append(", namespace=");
        sb.append(this.namespace);
        sb.append(", default=");
        sb.append(this.f63default);
        sb.append(", teamfood=");
        sb.append(this.teamfood);
        sb.append(", overridden=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.overridden, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(0);
        parcel.writeString(getName());
        parcel.writeString(getNamespace());
        parcel.writeDouble(getDefault().doubleValue());
    }
}
