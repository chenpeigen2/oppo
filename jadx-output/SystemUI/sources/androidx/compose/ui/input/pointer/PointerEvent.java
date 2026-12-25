package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.collection.LongSparseArray;
import androidx.compose.ui.geometry.Offset;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PointerEvent {
    public final int buttons;
    private final List<PointerInputChange> changes;
    public final int classification;
    private final InternalPointerEvent internalPointerEvent;
    public final int keyboardModifiers;
    public int type;

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PointerEvent(java.util.List<androidx.compose.ui.input.pointer.PointerInputChange> r5, androidx.compose.ui.input.pointer.InternalPointerEvent r6) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.PointerEvent.<init>(java.util.List, androidx.compose.ui.input.pointer.InternalPointerEvent):void");
    }

    public final List<PointerInputChange> component1() {
        return this.changes;
    }

    public final PointerEvent copy(List<PointerInputChange> list, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return new PointerEvent(list, null);
        }
        if (motionEvent.equals(getMotionEvent())) {
            return new PointerEvent(list, this.internalPointerEvent);
        }
        LongSparseArray longSparseArray = new LongSparseArray(list.size());
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        while (i < size) {
            PointerInputChange pointerInputChange = list.get(i);
            longSparseArray.put(pointerInputChange.m3773getIdJ3iCeTQ(), pointerInputChange);
            long jM3773getIdJ3iCeTQ = pointerInputChange.m3773getIdJ3iCeTQ();
            long uptimeMillis = pointerInputChange.getUptimeMillis();
            long jM3776getPositionF1C5BW0 = pointerInputChange.m3776getPositionF1C5BW0();
            long jM3776getPositionF1C5BW02 = pointerInputChange.m3776getPositionF1C5BW0();
            boolean pressed = pointerInputChange.getPressed();
            float pressure = pointerInputChange.getPressure();
            int iM3779getTypeT8wyACA = pointerInputChange.m3779getTypeT8wyACA();
            InternalPointerEvent internalPointerEvent = this.internalPointerEvent;
            int i2 = i;
            boolean z = internalPointerEvent != null && internalPointerEvent.m3738activeHoverEvent0FcD4WY(pointerInputChange.m3773getIdJ3iCeTQ());
            float scaleFactor = pointerInputChange.getScaleFactor();
            long jM3775getPanOffsetF1C5BW0 = pointerInputChange.m3775getPanOffsetF1C5BW0();
            ArrayList arrayList2 = new ArrayList();
            Offset.Companion companion = Offset.Companion;
            arrayList.add(new PointerInputEventData(jM3773getIdJ3iCeTQ, uptimeMillis, jM3776getPositionF1C5BW0, jM3776getPositionF1C5BW02, pressed, pressure, iM3779getTypeT8wyACA, z, arrayList2, companion.m2843getZeroF1C5BW0(), scaleFactor, jM3775getPanOffsetF1C5BW0, companion.m2843getZeroF1C5BW0()));
            i = i2 + 1;
        }
        return new PointerEvent(list, new InternalPointerEvent(longSparseArray, new PointerInputEvent(motionEvent.getEventTime(), arrayList, motionEvent)));
    }

    /* renamed from: getButtons-ry648PA, reason: not valid java name */
    public final int m3743getButtonsry648PA() {
        return this.buttons;
    }

    public final List<PointerInputChange> getChanges() {
        return this.changes;
    }

    public final int getClassification() {
        return this.classification;
    }

    public final InternalPointerEvent getInternalPointerEvent$ui() {
        return this.internalPointerEvent;
    }

    /* renamed from: getKeyboardModifiers-k7X9c1A, reason: not valid java name */
    public final int m3744getKeyboardModifiersk7X9c1A() {
        return this.keyboardModifiers;
    }

    public final MotionEvent getMotionEvent() {
        InternalPointerEvent internalPointerEvent = this.internalPointerEvent;
        if (internalPointerEvent != null) {
            return internalPointerEvent.getMotionEvent();
        }
        return null;
    }

    /* renamed from: getType-7fucELk, reason: not valid java name */
    public final int m3745getType7fucELk() {
        return this.type;
    }

    /* renamed from: setType-EhbLWgg$ui, reason: not valid java name */
    public final void m3746setTypeEhbLWgg$ui(int i) {
        this.type = i;
    }

    public PointerEvent(List<PointerInputChange> list) {
        this(list, null);
    }
}
