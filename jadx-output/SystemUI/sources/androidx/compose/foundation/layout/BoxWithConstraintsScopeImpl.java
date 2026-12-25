package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BoxWithConstraintsScopeImpl implements BoxWithConstraintsScope, BoxScope {
    public final /* synthetic */ BoxScopeInstance $$delegate_0 = BoxScopeInstance.INSTANCE;
    public final long constraints;
    private final Density density;

    public BoxWithConstraintsScopeImpl(long j, Density density) {
        this.density = density;
        this.constraints = j;
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.foundation.layout.BoxScope
    public Modifier align(Modifier modifier, Alignment alignment) {
        return this.$$delegate_0.align(modifier, alignment);
    }

    /* renamed from: copy-0kLqBqw, reason: not valid java name */
    public final BoxWithConstraintsScopeImpl m403copy0kLqBqw(Density density, long j) {
        return new BoxWithConstraintsScopeImpl(j, density);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxWithConstraintsScopeImpl)) {
            return false;
        }
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj;
        return Intrinsics.areEqual(this.density, boxWithConstraintsScopeImpl.density) && Constraints.m4492equalsimpl0(this.constraints, boxWithConstraintsScopeImpl.constraints);
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getConstraints-msEJaDk */
    public long mo398getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getMaxHeight-D9Ej5fM */
    public float mo399getMaxHeightD9Ej5fM() {
        return Constraints.m4493getHasBoundedHeightimpl(mo398getConstraintsmsEJaDk()) ? this.density.mo236toDpu2uoSUM(Constraints.m4497getMaxHeightimpl(mo398getConstraintsmsEJaDk())) : Dp.Companion.m4521getInfinityD9Ej5fM();
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getMaxWidth-D9Ej5fM */
    public float mo400getMaxWidthD9Ej5fM() {
        return Constraints.m4494getHasBoundedWidthimpl(mo398getConstraintsmsEJaDk()) ? this.density.mo236toDpu2uoSUM(Constraints.m4498getMaxWidthimpl(mo398getConstraintsmsEJaDk())) : Dp.Companion.m4521getInfinityD9Ej5fM();
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getMinHeight-D9Ej5fM */
    public float mo401getMinHeightD9Ej5fM() {
        return this.density.mo236toDpu2uoSUM(Constraints.m4499getMinHeightimpl(mo398getConstraintsmsEJaDk()));
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getMinWidth-D9Ej5fM */
    public float mo402getMinWidthD9Ej5fM() {
        return this.density.mo236toDpu2uoSUM(Constraints.m4500getMinWidthimpl(mo398getConstraintsmsEJaDk()));
    }

    public final int hashCode() {
        return Long.hashCode(this.constraints) + (this.density.hashCode() * 31);
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.foundation.layout.BoxScope
    public Modifier matchParentSize(Modifier modifier) {
        return this.$$delegate_0.matchParentSize(modifier);
    }

    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.density + ", constraints=" + ((Object) Constraints.m4501toStringimpl(this.constraints)) + ')';
    }
}
