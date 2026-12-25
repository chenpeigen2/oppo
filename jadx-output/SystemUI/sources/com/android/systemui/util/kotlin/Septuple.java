package com.android.systemui.util.kotlin;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Septuple {
    public final Object fifth;
    public final Object first;
    public final Object fourth;
    public final Object second;
    public final Object seventh;
    public final Object sixth;
    public final Object third;

    public Septuple(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.first = obj;
        this.second = obj2;
        this.third = obj3;
        this.fourth = obj4;
        this.fifth = obj5;
        this.sixth = obj6;
        this.seventh = obj7;
    }

    public final Septuple copy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return new Septuple(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Septuple)) {
            return false;
        }
        Septuple septuple = (Septuple) obj;
        return Intrinsics.areEqual(this.first, septuple.first) && Intrinsics.areEqual(this.second, septuple.second) && Intrinsics.areEqual(this.third, septuple.third) && Intrinsics.areEqual(this.fourth, septuple.fourth) && Intrinsics.areEqual(this.fifth, septuple.fifth) && Intrinsics.areEqual(this.sixth, septuple.sixth) && Intrinsics.areEqual(this.seventh, septuple.seventh);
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
        return iHashCode6 + (obj7 != null ? obj7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Septuple(first=");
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
        return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(sb, this.seventh, ")");
    }
}
