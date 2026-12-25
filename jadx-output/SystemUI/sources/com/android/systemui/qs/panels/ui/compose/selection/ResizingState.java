package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.foundation.gestures.AnchoredDraggableDefaults;
import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors;
import androidx.compose.foundation.gestures.DraggableAnchors;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResizingState {
    private final AnchoredDraggableState anchoredDraggableState;
    private final State bounds$delegate;
    private final State finalResizeOperation$delegate;
    private final MutableState isDragActive$delegate;
    private final State isIdle$delegate;
    private final State temporaryResizeOperation$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ResizeOperation {
        private final TileSpec spec;
        public final boolean toIcon;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class FinalResizeOperation extends ResizeOperation {
            public FinalResizeOperation(TileSpec tileSpec, boolean z) {
                super(tileSpec, z);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TemporaryResizeOperation extends ResizeOperation {
            public TemporaryResizeOperation(TileSpec tileSpec, boolean z) {
                super(tileSpec, z);
            }
        }

        public ResizeOperation(TileSpec tileSpec, boolean z) {
            this.spec = tileSpec;
            this.toIcon = z;
        }

        public final TileSpec getSpec() {
            return this.spec;
        }

        public final boolean getToIcon() {
            return this.toIcon;
        }
    }

    public static ResizeOperation.FinalResizeOperation $r8$lambda$7xNbTpPzvV66vqOYH6zq_7VKW3Y(TileSpec tileSpec, ResizingState resizingState) {
        return new ResizeOperation.FinalResizeOperation(tileSpec, resizingState.anchoredDraggableState.getSettledValue() == QSDragAnchor.Icon);
    }

    public static ResizeOperation.TemporaryResizeOperation $r8$lambda$QYP1mhzB5KBvsNM_IagElMw5_7w(TileSpec tileSpec, ResizingState resizingState) {
        return new ResizeOperation.TemporaryResizeOperation(tileSpec, resizingState.anchoredDraggableState.getCurrentValue() == QSDragAnchor.Icon);
    }

    /* renamed from: $r8$lambda$bPfg5xCnp-uMuPfK5oAZJyEpfxM, reason: not valid java name */
    public static Pair m6471$r8$lambda$bPfg5xCnpuMuPfK5oAZJyEpfxM(ResizingState resizingState) {
        float fMinPosition = ((DefaultDraggableAnchors) resizingState.anchoredDraggableState.getAnchors()).minPosition();
        Float fValueOf = Float.valueOf(fMinPosition);
        if (Float.isNaN(fMinPosition)) {
            fValueOf = null;
        }
        float fMaxPosition = ((DefaultDraggableAnchors) resizingState.anchoredDraggableState.getAnchors()).maxPosition();
        return TuplesKt.to(fValueOf, Float.isNaN(fMaxPosition) ? null : Float.valueOf(fMaxPosition));
    }

    public ResizingState(TileSpec tileSpec, boolean z) {
        this.anchoredDraggableState = new AnchoredDraggableState(z ? QSDragAnchor.Icon : QSDragAnchor.Large);
        int i = 0;
        ResizingState$$ExternalSyntheticLambda1 resizingState$$ExternalSyntheticLambda1 = new ResizingState$$ExternalSyntheticLambda1(i);
        resizingState$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.bounds$delegate = SnapshotStateKt.derivedStateOf(resizingState$$ExternalSyntheticLambda1);
        int i2 = 1;
        ResizingState$$ExternalSyntheticLambda1 resizingState$$ExternalSyntheticLambda12 = new ResizingState$$ExternalSyntheticLambda1(i2);
        resizingState$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.isIdle$delegate = SnapshotStateKt.derivedStateOf(resizingState$$ExternalSyntheticLambda12);
        this.isDragActive$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        ResizingState$$ExternalSyntheticLambda3 resizingState$$ExternalSyntheticLambda3 = new ResizingState$$ExternalSyntheticLambda3(i);
        resizingState$$ExternalSyntheticLambda3.f$0 = tileSpec;
        resizingState$$ExternalSyntheticLambda3.f$1 = this;
        VarHandle.storeStoreFence();
        this.temporaryResizeOperation$delegate = SnapshotStateKt.derivedStateOf(resizingState$$ExternalSyntheticLambda3);
        ResizingState$$ExternalSyntheticLambda3 resizingState$$ExternalSyntheticLambda32 = new ResizingState$$ExternalSyntheticLambda3(i2);
        resizingState$$ExternalSyntheticLambda32.f$0 = tileSpec;
        resizingState$$ExternalSyntheticLambda32.f$1 = this;
        VarHandle.storeStoreFence();
        this.finalResizeOperation$delegate = SnapshotStateKt.derivedStateOf(resizingState$$ExternalSyntheticLambda32);
    }

    private final void setDragActive(boolean z) {
        this.isDragActive$delegate.setValue(Boolean.valueOf(z));
    }

    public final void dragEnded() {
        setDragActive(false);
    }

    public final void dragStarted() {
        setDragActive(true);
    }

    public final AnchoredDraggableState getAnchoredDraggableState() {
        return this.anchoredDraggableState;
    }

    public final Pair<Float, Float> getBounds() {
        return (Pair) this.bounds$delegate.getValue();
    }

    public final ResizeOperation.FinalResizeOperation getFinalResizeOperation() {
        return (ResizeOperation.FinalResizeOperation) this.finalResizeOperation$delegate.getValue();
    }

    public final ResizeOperation.TemporaryResizeOperation getTemporaryResizeOperation() {
        return (ResizeOperation.TemporaryResizeOperation) this.temporaryResizeOperation$delegate.getValue();
    }

    public final boolean isDragActive() {
        return ((Boolean) this.isDragActive$delegate.getValue()).booleanValue();
    }

    public final boolean isIdle() {
        return ((Boolean) this.isIdle$delegate.getValue()).booleanValue();
    }

    public final float progress() {
        DraggableAnchors anchors = this.anchoredDraggableState.getAnchors();
        QSDragAnchor qSDragAnchor = QSDragAnchor.Icon;
        if (!Float.isNaN(((DefaultDraggableAnchors) anchors).positionOf(qSDragAnchor))) {
            DraggableAnchors anchors2 = this.anchoredDraggableState.getAnchors();
            QSDragAnchor qSDragAnchor2 = QSDragAnchor.Large;
            if (!Float.isNaN(((DefaultDraggableAnchors) anchors2).positionOf(qSDragAnchor2))) {
                AnchoredDraggableState anchoredDraggableState = this.anchoredDraggableState;
                float fPositionOf = ((DefaultDraggableAnchors) anchoredDraggableState.getAnchors()).positionOf(qSDragAnchor);
                float fPositionOf2 = ((DefaultDraggableAnchors) anchoredDraggableState.getAnchors()).positionOf(qSDragAnchor2);
                float fCoerceIn = (RangesKt___RangesKt.coerceIn(anchoredDraggableState.getOffset(), Math.min(fPositionOf, fPositionOf2), Math.max(fPositionOf, fPositionOf2)) - fPositionOf) / (fPositionOf2 - fPositionOf);
                if (!Float.isNaN(fCoerceIn)) {
                    if (fCoerceIn < 1.0E-6f) {
                        return 0.0f;
                    }
                    if (fCoerceIn <= 0.999999f) {
                        return Math.abs(fCoerceIn);
                    }
                }
                return 1.0f;
            }
        }
        return this.anchoredDraggableState.getCurrentValue() == qSDragAnchor ? 0.0f : 1.0f;
    }

    public final Object toggleCurrentValue(Continuation continuation) {
        Object objUpdateCurrentValue = updateCurrentValue(!(this.anchoredDraggableState.getCurrentValue() == QSDragAnchor.Icon), continuation);
        return objUpdateCurrentValue == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateCurrentValue : Unit.INSTANCE;
    }

    public final void updateAnchors(QSDragAnchorsData qSDragAnchorsData, int i, int i2) {
        int i3 = (i - 1) * i2;
        int width = qSDragAnchorsData.isIcon ? qSDragAnchorsData.getWidth() : (qSDragAnchorsData.getWidth() - i3) / i;
        boolean z = qSDragAnchorsData.isIcon;
        int width2 = qSDragAnchorsData.getWidth();
        if (z) {
            width2 = (width2 * i) + i3;
        }
        float f = width;
        AnchoredDraggableState anchoredDraggableState = this.anchoredDraggableState;
        ResizingState$$ExternalSyntheticLambda0 resizingState$$ExternalSyntheticLambda0 = new ResizingState$$ExternalSyntheticLambda0();
        resizingState$$ExternalSyntheticLambda0.f$0 = f;
        resizingState$$ExternalSyntheticLambda0.f$1 = width2;
        VarHandle.storeStoreFence();
        AnchoredDraggableState.updateAnchors$default(anchoredDraggableState, AnchoredDraggableKt.DraggableAnchors(resizingState$$ExternalSyntheticLambda0));
    }

    public final Object updateCurrentValue(boolean z, Continuation continuation) {
        AnchoredDraggableState anchoredDraggableState = this.anchoredDraggableState;
        QSDragAnchor qSDragAnchor = z ? QSDragAnchor.Icon : QSDragAnchor.Large;
        float f = AnchoredDraggableKt.AnchoredDraggableMinFlingVelocity;
        Object objAnimateTo = AnchoredDraggableKt.animateTo(anchoredDraggableState, qSDragAnchor, anchoredDraggableState.getUsePreModifierChangeBehavior$foundation() ? anchoredDraggableState.getSnapAnimationSpec() : AnchoredDraggableDefaults.INSTANCE.getSnapAnimationSpec(), continuation);
        return objAnimateTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
    }
}
