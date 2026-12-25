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
/* loaded from: classes4.dex */
final class RowAppearanceCoordinator$bindBundleExpansionInvalidator$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ RowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1 $invalidator;
    int label;
    final /* synthetic */ RowAppearanceCoordinator this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$bindBundleExpansionInvalidator$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ RowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1 $invalidator;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ((Number) obj).intValue();
            this.$invalidator.invalidateList("bundle expansion setting changed");
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RowAppearanceCoordinator$bindBundleExpansionInvalidator$1(RowAppearanceCoordinator rowAppearanceCoordinator, RowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1 rowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = rowAppearanceCoordinator;
        this.$invalidator = rowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RowAppearanceCoordinator$bindBundleExpansionInvalidator$1(this.this$0, this.$invalidator, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RowAppearanceCoordinator$bindBundleExpansionInvalidator$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow shouldExpandBundles = this.this$0.notificationSettingsInteractor.getShouldExpandBundles();
            RowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1 rowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1 = this.$invalidator;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$invalidator = rowAppearanceCoordinator$bindBundleExpansionInvalidator$invalidator$1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (shouldExpandBundles.collect(anonymousClass1, this) == coroutine_suspended) {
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
