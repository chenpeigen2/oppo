package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionStateMachine;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActiveMatchConfigured extends MatchIsOrHasBeenConfigured {
    private final MutableState currentBounds$delegate;
    private final MutableState targetBoundsProvider$delegate;
    private final TargetData targetData;

    public ActiveMatchConfigured(TargetData targetData, BoundsProvider boundsProvider, Rect rect) {
        this.targetData = targetData;
        this.targetBoundsProvider$delegate = SnapshotStateKt.mutableStateOf(boundsProvider, SnapshotStateKt.structuralEqualityPolicy());
        this.currentBounds$delegate = SnapshotStateKt.mutableStateOf(rect, SnapshotStateKt.structuralEqualityPolicy());
    }

    private void setCurrentBounds(Rect rect) {
        this.currentBounds$delegate.setValue(rect);
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    /* renamed from: configureActiveMatch-38uP1EE, reason: not valid java name */
    public SharedTransitionStateMachine.State mo32configureActiveMatch38uP1EE(SharedElement sharedElement, BoundsProvider boundsProvider, long j, long j2, long j3) {
        SharedTransitionStateMachineKt.m72access$updateTargetDataBGTQxF0(getTargetData(), j, j2, j3, !Intrinsics.areEqual(getTargetBoundsProvider(), boundsProvider));
        setTargetBoundsProvider(boundsProvider);
        return this;
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public boolean getActiveMatchFound() {
        return true;
    }

    @Override // androidx.compose.animation.MatchIsOrHasBeenConfigured, androidx.compose.animation.SharedTransitionStateMachine.State
    public Rect getCurrentBounds() {
        return (Rect) this.currentBounds$delegate.getValue();
    }

    public final BoundsProvider getTargetBoundsProvider() {
        return (BoundsProvider) this.targetBoundsProvider$delegate.getValue();
    }

    @Override // androidx.compose.animation.MatchIsOrHasBeenConfigured, androidx.compose.animation.SharedTransitionStateMachine.State
    public TargetData getTargetData() {
        return this.targetData;
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public SharedTransitionStateMachine.State onMatchFound(BoundsProvider boundsProvider) {
        return this;
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public SharedTransitionStateMachine.State onVisibleContentRemovedDuringTransition() {
        Rect rectCalculateAlternativeTargetBounds = getTargetBoundsProvider().calculateAlternativeTargetBounds(RectKt.m2861Recttz77jQw(Offset.m2835plusMKHz9U(getTargetData().m80getCurrentMfrOffsetF1C5BW0(), getTargetData().m83getTargetStructuralOffsetF1C5BW0()), getTargetData().m82getSizeNHjbRc()));
        if (rectCalculateAlternativeTargetBounds == null) {
            return NoMatchFound.INSTANCE;
        }
        TargetData targetData = new TargetData(rectCalculateAlternativeTargetBounds.m2854getSizeNHjbRc(), getTargetData().m81getInitialMfrOffsetF1C5BW0(), Offset.m2834minusMKHz9U(rectCalculateAlternativeTargetBounds.m2856getTopLeftF1C5BW0(), getTargetData().m80getCurrentMfrOffsetF1C5BW0()));
        targetData.m84setCurrentMfrOffsetk4lQ0M(getTargetData().m80getCurrentMfrOffsetF1C5BW0());
        return new ActiveMatchRemovedDuringTransition(targetData, getCurrentBounds());
    }

    public final void setTargetBoundsProvider(BoundsProvider boundsProvider) {
        this.targetBoundsProvider$delegate.setValue(boundsProvider);
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public void updateBounds(Rect rect) {
        setCurrentBounds(rect);
    }
}
