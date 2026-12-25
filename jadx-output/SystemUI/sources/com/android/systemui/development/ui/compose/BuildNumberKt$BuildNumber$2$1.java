package com.android.systemui.development.ui.compose;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BuildNumberKt$BuildNumber$2$1 implements PointerInputEventHandler {
    public /* synthetic */ HapticFeedback $haptics;
    public /* synthetic */ BuildNumberViewModel $viewModel;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        HapticFeedback hapticFeedback = this.$haptics;
        BuildNumberViewModel buildNumberViewModel = this.$viewModel;
        BuildNumberKt$$ExternalSyntheticLambda0 buildNumberKt$$ExternalSyntheticLambda0 = new BuildNumberKt$$ExternalSyntheticLambda0(1);
        buildNumberKt$$ExternalSyntheticLambda0.f$0 = hapticFeedback;
        buildNumberKt$$ExternalSyntheticLambda0.f$1 = buildNumberViewModel;
        VarHandle.storeStoreFence();
        Object objDetectLongPressGesture = PointerInputScopeExtKt.detectLongPressGesture(pointerInputScope, PointerEventPass.Initial, buildNumberKt$$ExternalSyntheticLambda0, continuation);
        return objDetectLongPressGesture == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectLongPressGesture : Unit.INSTANCE;
    }
}
