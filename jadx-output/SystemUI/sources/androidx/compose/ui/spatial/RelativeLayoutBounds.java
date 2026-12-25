package androidx.compose.ui.spatial;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RelativeLayoutBounds {
    public final long bottomRight;
    private final DelegatableNode node;
    public final long screenOffset;
    public final long topLeft;
    private final float[] viewToWindowMatrix;
    public final long windowOffset;
    public final long windowSize;

    public RelativeLayoutBounds(DelegatableNode delegatableNode, long j, long j2, long j3, long j4, long j5, float[] fArr) {
        this.topLeft = j;
        this.bottomRight = j2;
        this.windowOffset = j3;
        this.screenOffset = j4;
        this.windowSize = j5;
        this.viewToWindowMatrix = fArr;
        this.node = delegatableNode;
    }

    public final List<IntRect> calculateOcclusions() {
        int i;
        long j;
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(this.node);
        if (layoutNodeRequireLayoutNode.getRectListIndex$ui() == -4) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        RectManager rectManager = DelegatableNodeKt.requireOwner(this.node).getRectManager();
        RectList rects = rectManager.getRects();
        int semanticsId = layoutNodeRequireLayoutNode.getSemanticsId();
        int semanticsId2 = layoutNodeRequireLayoutNode.getSemanticsId();
        int rectListIndex$ui = layoutNodeRequireLayoutNode.getRectListIndex$ui();
        long[] jArr = rects.items;
        int i2 = 33554431;
        if (rectListIndex$ui < 0 || rectListIndex$ui >= rects.itemsSize - 2 || (((int) jArr[rectListIndex$ui + 2]) & 33554431) != (semanticsId2 & 33554431)) {
            rectListIndex$ui = rects.indexOf(semanticsId2);
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        long[] jArr2 = rects.items;
        int i3 = rects.itemsSize;
        long j2 = jArr2[rectListIndex$ui];
        long j3 = jArr2[rectListIndex$ui + 1];
        int i4 = 0;
        while (i4 < jArr2.length - 2 && i4 < i3) {
            if (i4 == rectListIndex$ui) {
                i4 += 3;
            } else {
                long j4 = jArr2[i4];
                long j5 = jArr2[i4 + 1];
                if (((((j3 - j4) - 4294967297L) | ((j5 - j2) - 4294967297L)) & (-9223372034707292160L)) == 0) {
                    i = i2;
                    j = j2;
                    int i5 = (int) (j4 >> 32);
                    int i6 = (int) j4;
                    int i7 = (int) (j5 >> 32);
                    int i8 = (int) j5;
                    if (rectManager.isTargetDrawnFirst$ui(semanticsId, ((int) jArr2[i4 + 2]) & i)) {
                        listCreateListBuilder.add(new IntRect(i5, i6, i7, i8));
                    }
                } else {
                    i = i2;
                    j = j2;
                }
                i4 += 3;
                i2 = i;
                j2 = j;
            }
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L65
            java.lang.Class<androidx.compose.ui.spatial.RelativeLayoutBounds> r2 = androidx.compose.ui.spatial.RelativeLayoutBounds.class
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L10
            goto L65
        L10:
            androidx.compose.ui.spatial.RelativeLayoutBounds r7 = (androidx.compose.ui.spatial.RelativeLayoutBounds) r7
            long r2 = r6.topLeft
            long r4 = r7.topLeft
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L1b
            return r1
        L1b:
            long r2 = r6.bottomRight
            long r4 = r7.bottomRight
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L24
            return r1
        L24:
            long r2 = r6.windowSize
            long r4 = r7.windowSize
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2d
            return r1
        L2d:
            long r2 = r6.windowOffset
            long r4 = r7.windowOffset
            boolean r2 = androidx.compose.ui.unit.IntOffset.m4549equalsimpl0(r2, r4)
            if (r2 != 0) goto L38
            return r1
        L38:
            long r2 = r6.screenOffset
            long r4 = r7.screenOffset
            boolean r2 = androidx.compose.ui.unit.IntOffset.m4549equalsimpl0(r2, r4)
            if (r2 != 0) goto L43
            return r1
        L43:
            float[] r2 = r6.viewToWindowMatrix
            float[] r3 = r7.viewToWindowMatrix
            if (r2 != 0) goto L4f
            if (r3 != 0) goto L4d
            r2 = r0
            goto L56
        L4d:
            r2 = r1
            goto L56
        L4f:
            if (r3 != 0) goto L52
            goto L4d
        L52:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
        L56:
            if (r2 != 0) goto L59
            return r1
        L59:
            androidx.compose.ui.node.DelegatableNode r6 = r6.node
            androidx.compose.ui.node.DelegatableNode r7 = r7.node
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 != 0) goto L64
            return r1
        L64:
            return r0
        L65:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.spatial.RelativeLayoutBounds.equals(java.lang.Object):boolean");
    }

    public final float fractionVisibleIn(RelativeLayoutBounds relativeLayoutBounds) {
        long j = relativeLayoutBounds.topLeft;
        long j2 = relativeLayoutBounds.bottomRight;
        int i = (int) (j >> 32);
        int i2 = (int) j;
        int i3 = (int) (j2 >> 32);
        int i4 = (int) j2;
        long j3 = this.topLeft;
        int i5 = (int) (j3 >> 32);
        int iMin = Math.min(Math.max(i5, i), i3);
        int i6 = (int) j3;
        int iMin2 = Math.min(Math.max(i6, i2), i4);
        long j4 = this.bottomRight;
        int i7 = (int) (j4 >> 32);
        int iMax = Math.max(Math.min(i7, i3), i);
        int i8 = (int) j4;
        int iMax2 = Math.max(Math.min(i8, i4), i2);
        int i9 = i4 - i2;
        int i10 = (i8 - i6) * (i7 - i5);
        return Math.max((iMax2 - iMin2) * (iMax - iMin), 0) / Math.min(i9 * (i3 - i), i10);
    }

    public final IntRect getBoundsInRoot() {
        long j = this.topLeft;
        long j2 = this.bottomRight;
        return new IntRect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2);
    }

    public final IntRect getBoundsInScreen() {
        if (this.viewToWindowMatrix != null) {
            IntRect boundsInWindow = getBoundsInWindow();
            int left = boundsInWindow.getLeft();
            long j = this.windowOffset;
            int i = (int) (j >> 32);
            int i2 = (int) (4294967295L & j);
            return new IntRect(left + i, boundsInWindow.getTop() + i2, boundsInWindow.getRight() + i, boundsInWindow.getBottom() + i2);
        }
        long j2 = this.topLeft;
        int i3 = (int) (j2 >> 32);
        long j3 = this.bottomRight;
        int i4 = (int) (j3 >> 32);
        long j4 = this.screenOffset;
        int i5 = (int) (j4 >> 32);
        int i6 = (int) (4294967295L & j4);
        return new IntRect(i3 + i5, ((int) j2) + i6, i4 + i5, ((int) j3) + i6);
    }

    public final IntRect getBoundsInWindow() {
        long j = this.topLeft;
        int i = (int) (j >> 32);
        int i2 = (int) j;
        long j2 = this.bottomRight;
        int i3 = (int) (j2 >> 32);
        int i4 = (int) j2;
        float[] fArr = this.viewToWindowMatrix;
        if (fArr != null) {
            return IntRectKt.roundToIntRect(Matrix.m3094mapimpl(fArr, new Rect(i, i2, i3, i4)));
        }
        long j3 = this.screenOffset;
        long j4 = this.windowOffset;
        int i5 = ((int) (j3 >> 32)) - ((int) (j4 >> 32));
        int i6 = ((int) (j3 & 4294967295L)) - ((int) (j4 & 4294967295L));
        return new IntRect(i + i5, i2 + i6, i3 + i5, i4 + i6);
    }

    public final int getHeight() {
        return ((int) this.bottomRight) - ((int) this.topLeft);
    }

    /* renamed from: getPositionInRoot-nOcc-ac, reason: not valid java name */
    public final long m4097getPositionInRootnOccac() {
        return this.topLeft;
    }

    /* renamed from: getPositionInScreen-nOcc-ac, reason: not valid java name */
    public final long m4098getPositionInScreennOccac() {
        int i = (int) (this.screenOffset >> 32);
        long j = this.topLeft;
        return ((((int) j) + ((int) (r0 & 4294967295L))) & 4294967295L) | ((((int) (j >> 32)) + i) << 32);
    }

    /* renamed from: getPositionInWindow-nOcc-ac, reason: not valid java name */
    public final long m4099getPositionInWindownOccac() {
        long j = this.screenOffset;
        long j2 = this.windowOffset;
        int i = ((int) (j >> 32)) - ((int) (j2 >> 32));
        int i2 = ((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L));
        long j3 = this.topLeft;
        return ((((int) j3) + i2) & 4294967295L) | ((((int) (j3 >> 32)) + i) << 32);
    }

    public final int getWidth() {
        return ((int) (this.bottomRight >> 32)) - ((int) (this.topLeft >> 32));
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.topLeft) * 31, 31, this.bottomRight), 31, this.windowSize), 31, this.windowOffset), 31, this.screenOffset);
        float[] fArr = this.viewToWindowMatrix;
        return this.node.hashCode() + ((iM + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
