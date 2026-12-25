package androidx.compose.ui.input.indirect;

import android.view.InputDevice;
import android.view.MotionEvent;
import java.util.ArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AndroidIndirectPointerEvent_androidKt {
    /* renamed from: IndirectPointerEvent-eAXfkT4, reason: not valid java name */
    public static final IndirectPointerEvent m3386IndirectPointerEventeAXfkT4(MotionEvent motionEvent, int i, MotionEvent motionEvent2) {
        long j;
        long eventTime;
        long jFloatToRawIntBits;
        boolean z;
        MotionEvent motionEvent3 = motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        Integer numValueOf = motionEvent3 != null ? Integer.valueOf(motionEvent3.getActionMasked()) : null;
        boolean z2 = (numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 5) || (numValueOf != null && numValueOf.intValue() == 2);
        long eventTime2 = motionEvent.getEventTime();
        int pointerCount = motionEvent.getPointerCount();
        ArrayList arrayList = new ArrayList(pointerCount);
        int i2 = 0;
        while (i2 < pointerCount) {
            int pointerId = motionEvent.getPointerId(i2);
            long j2 = pointerId;
            int i3 = actionMasked;
            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(motionEvent.getY(i2)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getX(i2)) << 32);
            boolean z3 = i2 != actionIndex;
            if ((motionEvent3 != null ? motionEvent3.findPointerIndex(pointerId) : -1) >= 0) {
                motionEvent3.getClass();
                j = jFloatToRawIntBits2;
                z = z2;
                eventTime = motionEvent3.getEventTime();
                jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent3.getX(r13)) << 32) | (Float.floatToRawIntBits(motionEvent3.getY(r13)) & 4294967295L);
            } else {
                j = jFloatToRawIntBits2;
                eventTime = eventTime2;
                jFloatToRawIntBits = j;
                z = false;
            }
            int i4 = pointerCount;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new IndirectPointerInputChange(j2, eventTime2, j, z3, motionEvent.getPressure(i2), eventTime, jFloatToRawIntBits, z));
            i2++;
            pointerCount = i4;
            arrayList = arrayList2;
            actionMasked = i3;
            motionEvent3 = motionEvent2;
        }
        return new AndroidIndirectPointerEvent(arrayList, convertActionToIndirectPointerEventType(actionMasked), i, motionEvent);
    }

    public static final int convertActionToIndirectPointerEventType(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return IndirectPointerEventType.Companion.m3392getMove4ZHQPSE();
                }
                if (i != 5) {
                    if (i != 6) {
                        return IndirectPointerEventType.Companion.m3395getUnknown4ZHQPSE();
                    }
                }
            }
            return IndirectPointerEventType.Companion.m3394getRelease4ZHQPSE();
        }
        return IndirectPointerEventType.Companion.m3393getPress4ZHQPSE();
    }

    public static final MotionEvent getNativeEvent(IndirectPointerEvent indirectPointerEvent) {
        return ((AndroidIndirectPointerEvent) indirectPointerEvent).getNativeEvent$ui();
    }

    public static final int indirectPrimaryDirectionalScrollAxis(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(2097152)) {
            Path$$ExternalSyntheticBUOutline0.m("MotionEvent must be a touch navigation source");
            return 0;
        }
        InputDevice device = motionEvent.getDevice();
        if (device != null) {
            InputDevice.MotionRange motionRange = device.getMotionRange(0);
            InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
            if (motionRange != null && motionRange2 == null) {
                return IndirectPointerEventPrimaryDirectionalMotionAxis.Companion.m3389getXnZO2Niw();
            }
            if (motionRange2 != null && motionRange == null) {
                return IndirectPointerEventPrimaryDirectionalMotionAxis.Companion.m3390getYnZO2Niw();
            }
            if (motionRange != null && motionRange2 != null) {
                float range = motionRange.getRange();
                float range2 = motionRange2.getRange();
                if (range > range2 && (range2 == 0.0f || range / range2 >= 5.0f)) {
                    return IndirectPointerEventPrimaryDirectionalMotionAxis.Companion.m3389getXnZO2Niw();
                }
                if (range2 > range && (range == 0.0f || range2 / range >= 5.0f)) {
                    return IndirectPointerEventPrimaryDirectionalMotionAxis.Companion.m3390getYnZO2Niw();
                }
            }
        }
        return IndirectPointerEventPrimaryDirectionalMotionAxis.Companion.m3388getNonenZO2Niw();
    }
}
