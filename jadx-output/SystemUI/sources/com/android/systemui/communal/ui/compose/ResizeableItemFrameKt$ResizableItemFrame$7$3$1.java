package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ResizeableItemFrameKt$ResizableItemFrame$7$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $onResizeUpdated$delegate;
    final /* synthetic */ ResizeableItemFrameViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResizeableItemFrameKt$ResizableItemFrame$7$3$1(ResizeableItemFrameViewModel resizeableItemFrameViewModel, State state, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = resizeableItemFrameViewModel;
        this.$onResizeUpdated$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ResizeableItemFrameKt$ResizableItemFrame$7$3$1(this.$viewModel, this.$onResizeUpdated$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ResizeableItemFrameKt$ResizableItemFrame$7$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$viewModel;
            State state = this.$onResizeUpdated$delegate;
            ResizeableItemFrameKt$$ExternalSyntheticLambda4 resizeableItemFrameKt$$ExternalSyntheticLambda4 = new ResizeableItemFrameKt$$ExternalSyntheticLambda4(1);
            resizeableItemFrameKt$$ExternalSyntheticLambda4.f$0 = state;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (resizeableItemFrameViewModel.observeResize(resizeableItemFrameKt$$ExternalSyntheticLambda4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
