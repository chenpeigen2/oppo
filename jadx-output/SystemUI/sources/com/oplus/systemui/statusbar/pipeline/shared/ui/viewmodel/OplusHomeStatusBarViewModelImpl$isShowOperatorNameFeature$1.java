package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1 oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1 = new OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1(2, continuation);
        oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1.L$0 = obj;
        return oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$callback$1 oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$callback$1 = new OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$callback$1();
            oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            CustomizeFeatureOption.setFeatureChangeCallBack(oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$callback$1);
            producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(CustomizeFeatureOption.sIsShowOperatorName));
            OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$$ExternalSyntheticLambda0 oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$$ExternalSyntheticLambda0 = new OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$$ExternalSyntheticLambda0();
            oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$$ExternalSyntheticLambda0.f$0 = oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
