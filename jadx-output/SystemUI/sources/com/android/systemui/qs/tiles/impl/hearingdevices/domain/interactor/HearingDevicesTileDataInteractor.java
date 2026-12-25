package com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor;

import android.os.Trace;
import android.os.UserHandle;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.accessibility.hearingaid.HearingDevicesChecker;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.hearingdevices.domain.model.HearingDevicesTileModel;
import com.android.systemui.statusbar.policy.BluetoothController;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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
public final class HearingDevicesTileDataInteractor implements QSTileDataInteractor {
    private final CoroutineContext backgroundContext;
    private final BluetoothController bluetoothController;
    private final HearingDevicesChecker hearingDevicesChecker;
    private Boolean isHearingDevicesSupported;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor.HearingDevicesTileDataInteractor$availability$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = HearingDevicesTileDataInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor = HearingDevicesTileDataInteractor.this;
                String str = Trace.isTagEnabled(4096L) ? "HearingDevicesTileDataInteractor#isHearingDeviceSupported" : null;
                boolean z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(HearingDevicesTileDataInteractor.access$isHearingDeviceSupported(hearingDevicesTileDataInteractor));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.label = 1;
                    if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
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
    /* renamed from: com.android.systemui.qs.tiles.impl.hearingdevices.domain.interactor.HearingDevicesTileDataInteractor$tileData$1, reason: invalid class name and case insensitive filesystem */
    final class C15231 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C15231(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15231 c15231 = HearingDevicesTileDataInteractor.this.new C15231(continuation);
            c15231.L$0 = obj;
            return c15231;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15231) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor = HearingDevicesTileDataInteractor.this;
                HearingDevicesTileDataInteractor$tileData$1$callback$1 hearingDevicesTileDataInteractor$tileData$1$callback$1 = new HearingDevicesTileDataInteractor$tileData$1$callback$1();
                hearingDevicesTileDataInteractor$tileData$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                hearingDevicesTileDataInteractor$tileData$1$callback$1.this$0 = hearingDevicesTileDataInteractor;
                VarHandle.storeStoreFence();
                ((BluetoothControllerImpl) hearingDevicesTileDataInteractor.bluetoothController).addCallback(hearingDevicesTileDataInteractor$tileData$1$callback$1);
                HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor2 = HearingDevicesTileDataInteractor.this;
                HearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 hearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new HearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                hearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = hearingDevicesTileDataInteractor2;
                hearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = hearingDevicesTileDataInteractor$tileData$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(hearingDevicesTileDataInteractor$tileData$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, hearingDevicesTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public HearingDevicesTileDataInteractor(CoroutineContext coroutineContext, BluetoothController bluetoothController, HearingDevicesChecker hearingDevicesChecker) {
        this.backgroundContext = coroutineContext;
        this.bluetoothController = bluetoothController;
        this.hearingDevicesChecker = hearingDevicesChecker;
    }

    public static final boolean access$isHearingDeviceSupported(HearingDevicesTileDataInteractor hearingDevicesTileDataInteractor) {
        if (hearingDevicesTileDataInteractor.isHearingDevicesSupported == null) {
            SystemPropertiesHelper systemPropertiesHelper = hearingDevicesTileDataInteractor.hearingDevicesChecker.mSystemPropertiesHelper;
            hearingDevicesTileDataInteractor.isHearingDevicesSupported = Boolean.valueOf(systemPropertiesHelper.getBoolean("bluetooth.profile.asha.central.enabled", false) || systemPropertiesHelper.getBoolean("bluetooth.profile.hap.client.enabled", false));
        }
        Boolean bool = hearingDevicesTileDataInteractor.isHearingDevicesSupported;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HearingDevicesTileModel getModel() {
        return new HearingDevicesTileModel(this.hearingDevicesChecker.isAnyActiveHearingDevice(), this.hearingDevicesChecker.isAnyPairedHearingDevice());
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flow(new AnonymousClass1(null));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new C15231(null)), this.backgroundContext));
    }
}
