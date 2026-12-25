package com.oplus.systemui.qs.detail.flashlight.binder;

import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class FlashlightDetailBinder$bindCardStructureCallback$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ OplusQSFlashlightDetailView $rootView;
    final /* synthetic */ FlashlightDetailViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightDetailBinder$bindCardStructureCallback$2(OplusQSFlashlightDetailView oplusQSFlashlightDetailView, FlashlightDetailViewModel flashlightDetailViewModel, Continuation continuation) {
        super(2, continuation);
        this.$rootView = oplusQSFlashlightDetailView;
        this.$viewModel = flashlightDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlashlightDetailBinder$bindCardStructureCallback$2 flashlightDetailBinder$bindCardStructureCallback$2 = new FlashlightDetailBinder$bindCardStructureCallback$2(this.$rootView, this.$viewModel, continuation);
        flashlightDetailBinder$bindCardStructureCallback$2.L$0 = obj;
        return flashlightDetailBinder$bindCardStructureCallback$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlashlightDetailBinder$bindCardStructureCallback$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.$rootView;
            FlashlightDetailViewModel flashlightDetailViewModel = this.$viewModel;
            FlashlightDetailBinder$bindCardStructureCallback$2$$ExternalSyntheticLambda0 flashlightDetailBinder$bindCardStructureCallback$2$$ExternalSyntheticLambda0 = new FlashlightDetailBinder$bindCardStructureCallback$2$$ExternalSyntheticLambda0();
            flashlightDetailBinder$bindCardStructureCallback$2$$ExternalSyntheticLambda0.f$0 = flashlightDetailViewModel;
            flashlightDetailBinder$bindCardStructureCallback$2$$ExternalSyntheticLambda0.f$1 = oplusQSFlashlightDetailView;
            VarHandle.storeStoreFence();
            oplusQSFlashlightDetailView.setOnSecondaryStructureRebuilt(flashlightDetailBinder$bindCardStructureCallback$2$$ExternalSyntheticLambda0);
            FlashlightDetailBinder.access$rebindCardAndResyncUi(FlashlightDetailBinder.INSTANCE, this.$viewModel, this.$rootView);
            OplusQSFlashlightDetailView oplusQSFlashlightDetailView2 = this.$rootView;
            FlashlightDetailBinder$collectLifecycleState$2$$ExternalSyntheticLambda0 flashlightDetailBinder$collectLifecycleState$2$$ExternalSyntheticLambda0 = new FlashlightDetailBinder$collectLifecycleState$2$$ExternalSyntheticLambda0(1);
            flashlightDetailBinder$collectLifecycleState$2$$ExternalSyntheticLambda0.f$0 = oplusQSFlashlightDetailView2;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, flashlightDetailBinder$collectLifecycleState$2$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
