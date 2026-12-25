package com.android.systemui.screencapture.sharescreen.ui.viewmodel;

import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureShareScreenViewModel$onShareClicked$1$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ RecentTaskViewModel $it;
    int label;
    final /* synthetic */ ScreenCaptureShareScreenViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureShareScreenViewModel$onShareClicked$1$1(ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel, RecentTaskViewModel recentTaskViewModel, Continuation continuation) {
        super(1, continuation);
        this.this$0 = screenCaptureShareScreenViewModel;
        this.$it = recentTaskViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ScreenCaptureShareScreenViewModel$onShareClicked$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ScreenCaptureShareScreenViewModel$onShareClicked$1$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ShareScreenUiInteractor shareScreenUiInteractor = this.this$0.shareScreenUiInteractor;
            int taskId = this.$it.getModel().getTaskId();
            this.label = 1;
            if (shareScreenUiInteractor.onAppSharingApproved(taskId, this) == coroutine_suspended) {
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
