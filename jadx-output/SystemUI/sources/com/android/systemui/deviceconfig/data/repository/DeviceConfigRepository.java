package com.android.systemui.deviceconfig.data.repository;

import android.provider.DeviceConfig;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceConfigRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final Executor backgroundExecutor;
    private final DeviceConfigProxy dataSource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceconfig.data.repository.DeviceConfigRepository$property$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $default;
        final /* synthetic */ String $name;
        final /* synthetic */ String $namespace;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$namespace = str;
            this.$name = str2;
            this.$default = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DeviceConfigRepository.this.new AnonymousClass1(this.$namespace, this.$name, this.$default, continuation);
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
                String str = this.$name;
                boolean z = this.$default;
                DeviceConfigRepository$property$1$$ExternalSyntheticLambda0 deviceConfigRepository$property$1$$ExternalSyntheticLambda0 = new DeviceConfigRepository$property$1$$ExternalSyntheticLambda0();
                deviceConfigRepository$property$1$$ExternalSyntheticLambda0.f$0 = str;
                deviceConfigRepository$property$1$$ExternalSyntheticLambda0.f$1 = producerScope;
                deviceConfigRepository$property$1$$ExternalSyntheticLambda0.f$2 = z;
                VarHandle.storeStoreFence();
                DeviceConfigProxy deviceConfigProxy = DeviceConfigRepository.this.dataSource;
                String str2 = this.$namespace;
                Executor executor = DeviceConfigRepository.this.backgroundExecutor;
                DeviceConfigRepository$sam$android_provider_DeviceConfig_OnPropertiesChangedListener$0 deviceConfigRepository$sam$android_provider_DeviceConfig_OnPropertiesChangedListener$0 = new DeviceConfigRepository$sam$android_provider_DeviceConfig_OnPropertiesChangedListener$0(deviceConfigRepository$property$1$$ExternalSyntheticLambda0);
                deviceConfigProxy.getClass();
                DeviceConfig.addOnPropertiesChangedListener(str2, executor, deviceConfigRepository$sam$android_provider_DeviceConfig_OnPropertiesChangedListener$0);
                DeviceConfigProxy deviceConfigProxy2 = DeviceConfigRepository.this.dataSource;
                String str3 = this.$namespace;
                String str4 = this.$name;
                boolean z2 = this.$default;
                deviceConfigProxy2.getClass();
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(DeviceConfig.getBoolean(str3, str4, z2)));
                DeviceConfigRepository deviceConfigRepository = DeviceConfigRepository.this;
                DeviceConfigRepository$property$1$$ExternalSyntheticLambda1 deviceConfigRepository$property$1$$ExternalSyntheticLambda1 = new DeviceConfigRepository$property$1$$ExternalSyntheticLambda1();
                deviceConfigRepository$property$1$$ExternalSyntheticLambda1.f$0 = deviceConfigRepository;
                deviceConfigRepository$property$1$$ExternalSyntheticLambda1.f$1 = deviceConfigRepository$property$1$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deviceConfigRepository$property$1$$ExternalSyntheticLambda0);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, deviceConfigRepository$property$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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

    public DeviceConfigRepository(Executor executor, CoroutineDispatcher coroutineDispatcher, DeviceConfigProxy deviceConfigProxy) {
        this.backgroundExecutor = executor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.dataSource = deviceConfigProxy;
    }

    public final Flow property(String str, String str2, boolean z) {
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(str, str2, z, null)), this.backgroundDispatcher);
    }
}
