package com.android.systemui.camera.data.repository;

import android.hardware.SensorPrivacyManager;
import android.os.UserHandle;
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
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CameraSensorPrivacyRepositoryKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.camera.data.repository.CameraSensorPrivacyRepositoryKt$isEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SensorPrivacyManager $this_isEnabled;
        final /* synthetic */ UserHandle $userHandle;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SensorPrivacyManager sensorPrivacyManager, UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$this_isEnabled = sensorPrivacyManager;
            this.$userHandle = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_isEnabled, this.$userHandle, continuation);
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
                CameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1 cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1 = new CameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1();
                cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                this.$this_isEnabled.addSensorPrivacyListener(2, this.$userHandle.getIdentifier(), cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1);
                SensorPrivacyManager sensorPrivacyManager = this.$this_isEnabled;
                CameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0 cameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0 = new CameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0();
                cameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0.f$0 = sensorPrivacyManager;
                cameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0.f$1 = cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, cameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.camera.data.repository.CameraSensorPrivacyRepositoryKt$isEnabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ SensorPrivacyManager $this_isEnabled;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SensorPrivacyManager sensorPrivacyManager, Continuation continuation) {
            super(2, continuation);
            this.$this_isEnabled = sensorPrivacyManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_isEnabled, continuation);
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
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$this_isEnabled.isSensorPrivacyEnabled(1, 2));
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

    public static final Flow isEnabled(SensorPrivacyManager sensorPrivacyManager, UserHandle userHandle) {
        return FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(sensorPrivacyManager, userHandle, null)), new AnonymousClass2(sensorPrivacyManager, null)));
    }
}
