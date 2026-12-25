package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.VelocityKt;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IndirectPointerInputDragCycleDetector {
    private DragDetectionState.AwaitDown _awaitDownState;
    private DragDetectionState.AwaitGesturePickup _awaitGesturePickupState;
    private DragDetectionState.AwaitTouchSlop _awaitTouchSlopState;
    private DragDetectionState.Dragging _draggingState;
    private DragDetectionState currentDragState;
    private final DragGestureNode node;
    public long nodeOffset;
    private final OffsetSmoother offsetSmoother;
    public long previousPositionOnScreen;
    private TouchSlopDetector touchSlopDetector;
    private final IndirectPointerInputEventSmoother touchSmooth;
    private VelocityTracker velocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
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
            private IndirectPointerInputChange initialDown = null;
            public long pointerId = Long.MAX_VALUE;
            private TouchSlopDetector touchSlopDetector = null;

            public final IndirectPointerInputChange getInitialDown() {
                return this.initialDown;
            }

            /* renamed from: getPointerId-J3iCeTQ, reason: not valid java name */
            public final long m295getPointerIdJ3iCeTQ() {
                return this.pointerId;
            }

            public final TouchSlopDetector getTouchSlopDetector() {
                return this.touchSlopDetector;
            }

            public final void setInitialDown(IndirectPointerInputChange indirectPointerInputChange) {
                this.initialDown = indirectPointerInputChange;
            }

            /* renamed from: setPointerId-0FcD4WY, reason: not valid java name */
            public final void m296setPointerId0FcD4WY(long j) {
                this.pointerId = j;
            }

            public final void setTouchSlopDetector(TouchSlopDetector touchSlopDetector) {
                this.touchSlopDetector = touchSlopDetector;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AwaitTouchSlop extends DragDetectionState {
            private IndirectPointerInputChange initialDown = null;
            public long pointerId = Long.MAX_VALUE;
            public boolean verifyConsumptionInFinalPass = false;

            public final IndirectPointerInputChange getInitialDown() {
                return this.initialDown;
            }

            /* renamed from: getPointerId-J3iCeTQ, reason: not valid java name */
            public final long m297getPointerIdJ3iCeTQ() {
                return this.pointerId;
            }

            public final boolean getVerifyConsumptionInFinalPass() {
                return this.verifyConsumptionInFinalPass;
            }

            public final void setInitialDown(IndirectPointerInputChange indirectPointerInputChange) {
                this.initialDown = indirectPointerInputChange;
            }

            /* renamed from: setPointerId-0FcD4WY, reason: not valid java name */
            public final void m298setPointerId0FcD4WY(long j) {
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
            public final long m299getPointerIdJ3iCeTQ() {
                return this.pointerId;
            }

            /* renamed from: setPointerId-0FcD4WY, reason: not valid java name */
            public final void m300setPointerId0FcD4WY(long j) {
                this.pointerId = j;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DragDetectionState.AwaitDown.AwaitTouchSlop.values().length];
            try {
                DragDetectionState.AwaitDown.AwaitTouchSlop awaitTouchSlop = DragDetectionState.AwaitDown.AwaitTouchSlop.Yes;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public IndirectPointerInputDragCycleDetector(DragGestureNode dragGestureNode) {
        this.node = dragGestureNode;
        Offset.Companion companion = Offset.Companion;
        this.previousPositionOnScreen = companion.m2842getUnspecifiedF1C5BW0();
        this.touchSmooth = new IndirectPointerInputEventSmoother();
        this.offsetSmoother = new OffsetSmoother();
        this.nodeOffset = companion.m2843getZeroF1C5BW0();
    }

    private final DragDetectionState.AwaitDown getAwaitDownState() {
        DragDetectionState.AwaitDown awaitDown = this._awaitDownState;
        if (awaitDown != null) {
            return awaitDown;
        }
        DragDetectionState.AwaitDown awaitDown2 = new DragDetectionState.AwaitDown(DragDetectionState.AwaitDown.AwaitTouchSlop.NotInitialized, false);
        this._awaitDownState = awaitDown2;
        return awaitDown2;
    }

    private final DragDetectionState.AwaitGesturePickup getAwaitGesturePickupState() {
        DragDetectionState.AwaitGesturePickup awaitGesturePickup = this._awaitGesturePickupState;
        if (awaitGesturePickup != null) {
            return awaitGesturePickup;
        }
        DragDetectionState.AwaitGesturePickup awaitGesturePickup2 = new DragDetectionState.AwaitGesturePickup();
        this._awaitGesturePickupState = awaitGesturePickup2;
        return awaitGesturePickup2;
    }

    private final DragDetectionState.AwaitTouchSlop getAwaitTouchSlopState() {
        DragDetectionState.AwaitTouchSlop awaitTouchSlop = this._awaitTouchSlopState;
        if (awaitTouchSlop != null) {
            return awaitTouchSlop;
        }
        DragDetectionState.AwaitTouchSlop awaitTouchSlop2 = new DragDetectionState.AwaitTouchSlop();
        this._awaitTouchSlopState = awaitTouchSlop2;
        return awaitTouchSlop2;
    }

    private final DragDetectionState.Dragging getDraggingState() {
        DragDetectionState.Dragging dragging = this._draggingState;
        if (dragging != null) {
            return dragging;
        }
        DragDetectionState.Dragging dragging2 = new DragDetectionState.Dragging();
        dragging2.pointerId = Long.MAX_VALUE;
        this._draggingState = dragging2;
        return dragging2;
    }

    /* renamed from: moveToAwaitTouchSlopState-aWI9W7U$default, reason: not valid java name */
    public static void m292moveToAwaitTouchSlopStateaWI9W7U$default(IndirectPointerInputDragCycleDetector indirectPointerInputDragCycleDetector, IndirectPointerInputChange indirectPointerInputChange, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = Offset.Companion.m2843getZeroF1C5BW0();
        }
        DragDetectionState.AwaitTouchSlop awaitTouchSlopState = indirectPointerInputDragCycleDetector.getAwaitTouchSlopState();
        awaitTouchSlopState.setInitialDown(indirectPointerInputChange);
        awaitTouchSlopState.m298setPointerId0FcD4WY(j);
        TouchSlopDetector touchSlopDetector = indirectPointerInputDragCycleDetector.touchSlopDetector;
        DragGestureNode dragGestureNode = indirectPointerInputDragCycleDetector.node;
        if (touchSlopDetector == null) {
            indirectPointerInputDragCycleDetector.touchSlopDetector = new TouchSlopDetector(dragGestureNode.getOrientationLock(), 2);
        } else {
            touchSlopDetector.setOrientation(dragGestureNode.getOrientationLock());
            TouchSlopDetector touchSlopDetector2 = indirectPointerInputDragCycleDetector.touchSlopDetector;
            if (touchSlopDetector2 != null) {
                touchSlopDetector2.totalPositionChange = j2;
            }
        }
        awaitTouchSlopState.setVerifyConsumptionInFinalPass(false);
        indirectPointerInputDragCycleDetector.currentDragState = awaitTouchSlopState;
    }

    public final DragGestureNode getNode() {
        return this.node;
    }

    public final void moveToAwaitDownState() {
        DragDetectionState.AwaitDown awaitDownState = getAwaitDownState();
        awaitDownState.setAwaitTouchSlop(DragDetectionState.AwaitDown.AwaitTouchSlop.NotInitialized);
        awaitDownState.setConsumedOnInitial(false);
        this.currentDragState = awaitDownState;
    }

    public final void processIndirectPointerInputEvent(IndirectPointerEvent indirectPointerEvent, PointerEventPass pointerEventPass) {
        IndirectPointerInputChange indirectPointerInputChange;
        IndirectPointerInputChange indirectPointerInputChange2;
        IndirectPointerInputChange indirectPointerInputChange3;
        if (this.currentDragState == null) {
            this.currentDragState = getAwaitDownState();
        }
        DragDetectionState dragDetectionState = this.currentDragState;
        if (dragDetectionState == null) {
            Path$$ExternalSyntheticBUOutline0.m("currentDragState should not be null");
            return;
        }
        int i = 0;
        boolean z = true;
        if (dragDetectionState instanceof DragDetectionState.AwaitDown) {
            DragDetectionState.AwaitDown awaitDown = (DragDetectionState.AwaitDown) dragDetectionState;
            AndroidIndirectPointerEvent androidIndirectPointerEvent = (AndroidIndirectPointerEvent) indirectPointerEvent;
            if (androidIndirectPointerEvent.getChanges().isEmpty()) {
                return;
            }
            List<IndirectPointerInputChange> changes = androidIndirectPointerEvent.getChanges();
            int size = changes.size();
            while (i < size) {
                if (!IndirectPointerInputDragCycleDetectorKt.changedToDownIgnoreConsumed(changes.get(i))) {
                    return;
                } else {
                    i++;
                }
            }
            IndirectPointerInputChange indirectPointerInputChange4 = (IndirectPointerInputChange) CollectionsKt___CollectionsKt.first((List) androidIndirectPointerEvent.getChanges());
            DragDetectionState.AwaitDown.AwaitTouchSlop awaitTouchSlop = WhenMappings.$EnumSwitchMapping$0[awaitDown.getAwaitTouchSlop().ordinal()] == 1 ? !this.node.startDragImmediately() ? DragDetectionState.AwaitDown.AwaitTouchSlop.Yes : DragDetectionState.AwaitDown.AwaitTouchSlop.No : awaitDown.getAwaitTouchSlop();
            awaitDown.setAwaitTouchSlop(awaitTouchSlop);
            if (pointerEventPass == PointerEventPass.Initial && awaitTouchSlop == DragDetectionState.AwaitDown.AwaitTouchSlop.No) {
                indirectPointerInputChange4.isConsumed = true;
                awaitDown.setConsumedOnInitial(true);
            }
            if (pointerEventPass == PointerEventPass.Main) {
                if (awaitTouchSlop == DragDetectionState.AwaitDown.AwaitTouchSlop.Yes) {
                    m292moveToAwaitTouchSlopStateaWI9W7U$default(this, indirectPointerInputChange4, indirectPointerInputChange4.m3396getIdJ3iCeTQ(), 0L, 12);
                    return;
                }
                if (awaitDown.getConsumedOnInitial()) {
                    IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxisM3387boximpl = IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent.mo3384getPrimaryDirectionalMotionAxisnZO2Niw());
                    Offset.Companion companion = Offset.Companion;
                    m294sendDragStart3f7A7Is(indirectPointerInputChange4, indirectPointerInputChange4, indirectPointerEventPrimaryDirectionalMotionAxisM3387boximpl, companion.m2843getZeroF1C5BW0());
                    m293sendDragEventEu1f8Dk(indirectPointerInputChange4, IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()), companion.m2843getZeroF1C5BW0());
                    long jM3396getIdJ3iCeTQ = indirectPointerInputChange4.m3396getIdJ3iCeTQ();
                    DragDetectionState.Dragging draggingState = getDraggingState();
                    draggingState.m300setPointerId0FcD4WY(jM3396getIdJ3iCeTQ);
                    this.currentDragState = draggingState;
                    return;
                }
                return;
            }
            return;
        }
        IndirectPointerInputChange indirectPointerInputChange5 = null;
        if (!(dragDetectionState instanceof DragDetectionState.AwaitTouchSlop)) {
            if (dragDetectionState instanceof DragDetectionState.AwaitGesturePickup) {
                DragDetectionState.AwaitGesturePickup awaitGesturePickup = (DragDetectionState.AwaitGesturePickup) dragDetectionState;
                if (pointerEventPass != PointerEventPass.Final) {
                    return;
                }
                AndroidIndirectPointerEvent androidIndirectPointerEvent2 = (AndroidIndirectPointerEvent) indirectPointerEvent;
                List<IndirectPointerInputChange> changes2 = androidIndirectPointerEvent2.getChanges();
                int size2 = changes2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    if (changes2.get(i2).isConsumed) {
                        z = false;
                        break;
                    }
                    i2++;
                }
                List<IndirectPointerInputChange> changes3 = androidIndirectPointerEvent2.getChanges();
                int size3 = changes3.size();
                while (true) {
                    if (i >= size3) {
                        break;
                    }
                    if (!changes3.get(i).getPressed()) {
                        i++;
                    } else if (!androidIndirectPointerEvent2.getChanges().isEmpty()) {
                        if (z) {
                            long jM303primaryAxisPosition_bfSUIo = IndirectPointerInputDragCycleDetectorKt.m303primaryAxisPosition_bfSUIo((IndirectPointerInputChange) CollectionsKt___CollectionsKt.first((List) androidIndirectPointerEvent2.getChanges()), this.node.getOrientationLock(), IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent2.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()));
                            IndirectPointerInputChange initialDown = awaitGesturePickup.getInitialDown();
                            initialDown.getClass();
                            long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(jM303primaryAxisPosition_bfSUIo, IndirectPointerInputDragCycleDetectorKt.m303primaryAxisPosition_bfSUIo(initialDown, this.node.getOrientationLock(), IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent2.mo3384getPrimaryDirectionalMotionAxisnZO2Niw())));
                            IndirectPointerInputChange initialDown2 = awaitGesturePickup.getInitialDown();
                            if (initialDown2 != null) {
                                m292moveToAwaitTouchSlopStateaWI9W7U$default(this, initialDown2, awaitGesturePickup.m295getPointerIdJ3iCeTQ(), jM2834minusMKHz9U, 8);
                                return;
                            } else {
                                Path$$ExternalSyntheticBUOutline0.m("AwaitGesturePickup.initialDown was not initialized.");
                                return;
                            }
                        }
                        return;
                    }
                }
                moveToAwaitDownState();
                return;
            }
            if (!(dragDetectionState instanceof DragDetectionState.Dragging)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            DragDetectionState.Dragging dragging = (DragDetectionState.Dragging) dragDetectionState;
            if (pointerEventPass != PointerEventPass.Main) {
                return;
            }
            long jM299getPointerIdJ3iCeTQ = dragging.m299getPointerIdJ3iCeTQ();
            AndroidIndirectPointerEvent androidIndirectPointerEvent3 = (AndroidIndirectPointerEvent) indirectPointerEvent;
            List<IndirectPointerInputChange> changes4 = androidIndirectPointerEvent3.getChanges();
            int size4 = changes4.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size4) {
                    indirectPointerInputChange = null;
                    break;
                }
                indirectPointerInputChange = changes4.get(i3);
                if (PointerId.m3765equalsimpl0(indirectPointerInputChange.m3396getIdJ3iCeTQ(), jM299getPointerIdJ3iCeTQ)) {
                    break;
                } else {
                    i3++;
                }
            }
            IndirectPointerInputChange indirectPointerInputChange6 = indirectPointerInputChange;
            if (indirectPointerInputChange6 == null) {
                return;
            }
            if (!IndirectPointerInputDragCycleDetectorKt.access$changedToUpIgnoreConsumed(indirectPointerInputChange6)) {
                boolean z2 = indirectPointerInputChange6.isConsumed;
                DragGestureNode dragGestureNode = this.node;
                if (z2) {
                    dragGestureNode.onDragEvent(DragEvent.DragCancelled.INSTANCE);
                    return;
                } else {
                    if (Offset.m2832getDistanceimpl(IndirectPointerInputDragCycleDetectorKt.m302positionChangeInternalwfG_k4k(indirectPointerInputChange6, dragGestureNode.getOrientationLock(), IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent3.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()), true)) == 0.0f) {
                        return;
                    }
                    m293sendDragEventEu1f8Dk(indirectPointerInputChange6, IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent3.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()), IndirectPointerInputDragCycleDetectorKt.m302positionChangeInternalwfG_k4k(indirectPointerInputChange6, this.node.getOrientationLock(), IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent3.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()), false));
                    indirectPointerInputChange6.isConsumed = true;
                    return;
                }
            }
            List<IndirectPointerInputChange> changes5 = androidIndirectPointerEvent3.getChanges();
            int size5 = changes5.size();
            while (true) {
                if (i >= size5) {
                    break;
                }
                IndirectPointerInputChange indirectPointerInputChange7 = changes5.get(i);
                if (indirectPointerInputChange7.getPressed()) {
                    indirectPointerInputChange5 = indirectPointerInputChange7;
                    break;
                }
                i++;
            }
            IndirectPointerInputChange indirectPointerInputChange8 = indirectPointerInputChange5;
            if (indirectPointerInputChange8 != null) {
                dragging.m300setPointerId0FcD4WY(indirectPointerInputChange8.m3396getIdJ3iCeTQ());
                return;
            }
            if (indirectPointerInputChange6.isConsumed || !IndirectPointerInputDragCycleDetectorKt.access$changedToUpIgnoreConsumed(indirectPointerInputChange6)) {
                this.node.onDragEvent(DragEvent.DragCancelled.INSTANCE);
            } else {
                IndirectPointerInputDragCycleDetectorKt.m301access$addIndirectPointerInputChangeQf4Zb88(requireVelocityTracker(), indirectPointerInputChange6, this.node.getOrientationLock(), IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent3.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()), this.touchSmooth, this.nodeOffset);
                float maximumFlingVelocity = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this.node, CompositionLocalsKt.getLocalViewConfiguration())).getMaximumFlingVelocity();
                long jM3811calculateVelocityAH228Gc = requireVelocityTracker().m3811calculateVelocityAH228Gc(VelocityKt.Velocity(maximumFlingVelocity, maximumFlingVelocity));
                requireVelocityTracker().resetTracking();
                this.node.onDragEvent(new DragEvent.DragStopped(DraggableKt.m291toValidVelocityTH1AsA0(jM3811calculateVelocityAH228Gc), true));
            }
            moveToAwaitDownState();
            return;
        }
        DragDetectionState.AwaitTouchSlop awaitTouchSlop2 = (DragDetectionState.AwaitTouchSlop) dragDetectionState;
        if (pointerEventPass == PointerEventPass.Initial) {
            return;
        }
        AndroidIndirectPointerEvent androidIndirectPointerEvent4 = (AndroidIndirectPointerEvent) indirectPointerEvent;
        List<IndirectPointerInputChange> changes6 = androidIndirectPointerEvent4.getChanges();
        int size6 = changes6.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size6) {
                indirectPointerInputChange2 = null;
                break;
            }
            indirectPointerInputChange2 = changes6.get(i4);
            if (PointerId.m3765equalsimpl0(indirectPointerInputChange2.m3396getIdJ3iCeTQ(), awaitTouchSlop2.m297getPointerIdJ3iCeTQ())) {
                break;
            } else {
                i4++;
            }
        }
        IndirectPointerInputChange indirectPointerInputChange9 = indirectPointerInputChange2;
        if (indirectPointerInputChange9 == null) {
            List<IndirectPointerInputChange> changes7 = androidIndirectPointerEvent4.getChanges();
            int size7 = changes7.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size7) {
                    indirectPointerInputChange3 = null;
                    break;
                }
                indirectPointerInputChange3 = changes7.get(i5);
                if (indirectPointerInputChange3.getPressed()) {
                    break;
                } else {
                    i5++;
                }
            }
            indirectPointerInputChange9 = indirectPointerInputChange3;
            if (indirectPointerInputChange9 == null) {
                moveToAwaitDownState();
                return;
            }
            awaitTouchSlop2.m298setPointerId0FcD4WY(indirectPointerInputChange9.m3396getIdJ3iCeTQ());
        }
        IndirectPointerInputChange indirectPointerInputChange10 = indirectPointerInputChange9;
        if (pointerEventPass == PointerEventPass.Main) {
            if (indirectPointerInputChange10.isConsumed) {
                IndirectPointerInputChange initialDown3 = awaitTouchSlop2.getInitialDown();
                if (initialDown3 == null) {
                    Path$$ExternalSyntheticBUOutline0.m("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long jM297getPointerIdJ3iCeTQ = awaitTouchSlop2.m297getPointerIdJ3iCeTQ();
                TouchSlopDetector touchSlopDetector = this.touchSlopDetector;
                if (touchSlopDetector == null) {
                    Path$$ExternalSyntheticBUOutline0.m("AwaitTouchSlop.touchSlopDetector was not initialized");
                    return;
                }
                DragDetectionState.AwaitGesturePickup awaitGesturePickupState = getAwaitGesturePickupState();
                awaitGesturePickupState.setInitialDown(initialDown3);
                awaitGesturePickupState.m296setPointerId0FcD4WY(jM297getPointerIdJ3iCeTQ);
                touchSlopDetector.totalPositionChange = Offset.Companion.m2843getZeroF1C5BW0();
                awaitGesturePickupState.setTouchSlopDetector(touchSlopDetector);
                this.currentDragState = awaitGesturePickupState;
            } else if (IndirectPointerInputDragCycleDetectorKt.access$changedToUpIgnoreConsumed(indirectPointerInputChange10)) {
                List<IndirectPointerInputChange> changes8 = androidIndirectPointerEvent4.getChanges();
                int size8 = changes8.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size8) {
                        break;
                    }
                    IndirectPointerInputChange indirectPointerInputChange11 = changes8.get(i6);
                    if (indirectPointerInputChange11.getPressed()) {
                        indirectPointerInputChange5 = indirectPointerInputChange11;
                        break;
                    }
                    i6++;
                }
                IndirectPointerInputChange indirectPointerInputChange12 = indirectPointerInputChange5;
                if (indirectPointerInputChange12 == null) {
                    moveToAwaitDownState();
                } else {
                    awaitTouchSlop2.m298setPointerId0FcD4WY(indirectPointerInputChange12.m3396getIdJ3iCeTQ());
                }
            } else {
                float fM284pointerSlopE8SPZFQ = DragGestureDetectorKt.m284pointerSlopE8SPZFQ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this.node, CompositionLocalsKt.getLocalViewConfiguration()), PointerType.Companion.m3801getTouchT8wyACA());
                TouchSlopDetector touchSlopDetector2 = this.touchSlopDetector;
                if (touchSlopDetector2 == null) {
                    Path$$ExternalSyntheticBUOutline0.m("Touch slop detector not initialized.");
                    return;
                }
                long jM330getPostSlopOffsetqto3Fdw = touchSlopDetector2.m330getPostSlopOffsetqto3Fdw(IndirectPointerInputDragCycleDetectorKt.m302positionChangeInternalwfG_k4k(indirectPointerInputChange10, this.node.getOrientationLock(), IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent4.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()), true), fM284pointerSlopE8SPZFQ, true);
                if ((9223372034707292159L & jM330getPostSlopOffsetqto3Fdw) != 9205357640488583168L) {
                    indirectPointerInputChange10.isConsumed = true;
                    IndirectPointerInputChange initialDown4 = awaitTouchSlop2.getInitialDown();
                    initialDown4.getClass();
                    m294sendDragStart3f7A7Is(initialDown4, indirectPointerInputChange10, IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent4.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()), jM330getPostSlopOffsetqto3Fdw);
                    m293sendDragEventEu1f8Dk(indirectPointerInputChange10, IndirectPointerEventPrimaryDirectionalMotionAxis.m3387boximpl(androidIndirectPointerEvent4.mo3384getPrimaryDirectionalMotionAxisnZO2Niw()), jM330getPostSlopOffsetqto3Fdw);
                    long jM3396getIdJ3iCeTQ2 = indirectPointerInputChange10.m3396getIdJ3iCeTQ();
                    DragDetectionState.Dragging draggingState2 = getDraggingState();
                    draggingState2.m300setPointerId0FcD4WY(jM3396getIdJ3iCeTQ2);
                    this.currentDragState = draggingState2;
                } else {
                    awaitTouchSlop2.setVerifyConsumptionInFinalPass(true);
                }
            }
        }
        if (pointerEventPass == PointerEventPass.Final && awaitTouchSlop2.getVerifyConsumptionInFinalPass()) {
            if (!indirectPointerInputChange10.isConsumed) {
                awaitTouchSlop2.setVerifyConsumptionInFinalPass(false);
                return;
            }
            IndirectPointerInputChange initialDown5 = awaitTouchSlop2.getInitialDown();
            if (initialDown5 == null) {
                Path$$ExternalSyntheticBUOutline0.m("AwaitTouchSlop.initialDown was not initialized");
                return;
            }
            long jM297getPointerIdJ3iCeTQ2 = awaitTouchSlop2.m297getPointerIdJ3iCeTQ();
            TouchSlopDetector touchSlopDetector3 = this.touchSlopDetector;
            if (touchSlopDetector3 == null) {
                Path$$ExternalSyntheticBUOutline0.m("AwaitTouchSlop.touchSlopDetector was not initialized");
                return;
            }
            DragDetectionState.AwaitGesturePickup awaitGesturePickupState2 = getAwaitGesturePickupState();
            awaitGesturePickupState2.setInitialDown(initialDown5);
            awaitGesturePickupState2.m296setPointerId0FcD4WY(jM297getPointerIdJ3iCeTQ2);
            touchSlopDetector3.totalPositionChange = Offset.Companion.m2843getZeroF1C5BW0();
            awaitGesturePickupState2.setTouchSlopDetector(touchSlopDetector3);
            this.currentDragState = awaitGesturePickupState2;
        }
    }

    public final VelocityTracker requireVelocityTracker() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            return velocityTracker;
        }
        Path$$ExternalSyntheticBUOutline0.m("Velocity Tracker not initialized.");
        return null;
    }

    public final void resetDragDetectionState() {
        moveToAwaitDownState();
        DragGestureNode dragGestureNode = this.node;
        if (dragGestureNode.isListeningForEvents) {
            dragGestureNode.onDragEvent(DragEvent.DragCancelled.INSTANCE);
        }
        this.velocityTracker = null;
        this.offsetSmoother.reset();
    }

    /* renamed from: sendDragEvent-Eu1f8Dk, reason: not valid java name */
    public final void m293sendDragEventEu1f8Dk(IndirectPointerInputChange indirectPointerInputChange, IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis, long j) {
        long jPositionOnScreen = LayoutCoordinatesKt.positionOnScreen(DelegatableNodeKt.requireLayoutCoordinates(this.node));
        if (!Offset.m2831equalsimpl0(this.previousPositionOnScreen, Offset.Companion.m2842getUnspecifiedF1C5BW0()) && !Offset.m2831equalsimpl0(jPositionOnScreen, this.previousPositionOnScreen)) {
            this.nodeOffset = Offset.m2835plusMKHz9U(this.nodeOffset, Offset.m2834minusMKHz9U(jPositionOnScreen, this.previousPositionOnScreen));
        }
        this.previousPositionOnScreen = jPositionOnScreen;
        Orientation orientationLock = this.node.getOrientationLock();
        orientationLock.getClass();
        if (Math.abs(DraggableKt.m290toFloat3MmeM6k(j, orientationLock)) > 2.0f) {
            IndirectPointerInputDragCycleDetectorKt.m301access$addIndirectPointerInputChangeQf4Zb88(requireVelocityTracker(), indirectPointerInputChange, this.node.getOrientationLock(), indirectPointerEventPrimaryDirectionalMotionAxis, this.touchSmooth, this.nodeOffset);
            this.node.onDragEvent(new DragEvent.DragDelta(this.offsetSmoother.m309smoothEventPositionMKHz9U(j), true));
        }
    }

    /* renamed from: sendDragStart-3f7A7Is, reason: not valid java name */
    public final void m294sendDragStart3f7A7Is(IndirectPointerInputChange indirectPointerInputChange, IndirectPointerInputChange indirectPointerInputChange2, IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis, long j) {
        if (this.velocityTracker == null) {
            this.velocityTracker = new VelocityTracker();
        }
        this.nodeOffset = Offset.Companion.m2843getZeroF1C5BW0();
        IndirectPointerInputDragCycleDetectorKt.m301access$addIndirectPointerInputChangeQf4Zb88(requireVelocityTracker(), indirectPointerInputChange, this.node.getOrientationLock(), indirectPointerEventPrimaryDirectionalMotionAxis, this.touchSmooth, this.nodeOffset);
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(IndirectPointerInputDragCycleDetectorKt.m303primaryAxisPosition_bfSUIo(indirectPointerInputChange2, this.node.getOrientationLock(), indirectPointerEventPrimaryDirectionalMotionAxis), j);
        if (((Boolean) this.node.getCanDrag().invoke(PointerType.m3796boximpl(PointerType.Companion.m3801getTouchT8wyACA()))).booleanValue()) {
            this.previousPositionOnScreen = LayoutCoordinatesKt.positionOnScreen(DelegatableNodeKt.requireLayoutCoordinates(this.node));
            this.node.onDragEvent(new DragEvent.DragStarted(jM2834minusMKHz9U));
        }
        this.offsetSmoother.reset();
    }
}
