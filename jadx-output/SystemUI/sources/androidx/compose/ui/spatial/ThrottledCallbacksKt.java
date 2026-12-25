package androidx.compose.ui.spatial;

import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntOffsetKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ThrottledCallbacksKt {
    /* renamed from: rectInfoFor-Dg36KO4, reason: not valid java name */
    public static final RelativeLayoutBounds m4110rectInfoForDg36KO4(DelegatableNode delegatableNode, long j, long j2, long j3, long j4, long j5, float[] fArr) {
        NodeCoordinator nodeCoordinatorM3903requireCoordinator64DMado = DelegatableNodeKt.m3903requireCoordinator64DMado(delegatableNode, 2);
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(delegatableNode);
        if (!layoutNodeRequireLayoutNode.getMeasurePassDelegate$ui().isPlaced) {
            return null;
        }
        if (layoutNodeRequireLayoutNode.getOuterCoordinator$ui() == nodeCoordinatorM3903requireCoordinator64DMado) {
            return new RelativeLayoutBounds(delegatableNode, j, j2, j3, j4, j5, fArr);
        }
        long jMo3828getSizeYbymL2g = nodeCoordinatorM3903requireCoordinator64DMado.getCoordinates().mo3828getSizeYbymL2g();
        long jM4556roundk4lQ0M = IntOffsetKt.m4556roundk4lQ0M(layoutNodeRequireLayoutNode.getOuterCoordinator$ui().getCoordinates().mo3829localPositionOfR5De75A(nodeCoordinatorM3903requireCoordinator64DMado, (Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
        return new RelativeLayoutBounds(delegatableNode, jM4556roundk4lQ0M, (4294967295L & (((int) (jM4556roundk4lQ0M & 4294967295L)) + ((int) (jMo3828getSizeYbymL2g & 4294967295L)))) | ((((int) (jM4556roundk4lQ0M >> 32)) + ((int) (jMo3828getSizeYbymL2g >> 32))) << 32), j3, j4, j5, fArr);
    }
}
