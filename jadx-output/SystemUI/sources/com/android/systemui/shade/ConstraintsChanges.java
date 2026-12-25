package com.android.systemui.shade;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConstraintsChanges {
    private final Function1 largeScreenConstraintsChanges;
    private final Function1 qqsConstraintsChanges;
    private final Function1 qsConstraintsChanges;

    public /* synthetic */ ConstraintsChanges(Function1 function1, CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2 combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2, int i) {
        this(function1, (i & 2) != 0 ? null : combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2, (Function1) null);
    }

    public final Function1 component1() {
        return this.qqsConstraintsChanges;
    }

    public final Function1 component2() {
        return this.qsConstraintsChanges;
    }

    public final Function1 component3() {
        return this.largeScreenConstraintsChanges;
    }

    public final ConstraintsChanges copy(Function1 function1, Function1 function12, Function1 function13) {
        return new ConstraintsChanges(function1, function12, function13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConstraintsChanges)) {
            return false;
        }
        ConstraintsChanges constraintsChanges = (ConstraintsChanges) obj;
        return Intrinsics.areEqual(this.qqsConstraintsChanges, constraintsChanges.qqsConstraintsChanges) && Intrinsics.areEqual(this.qsConstraintsChanges, constraintsChanges.qsConstraintsChanges) && Intrinsics.areEqual(this.largeScreenConstraintsChanges, constraintsChanges.largeScreenConstraintsChanges);
    }

    public final Function1 getLargeScreenConstraintsChanges() {
        return this.largeScreenConstraintsChanges;
    }

    public final Function1 getQqsConstraintsChanges() {
        return this.qqsConstraintsChanges;
    }

    public final Function1 getQsConstraintsChanges() {
        return this.qsConstraintsChanges;
    }

    public final int hashCode() {
        Function1 function1 = this.qqsConstraintsChanges;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1 function12 = this.qsConstraintsChanges;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1 function13 = this.largeScreenConstraintsChanges;
        return iHashCode2 + (function13 != null ? function13.hashCode() : 0);
    }

    public final ConstraintsChanges plus(ConstraintsChanges constraintsChanges) {
        return new ConstraintsChanges(CombinedShadeHeadersConstraintManagerKt.plus(this.qqsConstraintsChanges, constraintsChanges.qqsConstraintsChanges), CombinedShadeHeadersConstraintManagerKt.plus(this.qsConstraintsChanges, constraintsChanges.qsConstraintsChanges), CombinedShadeHeadersConstraintManagerKt.plus(this.largeScreenConstraintsChanges, constraintsChanges.largeScreenConstraintsChanges));
    }

    public String toString() {
        return "ConstraintsChanges(qqsConstraintsChanges=" + this.qqsConstraintsChanges + ", qsConstraintsChanges=" + this.qsConstraintsChanges + ", largeScreenConstraintsChanges=" + this.largeScreenConstraintsChanges + ")";
    }

    public ConstraintsChanges(Function1 function1, Function1 function12, Function1 function13) {
        this.qqsConstraintsChanges = function1;
        this.qsConstraintsChanges = function12;
        this.largeScreenConstraintsChanges = function13;
    }
}
