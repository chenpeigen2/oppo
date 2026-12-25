package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResizeableItemFrameKt$accessibilityResizeClickable$1$1 implements PointerInputEventHandler {
    public /* synthetic */ Function0 $onClick;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Function0 function0 = this.$onClick;
        ResizeableItemFrameKt$$ExternalSyntheticLambda6 resizeableItemFrameKt$$ExternalSyntheticLambda6 = new ResizeableItemFrameKt$$ExternalSyntheticLambda6(1);
        resizeableItemFrameKt$$ExternalSyntheticLambda6.f$0 = function0;
        VarHandle.storeStoreFence();
        Object objObserveTaps$default = PointerInputScopeExtKt.observeTaps$default(pointerInputScope, resizeableItemFrameKt$$ExternalSyntheticLambda6, continuation, 1);
        return objObserveTaps$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objObserveTaps$default : Unit.INSTANCE;
    }
}
