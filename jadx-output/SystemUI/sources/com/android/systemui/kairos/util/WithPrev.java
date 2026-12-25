package com.android.systemui.kairos.util;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WithPrev {
    public final Object newValue;
    public final Object previousValue;

    public WithPrev(Object obj, Object obj2) {
        this.previousValue = obj;
        this.newValue = obj2;
    }

    public final WithPrev copy(Object obj, Object obj2) {
        return new WithPrev(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WithPrev)) {
            return false;
        }
        WithPrev withPrev = (WithPrev) obj;
        return Intrinsics.areEqual(this.previousValue, withPrev.previousValue) && Intrinsics.areEqual(this.newValue, withPrev.newValue);
    }

    public final Object getNewValue() {
        return this.newValue;
    }

    public final Object getPreviousValue() {
        return this.previousValue;
    }

    public final int hashCode() {
        Object obj = this.previousValue;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.newValue;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "WithPrev(previousValue=" + this.previousValue + ", newValue=" + this.newValue + ")";
    }
}
