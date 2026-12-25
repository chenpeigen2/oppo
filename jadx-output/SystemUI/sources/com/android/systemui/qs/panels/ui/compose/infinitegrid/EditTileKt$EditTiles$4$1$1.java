package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTileKt$EditTiles$4$1$1 implements PointerInputEventHandler {
    public /* synthetic */ int $index;
    public /* synthetic */ MutableSelectionState $selectionState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$EditTiles$4$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public /* synthetic */ int $index;
        public /* synthetic */ MutableSelectionState $selectionState;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            long j = ((Offset) obj).packedValue;
            this.$selectionState.onTap(this.$index);
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        MutableSelectionState mutableSelectionState = this.$selectionState;
        int i = this.$index;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$selectionState = mutableSelectionState;
        anonymousClass1.$index = i;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, anonymousClass1, continuation, 7);
        return objDetectTapGestures$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
