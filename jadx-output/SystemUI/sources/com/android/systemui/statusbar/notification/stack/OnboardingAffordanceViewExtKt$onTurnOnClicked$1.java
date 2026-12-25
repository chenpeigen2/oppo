package com.android.systemui.statusbar.notification.stack;

import android.view.View;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class OnboardingAffordanceViewExtKt$onTurnOnClicked$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ OnboardingAffordanceView $this_onTurnOnClicked;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.OnboardingAffordanceViewExtKt$onTurnOnClicked$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
                    break;
                default:
                    this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingAffordanceViewExtKt$onTurnOnClicked$1(OnboardingAffordanceView onboardingAffordanceView, Continuation continuation) {
        super(2, continuation);
        this.$this_onTurnOnClicked = onboardingAffordanceView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OnboardingAffordanceViewExtKt$onTurnOnClicked$1 onboardingAffordanceViewExtKt$onTurnOnClicked$1 = new OnboardingAffordanceViewExtKt$onTurnOnClicked$1(this.$this_onTurnOnClicked, continuation);
        onboardingAffordanceViewExtKt$onTurnOnClicked$1.L$0 = obj;
        return onboardingAffordanceViewExtKt$onTurnOnClicked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingAffordanceViewExtKt$onTurnOnClicked$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OnboardingAffordanceView onboardingAffordanceView = this.$this_onTurnOnClicked;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            onboardingAffordanceView.setOnTurnOnClickListener(anonymousClass1);
            OnboardingAffordanceView onboardingAffordanceView2 = this.$this_onTurnOnClicked;
            OnboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0 onboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0 = new OnboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0(0);
            onboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0.f$0 = onboardingAffordanceView2;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.label = 1;
            if (BuildScopeKt.awaitClose(onboardingAffordanceViewExtKt$onTurnOnClicked$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
