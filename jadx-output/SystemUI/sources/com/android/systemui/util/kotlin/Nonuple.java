package com.android.systemui.util.kotlin;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Nonuple {
    public final Object eighth;
    public final Object fifth;
    public final Object first;
    public final Object fourth;
    public final Object ninth;
    public final Object second;
    public final Object seventh;
    public final Object sixth;
    public final Object third;

    public Nonuple(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        this.first = obj;
        this.second = obj2;
        this.third = obj3;
        this.fourth = obj4;
        this.fifth = obj5;
        this.sixth = obj6;
        this.seventh = obj7;
        this.eighth = obj8;
        this.ninth = obj9;
    }

    public final Nonuple copy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        return new Nonuple(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Nonuple)) {
            return false;
        }
        Nonuple nonuple = (Nonuple) obj;
        return Intrinsics.areEqual(this.first, nonuple.first) && Intrinsics.areEqual(this.second, nonuple.second) && Intrinsics.areEqual(this.third, nonuple.third) && Intrinsics.areEqual(this.fourth, nonuple.fourth) && Intrinsics.areEqual(this.fifth, nonuple.fifth) && Intrinsics.areEqual(this.sixth, nonuple.sixth) && Intrinsics.areEqual(this.seventh, nonuple.seventh) && Intrinsics.areEqual(this.eighth, nonuple.eighth) && Intrinsics.areEqual(this.ninth, nonuple.ninth);
    }

    public final Object getEighth() {
        return this.eighth;
    }

    public final Object getFifth() {
        return this.fifth;
    }

    public final Object getFirst() {
        return this.first;
    }

    public final Object getFourth() {
        return this.fourth;
    }

    public final Object getNinth() {
        return this.ninth;
    }

    public final Object getSecond() {
        return this.second;
    }

    public final Object getSeventh() {
        return this.seventh;
    }

    public final Object getSixth() {
        return this.sixth;
    }

    public final Object getThird() {
        return this.third;
    }

    public final int hashCode() {
        Object obj = this.first;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.second;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.third;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.fourth;
        int iHashCode4 = (iHashCode3 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        Object obj5 = this.fifth;
        int iHashCode5 = (iHashCode4 + (obj5 == null ? 0 : obj5.hashCode())) * 31;
        Object obj6 = this.sixth;
        int iHashCode6 = (iHashCode5 + (obj6 == null ? 0 : obj6.hashCode())) * 31;
        Object obj7 = this.seventh;
        int iHashCode7 = (iHashCode6 + (obj7 == null ? 0 : obj7.hashCode())) * 31;
        Object obj8 = this.eighth;
        int iHashCode8 = (iHashCode7 + (obj8 == null ? 0 : obj8.hashCode())) * 31;
        Object obj9 = this.ninth;
        return iHashCode8 + (obj9 != null ? obj9.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Nonuple(first=");
        sb.append(this.first);
        sb.append(", second=");
        sb.append(this.second);
        sb.append(", third=");
        sb.append(this.third);
        sb.append(", fourth=");
        sb.append(this.fourth);
        sb.append(", fifth=");
        sb.append(this.fifth);
        sb.append(", sixth=");
        sb.append(this.sixth);
        sb.append(", seventh=");
        sb.append(this.seventh);
        sb.append(", eighth=");
        sb.append(this.eighth);
        sb.append(", ninth=");
        return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(sb, this.ninth, ")");
    }
}
