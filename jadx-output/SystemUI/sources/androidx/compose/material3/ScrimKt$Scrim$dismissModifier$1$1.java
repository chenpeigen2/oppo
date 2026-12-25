package androidx.compose.material3;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScrimKt$Scrim$dismissModifier$1$1 implements PointerInputEventHandler {
    public /* synthetic */ Function0 $onClick;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Function0 function0 = this.$onClick;
        ScrimKt$Scrim$dismissModifier$1$1$$ExternalSyntheticLambda0 scrimKt$Scrim$dismissModifier$1$1$$ExternalSyntheticLambda0 = new ScrimKt$Scrim$dismissModifier$1$1$$ExternalSyntheticLambda0();
        scrimKt$Scrim$dismissModifier$1$1$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, scrimKt$Scrim$dismissModifier$1$1$$ExternalSyntheticLambda0, continuation, 7);
        return objDetectTapGestures$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
