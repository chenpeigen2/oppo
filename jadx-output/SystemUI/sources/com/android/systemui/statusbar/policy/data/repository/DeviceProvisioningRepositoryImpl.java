package com.android.systemui.statusbar.policy.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepository;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceProvisioningRepositoryImpl implements DeviceProvisioningRepository, CoreStartable {
    public static final Companion Companion = new Companion();
    public static final String PREF_DEVICE_PROVISIONED_TIMESTAMP = "device_provisioned_timestamp";
    private static final String TAG = "DeviceProvisioningRepositoryImpl";
    private final CoroutineScope bgCoroutineScope;
    private final DeviceProvisionedController deviceProvisionedController;
    private final Flow isDeviceProvisioned;
    public final SharedPreferences prefs;
    private DeviceProvisioningRepository.ProvisionedTimestamp provisionedTimestamp = DeviceProvisioningRepository.ProvisionedTimestamp.Unknown.INSTANCE;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getPREF_DEVICE_PROVISIONED_TIMESTAMP$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DeviceProvisioningRepositoryImpl.this.new AnonymousClass1(continuation);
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
                DeviceProvisioningRepositoryImpl deviceProvisioningRepositoryImpl = DeviceProvisioningRepositoryImpl.this;
                DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1 deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1 = new DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1();
                deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1.this$0 = deviceProvisioningRepositoryImpl;
                VarHandle.storeStoreFence();
                DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisioningRepositoryImpl.deviceProvisionedController;
                deviceProvisionedControllerImpl.getClass();
                deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1);
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(DeviceProvisioningRepositoryImpl.this.m6858isDeviceProvisioned()), DeviceProvisioningRepositoryImpl.TAG, "updated state");
                DeviceProvisioningRepositoryImpl deviceProvisioningRepositoryImpl2 = DeviceProvisioningRepositoryImpl.this;
                DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0 deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0 = new DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0();
                deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0.f$0 = deviceProvisioningRepositoryImpl2;
                deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0.f$1 = deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl$start$1, reason: invalid class name and case insensitive filesystem */
    final class C16681 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C05701 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05701 c05701 = new C05701(2, continuation);
                c05701.L$0 = obj;
                return c05701;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05701) create((WithPrev) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                WithPrev withPrev = (WithPrev) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(!((Boolean) withPrev.previousValue).booleanValue() && ((Boolean) withPrev.newValue).booleanValue());
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        public C16681(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceProvisioningRepositoryImpl.this.new C16681(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16681) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowPairwise = FlowKt.pairwise(DeviceProvisioningRepositoryImpl.this.isDeviceProvisioned());
                C05701 c05701 = new C05701(2, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.FlowKt.firstOrNull(flowPairwise, c05701, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            DeviceProvisioningRepositoryImpl.this.systemClock.getClass();
            Instant instantOfEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
            DeviceProvisioningRepositoryImpl.this.prefs.edit().putLong(DeviceProvisioningRepositoryImpl.PREF_DEVICE_PROVISIONED_TIMESTAMP, instantOfEpochMilli.toEpochMilli()).apply();
            DeviceProvisioningRepositoryImpl.this.provisionedTimestamp = new DeviceProvisioningRepository.ProvisionedTimestamp.AtInstant(instantOfEpochMilli);
            return Unit.INSTANCE;
        }
    }

    public DeviceProvisioningRepositoryImpl(Context context, CoroutineScope coroutineScope, SystemClock systemClock, DeviceProvisionedController deviceProvisionedController) {
        this.bgCoroutineScope = coroutineScope;
        this.systemClock = systemClock;
        this.deviceProvisionedController = deviceProvisionedController;
        this.isDeviceProvisioned = kotlinx.coroutines.flow.FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.valueOf(m6858isDeviceProvisioned()));
        this.prefs = context.getSharedPreferences(context.getPackageName(), 0);
    }

    @Override // com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepository
    public DeviceProvisioningRepository.ProvisionedTimestamp getProvisionedTimestamp() {
        return this.provisionedTimestamp;
    }

    /* renamed from: isDeviceProvisioned, reason: collision with other method in class */
    public final boolean m6858isDeviceProvisioned() {
        return ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isDeviceProvisioned();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (!m6858isDeviceProvisioned()) {
            this.provisionedTimestamp = DeviceProvisioningRepository.ProvisionedTimestamp.NotProvisioned.INSTANCE;
            BuildersKt.launch$default(this.bgCoroutineScope, null, null, new C16681(null), 3);
            return;
        }
        long j = this.prefs.getLong(PREF_DEVICE_PROVISIONED_TIMESTAMP, 0L);
        if (j != 0) {
            this.provisionedTimestamp = new DeviceProvisioningRepository.ProvisionedTimestamp.AtInstant(Instant.ofEpochMilli(j));
        } else {
            this.provisionedTimestamp = DeviceProvisioningRepository.ProvisionedTimestamp.Unknown.INSTANCE;
        }
    }

    @Override // com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepository
    public Flow isDeviceProvisioned() {
        return this.isDeviceProvisioned;
    }
}
