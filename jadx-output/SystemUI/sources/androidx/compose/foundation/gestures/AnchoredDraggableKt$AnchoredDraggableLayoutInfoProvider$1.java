package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1 implements SnapLayoutInfoProvider {
    public /* synthetic */ Function1 $positionalThreshold;
    public /* synthetic */ AnchoredDraggableState $state;
    public /* synthetic */ AnchoredDraggableKt$$ExternalSyntheticLambda3 $velocityThreshold;

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float calculateApproachOffset(float f, float f2) {
        return 0.0f;
    }

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float calculateSnapOffset(float f) {
        AnchoredDraggableState anchoredDraggableState = this.$state;
        float fRequireOffset = anchoredDraggableState.requireOffset();
        Object objAccess$computeTarget = AnchoredDraggableKt.access$computeTarget(anchoredDraggableState.getAnchors(), fRequireOffset, f, this.$positionalThreshold, this.$velocityThreshold);
        if (!((Boolean) anchoredDraggableState.getConfirmValueChange$foundation().invoke(objAccess$computeTarget)).booleanValue()) {
            objAccess$computeTarget = anchoredDraggableState.getSettledValue();
        }
        return ((DefaultDraggableAnchors) anchoredDraggableState.getAnchors()).positionOf(objAccess$computeTarget) - fRequireOffset;
    }
}
