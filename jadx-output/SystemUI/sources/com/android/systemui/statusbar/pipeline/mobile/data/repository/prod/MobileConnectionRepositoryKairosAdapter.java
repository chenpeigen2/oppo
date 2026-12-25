package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosAdapterKt;
import com.android.systemui.util.kotlin.Producer;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionRepositoryKairosAdapter implements MobileConnectionRepository {
    private final StateFlow allowNetworkSliceIndicator;
    private final StateFlow carrierId;
    private final StateFlow carrierName;
    private final StateFlow carrierNetworkChangeActive;
    private final StateFlow cdmaLevel;
    private final StateFlow cdmaRoaming;
    private final StateFlow dataActivityDirection;
    private final StateFlow dataConnectionState;
    private final StateFlow dataEnabled;
    private final StateFlow hasPrioritizedNetworkCapabilities;
    private final StateFlow inflateSignalStrength;
    private final StateFlow isAllowedDuringAirplaneMode;
    private final StateFlow isEmergencyOnly;
    private final StateFlow isGsm;
    private final Producer isInEcmMode;
    private final StateFlow isInService;
    private final StateFlow isNonTerrestrial;
    private final StateFlow isRoaming;
    private final StateFlow networkName;
    private final StateFlow numberOfLevels;
    private final StateFlow operatorAlphaShort;
    private final StateFlow primaryLevel;
    private final StateFlow resolvedNetworkType;
    private final StateFlow satelliteLevel;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;
    private final MobileConnectionRepositoryKairos underlyingRepo;

    public MobileConnectionRepositoryKairosAdapter(MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos, int i, StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, TableLogBuffer tableLogBuffer, StateFlow stateFlow4, StateFlow stateFlow5, StateFlow stateFlow6, StateFlow stateFlow7, StateFlow stateFlow8, StateFlow stateFlow9, StateFlow stateFlow10, StateFlow stateFlow11, StateFlow stateFlow12, StateFlow stateFlow13, StateFlow stateFlow14, StateFlow stateFlow15, StateFlow stateFlow16, StateFlow stateFlow17, StateFlow stateFlow18, StateFlow stateFlow19, StateFlow stateFlow20, StateFlow stateFlow21, StateFlow stateFlow22, StateFlow stateFlow23, Producer producer) {
        this.underlyingRepo = mobileConnectionRepositoryKairos;
        this.subId = i;
        this.carrierId = stateFlow;
        this.inflateSignalStrength = stateFlow2;
        this.allowNetworkSliceIndicator = stateFlow3;
        this.tableLogBuffer = tableLogBuffer;
        this.isEmergencyOnly = stateFlow4;
        this.isRoaming = stateFlow5;
        this.operatorAlphaShort = stateFlow6;
        this.isInService = stateFlow7;
        this.isNonTerrestrial = stateFlow8;
        this.isGsm = stateFlow9;
        this.cdmaLevel = stateFlow10;
        this.primaryLevel = stateFlow11;
        this.satelliteLevel = stateFlow12;
        this.dataConnectionState = stateFlow13;
        this.dataActivityDirection = stateFlow14;
        this.carrierNetworkChangeActive = stateFlow15;
        this.resolvedNetworkType = stateFlow16;
        this.numberOfLevels = stateFlow17;
        this.dataEnabled = stateFlow18;
        this.cdmaRoaming = stateFlow19;
        this.networkName = stateFlow20;
        this.carrierName = stateFlow21;
        this.isAllowedDuringAirplaneMode = stateFlow22;
        this.hasPrioritizedNetworkCapabilities = stateFlow23;
        this.isInEcmMode = producer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierId() {
        return this.carrierId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCdmaLevel() {
        return this.cdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCdmaRoaming() {
        return this.cdmaRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDataActivityDirection() {
        return this.dataActivityDirection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDataConnectionState() {
        return this.dataConnectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDataEnabled() {
        return this.dataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public /* bridge */ /* synthetic */ StateFlow getDisplayInfoNetworkType() {
        return super.getDisplayInfoNetworkType();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getInflateSignalStrength() {
        return this.inflateSignalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getNumberOfLevels() {
        return this.numberOfLevels;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getOperatorAlphaShort() {
        return this.operatorAlphaShort;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getPrimaryLevel() {
        return this.primaryLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getResolvedNetworkType() {
        return this.resolvedNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getSatelliteLevel() {
        return this.satelliteLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isGsm() {
        return this.isGsm;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public Object isInEcmMode(Continuation continuation) {
        return ((MobileConnectionRepositoryKairosAdapterKt.AnonymousClass24) this.isInEcmMode).get(continuation);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public /* bridge */ /* synthetic */ StateFlow isSoftSimCard() {
        return super.isSoftSimCard();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public void setDataEnabled(boolean z) {
        this.underlyingRepo.setDataEnabled(z);
    }
}
