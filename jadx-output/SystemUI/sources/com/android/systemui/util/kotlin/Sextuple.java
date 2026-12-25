package com.android.systemui.util.kotlin;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Sextuple {
    public final Object fifth;
    public final Object first;
    public final Object fourth;
    public final Object second;
    public final Object sixth;
    public final Object third;

    public Sextuple(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.first = obj;
        this.second = obj2;
        this.third = obj3;
        this.fourth = obj4;
        this.fifth = obj5;
        this.sixth = obj6;
    }

    public final Sextuple copy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return new Sextuple(obj, obj2, obj3, obj4, obj5, obj6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Sextuple)) {
            return false;
        }
        Sextuple sextuple = (Sextuple) obj;
        return Intrinsics.areEqual(this.first, sextuple.first) && Intrinsics.areEqual(this.second, sextuple.second) && Intrinsics.areEqual(this.third, sextuple.third) && Intrinsics.areEqual(this.fourth, sextuple.fourth) && Intrinsics.areEqual(this.fifth, sextuple.fifth) && Intrinsics.areEqual(this.sixth, sextuple.sixth);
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
        return iHashCode5 + (obj6 != null ? obj6.hashCode() : 0);
    }

    public String toString() {
        return "Sextuple(first=" + this.first + ", second=" + this.second + ", third=" + this.third + ", fourth=" + this.fourth + ", fifth=" + this.fifth + ", sixth=" + this.sixth + ")";
    }
}
