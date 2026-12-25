package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DragDetectionState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AwaitDown extends DragDetectionState {
        private AwaitTouchSlop awaitTouchSlop;
        public boolean consumedOnInitial;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AwaitTouchSlop {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ AwaitTouchSlop[] $VALUES;
            public static final AwaitTouchSlop No;
            public static final AwaitTouchSlop NotInitialized;
            public static final AwaitTouchSlop Yes;

            static {
                AwaitTouchSlop awaitTouchSlop = new AwaitTouchSlop("Yes", 0);
                Yes = awaitTouchSlop;
                AwaitTouchSlop awaitTouchSlop2 = new AwaitTouchSlop("No", 1);
                No = awaitTouchSlop2;
                AwaitTouchSlop awaitTouchSlop3 = new AwaitTouchSlop("NotInitialized", 2);
                NotInitialized = awaitTouchSlop3;
                AwaitTouchSlop[] awaitTouchSlopArr = {awaitTouchSlop, awaitTouchSlop2, awaitTouchSlop3};
                $VALUES = awaitTouchSlopArr;
                $ENTRIES = EnumEntriesKt.enumEntries(awaitTouchSlopArr);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static AwaitTouchSlop valueOf(String str) {
                return (AwaitTouchSlop) Enum.valueOf(AwaitTouchSlop.class, str);
            }

            public static AwaitTouchSlop[] values() {
                return (AwaitTouchSlop[]) $VALUES.clone();
            }
        }

        public AwaitDown(AwaitTouchSlop awaitTouchSlop, boolean z) {
            this.awaitTouchSlop = awaitTouchSlop;
            this.consumedOnInitial = z;
        }

        public final AwaitTouchSlop getAwaitTouchSlop() {
            return this.awaitTouchSlop;
        }

        public final boolean getConsumedOnInitial() {
            return this.consumedOnInitial;
        }

        public final void setAwaitTouchSlop(AwaitTouchSlop awaitTouchSlop) {
            this.awaitTouchSlop = awaitTouchSlop;
        }

        public final void setConsumedOnInitial(boolean z) {
            this.consumedOnInitial = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AwaitGesturePickup extends DragDetectionState {
        private PointerInputChange initialDown = null;
        public long pointerId = Long.MAX_VALUE;
        private TouchSlopDetector touchSlopDetector = null;

        public final PointerInputChange getInitialDown() {
            return this.initialDown;
        }

        /* renamed from: getPointerId-J3iCeTQ, reason: not valid java name */
        public final long m261getPointerIdJ3iCeTQ() {
            return this.pointerId;
        }

        public final TouchSlopDetector getTouchSlopDetector() {
            return this.touchSlopDetector;
        }

        public final void setInitialDown(PointerInputChange pointerInputChange) {
            this.initialDown = pointerInputChange;
        }

        /* renamed from: setPointerId-0FcD4WY, reason: not valid java name */
        public final void m262setPointerId0FcD4WY(long j) {
            this.pointerId = j;
        }

        public final void setTouchSlopDetector(TouchSlopDetector touchSlopDetector) {
            this.touchSlopDetector = touchSlopDetector;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AwaitTouchSlop extends DragDetectionState {
        private PointerInputChange initialDown = null;
        public long pointerId = Long.MAX_VALUE;
        public boolean verifyConsumptionInFinalPass = false;

        public final PointerInputChange getInitialDown() {
            return this.initialDown;
        }

        /* renamed from: getPointerId-J3iCeTQ, reason: not valid java name */
        public final long m263getPointerIdJ3iCeTQ() {
            return this.pointerId;
        }

        public final boolean getVerifyConsumptionInFinalPass() {
            return this.verifyConsumptionInFinalPass;
        }

        public final void setInitialDown(PointerInputChange pointerInputChange) {
            this.initialDown = pointerInputChange;
        }

        /* renamed from: setPointerId-0FcD4WY, reason: not valid java name */
        public final void m264setPointerId0FcD4WY(long j) {
            this.pointerId = j;
        }

        public final void setVerifyConsumptionInFinalPass(boolean z) {
            this.verifyConsumptionInFinalPass = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dragging extends DragDetectionState {
        public long pointerId;

        /* renamed from: getPointerId-J3iCeTQ, reason: not valid java name */
        public final long m265getPointerIdJ3iCeTQ() {
            return this.pointerId;
        }

        /* renamed from: setPointerId-0FcD4WY, reason: not valid java name */
        public final void m266setPointerId0FcD4WY(long j) {
            this.pointerId = j;
        }
    }
}
