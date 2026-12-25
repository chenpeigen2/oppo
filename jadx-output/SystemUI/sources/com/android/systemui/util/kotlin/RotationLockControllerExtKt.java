package com.android.systemui.util.kotlin;

import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.statusbar.policy.RotationLockControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class RotationLockControllerExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.RotationLockControllerExtKt$isRotationLockEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ RotationLockController $this_isRotationLockEnabled;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RotationLockController rotationLockController, Continuation continuation) {
            super(2, continuation);
            this.$this_isRotationLockEnabled = rotationLockController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_isRotationLockEnabled, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RotationLockControllerExtKt$isRotationLockEnabled$1$rotationLockCallback$1 rotationLockControllerExtKt$isRotationLockEnabled$1$rotationLockCallback$1 = new RotationLockControllerExtKt$isRotationLockEnabled$1$rotationLockCallback$1();
                rotationLockControllerExtKt$isRotationLockEnabled$1$rotationLockCallback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ((RotationLockControllerImpl) this.$this_isRotationLockEnabled).addCallback(rotationLockControllerExtKt$isRotationLockEnabled$1$rotationLockCallback$1);
                RotationLockController rotationLockController = this.$this_isRotationLockEnabled;
                RotationLockControllerExtKt$isRotationLockEnabled$1$$ExternalSyntheticLambda0 rotationLockControllerExtKt$isRotationLockEnabled$1$$ExternalSyntheticLambda0 = new RotationLockControllerExtKt$isRotationLockEnabled$1$$ExternalSyntheticLambda0();
                rotationLockControllerExtKt$isRotationLockEnabled$1$$ExternalSyntheticLambda0.f$0 = rotationLockController;
                rotationLockControllerExtKt$isRotationLockEnabled$1$$ExternalSyntheticLambda0.f$1 = rotationLockControllerExtKt$isRotationLockEnabled$1$rotationLockCallback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(rotationLockControllerExtKt$isRotationLockEnabled$1$rotationLockCallback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, rotationLockControllerExtKt$isRotationLockEnabled$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.RotationLockControllerExtKt$isRotationLockEnabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ RotationLockController $this_isRotationLockEnabled;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RotationLockController rotationLockController, Continuation continuation) {
            super(2, continuation);
            this.$this_isRotationLockEnabled = rotationLockController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_isRotationLockEnabled, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(((RotationPolicyWrapperImpl) ((RotationLockControllerImpl) this.$this_isRotationLockEnabled).mRotationPolicy).isRotationLocked());
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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

    public static final Flow isRotationLockEnabled(RotationLockController rotationLockController) {
        return kotlinx.coroutines.flow.FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(rotationLockController, null)), new AnonymousClass2(rotationLockController, null));
    }
}
