package com.android.systemui.communal.ui.compose;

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
final class CommunalHubKt$WidgetContent$5$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ResizeableItemFrameViewModel $resizeableItemFrameViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalHubKt$WidgetContent$5$1$2$1(ResizeableItemFrameViewModel resizeableItemFrameViewModel, Continuation continuation) {
        super(2, continuation);
        this.$resizeableItemFrameViewModel = resizeableItemFrameViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalHubKt$WidgetContent$5$1$2$1(this.$resizeableItemFrameViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalHubKt$WidgetContent$5$1$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.$resizeableItemFrameViewModel;
        resizeableItemFrameViewModel.getClass();
        ResizeHandle resizeHandle = ResizeHandle.BOTTOM;
        if (resizeableItemFrameViewModel.canExpand(resizeHandle)) {
            resizeableItemFrameViewModel.expand(resizeHandle);
        } else {
            ResizeHandle resizeHandle2 = ResizeHandle.TOP;
            if (resizeableItemFrameViewModel.canExpand(resizeHandle2)) {
                resizeableItemFrameViewModel.expand(resizeHandle2);
            }
        }
        return Unit.INSTANCE;
    }
}
