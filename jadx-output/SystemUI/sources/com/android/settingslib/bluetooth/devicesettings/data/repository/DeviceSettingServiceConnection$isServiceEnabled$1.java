package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.os.DeadObjectException;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DeviceSettingServiceConnection$isServiceEnabled$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ DeviceSettingServiceConnection this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function4 {
        /* synthetic */ long J$0;
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            long jLongValue = ((Number) obj3).longValue();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(4, (Continuation) obj4);
            anonymousClass3.L$0 = (Throwable) obj2;
            anonymousClass3.J$0 = jLongValue;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((((Throwable) this.L$0) instanceof DeadObjectException) || this.J$0 < 2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
            anonymousClass4.L$0 = (FlowCollector) obj;
            anonymousClass4.L$1 = (Throwable) obj2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (!(th instanceof DeadObjectException)) {
                    throw th;
                }
                Log.e(DeviceSettingServiceConnection.TAG, "DeadObjectException happens when try to get service status.", th);
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                this.L$0 = null;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSettingServiceConnection$isServiceEnabled$1(DeviceSettingServiceConnection deviceSettingServiceConnection, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceSettingServiceConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceSettingServiceConnection$isServiceEnabled$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceSettingServiceConnection$isServiceEnabled$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r7 == r0) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r7)
            goto L83
        L14:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r2
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L2c
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection r7 = r6.this$0
            r6.label = r4
            java.lang.Object r7 = r7.getSettingsProviderServices(r5, r6)
            if (r7 != r0) goto L2c
            goto L82
        L2c:
            java.util.Map r7 = (java.util.Map) r7
            if (r7 == 0) goto L90
            java.util.Collection r7 = r7.values()
            if (r7 != 0) goto L37
            goto L90
        L37:
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L42
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r6
        L42:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.toList(r7)
            java.util.Collection r7 = (java.util.Collection) r7
            kotlinx.coroutines.flow.Flow[] r1 = new kotlinx.coroutines.flow.Flow[r5]
            java.lang.Object[] r7 = r7.toArray(r1)
            kotlinx.coroutines.flow.Flow[] r7 = (kotlinx.coroutines.flow.Flow[]) r7
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1 r1 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1
            r1.<init>(r5)
            r1.$flowArray$inlined = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1 r7 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsFromStatus$$inlined$filterIsInstance$1
            r7.<init>(r4)
            r7.$this_unsafeTransform$inlined = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$3 r1 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$3
            r4 = 4
            r1.<init>(r4, r2)
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.retryWhen(r7, r1)
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$4 r1 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$4
            r4 = 3
            r1.<init>(r4, r2)
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.m11148catch(r7, r1)
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r7, r6)
            if (r7 != r0) goto L83
        L82:
            return r0
        L83:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L8b
            boolean r5 = r7.booleanValue()
        L8b:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r6
        L90:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
