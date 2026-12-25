package androidx.compose.ui.spatial;

import android.os.Trace;
import androidx.collection.IntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.MatrixKt;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.MeasurePassDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RectManager {
    private final MutableRect cachedRect;
    private final MutableObjectList callbacks;
    private final Function0 dispatchLambda;
    private Object dispatchToken;
    private final ExecuteDelayed executeDelayed;
    public boolean isDirty;
    public boolean isFragmented;
    public boolean isScreenOrWindowDirty;
    private final IntObjectMap layoutNodes;
    private final RectList rects;
    public long scheduledDispatchDeadline;
    private final ThrottledCallbacks throttledCallbacks;

    public RectManager(IntObjectMap intObjectMap, ExecuteDelayed executeDelayed) {
        this.layoutNodes = intObjectMap;
        this.executeDelayed = executeDelayed;
        RectList rectList = new RectList();
        rectList.items = new long[192];
        rectList.stack = new long[192];
        this.rects = rectList;
        this.throttledCallbacks = new ThrottledCallbacks();
        this.callbacks = new MutableObjectList();
        this.scheduledDispatchDeadline = -1L;
        this.dispatchLambda = new Function0() { // from class: androidx.compose.ui.spatial.RectManager$dispatchLambda$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.this$0.dispatchToken = null;
                RectManager rectManager = this.this$0;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    rectManager.dispatchCallbacks();
                    Trace.endSection();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
        };
        this.cachedRect = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public static /* synthetic */ void getThrottledCallbacks$ui$annotations() {
    }

    public static boolean hasPositionalLayerTransformations(NodeCoordinator nodeCoordinator) {
        OwnedLayer layer = nodeCoordinator.getLayer();
        return (layer == null || MatrixKt.m3106isIdentity58bKbWc(layer.mo3990getUnderlyingMatrixsQKQjiQ())) ? false : true;
    }

    public static boolean inRectList(LayoutNode layoutNode) {
        return layoutNode.getRectListIndex$ui() != -4;
    }

    /* renamed from: outerToInnerOffset-Bjo55l4, reason: not valid java name */
    public static long m4094outerToInnerOffsetBjo55l4(LayoutNode layoutNode) {
        NodeCoordinator outerCoordinator$ui = layoutNode.getOuterCoordinator$ui();
        long jM4554getZeronOccac = IntOffset.Companion.m4554getZeronOccac();
        for (NodeCoordinator innerCoordinator$ui = layoutNode.getInnerCoordinator$ui(); innerCoordinator$ui != null && innerCoordinator$ui != outerCoordinator$ui; innerCoordinator$ui = innerCoordinator$ui.getWrappedBy$ui()) {
            if (hasPositionalLayerTransformations(innerCoordinator$ui)) {
                return IntOffset.Companion.m4553getMaxnOccac();
            }
            jM4554getZeronOccac = IntOffset.m4551plusqkQi6aY(jM4554getZeronOccac, innerCoordinator$ui.mo3940getPositionnOccac());
        }
        return jM4554getZeronOccac;
    }

    public static void resetHasPositionalLayerTransformationsForSubtreeIfNeeded(LayoutNode layoutNode) {
        if (!layoutNode.getHasPositionalLayerTransformationsInOffsetFromRoot$ui() || hasPositionalLayerTransformations(layoutNode.getOuterCoordinator$ui())) {
            return;
        }
        layoutNode.setHasPositionalLayerTransformationsInOffsetFromRoot$ui(false);
        if (layoutNode.getOuterToInnerOffsetDirty$ui()) {
            layoutNode.m3928setOuterToInnerOffsetgyyYBs$ui(m4094outerToInnerOffsetBjo55l4(layoutNode));
            layoutNode.setOuterToInnerOffsetDirty$ui(false);
        }
        if (IntOffset.m4549equalsimpl0(layoutNode.m3923getOuterToInnerOffsetnOccac$ui(), IntOffset.Companion.m4553getMaxnOccac())) {
            return;
        }
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            resetHasPositionalLayerTransformationsForSubtreeIfNeeded((LayoutNode) objArr[i]);
        }
    }

    public final void dispatchCallbacks() {
        removeScheduledCallback();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = this.isDirty;
        boolean z2 = z || this.isScreenOrWindowDirty;
        if (z) {
            this.isDirty = false;
            MutableObjectList mutableObjectList = this.callbacks;
            Object[] objArr = mutableObjectList.content;
            int i = mutableObjectList._size;
            for (int i2 = 0; i2 < i; i2++) {
                ((Function0) objArr[i2]).invoke();
            }
            RectList rectList = this.rects;
            long[] jArr = rectList.items;
            int i3 = rectList.itemsSize;
            for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
                long j = jArr[i4 + 2];
                if ((((int) (j >> 60)) & 1) != 0) {
                    this.throttledCallbacks.fireOnUpdatedRect(33554431 & ((int) j), jArr[i4], jArr[i4 + 1], jCurrentTimeMillis);
                }
            }
            RectList rectList2 = this.rects;
            long[] jArr2 = rectList2.items;
            int i5 = rectList2.itemsSize;
            for (int i6 = 0; i6 < jArr2.length - 2 && i6 < i5; i6 += 3) {
                int i7 = i6 + 2;
                jArr2[i7] = jArr2[i7] & (-1152921504606846977L);
            }
        }
        if (this.isScreenOrWindowDirty) {
            this.isScreenOrWindowDirty = false;
            this.throttledCallbacks.fireOnRectChangedEntries(jCurrentTimeMillis);
        }
        if (z2) {
            this.throttledCallbacks.fireGlobalChangeEntries(jCurrentTimeMillis);
        }
        if (this.isFragmented) {
            this.isFragmented = false;
            RectList rectList3 = this.rects;
            long[] jArr3 = rectList3.items;
            int i8 = rectList3.itemsSize;
            long[] jArr4 = rectList3.stack;
            int i9 = 0;
            for (int i10 = 0; i10 < jArr3.length - 2 && i9 < jArr4.length - 2 && i10 < i8; i10 += 3) {
                int i11 = i10 + 2;
                if (jArr3[i11] != RectListKt.getTombStone()) {
                    jArr4[i9] = jArr3[i10];
                    jArr4[i9 + 1] = jArr3[i10 + 1];
                    jArr4[i9 + 2] = jArr3[i11];
                    i9 += 3;
                }
            }
            rectList3.itemsSize = i9;
            rectList3.items = jArr4;
            rectList3.stack = jArr3;
        }
        this.throttledCallbacks.triggerDebounced(jCurrentTimeMillis);
        if (this.throttledCallbacks.getMinDebounceDeadline() > 0) {
            scheduleDebounceCallback();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.focus.FocusTargetModifierNode findFocusableNodeFromRect$ui(int r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.spatial.RectManager.findFocusableNodeFromRect$ui(int, int, int, int, int):androidx.compose.ui.focus.FocusTargetModifierNode");
    }

    public final int findIndexInRectList(LayoutNode layoutNode) {
        int rectListIndex$ui = layoutNode.getRectListIndex$ui();
        if (rectListIndex$ui == -4) {
            rectListIndex$ui = -4;
        } else {
            RectList rectList = this.rects;
            int semanticsId = layoutNode.getSemanticsId();
            long[] jArr = rectList.items;
            if (rectListIndex$ui < 0 || rectListIndex$ui >= rectList.itemsSize - 2 || (((int) jArr[rectListIndex$ui + 2]) & 33554431) != (33554431 & semanticsId)) {
                rectListIndex$ui = rectList.indexOf(semanticsId);
            }
        }
        if (!(rectListIndex$ui != -4)) {
            InlineClassHelperKt.throwIllegalArgumentException("LayoutNode " + layoutNode.getSemanticsId() + " not found in RectList");
        }
        layoutNode.setRectListIndex$ui(rectListIndex$ui);
        return rectListIndex$ui;
    }

    /* renamed from: getOffsetFromRectListFor-Bjo55l4, reason: not valid java name */
    public final long m4095getOffsetFromRectListForBjo55l4(LayoutNode layoutNode) {
        if (!inRectList(layoutNode)) {
            return IntOffset.Companion.m4553getMaxnOccac();
        }
        return (((int) r4) & 4294967295L) | (((int) (this.rects.items[findIndexInRectList(layoutNode)] >> 32)) << 32);
    }

    public final RectList getRects() {
        return this.rects;
    }

    public final ThrottledCallbacks getThrottledCallbacks$ui() {
        return this.throttledCallbacks;
    }

    public final void insertOrUpdateTransformedNodeSubhierarchy(LayoutNode layoutNode) {
        layoutNode.setHasPositionalLayerTransformationsInOffsetFromRoot$ui(true);
        NodeCoordinator outerCoordinator$ui = layoutNode.getOuterCoordinator$ui();
        MeasurePassDelegate measurePassDelegate$ui = layoutNode.getMeasurePassDelegate$ui();
        int measuredWidth = measurePassDelegate$ui.getMeasuredWidth();
        int measuredHeight = measurePassDelegate$ui.getMeasuredHeight();
        MutableRect mutableRect = this.cachedRect;
        mutableRect.left = 0.0f;
        mutableRect.top = 0.0f;
        mutableRect.right = measuredWidth;
        mutableRect.bottom = measuredHeight;
        while (true) {
            if (outerCoordinator$ui == null) {
                break;
            }
            LayoutNode layoutNode2 = outerCoordinator$ui.getLayoutNode();
            if (outerCoordinator$ui == layoutNode2.getOuterCoordinator$ui() && !layoutNode2.getHasPositionalLayerTransformationsInOffsetFromRoot$ui()) {
                if (!IntOffset.m4549equalsimpl0(m4095getOffsetFromRectListForBjo55l4(layoutNode2), IntOffset.Companion.m4553getMaxnOccac())) {
                    mutableRect.m2824translatek4lQ0M((Float.floatToRawIntBits((int) (r8 >> 32)) << 32) | (Float.floatToRawIntBits((int) (r8 & 4294967295L)) & 4294967295L));
                    break;
                }
            }
            OwnedLayer layer = outerCoordinator$ui.getLayer();
            if (layer != null) {
                float[] fArrMo3990getUnderlyingMatrixsQKQjiQ = layer.mo3990getUnderlyingMatrixsQKQjiQ();
                if (!MatrixKt.m3106isIdentity58bKbWc(fArrMo3990getUnderlyingMatrixsQKQjiQ)) {
                    Matrix.m3095mapimpl(fArrMo3990getUnderlyingMatrixsQKQjiQ, mutableRect);
                }
            }
            long jMo3940getPositionnOccac = outerCoordinator$ui.mo3940getPositionnOccac();
            mutableRect.m2824translatek4lQ0M((4294967295L & Float.floatToRawIntBits((int) (jMo3940getPositionnOccac & 4294967295L))) | (Float.floatToRawIntBits((int) (jMo3940getPositionnOccac >> 32)) << 32));
            outerCoordinator$ui = outerCoordinator$ui.getWrappedBy$ui();
        }
        int left = (int) mutableRect.getLeft();
        int top = (int) mutableRect.getTop();
        int right = (int) mutableRect.getRight();
        int bottom = (int) mutableRect.getBottom();
        int semanticsId = layoutNode.getSemanticsId();
        if (inRectList(layoutNode)) {
            RectList rectList = this.rects;
            int iFindIndexInRectList = findIndexInRectList(layoutNode);
            long[] jArr = rectList.items;
            jArr[iFindIndexInRectList] = (left << 32) | (top & 4294967295L);
            jArr[iFindIndexInRectList + 1] = (4294967295L & bottom) | (right << 32);
            int i = iFindIndexInRectList + 2;
            long j = jArr[i];
            jArr[i] = j | (((j >> 63) & 1) << 60);
        } else {
            LayoutNode parent$ui = layoutNode.getParent$ui();
            layoutNode.setRectListIndex$ui(this.rects.insert(semanticsId, left, top, right, bottom, parent$ui != null ? parent$ui.getSemanticsId() : -1, parent$ui != null ? findIndexInRectList(parent$ui) : -4, layoutNode.getNodes$ui().m3964hasH91voCI$ui(1024), layoutNode.getNodes$ui().m3964hasH91voCI$ui(16), this.throttledCallbacks.getRectChangedMap().containsKey(semanticsId)));
        }
        layoutNode.setRectInParentDirty$ui(false);
        this.isDirty = true;
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i2 = 0; i2 < size; i2++) {
            LayoutNode layoutNode3 = (LayoutNode) objArr[i2];
            if (layoutNode3.getMeasurePassDelegate$ui().isPlaced) {
                insertOrUpdateTransformedNodeSubhierarchy(layoutNode3);
            }
        }
    }

    public final boolean intersects$ui(DelegatableNode delegatableNode, int i, int i2, int i3, int i4) {
        NodeCoordinator nodeCoordinatorM3903requireCoordinator64DMado = DelegatableNodeKt.m3903requireCoordinator64DMado(delegatableNode, 1024);
        LayoutNode layoutNode = nodeCoordinatorM3903requireCoordinator64DMado.getLayoutNode();
        if (nodeCoordinatorM3903requireCoordinator64DMado.equals(layoutNode.getOuterCoordinator$ui())) {
            return true;
        }
        long jMo3831localToRootMKHz9U = layoutNode.getOuterCoordinator$ui().mo3831localToRootMKHz9U(layoutNode.getOuterCoordinator$ui().mo3830localPositionOfS_NoaFU(nodeCoordinatorM3903requireCoordinator64DMado, Offset.Companion.m2843getZeroF1C5BW0(), (6 & 4) != 0));
        long jMo3828getSizeYbymL2g = nodeCoordinatorM3903requireCoordinator64DMado.mo3828getSizeYbymL2g();
        int iRound = Math.round(Float.intBitsToFloat((int) (jMo3831localToRootMKHz9U >> 32)));
        int i5 = ((int) (jMo3828getSizeYbymL2g >> 32)) + iRound;
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jMo3831localToRootMKHz9U & 4294967295L)));
        return i < i5 && i3 > iRound && i2 < ((int) (jMo3828getSizeYbymL2g & 4294967295L)) + iRound2 && i4 > iRound2;
    }

    public final void invalidateCallbacksFor(LayoutNode layoutNode) {
        if (inRectList(layoutNode)) {
            this.isDirty = true;
            int iFindIndexInRectList = findIndexInRectList(layoutNode);
            long[] jArr = this.rects.items;
            int i = iFindIndexInRectList + 2;
            long j = jArr[i];
            jArr[i] = j | (((j >> 63) & 1) << 60);
        }
        scheduleDebounceCallback();
    }

    public final boolean isDescendantOf$ui(LayoutNode layoutNode, LayoutNode layoutNode2) {
        int depth$ui = layoutNode.getDepth$ui() - layoutNode2.getDepth$ui();
        if (depth$ui <= 0) {
            return false;
        }
        for (int i = 0; i < depth$ui; i++) {
            layoutNode = layoutNode.getParent$ui();
            if (layoutNode == null) {
                return false;
            }
        }
        return layoutNode == layoutNode2;
    }

    public final boolean isTargetDrawnFirst$ui(int i, int i2) {
        LayoutNode parent$ui;
        LayoutNode parent$ui2;
        LayoutNode parent$ui3 = (LayoutNode) this.layoutNodes.get(i);
        if (parent$ui3 != null && (parent$ui = (LayoutNode) this.layoutNodes.get(i2)) != null && parent$ui3.getDepth$ui() != 0 && parent$ui.getDepth$ui() != 0) {
            while (parent$ui3.getDepth$ui() > parent$ui.getDepth$ui()) {
                parent$ui3 = parent$ui3.getParent$ui();
                if (parent$ui3 == null) {
                    return false;
                }
            }
            if (parent$ui3 == parent$ui) {
                return false;
            }
            while (parent$ui.getDepth$ui() > parent$ui3.getDepth$ui()) {
                parent$ui = parent$ui.getParent$ui();
                if (parent$ui == null) {
                    return false;
                }
            }
            if (parent$ui3 == parent$ui) {
                return false;
            }
            LayoutNode layoutNode = parent$ui3;
            LayoutNode layoutNode2 = layoutNode;
            LayoutNode layoutNode3 = parent$ui;
            while (layoutNode != parent$ui) {
                LayoutNode parent$ui4 = layoutNode.getParent$ui();
                if (parent$ui4 == null || (parent$ui2 = parent$ui.getParent$ui()) == null) {
                    return false;
                }
                layoutNode3 = parent$ui;
                parent$ui = parent$ui2;
                layoutNode2 = layoutNode;
                layoutNode = parent$ui4;
            }
            if (layoutNode2.getMeasurePassDelegate$ui().getZIndex$ui() == layoutNode3.getMeasurePassDelegate$ui().getZIndex$ui()) {
                return layoutNode2.getPlaceOrder$ui() < layoutNode3.getPlaceOrder$ui();
            }
            if (layoutNode2.getMeasurePassDelegate$ui().getZIndex$ui() < layoutNode3.getMeasurePassDelegate$ui().getZIndex$ui()) {
                return true;
            }
        }
        return false;
    }

    public final void move(LayoutNode layoutNode, int i, int i2) {
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i3 = 0; i3 < size; i3++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i3];
            if (inRectList(layoutNode2)) {
                RectList rectList = this.rects;
                int iFindIndexInRectList = findIndexInRectList(layoutNode2);
                long[] jArr = rectList.items;
                long j = jArr[iFindIndexInRectList];
                int i4 = iFindIndexInRectList + 1;
                long j2 = jArr[i4];
                jArr[iFindIndexInRectList] = ((((int) j) + i2) & 4294967295L) | ((((int) (j >> 32)) + i) << 32);
                jArr[i4] = ((((int) j2) + i2) & 4294967295L) | ((((int) (j2 >> 32)) + i) << 32);
                int i5 = iFindIndexInRectList + 2;
                long j3 = jArr[i5];
                jArr[i5] = j3 | (((j3 >> 63) & 1) << 60);
                move(layoutNode2, i, i2);
            } else {
                move(layoutNode2, i, i2);
            }
        }
    }

    public final void recalculateRectIfDirty(LayoutNode layoutNode) {
        long jM4554getZeronOccac;
        boolean z;
        boolean z2;
        if (layoutNode.getMeasurePassDelegate$ui().isPlaced && layoutNode.getRectInParentDirty$ui()) {
            LayoutNode parent$ui = layoutNode.getParent$ui();
            if (parent$ui == null || parent$ui.getHasPositionalLayerTransformationsInOffsetFromRoot$ui()) {
                jM4554getZeronOccac = parent$ui == null ? IntOffset.Companion.m4554getZeronOccac() : IntOffset.Companion.m4553getMaxnOccac();
            } else {
                if (parent$ui.getOuterToInnerOffsetDirty$ui()) {
                    parent$ui.setOuterToInnerOffsetDirty$ui(false);
                    parent$ui.m3928setOuterToInnerOffsetgyyYBs$ui(m4094outerToInnerOffsetBjo55l4(parent$ui));
                }
                jM4554getZeronOccac = parent$ui.m3923getOuterToInnerOffsetnOccac$ui();
            }
            NodeCoordinator outerCoordinator$ui = layoutNode.getOuterCoordinator$ui();
            if (IntOffset.m4549equalsimpl0(jM4554getZeronOccac, IntOffset.Companion.m4553getMaxnOccac()) || hasPositionalLayerTransformations(outerCoordinator$ui)) {
                z = true;
                insertOrUpdateTransformedNodeSubhierarchy(layoutNode);
            } else if (layoutNode.getHasPositionalLayerTransformationsInOffsetFromRoot$ui()) {
                z = true;
                insertOrUpdateTransformedNodeSubhierarchy(layoutNode);
                resetHasPositionalLayerTransformationsForSubtreeIfNeeded(layoutNode);
            } else {
                long jM4551plusqkQi6aY = IntOffset.m4551plusqkQi6aY(jM4554getZeronOccac, outerCoordinator$ui.mo3940getPositionnOccac());
                MeasurePassDelegate measurePassDelegate$ui = layoutNode.getMeasurePassDelegate$ui();
                int measuredWidth = measurePassDelegate$ui.getMeasuredWidth();
                int measuredHeight = measurePassDelegate$ui.getMeasuredHeight();
                if (inRectList(layoutNode)) {
                    RectList rectList = this.rects;
                    if (parent$ui != null) {
                        int iFindIndexInRectList = findIndexInRectList(layoutNode);
                        int iFindIndexInRectList2 = findIndexInRectList(parent$ui);
                        long[] jArr = rectList.items;
                        long j = jArr[iFindIndexInRectList2];
                        int i = ((int) (j >> 32)) + ((int) (jM4551plusqkQi6aY >> 32));
                        int i2 = ((int) j) + ((int) (jM4551plusqkQi6aY & 4294967295L));
                        long j2 = jArr[iFindIndexInRectList];
                        int i3 = i - ((int) (j2 >> 32));
                        int i4 = i2 - ((int) j2);
                        int i5 = iFindIndexInRectList + 2;
                        long j3 = jArr[i5];
                        z = true;
                        jArr[iFindIndexInRectList] = (i2 & 4294967295L) | (i << 32);
                        jArr[iFindIndexInRectList + 1] = ((measuredWidth + i) << 32) | ((measuredHeight + i2) & 4294967295L);
                        jArr[i5] = (((j3 >> 63) & 1) << 60) | j3;
                        long j4 = (i3 << 32) | (i4 & 4294967295L);
                        int i6 = (int) (j4 >> 32);
                        int i7 = (int) j4;
                        if (i6 != 0 || i7 != 0) {
                            move(layoutNode, i6, i7);
                        }
                    } else {
                        z = true;
                        int iFindIndexInRectList3 = findIndexInRectList(layoutNode);
                        long[] jArr2 = rectList.items;
                        long j5 = jArr2[iFindIndexInRectList3];
                        jArr2[iFindIndexInRectList3] = (((int) (jM4551plusqkQi6aY >> 32)) << 32) | (((int) (jM4551plusqkQi6aY & 4294967295L)) & 4294967295L);
                        jArr2[iFindIndexInRectList3 + 1] = ((measuredHeight + r4) & 4294967295L) | ((measuredWidth + r8) << 32);
                        int i8 = iFindIndexInRectList3 + 2;
                        long j6 = jArr2[i8];
                        jArr2[i8] = j6 | (((j6 >> 63) & 1) << 60);
                        long j7 = ((r8 - ((int) (j5 >> 32))) << 32) | ((r4 - ((int) j5)) & 4294967295L);
                        int i9 = (int) (j7 >> 32);
                        int i10 = (int) j7;
                        if (i9 != 0 || i10 != 0) {
                            move(layoutNode, i9, i10);
                        }
                    }
                    z2 = false;
                    layoutNode.setRectInParentDirty$ui(z2);
                    this.isDirty = z;
                    scheduleDebounceCallback();
                }
                z = true;
                int semanticsId = layoutNode.getSemanticsId();
                boolean zM3964hasH91voCI$ui = layoutNode.getNodes$ui().m3964hasH91voCI$ui(1024);
                boolean zM3964hasH91voCI$ui2 = layoutNode.getNodes$ui().m3964hasH91voCI$ui(16);
                boolean zContainsKey = this.throttledCallbacks.getRectChangedMap().containsKey(semanticsId);
                RectList rectList2 = this.rects;
                if (parent$ui != null) {
                    int semanticsId2 = parent$ui.getSemanticsId();
                    int iFindIndexInRectList4 = findIndexInRectList(parent$ui);
                    int i11 = (int) (jM4551plusqkQi6aY >> 32);
                    int i12 = (int) (jM4551plusqkQi6aY & 4294967295L);
                    int i13 = semanticsId & 33554431;
                    long[] jArr3 = rectList2.items;
                    if ((((int) jArr3[iFindIndexInRectList4 + 2]) & 33554431) != (33554431 & semanticsId2)) {
                        InlineClassHelperKt.throwIllegalArgumentException("Inserted child " + i13 + " without valid parent index or parent " + semanticsId2 + " not found");
                    }
                    long j8 = jArr3[iFindIndexInRectList4];
                    int i14 = ((int) (j8 >> 32)) + i11;
                    int i15 = ((int) j8) + i12;
                    layoutNode.setRectListIndex$ui(rectList2.insert(i13, i14, i15, i14 + measuredWidth, i15 + measuredHeight, semanticsId2, iFindIndexInRectList4, zM3964hasH91voCI$ui, zM3964hasH91voCI$ui2, zContainsKey));
                } else {
                    int i16 = (int) (jM4551plusqkQi6aY >> 32);
                    int i17 = (int) (jM4551plusqkQi6aY & 4294967295L);
                    layoutNode.setRectListIndex$ui(rectList2.insert(semanticsId, i16, i17, i16 + measuredWidth, i17 + measuredHeight, -1, -4, zM3964hasH91voCI$ui, zM3964hasH91voCI$ui2, zContainsKey));
                }
            }
            z2 = false;
            layoutNode.setRectInParentDirty$ui(z2);
            this.isDirty = z;
            scheduleDebounceCallback();
        }
    }

    public final Object registerOnChangedCallback(Function0 function0) {
        this.callbacks.add(function0);
        return function0;
    }

    public final DelegatableNode.RegistrationHandle registerOnGlobalLayoutCallback(int i, long j, long j2, DelegatableNode delegatableNode, Function1 function1) {
        return this.throttledCallbacks.registerOnGlobalChange(i, j, j2, delegatableNode, function1);
    }

    public final DelegatableNode.RegistrationHandle registerOnRectChangedCallback(int i, long j, long j2, DelegatableNode delegatableNode, Function1 function1) {
        DelegatableNode.RegistrationHandle registrationHandleRegisterOnRectChanged = this.throttledCallbacks.registerOnRectChanged(i, j, j2, delegatableNode, function1);
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(delegatableNode.getNode());
        if (inRectList(layoutNodeRequireLayoutNode)) {
            RectList rectList = this.rects;
            int iFindIndexInRectList = findIndexInRectList(layoutNodeRequireLayoutNode);
            long[] jArr = rectList.items;
            int i2 = iFindIndexInRectList + 2;
            jArr[i2] = (jArr[i2] & 8070450532247928831L) | (-8070450532247928832L);
        }
        this.isDirty = true;
        scheduleDebounceCallback();
        return registrationHandleRegisterOnRectChanged;
    }

    public final void remove(LayoutNode layoutNode) {
        if (inRectList(layoutNode)) {
            RectList rectList = this.rects;
            int iFindIndexInRectList = findIndexInRectList(layoutNode);
            long[] jArr = rectList.items;
            jArr[iFindIndexInRectList] = -1;
            jArr[iFindIndexInRectList + 1] = -1;
            jArr[iFindIndexInRectList + 2] = RectListKt.getTombStone();
            layoutNode.setRectListIndex$ui(-4);
            layoutNode.setRectInParentDirty$ui(true);
            this.isDirty = true;
            this.isFragmented = true;
        }
    }

    public final void removeScheduledCallback() {
        Object obj = this.dispatchToken;
        if (obj != null) {
            this.executeDelayed.removeDelayedExecution(obj);
            this.dispatchToken = null;
        }
    }

    public final void resetOffsets() {
        ThrottledCallbacks throttledCallbacks = this.throttledCallbacks;
        IntOffset.Companion companion = IntOffset.Companion;
        this.isScreenOrWindowDirty = throttledCallbacks.m4108updateOffsetsLDcG7Xg(companion.m4554getZeronOccac(), companion.m4554getZeronOccac(), null, 0, 0);
    }

    public final void scheduleDebounceCallback() {
        boolean z = this.dispatchToken != null;
        long minDebounceDeadline = this.throttledCallbacks.getMinDebounceDeadline();
        if (minDebounceDeadline >= 0 || !z) {
            if (this.scheduledDispatchDeadline == minDebounceDeadline && z) {
                return;
            }
            Object obj = this.dispatchToken;
            if (obj != null) {
                this.executeDelayed.removeDelayedExecution(obj);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(minDebounceDeadline, 16 + jCurrentTimeMillis);
            this.scheduledDispatchDeadline = jMax;
            this.dispatchToken = this.executeDelayed.executeDelayed(jMax - jCurrentTimeMillis, this.dispatchLambda);
        }
    }

    public final void unregisterOnChangedCallback(Object obj) {
        if ((TypeIntrinsics.isFunctionOfArity(0, obj) ? (Function0) obj : null) == null) {
            return;
        }
        this.callbacks.remove(obj);
    }

    public final void unsetHasCallbacksFor(LayoutNode layoutNode) {
        if (inRectList(layoutNode)) {
            RectList rectList = this.rects;
            int iFindIndexInRectList = findIndexInRectList(layoutNode);
            long[] jArr = rectList.items;
            int i = iFindIndexInRectList + 2;
            jArr[i] = jArr[i] & 8070450532247928831L;
        }
    }

    public final void updateFlagsFor(LayoutNode layoutNode, boolean z, boolean z2) {
        if (layoutNode.isAttached$1() && inRectList(layoutNode)) {
            RectList rectList = this.rects;
            int iFindIndexInRectList = findIndexInRectList(layoutNode);
            long[] jArr = rectList.items;
            int i = iFindIndexInRectList + 2;
            jArr[i] = ((z2 ? 1L : 0L) * 4611686018427387904L) | (jArr[i] & (-6917529027641081857L)) | ((z ? 1L : 0L) * 2305843009213693952L);
        }
    }

    /* renamed from: updateOffsets-gTq6Wqs, reason: not valid java name */
    public final void m4096updateOffsetsgTq6Wqs(long j, long j2, float[] fArr, int i, int i2) {
        int i3;
        float[] fArr2 = fArr;
        boolean z = true;
        if (fArr2.length < 16) {
            i3 = 0;
        } else {
            i3 = ((((((((((fArr2[0] == 1.0f ? 1 : 0) & (fArr2[1] == 0.0f ? 1 : 0)) & (fArr2[2] == 0.0f ? 1 : 0)) & (fArr2[4] == 0.0f ? 1 : 0)) & (fArr2[5] == 1.0f ? 1 : 0)) & (fArr2[6] == 0.0f ? 1 : 0)) & (fArr2[8] == 0.0f ? 1 : 0)) & (fArr2[9] == 0.0f ? 1 : 0)) & (fArr2[10] == 1.0f ? 1 : 0)) << 1) | ((fArr2[15] == 1.0f ? 1 : 0) & (fArr2[12] == 0.0f ? 1 : 0) & (fArr2[13] == 0.0f ? 1 : 0) & (fArr2[14] == 0.0f ? 1 : 0));
        }
        ThrottledCallbacks throttledCallbacks = this.throttledCallbacks;
        if ((i3 & 2) != 0) {
            fArr2 = null;
        }
        if (!throttledCallbacks.m4108updateOffsetsLDcG7Xg(j, j2, fArr2, i, i2) && !this.isScreenOrWindowDirty) {
            z = false;
        }
        this.isScreenOrWindowDirty = z;
    }

    public final void withRect(int i, Function4 function4) {
        LayoutNode layoutNode = (LayoutNode) this.layoutNodes.get(i);
        if (layoutNode == null || !inRectList(layoutNode)) {
            return;
        }
        RectList rects = getRects();
        int iFindIndexInRectList = findIndexInRectList(layoutNode);
        long[] jArr = rects.items;
        long j = jArr[iFindIndexInRectList];
        long j2 = jArr[iFindIndexInRectList + 1];
        function4.invoke(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
    }
}
