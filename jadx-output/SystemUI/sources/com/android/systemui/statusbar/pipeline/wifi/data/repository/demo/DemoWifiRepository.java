package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModelKt;
import com.android.systemui.statusbar.pipeline.shared.ui.model.WifiToggleState;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DemoWifiRepository implements WifiRepository {
    public static final Companion Companion = new Companion();
    private static final String DEMO_NET_SSID = "Demo SSID";
    private final MutableStateFlow _isWifiDefault;
    private final MutableStateFlow _isWifiEnabled;
    private final MutableStateFlow _secondaryNetworks;
    private final MutableStateFlow _wifiActivity;
    private final MutableStateFlow _wifiNetwork;
    private final MutableStateFlow _wifiScanResults;
    private final MutableStateFlow _wifiToggleState;
    private final DemoModeWifiDataSource dataSource;
    private Job demoCommandJob;
    private final StateFlow isWifiDefault;
    private final StateFlow isWifiEnabled;
    private final CoroutineScope scope;
    private final StateFlow secondaryNetworks;
    private final StateFlow wifiActivity;
    private final StateFlow wifiNetwork;
    private final StateFlow wifiScanResults;
    private final StateFlow wifiToggleState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoWifiRepository$startProcessingCommands$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoWifiRepository$startProcessingCommands$1$1, reason: invalid class name and collision with other inner class name */
        public final class C05521 implements FlowCollector {
            public /* synthetic */ DemoWifiRepository this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                DemoWifiRepository.access$processEvent(this.this$0, (FakeWifiEventModel) obj);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DemoWifiRepository.this.new AnonymousClass1(continuation);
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
                Flow flowFilterNotNull = FlowKt.filterNotNull(DemoWifiRepository.this.dataSource.getWifiEvents());
                DemoWifiRepository demoWifiRepository = DemoWifiRepository.this;
                C05521 c05521 = new C05521();
                c05521.this$0 = demoWifiRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowFilterNotNull.collect(c05521, this) == coroutine_suspended) {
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

    public DemoWifiRepository(DemoModeWifiDataSource demoModeWifiDataSource, CoroutineScope coroutineScope) {
        this.dataSource = demoModeWifiDataSource;
        this.scope = coroutineScope;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isWifiEnabled = MutableStateFlow;
        this.isWifiEnabled = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isWifiDefault = MutableStateFlow2;
        this.isWifiDefault = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(new WifiNetworkModel.Inactive(null));
        this._wifiNetwork = MutableStateFlow3;
        this.wifiNetwork = MutableStateFlow3;
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._secondaryNetworks = MutableStateFlow4;
        this.secondaryNetworks = MutableStateFlow4;
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(new DataActivityModel(false, false));
        this._wifiActivity = MutableStateFlow5;
        this.wifiActivity = MutableStateFlow5;
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._wifiScanResults = MutableStateFlow6;
        this.wifiScanResults = MutableStateFlow6;
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(WifiToggleState.Normal);
        this._wifiToggleState = MutableStateFlow7;
        this.wifiToggleState = MutableStateFlow7;
    }

    public static final void access$processEvent(DemoWifiRepository demoWifiRepository, FakeWifiEventModel fakeWifiEventModel) {
        if (fakeWifiEventModel instanceof FakeWifiEventModel.Wifi) {
            FakeWifiEventModel.Wifi wifi = (FakeWifiEventModel.Wifi) fakeWifiEventModel;
            MutableStateFlow mutableStateFlow = demoWifiRepository._isWifiEnabled;
            Boolean bool = Boolean.TRUE;
            mutableStateFlow.setValue(bool);
            demoWifiRepository._isWifiDefault.setValue(bool);
            demoWifiRepository._wifiActivity.setValue(DataActivityModelKt.toWifiDataActivityModel(wifi.getActivity()));
            MutableStateFlow mutableStateFlow2 = demoWifiRepository._wifiNetwork;
            WifiNetworkModel.Active.Companion companion = WifiNetworkModel.Active.Companion;
            Boolean showExclamation = wifi.getShowExclamation();
            boolean zBooleanValue = showExclamation != null ? showExclamation.booleanValue() : false;
            Integer level = wifi.getLevel();
            int iIntValue = level != null ? level.intValue() : 0;
            String ssid = wifi.getSsid();
            if (ssid == null) {
                ssid = DEMO_NET_SSID;
            }
            mutableStateFlow2.setValue(companion.of(zBooleanValue, iIntValue, ssid, wifi.getHotspotDeviceType(), 0));
            return;
        }
        if (fakeWifiEventModel instanceof FakeWifiEventModel.CarrierMerged) {
            FakeWifiEventModel.CarrierMerged carrierMerged = (FakeWifiEventModel.CarrierMerged) fakeWifiEventModel;
            MutableStateFlow mutableStateFlow3 = demoWifiRepository._isWifiEnabled;
            Boolean bool2 = Boolean.TRUE;
            mutableStateFlow3.setValue(bool2);
            demoWifiRepository._isWifiDefault.setValue(bool2);
            demoWifiRepository._wifiActivity.setValue(DataActivityModelKt.toWifiDataActivityModel(carrierMerged.getActivity()));
            demoWifiRepository._wifiNetwork.setValue(WifiNetworkModel.CarrierMerged.Companion.of(carrierMerged.getSubscriptionId(), carrierMerged.getLevel(), carrierMerged.getNumberOfLevels()));
            return;
        }
        if (!(fakeWifiEventModel instanceof FakeWifiEventModel.WifiDisabled)) {
            demoWifiRepository.getClass();
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        MutableStateFlow mutableStateFlow4 = demoWifiRepository._isWifiEnabled;
        Boolean bool3 = Boolean.FALSE;
        mutableStateFlow4.setValue(bool3);
        demoWifiRepository._isWifiDefault.setValue(bool3);
        demoWifiRepository._wifiActivity.setValue(new DataActivityModel(false, false));
        demoWifiRepository._wifiNetwork.setValue(new WifiNetworkModel.Inactive(null));
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void enableWifi() {
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getSecondaryNetworks() {
        return this.secondaryNetworks;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiActivity() {
        return this.wifiActivity;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiNetwork() {
        return this.wifiNetwork;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiScanResults() {
        return this.wifiScanResults;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow getWifiToggleState() {
        return this.wifiToggleState;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow isWifiDefault() {
        return this.isWifiDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public StateFlow isWifiEnabled() {
        return this.isWifiEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void pauseWifi() {
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void scanForWifi() {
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
}
