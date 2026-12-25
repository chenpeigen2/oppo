package androidx.compose.ui.input.pointer;

import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.collection.LongSparseArray;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MotionEventAdapter {
    private Offset inferredCursorRawOffset;
    public boolean isInFakeFingerGesture;
    public boolean isReinterpretingFakeFingerGesture;
    public long nextId;
    private final SparseLongArray motionEventToComposePointerIdMap = new SparseLongArray();
    private final SparseBooleanArray activeHoverIds = new SparseBooleanArray();
    private final List<PointerInputEventData> pointers = new ArrayList();
    private final LongSparseArray previousIndirectPointerEventData = new LongSparseArray((Object) null);
    public int previousToolType = -1;
    public int previousSource = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class IndirectPointerEventData {
        public static final Companion Companion = new Companion();
        public long packedValue;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public final boolean equals(Object obj) {
            return (obj instanceof IndirectPointerEventData) && this.packedValue == ((IndirectPointerEventData) obj).packedValue;
        }

        public final long getPackedValue() {
            return this.packedValue;
        }

        public final int hashCode() {
            return Long.hashCode(this.packedValue);
        }

        public final String toString() {
            return "IndirectPointerEventData(packedValue=" + this.packedValue + ')';
        }
    }

    public static /* synthetic */ void getMotionEventToComposePointerIdMap$ui$annotations() {
    }

    public final void addFreshIds(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.motionEventToComposePointerIdMap.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.motionEventToComposePointerIdMap;
                long j = this.nextId;
                this.nextId = 1 + j;
                sparseLongArray.put(pointerId, j);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.motionEventToComposePointerIdMap.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.motionEventToComposePointerIdMap;
            long j2 = this.nextId;
            this.nextId = 1 + j2;
            sparseLongArray2.put(pointerId2, j2);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.activeHoverIds.put(pointerId2, true);
            }
        }
    }

    public final void clearOnDeviceChange(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.previousToolType && source == this.previousSource) {
            return;
        }
        this.previousToolType = toolType;
        this.previousSource = source;
        this.activeHoverIds.clear();
        this.motionEventToComposePointerIdMap.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014d  */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [long] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.collection.LongSparseArray] */
    /* renamed from: convertToIndirectPointerEvent-k92h6UU$ui, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent m3740convertToIndirectPointerEventk92h6UU$ui(android.view.MotionEvent r35, androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis r36) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.MotionEventAdapter.m3740convertToIndirectPointerEventk92h6UU$ui(android.view.MotionEvent, androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis):androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent");
    }

    public final PointerInputEvent convertToPointerInputEvent$ui(MotionEvent motionEvent, PositionCalculator positionCalculator) {
        MotionEventAdapter motionEventAdapter;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.motionEventToComposePointerIdMap.clear();
            this.activeHoverIds.clear();
            this.isInFakeFingerGesture = false;
            this.isReinterpretingFakeFingerGesture = false;
            this.inferredCursorRawOffset = null;
            return null;
        }
        clearOnDeviceChange(motionEvent);
        addFreshIds(motionEvent);
        boolean z = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z2 = actionMasked == 8;
        if (z) {
            this.activeHoverIds.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        this.pointers.clear();
        if (motionEvent.getActionMasked() == 0) {
            boolean z3 = motionEvent.getClassification() == 3 || motionEvent.getClassification() == 5;
            boolean z4 = motionEvent.getButtonState() == 0 && (motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584));
            if (z3 || z4) {
                this.isInFakeFingerGesture = true;
            }
        }
        if (motionEvent.getClassification() == 3) {
            this.isReinterpretingFakeFingerGesture = true;
            if (motionEvent.getActionMasked() == 0) {
                this.inferredCursorRawOffset = Offset.m2828boximpl((Float.floatToRawIntBits(motionEvent.getRawY(0)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getRawX(0)) << 32));
            }
            motionEvent2 = motionEvent;
            motionEventAdapter = this;
            this.pointers.add(m3741createPointerInputEventDataInuC1xA(positionCalculator, motionEvent2, this.inferredCursorRawOffset, 0, false));
        } else {
            motionEventAdapter = this;
            PositionCalculator positionCalculator2 = positionCalculator;
            motionEventAdapter.isReinterpretingFakeFingerGesture = false;
            int pointerCount = motionEvent.getPointerCount();
            int i = 0;
            while (i < pointerCount) {
                motionEventAdapter.pointers.add(motionEventAdapter.m3741createPointerInputEventDataInuC1xA(positionCalculator2, motionEvent, null, i, (z || i == actionIndex || (z2 && motionEvent.getButtonState() == 0)) ? false : true));
                i++;
                positionCalculator2 = positionCalculator2;
            }
            motionEvent2 = motionEvent;
        }
        if (motionEvent2.getActionMasked() == 1) {
            motionEventAdapter.isInFakeFingerGesture = false;
            motionEventAdapter.isReinterpretingFakeFingerGesture = false;
            motionEventAdapter.inferredCursorRawOffset = null;
        }
        motionEventAdapter.removeStaleIds(motionEvent2);
        return new PointerInputEvent(motionEvent2.getEventTime(), motionEventAdapter.pointers, motionEvent2);
    }

    /* renamed from: createPointerInputEventData-InuC1xA, reason: not valid java name */
    public final PointerInputEventData m3741createPointerInputEventDataInuC1xA(PositionCalculator positionCalculator, MotionEvent motionEvent, Offset offset, int i, boolean z) {
        long jValueAt;
        long jM3742toRawOffsetdBAh8RU;
        long jM4018screenToLocalMKHz9U;
        long j;
        float fFloatValue;
        int i2;
        long j2;
        int pointerId = motionEvent.getPointerId(i);
        int iIndexOfKey = this.motionEventToComposePointerIdMap.indexOfKey(pointerId);
        if (iIndexOfKey >= 0) {
            jValueAt = this.motionEventToComposePointerIdMap.valueAt(iIndexOfKey);
        } else {
            long j3 = this.nextId;
            this.nextId = 1 + j3;
            this.motionEventToComposePointerIdMap.put(pointerId, j3);
            jValueAt = j3;
        }
        float pressure = motionEvent.getPressure(i);
        long j4 = 4294967295L;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getX(i)) << 32) | (Float.floatToRawIntBits(motionEvent.getY(i)) & 4294967295L);
        if (i == 0) {
            jM3742toRawOffsetdBAh8RU = offset != null ? offset.packedValue : (Float.floatToRawIntBits(motionEvent.getRawX()) << 32) | (Float.floatToRawIntBits(motionEvent.getRawY()) & 4294967295L);
            jM4018screenToLocalMKHz9U = ((AndroidComposeView) positionCalculator).m4018screenToLocalMKHz9U(jM3742toRawOffsetdBAh8RU);
        } else {
            jM3742toRawOffsetdBAh8RU = offset != null ? offset.packedValue : MotionEventHelper.INSTANCE.m3742toRawOffsetdBAh8RU(motionEvent, i);
            jM4018screenToLocalMKHz9U = ((AndroidComposeView) positionCalculator).m4018screenToLocalMKHz9U(jM3742toRawOffsetdBAh8RU);
        }
        long j5 = jM3742toRawOffsetdBAh8RU;
        long j6 = jM4018screenToLocalMKHz9U;
        int toolType = motionEvent.getToolType(i);
        int iM3802getUnknownT8wyACA = toolType != 0 ? toolType != 1 ? toolType != 2 ? toolType != 3 ? toolType != 4 ? PointerType.Companion.m3802getUnknownT8wyACA() : PointerType.Companion.m3798getEraserT8wyACA() : PointerType.Companion.m3799getMouseT8wyACA() : PointerType.Companion.m3800getStylusT8wyACA() : ((motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584)) && (!this.isInFakeFingerGesture || this.isReinterpretingFakeFingerGesture)) ? PointerType.Companion.m3799getMouseT8wyACA() : PointerType.Companion.m3801getTouchT8wyACA() : PointerType.Companion.m3802getUnknownT8wyACA();
        ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
        int historySize = motionEvent.getHistorySize();
        int i3 = 0;
        while (true) {
            j = j4;
            if (i3 >= historySize) {
                break;
            }
            float historicalX = motionEvent.getHistoricalX(i, i3);
            float historicalY = motionEvent.getHistoricalY(i, i3);
            if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) >= 2139095040) {
                i2 = historySize;
                j2 = jValueAt;
            } else {
                int iFloatToRawIntBits = Float.floatToRawIntBits(historicalX);
                i2 = historySize;
                j2 = jValueAt;
                long jFloatToRawIntBits2 = (iFloatToRawIntBits << 32) | (Float.floatToRawIntBits(historicalY) & j);
                long historicalEventTime = motionEvent.getHistoricalEventTime(i3);
                float historicalAxisValue = motionEvent.getHistoricalAxisValue(52, i, i3);
                Float fValueOf = historicalAxisValue > 0.0f ? Float.valueOf(historicalAxisValue) : null;
                arrayList.add(new HistoricalChange(historicalEventTime, jFloatToRawIntBits2, fValueOf != null ? fValueOf.floatValue() : 1.0f, motionEvent.getClassification() == 3 ? (Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(51, i, i3)) & j) | (Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(50, i, i3)) << 32) : Offset.Companion.m2843getZeroF1C5BW0(), jFloatToRawIntBits2));
            }
            i3++;
            j4 = j;
            historySize = i2;
            jValueAt = j2;
        }
        long j7 = jValueAt;
        long jFloatToRawIntBits3 = motionEvent.getActionMasked() == 8 ? (Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f) & j) | (Float.floatToRawIntBits(motionEvent.getAxisValue(10)) << 32) : Offset.Companion.m2843getZeroF1C5BW0();
        if (motionEvent.getClassification() == 5) {
            float axisValue = motionEvent.getAxisValue(52, i);
            Float fValueOf2 = axisValue > 0.0f ? Float.valueOf(axisValue) : null;
            if (fValueOf2 != null) {
                fFloatValue = fValueOf2.floatValue();
            }
        }
        return new PointerInputEventData(j7, motionEvent.getEventTime(), j5, j6, z, pressure, iM3802getUnknownT8wyACA, this.activeHoverIds.get(motionEvent.getPointerId(i), false), arrayList, jFloatToRawIntBits3, fFloatValue, motionEvent.getClassification() == 3 ? (Float.floatToRawIntBits(motionEvent.getAxisValue(51, i)) & j) | (Float.floatToRawIntBits(motionEvent.getAxisValue(50, i)) << 32) : Offset.Companion.m2843getZeroF1C5BW0(), jFloatToRawIntBits);
    }

    public final void endStream(int i) {
        this.activeHoverIds.delete(i);
        this.motionEventToComposePointerIdMap.delete(i);
    }

    public final SparseLongArray getMotionEventToComposePointerIdMap$ui() {
        return this.motionEventToComposePointerIdMap;
    }

    public final void removeStaleIds(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.activeHoverIds.get(pointerId, false)) {
                this.motionEventToComposePointerIdMap.delete(pointerId);
                this.activeHoverIds.delete(pointerId);
            }
        }
        if (this.motionEventToComposePointerIdMap.size() > motionEvent.getPointerCount()) {
            for (int size = this.motionEventToComposePointerIdMap.size() - 1; -1 < size; size--) {
                int iKeyAt = this.motionEventToComposePointerIdMap.keyAt(size);
                int pointerCount = motionEvent.getPointerCount();
                int i = 0;
                while (true) {
                    if (i >= pointerCount) {
                        this.motionEventToComposePointerIdMap.removeAt(size);
                        this.activeHoverIds.delete(iKeyAt);
                        break;
                    } else if (motionEvent.getPointerId(i) == iKeyAt) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }
}
