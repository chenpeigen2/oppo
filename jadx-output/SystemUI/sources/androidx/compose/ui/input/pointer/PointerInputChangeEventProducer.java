package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.ui.platform.AndroidComposeView;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PointerInputChangeEventProducer {
    private final LongSparseArray previousPointerInputData = new LongSparseArray((Object) null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class PointerInputData {
        public boolean down;
        public long positionOnScreen;
        public long uptime;

        public final boolean getDown() {
            return this.down;
        }

        /* renamed from: getPositionOnScreen-F1C5BW0, reason: not valid java name */
        public final long m3781getPositionOnScreenF1C5BW0() {
            return this.positionOnScreen;
        }

        public final long getUptime() {
            return this.uptime;
        }
    }

    public final void clear() {
        this.previousPointerInputData.clear();
    }

    public final InternalPointerEvent produce(PointerInputEvent pointerInputEvent, PositionCalculator positionCalculator) {
        long uptime;
        boolean down;
        long jM4018screenToLocalMKHz9U;
        LongSparseArray longSparseArray = new LongSparseArray(pointerInputEvent.getPointers().size());
        List<PointerInputEventData> pointers = pointerInputEvent.getPointers();
        int size = pointers.size();
        for (int i = 0; i < size; i++) {
            PointerInputEventData pointerInputEventData = pointers.get(i);
            PointerInputData pointerInputData = (PointerInputData) this.previousPointerInputData.get(pointerInputEventData.m3783getIdJ3iCeTQ());
            if (pointerInputData == null) {
                down = false;
                uptime = pointerInputEventData.getUptime();
                jM4018screenToLocalMKHz9U = pointerInputEventData.m3786getPositionF1C5BW0();
            } else {
                long uptime2 = pointerInputData.getUptime();
                uptime = uptime2;
                down = pointerInputData.getDown();
                jM4018screenToLocalMKHz9U = ((AndroidComposeView) positionCalculator).m4018screenToLocalMKHz9U(pointerInputData.m3781getPositionOnScreenF1C5BW0());
            }
            longSparseArray.put(pointerInputEventData.m3783getIdJ3iCeTQ(), new PointerInputChange(pointerInputEventData.m3783getIdJ3iCeTQ(), pointerInputEventData.getUptime(), pointerInputEventData.m3786getPositionF1C5BW0(), pointerInputEventData.getDown(), pointerInputEventData.getPressure(), uptime, jM4018screenToLocalMKHz9U, down, false, pointerInputEventData.m3789getTypeT8wyACA(), pointerInputEventData.getHistorical(), pointerInputEventData.m3788getScrollDeltaF1C5BW0(), pointerInputEventData.getScaleGestureFactor(), pointerInputEventData.m3785getPanGestureOffsetF1C5BW0(), pointerInputEventData.m3784getOriginalEventPositionF1C5BW0()));
            boolean down2 = pointerInputEventData.getDown();
            LongSparseArray longSparseArray2 = this.previousPointerInputData;
            if (down2) {
                long jM3783getIdJ3iCeTQ = pointerInputEventData.m3783getIdJ3iCeTQ();
                long uptime3 = pointerInputEventData.getUptime();
                long jM3787getPositionOnScreenF1C5BW0 = pointerInputEventData.m3787getPositionOnScreenF1C5BW0();
                boolean down3 = pointerInputEventData.getDown();
                PointerInputData pointerInputData2 = new PointerInputData();
                pointerInputData2.uptime = uptime3;
                pointerInputData2.positionOnScreen = jM3787getPositionOnScreenF1C5BW0;
                pointerInputData2.down = down3;
                VarHandle.storeStoreFence();
                longSparseArray2.put(jM3783getIdJ3iCeTQ, pointerInputData2);
            } else {
                longSparseArray2.remove(pointerInputEventData.m3783getIdJ3iCeTQ());
            }
        }
        return new InternalPointerEvent(longSparseArray, pointerInputEvent);
    }
}
