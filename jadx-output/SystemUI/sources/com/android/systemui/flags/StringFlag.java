package com.android.systemui.flags;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StringFlag implements ParcelableFlag {

    /* renamed from: default, reason: not valid java name */
    private final String f67default;
    private final String name;
    private final String namespace;
    public final boolean overridden;
    public final boolean teamfood;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<StringFlag> CREATOR = new StringFlag$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public StringFlag(String str, String str2, String str3, boolean z, boolean z2) {
        this.name = str;
        this.namespace = str2;
        this.f67default = str3;
        this.teamfood = z;
        this.overridden = z2;
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.namespace;
    }

    public final String component3() {
        return this.f67default;
    }

    public final StringFlag copy(String str, String str2, String str3, boolean z, boolean z2) {
        return new StringFlag(str, str2, str3, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringFlag)) {
            return false;
        }
        StringFlag stringFlag = (StringFlag) obj;
        return Intrinsics.areEqual(this.name, stringFlag.name) && Intrinsics.areEqual(this.namespace, stringFlag.namespace) && Intrinsics.areEqual(this.f67default, stringFlag.f67default) && this.teamfood == stringFlag.teamfood && this.overridden == stringFlag.overridden;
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
        return Boolean.hashCode(this.overridden) + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.namespace), 31, this.f67default), 31, this.teamfood);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringFlag(name=");
        sb.append(this.name);
        sb.append(", namespace=");
        sb.append(this.namespace);
        sb.append(", default=");
        sb.append(this.f67default);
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
        parcel.writeString(getDefault());
    }

    @Override // com.android.systemui.flags.ParcelableFlag
    public String getDefault() {
        return this.f67default;
    }
}
