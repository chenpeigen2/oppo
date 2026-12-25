package com.oplus.systemui.qs.scenario.data.repository;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusQSPrivacyRepository$privacyElementList$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusQSPrivacyRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusQSPrivacyRepository$privacyElementList$2(OplusQSPrivacyRepository oplusQSPrivacyRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusQSPrivacyRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusQSPrivacyRepository$privacyElementList$2 oplusQSPrivacyRepository$privacyElementList$2 = new OplusQSPrivacyRepository$privacyElementList$2(this.this$0, continuation);
        oplusQSPrivacyRepository$privacyElementList$2.L$0 = obj;
        return oplusQSPrivacyRepository$privacyElementList$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusQSPrivacyRepository$privacyElementList$2) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return OplusQSPrivacyRepository.access$resolvePrivacyElementList(this.this$0, list);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
