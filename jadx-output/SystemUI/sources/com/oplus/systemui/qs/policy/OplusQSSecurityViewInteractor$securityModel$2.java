package com.oplus.systemui.qs.policy;

import com.android.systemui.security.SecurityReposityExKt;
import com.android.systemui.security.data.model.SecurityModel;
import com.android.systemui.statusbar.policy.SecurityController;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusQSSecurityViewInteractor$securityModel$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusQSSecurityViewInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusQSSecurityViewInteractor$securityModel$2(OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusQSSecurityViewInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusQSSecurityViewInteractor$securityModel$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((OplusQSSecurityViewInteractor$securityModel$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SecurityModel.Companion companion = SecurityModel.Companion;
            SecurityController securityController = this.this$0.securityController;
            CoroutineDispatcher coroutineDispatcher = this.this$0.bgDispatcher;
            this.label = 1;
            obj = companion.create(securityController, coroutineDispatcher, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        SecurityModel securityModel = (SecurityModel) obj;
        boolean zIsSecurityDisclosureVisible = SecurityReposityExKt.isSecurityDisclosureVisible(securityModel, this.this$0.context, this.this$0.userTracker);
        OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor = this.this$0;
        boolean z = oplusQSSecurityViewInteractor.lastPublishedShowSecurity;
        oplusQSSecurityViewInteractor.lastPublishedShowSecurity = zIsSecurityDisclosureVisible;
        if (z && !zIsSecurityDisclosureVisible) {
            OplusQSSecurityViewInteractor.access$dismissDialog(oplusQSSecurityViewInteractor);
        }
        if (z != zIsSecurityDisclosureVisible) {
            QsStatisticUtil.vpnEnable = zIsSecurityDisclosureVisible;
        }
        return securityModel;
    }
}
