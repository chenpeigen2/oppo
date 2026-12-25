package com.android.systemui.bouncer.ui.composable;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerContentKt$BouncerContentLayout$3$1 implements PointerInputEventHandler {
    public /* synthetic */ BouncerOverlayContentViewModel $viewModel;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.$viewModel;
        BouncerContentKt$$ExternalSyntheticLambda2 bouncerContentKt$$ExternalSyntheticLambda2 = new BouncerContentKt$$ExternalSyntheticLambda2(2);
        bouncerContentKt$$ExternalSyntheticLambda2.f$0 = bouncerOverlayContentViewModel;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, bouncerContentKt$$ExternalSyntheticLambda2, continuation, 7);
        return objDetectTapGestures$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
