package com.android.systemui.qs.footer.domain.interactor;

import com.android.systemui.security.data.model.SecurityModel;
import com.android.systemui.supervision.data.model.SupervisionModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class FooterActionsInteractorImpl$securityButtonConfig$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ CoroutineDispatcher $bgDispatcher;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ FooterActionsInteractorImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl$securityButtonConfig$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SecurityModel $security;
        final /* synthetic */ SupervisionModel $supervision;
        int label;
        final /* synthetic */ FooterActionsInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FooterActionsInteractorImpl footerActionsInteractorImpl, SecurityModel securityModel, SupervisionModel supervisionModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = footerActionsInteractorImpl;
            this.$security = securityModel;
            this.$supervision = supervisionModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$security, this.$supervision, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return this.this$0.qsSecurityFooterUtils.getButtonConfig(this.$security, this.$supervision);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterActionsInteractorImpl$securityButtonConfig$1(CoroutineDispatcher coroutineDispatcher, FooterActionsInteractorImpl footerActionsInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.$bgDispatcher = coroutineDispatcher;
        this.this$0 = footerActionsInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FooterActionsInteractorImpl$securityButtonConfig$1 footerActionsInteractorImpl$securityButtonConfig$1 = new FooterActionsInteractorImpl$securityButtonConfig$1(this.$bgDispatcher, this.this$0, (Continuation) obj3);
        footerActionsInteractorImpl$securityButtonConfig$1.L$0 = (SecurityModel) obj;
        footerActionsInteractorImpl$securityButtonConfig$1.L$1 = (SupervisionModel) obj2;
        return footerActionsInteractorImpl$securityButtonConfig$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SecurityModel securityModel = (SecurityModel) this.L$0;
        SupervisionModel supervisionModel = (SupervisionModel) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineDispatcher coroutineDispatcher = this.$bgDispatcher;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, securityModel, supervisionModel, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(securityModel);
        this.L$1 = SpillingKt.nullOutSpilledVariable(supervisionModel);
        this.label = 1;
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}
