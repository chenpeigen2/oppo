package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import com.android.systemui.communal.ui.viewmodel.ResizeHandle;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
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
final class ResizeableItemFrameKt$ResizableItemFrame$4$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $isDragging$delegate;
    final /* synthetic */ ResizeableItemFrameViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResizeableItemFrameKt$ResizableItemFrame$4$1(ResizeableItemFrameViewModel resizeableItemFrameViewModel, State state, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = resizeableItemFrameViewModel;
        this.$isDragging$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ResizeableItemFrameKt$ResizableItemFrame$4$1(this.$viewModel, this.$isDragging$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ResizeableItemFrameKt$ResizableItemFrame$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResizeHandle resizeHandle;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        State state = this.$isDragging$delegate;
        int i = ResizeableItemFrameKt.$r8$clinit;
        if (((Boolean) state.getValue()).booleanValue() && (resizeHandle = (ResizeHandle) this.$viewModel.getVisibleAccessibilityResizeHandle().getValue()) != null) {
            this.$viewModel.toggleAccessibilityResizeHandle(resizeHandle);
        }
        return Unit.INSTANCE;
    }
}
