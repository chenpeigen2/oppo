package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DeviceSettingServiceConnection$getService$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Intent $intent;
    final /* synthetic */ Function1 $transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceSettingServiceConnection this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getService$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProducerScope $$this$callbackFlow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.$$this$callbackFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$$this$callbackFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = this.$$this$callbackFlow;
                ServiceConnectionStatus.Failed failed = ServiceConnectionStatus.Failed.INSTANCE;
                this.label = 1;
                if (producerScope.send(failed, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSettingServiceConnection$getService$1(Intent intent, DeviceSettingServiceConnection deviceSettingServiceConnection, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$intent = intent;
        this.this$0 = deviceSettingServiceConnection;
        this.$transform = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceSettingServiceConnection$getService$1 deviceSettingServiceConnection$getService$1 = new DeviceSettingServiceConnection$getService$1(this.$intent, this.this$0, this.$transform, continuation);
        deviceSettingServiceConnection$getService$1.L$0 = obj;
        return deviceSettingServiceConnection$getService$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceSettingServiceConnection$getService$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Intent intent = this.$intent;
            Function1 function1 = this.$transform;
            DeviceSettingServiceConnection$getService$1$serviceConnection$1 deviceSettingServiceConnection$getService$1$serviceConnection$1 = new DeviceSettingServiceConnection$getService$1$serviceConnection$1();
            deviceSettingServiceConnection$getService$1$serviceConnection$1.$intent = intent;
            deviceSettingServiceConnection$getService$1$serviceConnection$1.$$this$callbackFlow = producerScope;
            deviceSettingServiceConnection$getService$1$serviceConnection$1.$transform = function1;
            VarHandle.storeStoreFence();
            Log.i(DeviceSettingServiceConnection.TAG, "Try to bind service for " + intent);
            Context context = this.this$0.context;
            Intent intent2 = this.$intent;
            DeviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda0 deviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda0 = new DeviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda0();
            deviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            if (!context.bindService(intent2, 1, deviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda0, deviceSettingServiceConnection$getService$1$serviceConnection$1)) {
                Log.w(DeviceSettingServiceConnection.TAG, "Fail to bind service " + this.$intent);
                BuildersKt.launch$default(producerScope, null, null, new AnonymousClass2(producerScope, null), 3);
            }
            DeviceSettingServiceConnection deviceSettingServiceConnection = this.this$0;
            DeviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda1 deviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda1 = new DeviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda1();
            deviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda1.f$0 = deviceSettingServiceConnection;
            deviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda1.f$1 = deviceSettingServiceConnection$getService$1$serviceConnection$1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceSettingServiceConnection$getService$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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
