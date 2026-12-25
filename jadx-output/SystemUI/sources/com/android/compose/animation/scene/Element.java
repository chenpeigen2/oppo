package com.android.compose.animation.scene;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Scale;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Element {
    public static final Companion Companion = new Companion();
    private final ElementKey key;
    private TransitionState.Transition lastTransition;
    private final SnapshotStateMap stateByContent = new SnapshotStateMap();
    public boolean wasDrawnInAnyContent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final float getAlphaUnspecified() {
            return Float.MAX_VALUE;
        }

        /* renamed from: getSizeUnspecified-YbymL2g, reason: not valid java name */
        public final long m4875getSizeUnspecifiedYbymL2g() {
            return 9223372034707292159L;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class State {
        public float alphaBeforeInterruption;
        public float alphaInterruptionDelta;
        private final List<ContentKey> contents;
        public float lastAlpha;
        public long lastOffset;
        private Scale lastScale;
        public long lastSize;
        private final Set<ElementNode> nodes;
        public long offsetBeforeInterruption;
        public long offsetInterruptionDelta;
        private Scale scaleBeforeInterruption;
        private Scale scaleInterruptionDelta;
        public long sizeBeforeInterruption;
        public long sizeInterruptionDelta;
        private final MutableState targetOffset$delegate;
        private final MutableState targetSize$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        public State(List<? extends ContentKey> list) {
            this.contents = list;
            Companion companion = Element.Companion;
            this.targetSize$delegate = SnapshotStateKt.mutableStateOf(IntSize.m4573boximpl(companion.m4875getSizeUnspecifiedYbymL2g()), SnapshotStateKt.structuralEqualityPolicy());
            Offset.Companion companion2 = Offset.Companion;
            this.targetOffset$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(companion2.m2842getUnspecifiedF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
            this.lastOffset = companion2.m2842getUnspecifiedF1C5BW0();
            this.lastSize = companion.m4875getSizeUnspecifiedYbymL2g();
            Scale.Companion companion3 = Scale.Companion;
            this.lastScale = companion3.getUnspecified();
            this.lastAlpha = companion.getAlphaUnspecified();
            this.offsetBeforeInterruption = companion2.m2842getUnspecifiedF1C5BW0();
            this.sizeBeforeInterruption = companion.m4875getSizeUnspecifiedYbymL2g();
            this.scaleBeforeInterruption = companion3.getUnspecified();
            this.alphaBeforeInterruption = companion.getAlphaUnspecified();
            this.offsetInterruptionDelta = companion2.m2843getZeroF1C5BW0();
            this.sizeInterruptionDelta = IntSize.Companion.m4577getZeroYbymL2g();
            this.scaleInterruptionDelta = companion3.getZero();
            this.nodes = new LinkedHashSet();
        }

        public final float getAlphaBeforeInterruption() {
            return this.alphaBeforeInterruption;
        }

        public final float getAlphaInterruptionDelta() {
            return this.alphaInterruptionDelta;
        }

        public final List<ContentKey> getContents() {
            return this.contents;
        }

        public final float getLastAlpha() {
            return this.lastAlpha;
        }

        /* renamed from: getLastOffset-F1C5BW0, reason: not valid java name */
        public final long m4876getLastOffsetF1C5BW0() {
            return this.lastOffset;
        }

        public final Scale getLastScale() {
            return this.lastScale;
        }

        /* renamed from: getLastSize-YbymL2g, reason: not valid java name */
        public final long m4877getLastSizeYbymL2g() {
            return this.lastSize;
        }

        public final Set<ElementNode> getNodes() {
            return this.nodes;
        }

        /* renamed from: getOffsetBeforeInterruption-F1C5BW0, reason: not valid java name */
        public final long m4878getOffsetBeforeInterruptionF1C5BW0() {
            return this.offsetBeforeInterruption;
        }

        /* renamed from: getOffsetInterruptionDelta-F1C5BW0, reason: not valid java name */
        public final long m4879getOffsetInterruptionDeltaF1C5BW0() {
            return this.offsetInterruptionDelta;
        }

        public final Scale getScaleBeforeInterruption() {
            return this.scaleBeforeInterruption;
        }

        public final Scale getScaleInterruptionDelta() {
            return this.scaleInterruptionDelta;
        }

        /* renamed from: getSizeBeforeInterruption-YbymL2g, reason: not valid java name */
        public final long m4880getSizeBeforeInterruptionYbymL2g() {
            return this.sizeBeforeInterruption;
        }

        /* renamed from: getSizeInterruptionDelta-YbymL2g, reason: not valid java name */
        public final long m4881getSizeInterruptionDeltaYbymL2g() {
            return this.sizeInterruptionDelta;
        }

        /* renamed from: getTargetOffset-F1C5BW0, reason: not valid java name */
        public final long m4882getTargetOffsetF1C5BW0() {
            return ((Offset) this.targetOffset$delegate.getValue()).packedValue;
        }

        /* renamed from: getTargetSize-YbymL2g, reason: not valid java name */
        public final long m4883getTargetSizeYbymL2g() {
            return ((IntSize) this.targetSize$delegate.getValue()).packedValue;
        }

        public final void setAlphaBeforeInterruption(float f) {
            this.alphaBeforeInterruption = f;
        }

        public final void setAlphaInterruptionDelta(float f) {
            this.alphaInterruptionDelta = f;
        }

        public final void setLastAlpha(float f) {
            this.lastAlpha = f;
        }

        /* renamed from: setLastOffset-k-4lQ0M, reason: not valid java name */
        public final void m4884setLastOffsetk4lQ0M(long j) {
            this.lastOffset = j;
        }

        public final void setLastScale(Scale scale) {
            this.lastScale = scale;
        }

        /* renamed from: setLastSize-ozmzZPI, reason: not valid java name */
        public final void m4885setLastSizeozmzZPI(long j) {
            this.lastSize = j;
        }

        /* renamed from: setOffsetBeforeInterruption-k-4lQ0M, reason: not valid java name */
        public final void m4886setOffsetBeforeInterruptionk4lQ0M(long j) {
            this.offsetBeforeInterruption = j;
        }

        /* renamed from: setOffsetInterruptionDelta-k-4lQ0M, reason: not valid java name */
        public final void m4887setOffsetInterruptionDeltak4lQ0M(long j) {
            this.offsetInterruptionDelta = j;
        }

        public final void setScaleBeforeInterruption(Scale scale) {
            this.scaleBeforeInterruption = scale;
        }

        public final void setScaleInterruptionDelta(Scale scale) {
            this.scaleInterruptionDelta = scale;
        }

        /* renamed from: setSizeBeforeInterruption-ozmzZPI, reason: not valid java name */
        public final void m4888setSizeBeforeInterruptionozmzZPI(long j) {
            this.sizeBeforeInterruption = j;
        }

        /* renamed from: setSizeInterruptionDelta-ozmzZPI, reason: not valid java name */
        public final void m4889setSizeInterruptionDeltaozmzZPI(long j) {
            this.sizeInterruptionDelta = j;
        }

        /* renamed from: setTargetOffset-k-4lQ0M, reason: not valid java name */
        public final void m4890setTargetOffsetk4lQ0M(long j) {
            this.targetOffset$delegate.setValue(Offset.m2828boximpl(j));
        }

        /* renamed from: setTargetSize-ozmzZPI, reason: not valid java name */
        public final void m4891setTargetSizeozmzZPI(long j) {
            this.targetSize$delegate.setValue(IntSize.m4573boximpl(j));
        }
    }

    public Element(ElementKey elementKey) {
        this.key = elementKey;
    }

    public final ElementKey getKey() {
        return this.key;
    }

    public final TransitionState.Transition getLastTransition() {
        return this.lastTransition;
    }

    public final SnapshotStateMap getStateByContent() {
        return this.stateByContent;
    }

    public final boolean getWasDrawnInAnyContent() {
        return this.wasDrawnInAnyContent;
    }

    public final void setLastTransition(TransitionState.Transition transition) {
        this.lastTransition = transition;
    }

    public final void setWasDrawnInAnyContent(boolean z) {
        this.wasDrawnInAnyContent = z;
    }

    public String toString() {
        return "Element(key=" + this.key + ")";
    }
}
