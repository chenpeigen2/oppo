package com.android.systemui.communal.data.repository;

import android.content.SharedPreferences;
import com.android.systemui.util.kotlin.SharedPreferencesExt;
import java.lang.invoke.VarHandle;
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
/* loaded from: classes3.dex */
public final class ContextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ String $id$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ContextualSetupRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1(ContextualSetupRepositoryImpl contextualSetupRepositoryImpl, String str, Continuation continuation) {
        super(3, continuation);
        this.this$0 = contextualSetupRepositoryImpl;
        this.$id$inlined = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ContextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1 contextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1 = new ContextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1(this.this$0, this.$id$inlined, (Continuation) obj3);
        contextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        contextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1.L$1 = obj2;
        return contextualSetupRepositoryImpl$setupState$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedPreferencesExt sharedPreferencesExt = SharedPreferencesExt.INSTANCE;
            ContextualSetupRepositoryImpl contextualSetupRepositoryImpl = this.this$0;
            String str = this.$id$inlined;
            contextualSetupRepositoryImpl.getClass();
            Flow flowObserveString = sharedPreferencesExt.observeString((SharedPreferences) obj2, "state_" + str, "");
            ContextualSetupRepositoryImpl contextualSetupRepositoryImpl2 = this.this$0;
            ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1 contextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1 = new ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1();
            contextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowObserveString;
            contextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1.this$0 = contextualSetupRepositoryImpl2;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, contextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1, this) == coroutine_suspended) {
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
