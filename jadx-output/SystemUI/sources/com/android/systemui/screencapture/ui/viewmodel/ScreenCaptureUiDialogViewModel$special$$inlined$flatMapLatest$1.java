package com.android.systemui.screencapture.ui.viewmodel;

import com.android.systemui.screencapture.domain.interactor.ScreenCaptureOverlayStateInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ScreenCaptureOverlayStateInteractor $overlayInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, ScreenCaptureOverlayStateInteractor screenCaptureOverlayStateInteractor) {
        super(3, continuation);
        this.$overlayInteractor$inlined = screenCaptureOverlayStateInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1 screenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1 = new ScreenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$overlayInteractor$inlined);
        screenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        screenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return screenCaptureUiDialogViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(false));
            } else {
                Flow flowIsVisible = this.$overlayInteractor$inlined.isVisible();
                ScreenCaptureUiDialogViewModel$cancelOnTouchOutside_delegate$lambda$1$$inlined$map$1 screenCaptureUiDialogViewModel$cancelOnTouchOutside_delegate$lambda$1$$inlined$map$1 = new ScreenCaptureUiDialogViewModel$cancelOnTouchOutside_delegate$lambda$1$$inlined$map$1();
                screenCaptureUiDialogViewModel$cancelOnTouchOutside_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowIsVisible;
                VarHandle.storeStoreFence();
                flowFlowOf = screenCaptureUiDialogViewModel$cancelOnTouchOutside_delegate$lambda$1$$inlined$map$1;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
