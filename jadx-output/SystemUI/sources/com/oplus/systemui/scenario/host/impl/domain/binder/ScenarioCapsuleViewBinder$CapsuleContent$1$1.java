package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScenarioCapsuleViewBinder$CapsuleContent$1$1 implements PointerInputEventHandler {
    public /* synthetic */ HapticFeedback $haptic;
    public /* synthetic */ PrivacyScenarioCapsuleViewModel $viewModel;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        HapticFeedback hapticFeedback = this.$haptic;
        PrivacyScenarioCapsuleViewModel privacyScenarioCapsuleViewModel = this.$viewModel;
        ScenarioCapsuleViewBinder$CapsuleContent$1$1$$ExternalSyntheticLambda0 scenarioCapsuleViewBinder$CapsuleContent$1$1$$ExternalSyntheticLambda0 = new ScenarioCapsuleViewBinder$CapsuleContent$1$1$$ExternalSyntheticLambda0();
        scenarioCapsuleViewBinder$CapsuleContent$1$1$$ExternalSyntheticLambda0.f$0 = hapticFeedback;
        scenarioCapsuleViewBinder$CapsuleContent$1$1$$ExternalSyntheticLambda0.f$1 = privacyScenarioCapsuleViewModel;
        VarHandle.storeStoreFence();
        ScenarioCapsuleViewBinder$$ExternalSyntheticLambda16 scenarioCapsuleViewBinder$$ExternalSyntheticLambda16 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda16(2);
        scenarioCapsuleViewBinder$$ExternalSyntheticLambda16.f$0 = privacyScenarioCapsuleViewModel;
        VarHandle.storeStoreFence();
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, scenarioCapsuleViewBinder$CapsuleContent$1$1$$ExternalSyntheticLambda0, null, scenarioCapsuleViewBinder$$ExternalSyntheticLambda16, continuation, 5);
        return objDetectTapGestures$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }
}
