package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.data.repository.SetupState;
import com.android.systemui.communal.domain.definition.ContextualSetupDefinition;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ContextualSetupInteractor$launchRequest$1$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ContextualSetupDefinition $definition;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualSetupInteractor$launchRequest$1$1(ContextualSetupDefinition contextualSetupDefinition, Continuation continuation) {
        super(3, continuation);
        this.$definition = contextualSetupDefinition;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ContextualSetupInteractor$launchRequest$1$1 contextualSetupInteractor$launchRequest$1$1 = new ContextualSetupInteractor$launchRequest$1$1(this.$definition, (Continuation) obj3);
        contextualSetupInteractor$launchRequest$1$1.L$0 = (SetupState) obj;
        contextualSetupInteractor$launchRequest$1$1.Z$0 = zBooleanValue;
        return contextualSetupInteractor$launchRequest$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SetupState setupState = (SetupState) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if ((setupState instanceof SetupState.NotStarted) && z && this.$definition.getTarget() != null) {
            return this.$definition;
        }
        return null;
    }
}
