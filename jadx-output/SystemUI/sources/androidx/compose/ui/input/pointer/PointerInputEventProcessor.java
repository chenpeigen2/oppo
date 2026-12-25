package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.HitTestResult;
import androidx.compose.ui.node.LayoutNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PointerInputEventProcessor {
    private final HitPathTracker hitPathTracker;
    public boolean isProcessing;
    private final LayoutNode root;
    private final PointerInputChangeEventProducer pointerInputChangeEventProducer = new PointerInputChangeEventProducer();
    private final HitTestResult hitResult = new HitTestResult();

    public PointerInputEventProcessor(LayoutNode layoutNode) {
        this.root = layoutNode;
        this.hitPathTracker = new HitPathTracker(layoutNode.getCoordinates());
    }

    public final void clearPreviouslyHitModifierNodes() {
        this.hitPathTracker.clearPreviouslyHitModifierNodeCache();
    }

    public final LayoutNode getRoot() {
        return this.root;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: process-BIzXfog, reason: not valid java name */
    public final int m3790processBIzXfog(PointerInputEvent pointerInputEvent, PositionCalculator positionCalculator, boolean z) {
        Object[] objArr;
        int i;
        int i2;
        if (this.isProcessing) {
            return 0;
        }
        try {
            this.isProcessing = true;
            InternalPointerEvent internalPointerEventProduce = this.pointerInputChangeEventProducer.produce(pointerInputEvent, positionCalculator);
            int size = internalPointerEventProduce.getChanges().size();
            for (int i3 = 0; i3 < size; i3++) {
                PointerInputChange pointerInputChange = (PointerInputChange) internalPointerEventProduce.getChanges().valueAt(i3);
                if (!pointerInputChange.getPressed() && !pointerInputChange.getPreviousPressed()) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int size2 = internalPointerEventProduce.getChanges().size();
            for (int i4 = 0; i4 < size2; i4++) {
                PointerInputChange pointerInputChange2 = (PointerInputChange) internalPointerEventProduce.getChanges().valueAt(i4);
                if (objArr != false || PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange2)) {
                    LayoutNode layoutNode = this.root;
                    long jM3776getPositionF1C5BW0 = pointerInputChange2.m3776getPositionF1C5BW0();
                    HitTestResult hitTestResult = this.hitResult;
                    int iM3779getTypeT8wyACA = pointerInputChange2.m3779getTypeT8wyACA();
                    LayoutNode.Companion companion = LayoutNode.Companion;
                    layoutNode.m3924hitTest6fMxITs$ui(jM3776getPositionF1C5BW0, hitTestResult, iM3779getTypeT8wyACA, true);
                    if (!this.hitResult.isEmpty()) {
                        this.hitPathTracker.m3736addHitPathQJqDSyo(pointerInputChange2.m3773getIdJ3iCeTQ(), this.hitResult, PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange2));
                        this.hitResult.clear();
                    }
                }
            }
            boolean zDispatchChanges = this.hitPathTracker.dispatchChanges(internalPointerEventProduce, z);
            if (internalPointerEventProduce.getSuppressMovementConsumption()) {
                i = 0;
            } else {
                int size3 = internalPointerEventProduce.getChanges().size();
                for (int i5 = 0; i5 < size3; i5++) {
                    PointerInputChange pointerInputChange3 = (PointerInputChange) internalPointerEventProduce.getChanges().valueAt(i5);
                    if (PointerEventKt.positionChangedIgnoreConsumed(pointerInputChange3) && pointerInputChange3.isConsumed()) {
                        i = 1;
                        break;
                    }
                }
                i = 0;
            }
            int size4 = internalPointerEventProduce.getChanges().size();
            int i6 = 0;
            while (true) {
                if (i6 >= size4) {
                    i2 = 0;
                    break;
                }
                if (((PointerInputChange) internalPointerEventProduce.getChanges().valueAt(i6)).isConsumed()) {
                    i2 = 1;
                    break;
                }
                i6++;
            }
            int i7 = (i2 << 2) | (zDispatchChanges ? 1 : 0) | (i << 1);
            this.isProcessing = false;
            return i7;
        } catch (Throwable th) {
            this.isProcessing = false;
            throw th;
        }
    }

    public final void processCancel() {
        if (this.isProcessing) {
            return;
        }
        this.pointerInputChangeEventProducer.clear();
        this.hitPathTracker.processCancel();
    }
}
