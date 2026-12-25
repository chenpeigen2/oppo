package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInteropFilter;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PointerInteropFilter$pointerInputFilter$1 extends PointerInputFilter {
    public PointerEvent lastEventDispatchedToInitialPass;
    public PointerInteropFilter.DispatchToViewState state;
    public /* synthetic */ PointerInteropFilter this$0;

    public final void dispatchToView(PointerEvent pointerEvent, boolean z) {
        final PointerInteropFilter pointerInteropFilter = this.this$0;
        List<PointerInputChange> changes = pointerEvent.getChanges();
        List<PointerInputChange> list = changes;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (changes.get(i).isConsumed()) {
                stopDispatching(pointerEvent);
                return;
            }
        }
        LayoutCoordinates layoutCoordinates$ui = getLayoutCoordinates$ui();
        if (layoutCoordinates$ui == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("layoutCoordinates not set");
            return;
        }
        PointerInteropUtils_androidKt.m3794toMotionEventScoped4ec7I(pointerEvent, layoutCoordinates$ui.mo3831localToRootMKHz9U(Offset.Companion.m2843getZeroF1C5BW0()), new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 0) {
                    this.this$0.state = ((Boolean) pointerInteropFilter.getOnTouchEvent().invoke(motionEvent)).booleanValue() ? PointerInteropFilter.DispatchToViewState.Dispatching : PointerInteropFilter.DispatchToViewState.NotDispatching;
                } else {
                    pointerInteropFilter.getOnTouchEvent().invoke(motionEvent);
                }
                return Unit.INSTANCE;
            }
        });
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            if (z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    changes.get(i2).consume();
                }
            }
            InternalPointerEvent internalPointerEvent$ui = pointerEvent.getInternalPointerEvent$ui();
            if (internalPointerEvent$ui != null) {
                internalPointerEvent$ui.setSuppressMovementConsumption(!pointerInteropFilter.getDisallowIntercept$ui());
            }
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public boolean getShareWithSiblings() {
        return true;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public final void onCancel() {
        final PointerInteropFilter pointerInteropFilter = this.this$0;
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            PointerInteropUtils_androidKt.emptyCancelMotionEventScope(SystemClock.uptimeMillis(), new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    pointerInteropFilter.getOnTouchEvent().invoke((MotionEvent) obj);
                    return Unit.INSTANCE;
                }
            });
            this.state = PointerInteropFilter.DispatchToViewState.Unknown;
            pointerInteropFilter.setDisallowIntercept$ui(false);
            this.lastEventDispatchedToInitialPass = null;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    /* renamed from: onPointerEvent-H0pRuoY */
    public final void mo3792onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        PointerInteropFilter pointerInteropFilter = this.this$0;
        List<PointerInputChange> changes = pointerEvent.getChanges();
        List<PointerInputChange> list = changes;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = changes.get(i);
            if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange) || PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                z = false;
                break;
            }
        }
        z = true;
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (changes.get(i2).isConsumed()) {
                z2 = false;
                break;
            }
        }
        z2 = true;
        if (pointerInteropFilter.getDisallowIntercept$ui()) {
            z3 = true;
        } else {
            int size3 = list.size();
            int i3 = 0;
            while (true) {
                if (i3 < size3) {
                    PointerInputChange pointerInputChange2 = changes.get(i3);
                    if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange2) || PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                        break;
                    } else {
                        i3++;
                    }
                } else if (z2) {
                    break;
                } else {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (this.state != PointerInteropFilter.DispatchToViewState.NotDispatching) {
            if (pointerEventPass == PointerEventPass.Initial && z3) {
                this.lastEventDispatchedToInitialPass = pointerEvent;
                dispatchToView(pointerEvent, !z || pointerInteropFilter.getDisallowIntercept$ui());
            }
            if (pointerEventPass == PointerEventPass.Main && z && pointerEvent == this.lastEventDispatchedToInitialPass && pointerInteropFilter.getDisallowIntercept$ui()) {
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    changes.get(i4).consume();
                }
            }
            if (pointerEventPass == PointerEventPass.Final && !z3 && pointerEvent != this.lastEventDispatchedToInitialPass) {
                dispatchToView(pointerEvent, true);
            }
        }
        if (pointerEventPass == PointerEventPass.Final) {
            int size5 = list.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    this.state = PointerInteropFilter.DispatchToViewState.Unknown;
                    pointerInteropFilter.setDisallowIntercept$ui(false);
                    this.lastEventDispatchedToInitialPass = null;
                    break;
                } else if (!PointerEventKt.changedToUpIgnoreConsumed(changes.get(i5))) {
                    break;
                } else {
                    i5++;
                }
            }
            if (pointerEvent == this.lastEventDispatchedToInitialPass && z) {
                int size6 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size6) {
                        break;
                    }
                    if (!changes.get(i6).isConsumed()) {
                        i6++;
                    } else if (!pointerInteropFilter.getDisallowIntercept$ui()) {
                        stopDispatching(pointerEvent);
                        return;
                    }
                }
                int size7 = list.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    changes.get(i7).consume();
                }
            }
        }
    }

    public final void stopDispatching(PointerEvent pointerEvent) {
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            LayoutCoordinates layoutCoordinates$ui = getLayoutCoordinates$ui();
            if (layoutCoordinates$ui == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("layoutCoordinates not set");
                return;
            } else {
                long jMo3831localToRootMKHz9U = layoutCoordinates$ui.mo3831localToRootMKHz9U(Offset.Companion.m2843getZeroF1C5BW0());
                final PointerInteropFilter pointerInteropFilter = this.this$0;
                PointerInteropUtils_androidKt.m3793toCancelMotionEventScoped4ec7I(pointerEvent, jMo3831localToRootMKHz9U, new Function1() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$stopDispatching$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        pointerInteropFilter.getOnTouchEvent().invoke((MotionEvent) obj);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        this.state = PointerInteropFilter.DispatchToViewState.NotDispatching;
    }
}
