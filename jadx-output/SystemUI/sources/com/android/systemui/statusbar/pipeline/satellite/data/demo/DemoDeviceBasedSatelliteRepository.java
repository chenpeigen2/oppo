package com.android.systemui.statusbar.pipeline.satellite.data.demo;

import android.content.res.Resources;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository;
import com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DemoDeviceBasedSatelliteRepository implements DeviceBasedSatelliteRepository {
    private final MutableStateFlow connectionState;
    private final DemoDeviceBasedSatelliteDataSource dataSource;
    private Job demoCommandJob;
    public final boolean isOpportunisticSatelliteIconEnabled;
    private final MutableStateFlow isSatelliteAllowedForCurrentLocation;
    private final MutableStateFlow isSatelliteProvisioned;
    private final CoroutineScope scope;
    private final MutableStateFlow signalStrength;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteRepository$startProcessingCommands$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteRepository$startProcessingCommands$1$1, reason: invalid class name and collision with other inner class name */
        public final class C05261 implements FlowCollector {
            public /* synthetic */ DemoDeviceBasedSatelliteRepository this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                DemoDeviceBasedSatelliteDataSource.DemoSatelliteEvent demoSatelliteEvent = (DemoDeviceBasedSatelliteDataSource.DemoSatelliteEvent) obj;
                DemoDeviceBasedSatelliteRepository demoDeviceBasedSatelliteRepository = this.this$0;
                demoDeviceBasedSatelliteRepository.getConnectionState().setValue(demoSatelliteEvent.getConnectionState());
                demoDeviceBasedSatelliteRepository.getSignalStrength().setValue(Integer.valueOf(demoSatelliteEvent.getSignalStrength()));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DemoDeviceBasedSatelliteRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow satelliteEvents = DemoDeviceBasedSatelliteRepository.this.dataSource.getSatelliteEvents();
                DemoDeviceBasedSatelliteRepository demoDeviceBasedSatelliteRepository = DemoDeviceBasedSatelliteRepository.this;
                C05261 c05261 = new C05261();
                c05261.this$0 = demoDeviceBasedSatelliteRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (satelliteEvents.collect(c05261, this) == coroutine_suspended) {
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

    public DemoDeviceBasedSatelliteRepository(DemoDeviceBasedSatelliteDataSource demoDeviceBasedSatelliteDataSource, CoroutineScope coroutineScope, Resources resources) {
        this.dataSource = demoDeviceBasedSatelliteDataSource;
        this.scope = coroutineScope;
        this.isOpportunisticSatelliteIconEnabled = resources.getBoolean(R.bool.config_showOpportunisticSatelliteIcon);
        Boolean bool = Boolean.TRUE;
        this.isSatelliteProvisioned = StateFlowKt.MutableStateFlow(bool);
        this.connectionState = StateFlowKt.MutableStateFlow(SatelliteConnectionState.Unknown);
        this.signalStrength = StateFlowKt.MutableStateFlow(0);
        this.isSatelliteAllowedForCurrentLocation = StateFlowKt.MutableStateFlow(bool);
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final boolean isOpportunisticSatelliteIconEnabled() {
        return this.isOpportunisticSatelliteIconEnabled;
    }

    public final void startProcessingCommands() {
        this.demoCommandJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final void stopProcessingCommands() {
        Job job = this.demoCommandJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public MutableStateFlow getConnectionState() {
        return this.connectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public MutableStateFlow getSignalStrength() {
        return this.signalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public MutableStateFlow isSatelliteAllowedForCurrentLocation() {
        return this.isSatelliteAllowedForCurrentLocation;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public MutableStateFlow isSatelliteProvisioned() {
        return this.isSatelliteProvisioned;
    }
}
