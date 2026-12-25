package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectionControllerKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeDefaultSelectionModifier$1, reason: invalid class name */
    public final class AnonymousClass1 implements PointerInputEventHandler {
        public /* synthetic */ SelectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1 $longPressDragObserver;
        public /* synthetic */ SelectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1 $mouseSelectionObserver;

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            Object objAwaitSelectionGestures = SelectionGesturesKt.awaitSelectionGestures(pointerInputScope, this.$mouseSelectionObserver, this.$longPressDragObserver, continuation);
            return objAwaitSelectionGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitSelectionGestures : Unit.INSTANCE;
        }
    }

    public static final Modifier makeDefaultSelectionModifier(SelectionRegistrar selectionRegistrar, long j, Function0 function0) {
        SelectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1 selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1 = new SelectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1();
        selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1.$layoutCoordinates = function0;
        selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1.$this_makeDefaultSelectionModifier = selectionRegistrar;
        selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1.$selectableId = j;
        Offset.Companion companion = Offset.Companion;
        selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1.lastPosition = companion.m2843getZeroF1C5BW0();
        selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1.dragTotalDistance = companion.m2843getZeroF1C5BW0();
        selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1.selectionAdjustmentMode = SelectionAdjustment.Companion.getNone();
        VarHandle.storeStoreFence();
        SelectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1 selectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1 = new SelectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1();
        selectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1.$layoutCoordinates = function0;
        selectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1.$this_makeDefaultSelectionModifier = selectionRegistrar;
        selectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1.$selectableId = j;
        selectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1.lastPosition = companion.m2843getZeroF1C5BW0();
        VarHandle.storeStoreFence();
        Modifier.Companion companion2 = Modifier.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$mouseSelectionObserver = selectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1;
        anonymousClass1.$longPressDragObserver = selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1;
        VarHandle.storeStoreFence();
        return SuspendingPointerInputFilterKt.pointerInput(companion2, selectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1, selectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1, anonymousClass1);
    }
}
