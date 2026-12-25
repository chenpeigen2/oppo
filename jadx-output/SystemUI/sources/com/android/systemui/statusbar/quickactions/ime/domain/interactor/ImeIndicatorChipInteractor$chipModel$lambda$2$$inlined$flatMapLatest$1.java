package com.android.systemui.statusbar.quickactions.ime.domain.interactor;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.util.settings.SettingsProxyExt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ImeIndicatorChipInteractor$chipModel$lambda$2$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ImeIndicatorChipInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImeIndicatorChipInteractor$chipModel$lambda$2$$inlined$flatMapLatest$1(Continuation continuation, ImeIndicatorChipInteractor imeIndicatorChipInteractor) {
        super(3, continuation);
        this.this$0 = imeIndicatorChipInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ImeIndicatorChipInteractor$chipModel$lambda$2$$inlined$flatMapLatest$1 imeIndicatorChipInteractor$chipModel$lambda$2$$inlined$flatMapLatest$1 = new ImeIndicatorChipInteractor$chipModel$lambda$2$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        imeIndicatorChipInteractor$chipModel$lambda$2$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        imeIndicatorChipInteractor$chipModel$lambda$2$$inlined$flatMapLatest$1.L$1 = obj2;
        return imeIndicatorChipInteractor$chipModel$lambda$2$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserHandle userHandle = ((UserInfo) obj2).getUserHandle();
            Flow flowCombine = FlowKt.combine(FlowKt.mapLatest(FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.this$0.secureSettings, userHandle.getIdentifier(), "enabled_input_methods"), new ImeIndicatorChipInteractor$chipModel$2$1$hasMultipleEnabledImesOrSubtypes$1(2, null)), new ImeIndicatorChipInteractor$chipModel$2$1$hasMultipleEnabledImesOrSubtypes$2(this.this$0, userHandle, null)), this.this$0.inputMethodRepository.selectedInputMethodSubtype(userHandle), new ImeIndicatorChipInteractor$chipModel$2$1$1(3, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCombine, this) == coroutine_suspended) {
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
