package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.PromptInfo;
import com.android.systemui.biometrics.domain.model.BiometricOperationInfo;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.BiometricUserInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptSelectorInteractorImpl$special$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ PromptSelectorInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptSelectorInteractorImpl$special$$inlined$combine$1$3(PromptSelectorInteractorImpl promptSelectorInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = promptSelectorInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptSelectorInteractorImpl$special$$inlined$combine$1$3 promptSelectorInteractorImpl$special$$inlined$combine$1$3 = new PromptSelectorInteractorImpl$special$$inlined$combine$1$3(this.this$0, (Continuation) obj3);
        promptSelectorInteractorImpl$special$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        promptSelectorInteractorImpl$special$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return promptSelectorInteractorImpl$special$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        BiometricPromptRequest.Biometric biometric = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            BiometricModalities biometricModalities = (BiometricModalities) objArr[5];
            String str = (String) obj6;
            Integer num = (Integer) obj4;
            Long l = (Long) obj3;
            PromptInfo promptInfo = (PromptInfo) obj2;
            if (promptInfo != null && num != null && l != null && str != null) {
                biometric = new BiometricPromptRequest.Biometric(promptInfo, new BiometricUserInfo(num.intValue(), ((CredentialInteractorImpl) this.this$0.credentialInteractor).getCredentialOwnerOrSelfId(num.intValue()), 4, 0), new BiometricOperationInfo(l.longValue()), biometricModalities, str);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(biometric, this) == coroutine_suspended) {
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
