package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.util.kotlin.Producer;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MobileConnectionRepositoryKairosAdapterKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24, reason: invalid class name */
    public final class AnonymousClass24 implements Producer {
        public /* synthetic */ MobileConnectionRepositoryKairos $kairosRepo;
        public /* synthetic */ BuildScope $this_MobileConnectionRepositoryKairosAdapter;

        @Override // com.android.systemui.util.kotlin.Producer
        public final Object get(Continuation continuation) {
            KairosNetwork kairosNetwork = this.$this_MobileConnectionRepositoryKairosAdapter.getKairosNetwork();
            MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = this.$kairosRepo;
            MobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0();
            mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairos;
            VarHandle.storeStoreFence();
            return kairosNetwork.transact(mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0, continuation);
        }
    }

    public static final MobileConnectionRepositoryKairosAdapter MobileConnectionRepositoryKairosAdapter(BuildScope buildScope, MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos) {
        int subId = mobileConnectionRepositoryKairos.getSubId();
        State carrierId = mobileConnectionRepositoryKairos.getCarrierId();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(0);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow = buildScope.toStateFlow(carrierId, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0));
        State inflateSignalStrength = mobileConnectionRepositoryKairos.getInflateSignalStrength();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda02 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(2);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda02.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow2 = buildScope.toStateFlow(inflateSignalStrength, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda02));
        State allowNetworkSliceIndicator = mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda03 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(6);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda03.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow3 = buildScope.toStateFlow(allowNetworkSliceIndicator, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda03));
        TableLogBuffer tableLogBuffer = mobileConnectionRepositoryKairos.getTableLogBuffer();
        State stateIsEmergencyOnly = mobileConnectionRepositoryKairos.isEmergencyOnly();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda04 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(7);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda04.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow4 = buildScope.toStateFlow(stateIsEmergencyOnly, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda04));
        State stateIsRoaming = mobileConnectionRepositoryKairos.isRoaming();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda05 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(8);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda05.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow5 = buildScope.toStateFlow(stateIsRoaming, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda05));
        State operatorAlphaShort = mobileConnectionRepositoryKairos.getOperatorAlphaShort();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda06 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(9);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda06.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow6 = buildScope.toStateFlow(operatorAlphaShort, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda06));
        State stateIsInService = mobileConnectionRepositoryKairos.isInService();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda07 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(10);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda07.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow7 = buildScope.toStateFlow(stateIsInService, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda07));
        State stateIsNonTerrestrial = mobileConnectionRepositoryKairos.isNonTerrestrial();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda08 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(12);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda08.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow8 = buildScope.toStateFlow(stateIsNonTerrestrial, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda08));
        State stateIsGsm = mobileConnectionRepositoryKairos.isGsm();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda09 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(13);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda09.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow9 = buildScope.toStateFlow(stateIsGsm, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda09));
        State cdmaLevel = mobileConnectionRepositoryKairos.getCdmaLevel();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda010 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(14);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda010.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow10 = buildScope.toStateFlow(cdmaLevel, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda010));
        State primaryLevel = mobileConnectionRepositoryKairos.getPrimaryLevel();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda011 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(11);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda011.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow11 = buildScope.toStateFlow(primaryLevel, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda011));
        State satelliteLevel = mobileConnectionRepositoryKairos.getSatelliteLevel();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda012 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(15);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda012.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow12 = buildScope.toStateFlow(satelliteLevel, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda012));
        State dataConnectionState = mobileConnectionRepositoryKairos.getDataConnectionState();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda013 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(16);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda013.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow13 = buildScope.toStateFlow(dataConnectionState, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda013));
        State dataActivityDirection = mobileConnectionRepositoryKairos.getDataActivityDirection();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda014 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(17);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda014.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow14 = buildScope.toStateFlow(dataActivityDirection, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda014));
        State carrierNetworkChangeActive = mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda015 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(18);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda015.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow15 = buildScope.toStateFlow(carrierNetworkChangeActive, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda015));
        State resolvedNetworkType = mobileConnectionRepositoryKairos.getResolvedNetworkType();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda016 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(19);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda016.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow16 = buildScope.toStateFlow(resolvedNetworkType, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda016));
        State numberOfLevels = mobileConnectionRepositoryKairos.getNumberOfLevels();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda017 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(20);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda017.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow17 = buildScope.toStateFlow(numberOfLevels, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda017));
        State dataEnabled = mobileConnectionRepositoryKairos.getDataEnabled();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda018 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(21);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda018.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow18 = buildScope.toStateFlow(dataEnabled, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda018));
        State cdmaRoaming = mobileConnectionRepositoryKairos.getCdmaRoaming();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda019 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(22);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda019.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow19 = buildScope.toStateFlow(cdmaRoaming, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda019));
        State networkName = mobileConnectionRepositoryKairos.getNetworkName();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda020 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(1);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda020.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow20 = buildScope.toStateFlow(networkName, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda020));
        State carrierName = mobileConnectionRepositoryKairos.getCarrierName();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda021 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(3);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda021.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow21 = buildScope.toStateFlow(carrierName, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda021));
        State stateIsAllowedDuringAirplaneMode = mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda022 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(4);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda022.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow22 = buildScope.toStateFlow(stateIsAllowedDuringAirplaneMode, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda022));
        State hasPrioritizedNetworkCapabilities = mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
        MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda023 = new MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0(5);
        mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda023.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateFlow stateFlow23 = buildScope.toStateFlow(hasPrioritizedNetworkCapabilities, TaggingKt.nameTag(mobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda023));
        AnonymousClass24 anonymousClass24 = new AnonymousClass24();
        anonymousClass24.$this_MobileConnectionRepositoryKairosAdapter = buildScope;
        anonymousClass24.$kairosRepo = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        return new MobileConnectionRepositoryKairosAdapter(mobileConnectionRepositoryKairos, subId, stateFlow, stateFlow2, stateFlow3, tableLogBuffer, stateFlow4, stateFlow5, stateFlow6, stateFlow7, stateFlow8, stateFlow9, stateFlow10, stateFlow11, stateFlow12, stateFlow13, stateFlow14, stateFlow15, stateFlow16, stateFlow17, stateFlow18, stateFlow19, stateFlow20, stateFlow21, stateFlow22, stateFlow23, anonymousClass24);
    }
}
