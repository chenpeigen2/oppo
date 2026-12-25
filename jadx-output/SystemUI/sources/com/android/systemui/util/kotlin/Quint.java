package com.android.systemui.util.kotlin;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Quint {
    public final Object fifth;
    public final Object first;
    public final Object fourth;
    public final Object second;
    public final Object third;

    public Quint(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.first = obj;
        this.second = obj2;
        this.third = obj3;
        this.fourth = obj4;
        this.fifth = obj5;
    }

    public final Quint copy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return new Quint(obj, obj2, obj3, obj4, obj5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Quint)) {
            return false;
        }
        Quint quint = (Quint) obj;
        return Intrinsics.areEqual(this.first, quint.first) && Intrinsics.areEqual(this.second, quint.second) && Intrinsics.areEqual(this.third, quint.third) && Intrinsics.areEqual(this.fourth, quint.fourth) && Intrinsics.areEqual(this.fifth, quint.fifth);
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
        return iHashCode4 + (obj5 != null ? obj5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Quint(first=");
        sb.append(this.first);
        sb.append(", second=");
        sb.append(this.second);
        sb.append(", third=");
        sb.append(this.third);
        sb.append(", fourth=");
        sb.append(this.fourth);
        sb.append(", fifth=");
        return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(sb, this.fifth, ")");
    }
}
