package com.android.systemui.statusbar.notification.collection.coordinator;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class BundleCoordinator$bindOnboardingAffordanceInvalidator$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 $invalidator;
    int label;
    final /* synthetic */ BundleCoordinator this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator$bindOnboardingAffordanceInvalidator$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ BundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 $invalidator;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$invalidator.invalidateList("bundle onboarding view changed");
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleCoordinator$bindOnboardingAffordanceInvalidator$1(BundleCoordinator bundleCoordinator, BundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bundleCoordinator;
        this.$invalidator = bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BundleCoordinator$bindOnboardingAffordanceInvalidator$1(this.this$0, this.$invalidator, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BundleCoordinator$bindOnboardingAffordanceInvalidator$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow view = this.this$0.onboardingAffordanceManager.getView();
            BundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 = this.$invalidator;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$invalidator = bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (view.collect(anonymousClass1, this) == coroutine_suspended) {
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
