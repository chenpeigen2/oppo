package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.IIdentityCheckStateListener;
import com.android.systemui.biometrics.shared.model.WatchRangingState;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PromptSelectorInteractorImpl$watchRangingState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PromptSelectorInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptSelectorInteractorImpl$watchRangingState$1(PromptSelectorInteractorImpl promptSelectorInteractorImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = promptSelectorInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PromptSelectorInteractorImpl$watchRangingState$1 promptSelectorInteractorImpl$watchRangingState$1 = new PromptSelectorInteractorImpl$watchRangingState$1(this.this$0, continuation);
        promptSelectorInteractorImpl$watchRangingState$1.L$0 = obj;
        return promptSelectorInteractorImpl$watchRangingState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PromptSelectorInteractorImpl$watchRangingState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.this$0;
            final PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0 promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0 = new PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0();
            promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0.f$0 = promptSelectorInteractorImpl;
            promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0.f$1 = producerScope;
            VarHandle.storeStoreFence();
            IIdentityCheckStateListener iIdentityCheckStateListener = new IIdentityCheckStateListener.Stub() { // from class: com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$watchRangingState$1$identityCheckStateListener$1
                public void onWatchRangingStateChanged(int i2, int i3) {
                    promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i2), Integer.valueOf(i3));
                }
            };
            WatchRangingState watchRangingState = WatchRangingState.WATCH_RANGING_IDLE;
            promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0.invoke(Boxing.boxInt(0), Boxing.boxInt(-1));
            BiometricManager biometricManager = this.this$0.biometricManager;
            if (biometricManager != null) {
                biometricManager.registerIdentityCheckStateListener(iIdentityCheckStateListener);
            }
            PromptSelectorInteractorImpl promptSelectorInteractorImpl2 = this.this$0;
            PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1 promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1 = new PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1();
            promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1.f$0 = promptSelectorInteractorImpl2;
            promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1.f$1 = iIdentityCheckStateListener;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0);
            this.L$2 = SpillingKt.nullOutSpilledVariable(iIdentityCheckStateListener);
            this.label = 1;
            if (BuildScopeKt.awaitClose(promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
