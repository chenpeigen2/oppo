package com.android.systemui.biometrics.ui.viewmodel;

import android.R;
import android.hardware.biometrics.FallbackOption;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.NegativeButtonState;
import com.android.systemui.biometrics.ui.PositiveButtonState;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptViewModel$special$$inlined$combine$3$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ PromptViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptViewModel$special$$inlined$combine$3$3(PromptViewModel promptViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = promptViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptViewModel$special$$inlined$combine$3$3 promptViewModel$special$$inlined$combine$3$3 = new PromptViewModel$special$$inlined$combine$3$3(this.this$0, (Continuation) obj3);
        promptViewModel$special$$inlined$combine$3$3.L$0 = (FlowCollector) obj;
        promptViewModel$special$$inlined$combine$3$3.L$1 = (Object[]) obj2;
        return promptViewModel$special$$inlined$combine$3$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object cancel;
        List<FallbackOption> fallbackOptions;
        List<FallbackOption> fallbackOptions2;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            Object obj7 = objArr[5];
            PositiveButtonState positiveButtonState = (PositiveButtonState) objArr[6];
            PromptKind promptKind = (PromptKind) obj7;
            BiometricPromptRequest.Biometric biometric = (BiometricPromptRequest.Biometric) obj6;
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
            PromptAuthState promptAuthState = (PromptAuthState) obj3;
            PromptSize promptSize = (PromptSize) obj2;
            boolean z = ((!zBooleanValue2 || !zBooleanValue) ? zBooleanValue2 ? 1 : 0 : 2) + ((biometric == null || (fallbackOptions2 = biometric.getFallbackOptions()) == null) ? 0 : fallbackOptions2.size()) >= 2;
            if (PromptSizeKt.isSmall(promptSize)) {
                cancel = NegativeButtonState.Gone.INSTANCE;
            } else if (promptAuthState.isAuthenticated) {
                cancel = Intrinsics.areEqual(positiveButtonState, PositiveButtonState.Confirm.INSTANCE) ? new NegativeButtonState.Cancel(this.this$0.getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getString(R.string.cancel)) : NegativeButtonState.Gone.INSTANCE;
            } else {
                if ((biometric != null ? biometric.getNegativeButtonText() : null) != null && !StringsKt__StringsKt.isBlank(biometric.getNegativeButtonText())) {
                    cancel = new NegativeButtonState.SetNegative(biometric.getNegativeButtonText());
                } else if (z) {
                    cancel = new NegativeButtonState.FallbackOptions(this.this$0.getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getString(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptViewModel().getFallbackText()));
                } else if (zBooleanValue2) {
                    cancel = new NegativeButtonState.UseCredential(PromptViewModelKt.getCredentialString(this.this$0.getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), promptKind));
                } else {
                    if (((biometric == null || (fallbackOptions = biometric.getFallbackOptions()) == null) ? 0 : fallbackOptions.size()) == 1) {
                        biometric.getClass();
                        cancel = new NegativeButtonState.SingleFallback(biometric.getFallbackOptions().get(0).getText().toString());
                    } else {
                        cancel = new NegativeButtonState.Cancel(this.this$0.getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getString(R.string.cancel));
                    }
                }
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(cancel, this) == coroutine_suspended) {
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
