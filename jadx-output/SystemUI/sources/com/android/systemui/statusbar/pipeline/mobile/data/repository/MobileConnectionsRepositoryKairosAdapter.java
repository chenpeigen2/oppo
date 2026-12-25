package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.content.Context;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.ToColdFlowKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosAdapter;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionsRepositoryKairosAdapter implements MobileConnectionsRepository, KairosBuilder {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final StateFlow activeMobileDataRepository;
    private final StateFlow activeMobileDataSubscriptionId;
    private final Flow activeSubChangedInGroupEvent;
    private final StateFlow defaultConnectionIsValidated;
    private final StateFlow defaultDataSubId;
    private final StateFlow defaultDataSubRatConfig;
    private final Flow defaultMobileIconGroup;
    private final Flow defaultMobileIconMapping;
    private final Flow hasCarrierMergedConnection;
    private final StateFlow isAnySimSecure;
    private final StateFlow isDeviceEmergencyCallCapable;
    private final KairosNetwork kairosNetwork;
    private final MobileConnectionsRepositoryKairos kairosRepo;
    private final StateFlow mobileCellularSubId;
    private final StateFlow mobileIsDefault;
    private final StateFlow reposBySubId;
    private final Incremental reposBySubIdK;
    private final StateFlow subscriptions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Module {
        public static final Module INSTANCE = new Module();

        public final Set<KairosActivatable> kairosActivatable(Provider provider) {
            return SetsKt__SetsKt.emptySet();
        }
    }

    public MobileConnectionsRepositoryKairosAdapter(MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos, KairosNetwork kairosNetwork, CoroutineScope coroutineScope, ConnectivityRepository connectivityRepository, Context context, CarrierConfigRepository carrierConfigRepository) {
        this.kairosRepo = mobileConnectionsRepositoryKairos;
        this.kairosNetwork = kairosNetwork;
        Flow coldConflatedFlow = ToColdFlowKt.toColdConflatedFlow(StateKt.map(mobileConnectionsRepositoryKairos.getSubscriptions(), new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda1(0)), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.subscriptions"));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.subscriptions = FlowKt.stateIn(coldConflatedFlow, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        this.activeMobileDataSubscriptionId = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.activeMobileDataSubscriptionId")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0(1);
        mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Incremental incrementalBuildIncremental = buildIncremental(mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0);
        this.reposBySubIdK = incrementalBuildIncremental;
        this.reposBySubId = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(incrementalBuildIncremental, kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.reposBySubId")), coroutineScope, companion.getEagerly(), MapsKt__MapsKt.emptyMap());
        this.activeMobileDataRepository = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(CombineKt.combine(mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId(), incrementalBuildIncremental, new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda3()), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.activeMobileDataRepository")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.activeSubChangedInGroupEvent = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.activeSubChangedInGroupEvent"));
        this.defaultDataSubId = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultDataSubId(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultDataSubId")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.mobileIsDefault = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getMobileIsDefault(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.mobileIsDefault")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((DefaultConnectionModel) connectivityRepository.getDefaultConnections().getValue()).getMobile().isDefault));
        this.mobileCellularSubId = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getMobileCellularSubId(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.mobileCellularSubId")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Integer.valueOf(((DefaultConnectionModel) connectivityRepository.getDefaultConnections().getValue()).getCellularSubId().getCellularSubId()));
        this.hasCarrierMergedConnection = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.hasCarrierMergedConnection"));
        this.defaultConnectionIsValidated = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultConnectionIsValidated")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((DefaultConnectionModel) connectivityRepository.getDefaultConnections().getValue()).isValidated));
        this.defaultDataSubRatConfig = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultDataSubRatConfig")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.defaultMobileIconMapping = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultMobileIconMapping"));
        this.defaultMobileIconGroup = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultMobileIconGroup"));
        Flow coldConflatedFlow2 = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.isDeviceEmergencyCallCapable"));
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isDeviceEmergencyCallCapable = FlowKt.stateIn(coldConflatedFlow2, coroutineScope, eagerly, bool);
        this.isAnySimSecure = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.isAnySimSecure(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.isAnySimSecure")), coroutineScope, companion.getEagerly(), bool);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder, com.android.systemui.KairosActivatable
    public void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> Events buildEvents(Function1 function1) {
        return this.$$delegate_0.buildEvents(function1);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <K, V> Incremental buildIncremental(Function1 function1) {
        return this.$$delegate_0.buildIncremental(function1);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> State buildState(Function1 function1) {
        return this.$$delegate_0.buildState(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getActiveMobileDataRepository() {
        return this.activeMobileDataRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow getActiveSubChangedInGroupEvent() {
        return this.activeSubChangedInGroupEvent;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getDefaultConnectionIsValidated() {
        return this.defaultConnectionIsValidated;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getDefaultDataSubId() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getDefaultDataSubRatConfig() {
        return this.defaultDataSubRatConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public boolean getIsAnySimSecure() {
        return ((Boolean) isAnySimSecure().getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public MobileConnectionRepository getRepoForSubId(int i) {
        MobileConnectionRepositoryKairosAdapter mobileConnectionRepositoryKairosAdapter = (MobileConnectionRepositoryKairosAdapter) ((Map) this.reposBySubId.getValue()).get(Integer.valueOf(i));
        if (mobileConnectionRepositoryKairosAdapter != null) {
            return mobileConnectionRepositoryKairosAdapter;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "Unknown subscription id: "));
        return null;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow isDeviceEmergencyCallCapable() {
        return this.isDeviceEmergencyCallCapable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Object isInEcmMode(Continuation continuation) {
        KairosNetwork kairosNetwork = this.kairosNetwork;
        MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0(0);
        mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return kairosNetwork.transact(mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0, continuation);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow isAnySimSecure() {
        return this.isAnySimSecure;
    }
}
