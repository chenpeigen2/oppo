package androidx.compose.foundation;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Velocity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WrappedOverscrollEffect implements OverscrollEffect {
    public final boolean attachNode;
    public final boolean eventHandlingEnabled;
    private final OverscrollEffect innerOverscrollEffect;
    private final DelegatableNode node;

    public WrappedOverscrollEffect(boolean z, boolean z2, OverscrollEffect overscrollEffect) {
        this.attachNode = z;
        this.eventHandlingEnabled = z2;
        this.innerOverscrollEffect = overscrollEffect;
        this.node = z ? overscrollEffect.getNode() : new WrappedOverscrollEffect$node$1();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToFling-BMRW4eQ */
    public Object mo122applyToFlingBMRW4eQ(long j, Function2 function2, Continuation continuation) {
        if (this.eventHandlingEnabled) {
            Object objMo122applyToFlingBMRW4eQ = this.innerOverscrollEffect.mo122applyToFlingBMRW4eQ(j, function2, continuation);
            return objMo122applyToFlingBMRW4eQ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo122applyToFlingBMRW4eQ : Unit.INSTANCE;
        }
        Object objInvoke = function2.invoke(Velocity.m4600boximpl(j), continuation);
        return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToScroll-Rhakbz0 */
    public long mo123applyToScrollRhakbz0(long j, int i, Function1 function1) {
        return this.eventHandlingEnabled ? this.innerOverscrollEffect.mo123applyToScrollRhakbz0(j, i, function1) : ((Offset) function1.invoke(Offset.m2828boximpl(j))).packedValue;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WrappedOverscrollEffect)) {
            return false;
        }
        WrappedOverscrollEffect wrappedOverscrollEffect = (WrappedOverscrollEffect) obj;
        return this.attachNode == wrappedOverscrollEffect.attachNode && this.eventHandlingEnabled == wrappedOverscrollEffect.eventHandlingEnabled && Intrinsics.areEqual(this.innerOverscrollEffect, wrappedOverscrollEffect.innerOverscrollEffect);
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public /* bridge */ /* synthetic */ Modifier getEffectModifier() {
        return super.getEffectModifier();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public DelegatableNode getNode() {
        return this.node;
    }

    public final int hashCode() {
        return this.innerOverscrollEffect.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.attachNode) * 31, 31, this.eventHandlingEnabled);
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean isInProgress() {
        return this.innerOverscrollEffect.isInProgress();
    }
}
