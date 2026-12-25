package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LookaheadLayoutCoordinates implements LayoutCoordinates {
    private final LookaheadDelegate lookaheadDelegate;

    public LookaheadLayoutCoordinates(LookaheadDelegate lookaheadDelegate) {
        this.lookaheadDelegate = lookaheadDelegate;
    }

    /* renamed from: getLookaheadOffset-F1C5BW0, reason: not valid java name */
    private final long m3840getLookaheadOffsetF1C5BW0() {
        LookaheadDelegate rootLookaheadDelegate = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(this.lookaheadDelegate);
        LayoutCoordinates coordinates = rootLookaheadDelegate.getCoordinates();
        Offset.Companion companion = Offset.Companion;
        return Offset.m2834minusMKHz9U(mo3829localPositionOfR5De75A(coordinates, companion.m2843getZeroF1C5BW0()), getCoordinator().mo3829localPositionOfR5De75A(rootLookaheadDelegate.getCoordinator(), companion.m2843getZeroF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public int get(AlignmentLine alignmentLine) {
        return this.lookaheadDelegate.get(alignmentLine);
    }

    public final NodeCoordinator getCoordinator() {
        return this.lookaheadDelegate.getCoordinator();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public boolean getIntroducesMotionFrameOfReference() {
        return this.lookaheadDelegate.isPlacedUnderMotionFrameOfReference;
    }

    public final LookaheadDelegate getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public LayoutCoordinates getParentCoordinates() {
        LookaheadDelegate lookaheadDelegate;
        if (!isAttached$1()) {
            InlineClassHelperKt.throwIllegalStateException(NodeCoordinator.ExpectAttachedLayoutCoordinates);
        }
        NodeCoordinator wrappedBy$ui = getCoordinator().getWrappedBy$ui();
        if (wrappedBy$ui == null || (lookaheadDelegate = wrappedBy$ui.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.getCoordinates();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public LayoutCoordinates getParentLayoutCoordinates() {
        LookaheadDelegate lookaheadDelegate;
        if (!isAttached$1()) {
            InlineClassHelperKt.throwIllegalStateException(NodeCoordinator.ExpectAttachedLayoutCoordinates);
        }
        NodeCoordinator wrappedBy$ui = getCoordinator().getLayoutNode().getOuterCoordinator$ui().getWrappedBy$ui();
        if (wrappedBy$ui == null || (lookaheadDelegate = wrappedBy$ui.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.getCoordinates();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public Set<AlignmentLine> getProvidedAlignmentLines() {
        return getCoordinator().getProvidedAlignmentLines();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: getSize-YbymL2g */
    public long mo3828getSizeYbymL2g() {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        return (lookaheadDelegate.getWidth() << 32) | (lookaheadDelegate.getHeight() & 4294967295L);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean isAttached$1() {
        return getCoordinator().getTail().isAttached;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public Rect localBoundingBoxOf(LayoutCoordinates layoutCoordinates, boolean z) {
        return getCoordinator().localBoundingBoxOf(layoutCoordinates, z);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-R5De75A */
    public long mo3829localPositionOfR5De75A(LayoutCoordinates layoutCoordinates, long j) {
        return mo3830localPositionOfS_NoaFU(layoutCoordinates, j, true);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-S_NoaFU */
    public long mo3830localPositionOfS_NoaFU(LayoutCoordinates layoutCoordinates, long j, boolean z) {
        if (!(layoutCoordinates instanceof LookaheadLayoutCoordinates)) {
            LookaheadDelegate rootLookaheadDelegate = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(this.lookaheadDelegate);
            long jMo3830localPositionOfS_NoaFU = mo3830localPositionOfS_NoaFU(rootLookaheadDelegate.getLookaheadLayoutCoordinates(), j, z);
            long jMo3940getPositionnOccac = rootLookaheadDelegate.mo3940getPositionnOccac();
            long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(jMo3830localPositionOfS_NoaFU, (4294967295L & Float.floatToRawIntBits((int) (jMo3940getPositionnOccac & 4294967295L))) | (Float.floatToRawIntBits((int) (jMo3940getPositionnOccac >> 32)) << 32));
            LayoutCoordinates parentCoordinates = rootLookaheadDelegate.getCoordinator().getParentCoordinates();
            if (parentCoordinates == null) {
                parentCoordinates = rootLookaheadDelegate.getCoordinator().getCoordinates();
            }
            return Offset.m2835plusMKHz9U(jM2834minusMKHz9U, parentCoordinates.mo3830localPositionOfS_NoaFU(layoutCoordinates, Offset.Companion.m2843getZeroF1C5BW0(), z));
        }
        LookaheadDelegate lookaheadDelegate = ((LookaheadLayoutCoordinates) layoutCoordinates).lookaheadDelegate;
        lookaheadDelegate.getCoordinator().onCoordinatesUsed$ui();
        LookaheadDelegate lookaheadDelegate2 = getCoordinator().findCommonAncestor$ui(lookaheadDelegate.getCoordinator()).getLookaheadDelegate();
        if (lookaheadDelegate2 != null) {
            long jM4550minusqkQi6aY = IntOffset.m4550minusqkQi6aY(IntOffset.m4551plusqkQi6aY(lookaheadDelegate.m3949positionIniSbpLlY$ui(lookaheadDelegate2, !z), IntOffsetKt.m4556roundk4lQ0M(j)), this.lookaheadDelegate.m3949positionIniSbpLlY$ui(lookaheadDelegate2, !z));
            return (Float.floatToRawIntBits((int) (jM4550minusqkQi6aY >> 32)) << 32) | (Float.floatToRawIntBits((int) (jM4550minusqkQi6aY & 4294967295L)) & 4294967295L);
        }
        LookaheadDelegate rootLookaheadDelegate2 = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(lookaheadDelegate);
        long jM4551plusqkQi6aY = IntOffset.m4551plusqkQi6aY(IntOffset.m4551plusqkQi6aY(lookaheadDelegate.m3949positionIniSbpLlY$ui(rootLookaheadDelegate2, !z), rootLookaheadDelegate2.mo3940getPositionnOccac()), IntOffsetKt.m4556roundk4lQ0M(j));
        LookaheadDelegate rootLookaheadDelegate3 = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(this.lookaheadDelegate);
        long jM4550minusqkQi6aY2 = IntOffset.m4550minusqkQi6aY(jM4551plusqkQi6aY, IntOffset.m4551plusqkQi6aY(this.lookaheadDelegate.m3949positionIniSbpLlY$ui(rootLookaheadDelegate3, !z), rootLookaheadDelegate3.mo3940getPositionnOccac()));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jM4550minusqkQi6aY2 >> 32));
        long jFloatToRawIntBits2 = Float.floatToRawIntBits((int) (jM4550minusqkQi6aY2 & 4294967295L));
        NodeCoordinator wrappedBy$ui = rootLookaheadDelegate3.getCoordinator().getWrappedBy$ui();
        wrappedBy$ui.getClass();
        NodeCoordinator wrappedBy$ui2 = rootLookaheadDelegate2.getCoordinator().getWrappedBy$ui();
        wrappedBy$ui2.getClass();
        return wrappedBy$ui.mo3830localPositionOfS_NoaFU(wrappedBy$ui2, (jFloatToRawIntBits << 32) | (4294967295L & jFloatToRawIntBits2), z);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToRoot-MK-Hz9U */
    public final long mo3831localToRootMKHz9U(long j) {
        return getCoordinator().mo3831localToRootMKHz9U(Offset.m2835plusMKHz9U(j, m3840getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToScreen-MK-Hz9U */
    public final long mo3832localToScreenMKHz9U(long j) {
        return getCoordinator().mo3832localToScreenMKHz9U(Offset.m2835plusMKHz9U(j, m3840getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToWindow-MK-Hz9U */
    public final long mo3833localToWindowMKHz9U(long j) {
        return getCoordinator().mo3833localToWindowMKHz9U(Offset.m2835plusMKHz9U(j, m3840getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: screenToLocal-MK-Hz9U */
    public final long mo3834screenToLocalMKHz9U(long j) {
        return Offset.m2835plusMKHz9U(getCoordinator().mo3834screenToLocalMKHz9U(j), m3840getLookaheadOffsetF1C5BW0());
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformFrom-EL8BTi8 */
    public void mo3835transformFromEL8BTi8(LayoutCoordinates layoutCoordinates, float[] fArr) {
        getCoordinator().mo3835transformFromEL8BTi8(layoutCoordinates, fArr);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformToScreen-58bKbWc */
    public void mo3836transformToScreen58bKbWc(float[] fArr) {
        getCoordinator().mo3836transformToScreen58bKbWc(fArr);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: windowToLocal-MK-Hz9U */
    public final long mo3837windowToLocalMKHz9U(long j) {
        return Offset.m2835plusMKHz9U(getCoordinator().mo3837windowToLocalMKHz9U(j), m3840getLookaheadOffsetF1C5BW0());
    }
}
