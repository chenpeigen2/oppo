package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.util.IndentingPrintWriter;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FullMobileConnectionRepositoryKairos implements MobileConnectionRepositoryKairos, KairosBuilder {
    public static final String COL_CARRIER_ID = "carrierId";
    public static final String COL_CARRIER_NETWORK_CHANGE = "carrierNetworkChangeActive";
    public static final String COL_CDMA_LEVEL = "cdmaLevel";
    public static final String COL_EMERGENCY = "emergencyOnly";
    public static final String COL_IS_GSM = "isGsm";
    public static final String COL_IS_IN_SERVICE = "isInService";
    public static final String COL_IS_NTN = "isNtn";
    public static final String COL_OPERATOR = "operatorName";
    public static final String COL_PRIMARY_LEVEL = "primaryLevel";
    public static final String COL_ROAMING = "roaming";
    public static final String COL_SATELLITE_LEVEL = "satelliteLevel";
    public static final Companion Companion = new Companion();
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State activeRepo;
    private final State allowNetworkSliceIndicator;
    private final State carrierId;
    private final Function1 carrierMergedRepoSpec;
    private final State carrierName;
    private final State carrierNetworkChangeActive;
    private final State cdmaLevel;
    private final State cdmaRoaming;
    private final State dataActivityDirection;
    private final State dataConnectionState;
    private final State dataEnabled;
    private DumpCache dumpCache;
    private final State hasPrioritizedNetworkCapabilities;
    private final State inflateSignalStrength;
    private final State isAllowedDuringAirplaneMode;
    private final State isCarrierMerged;
    private final State isEmergencyOnly;
    private final State isGsm;
    private final State isInEcmMode;
    private final State isInService;
    private final State isNonTerrestrial;
    private final State isRoaming;
    private final MobileConnectionRepositoryKairos mobileRepo;
    private final State networkName;
    private final State numberOfLevels;
    private final State operatorAlphaShort;
    private final State primaryLevel;
    private final State resolvedNetworkType;
    private final State satelliteLevel;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DumpCache {
        private final MobileConnectionRepositoryKairos activeRepo;
        public final boolean isCarrierMerged;

        public DumpCache(boolean z, MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos) {
            this.isCarrierMerged = z;
            this.activeRepo = mobileConnectionRepositoryKairos;
        }

        public final MobileConnectionRepositoryKairos component2() {
            return this.activeRepo;
        }

        public final DumpCache copy(boolean z, MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos) {
            return new DumpCache(z, mobileConnectionRepositoryKairos);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DumpCache)) {
                return false;
            }
            DumpCache dumpCache = (DumpCache) obj;
            return this.isCarrierMerged == dumpCache.isCarrierMerged && Intrinsics.areEqual(this.activeRepo, dumpCache.activeRepo);
        }

        public final MobileConnectionRepositoryKairos getActiveRepo() {
            return this.activeRepo;
        }

        public final int hashCode() {
            return this.activeRepo.hashCode() + (Boolean.hashCode(this.isCarrierMerged) * 31);
        }

        public String toString() {
            return "DumpCache(isCarrierMerged=" + this.isCarrierMerged + ", activeRepo=" + this.activeRepo + ")";
        }
    }

    /* renamed from: $r8$lambda$Sl7_TPHxjbZ36-esgGr-y49n6M0, reason: not valid java name */
    public static Unit m6802$r8$lambda$Sl7_TPHxjbZ36esgGry49n6M0(FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos, DumpCache dumpCache) {
        fullMobileConnectionRepositoryKairos.dumpCache = dumpCache;
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$_4rliMGMSFE1o0xC_14s8ql_hug(FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos, BuildScope buildScope) {
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(6);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44.f$0 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44), fullMobileConnectionRepositoryKairos.isCarrierMerged, fullMobileConnectionRepositoryKairos.getTableLogBuffer(), "", "isCarrierMerged");
        State stateCombine = CombineKt.combine(fullMobileConnectionRepositoryKairos.isCarrierMerged, fullMobileConnectionRepositoryKairos.activeRepo, new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda51());
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(7);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442.f$0 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        NameTag nameTag = TaggingKt.nameTag(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda442);
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53(0);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53.f$0 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        buildScope.observe(stateCombine, EmptyCoroutineContext.INSTANCE, nameTag, fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53);
        return Unit.INSTANCE;
    }

    public static MobileConnectionRepositoryKairos $r8$lambda$nJq9uGG2hNs__tS5IAqmw2pYUCc(FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos, BuildScope buildScope, boolean z) {
        return z ? (MobileConnectionRepositoryKairos) buildScope.applySpec(fullMobileConnectionRepositoryKairos.carrierMergedRepoSpec) : fullMobileConnectionRepositoryKairos.mobileRepo;
    }

    public static State $r8$lambda$pvE2Lu7T5KC3OFdG8b7ff91WbIM(FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos, BuildScope buildScope) {
        State state = fullMobileConnectionRepositoryKairos.isCarrierMerged;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44(17);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44.f$0 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        NameTag nameTag = TaggingKt.nameTag(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda44);
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53(1);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53.f$0 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        return buildScope.mapLatestBuild(state, nameTag, fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda53);
    }

    public FullMobileConnectionRepositoryKairos(int i, TableLogBuffer tableLogBuffer, MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos, Function1 function1, State state) {
        this.subId = i;
        this.tableLogBuffer = tableLogBuffer;
        this.mobileRepo = mobileConnectionRepositoryKairos;
        this.carrierMergedRepoSpec = function1;
        this.isCarrierMerged = state;
        final int i2 = 0;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(i2);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0);
        final int i3 = 1;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(i3);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02);
        this.activeRepo = stateBuildState;
        final int i4 = 6;
        this.carrierId = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i4) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i5 = 13;
        this.cdmaRoaming = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i5) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i6 = 17;
        State stateFlatMap = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i6) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i7 = 12;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i7);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2.f$0 = stateFlatMap;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2);
        this.isEmergencyOnly = stateFlatMap;
        final int i8 = 19;
        State stateFlatMap2 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i8) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda22 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i5);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda22.f$0 = stateFlatMap2;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda22.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda22);
        this.isRoaming = stateFlatMap2;
        final int i9 = 20;
        State stateFlatMap3 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i9) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i10 = 14;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda23 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i10);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda23.f$0 = stateFlatMap3;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda23.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda23);
        this.operatorAlphaShort = stateFlatMap3;
        State stateFlatMap4 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i2) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda24 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i2);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda24.f$0 = stateFlatMap4;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda24.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda24);
        this.isInService = stateFlatMap4;
        final int i11 = 18;
        State stateFlatMap5 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i11) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i12 = 15;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda25 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i12);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda25.f$0 = stateFlatMap5;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda25.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda25);
        this.isNonTerrestrial = stateFlatMap5;
        final int i13 = 21;
        State stateFlatMap6 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i13) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i14 = 16;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda26 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i14);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda26.f$0 = stateFlatMap6;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda26.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda26);
        this.isGsm = stateFlatMap6;
        final int i15 = 22;
        State stateFlatMap7 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i15) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda27 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i6);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda27.f$0 = stateFlatMap7;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda27.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda27);
        this.cdmaLevel = stateFlatMap7;
        final int i16 = 23;
        State stateFlatMap8 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i16) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda28 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i3);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda28.f$0 = stateFlatMap8;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda28.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda28);
        this.primaryLevel = stateFlatMap8;
        State stateFlatMap9 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i3) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i17 = 2;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda29 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i17);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda29.f$0 = stateFlatMap9;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda29.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda29);
        this.satelliteLevel = stateFlatMap9;
        State stateFlatMap10 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i17) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i18 = 3;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda210 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i18);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda210.f$0 = stateFlatMap10;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda210.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda210);
        this.dataConnectionState = stateFlatMap10;
        State stateFlatMap11 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i18) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i19 = 4;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda211 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i19);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda211.f$0 = stateFlatMap11;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda211.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda211);
        this.dataActivityDirection = stateFlatMap11;
        State stateFlatMap12 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i19) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i20 = 5;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda212 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i20);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda212.f$0 = stateFlatMap12;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda212.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda212);
        this.carrierNetworkChangeActive = stateFlatMap12;
        State stateFlatMap13 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i20) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda213 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i4);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda213.f$0 = stateFlatMap13;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda213.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda213);
        this.resolvedNetworkType = stateFlatMap13;
        final int i21 = 7;
        State stateFlatMap14 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i21) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda214 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i21);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda214.f$0 = stateFlatMap14;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda214.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda214);
        this.dataEnabled = stateFlatMap14;
        final int i22 = 8;
        State stateFlatMap15 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i22) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda215 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i22);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda215.f$0 = stateFlatMap15;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda215.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda215);
        this.inflateSignalStrength = stateFlatMap15;
        final int i23 = 9;
        State stateFlatMap16 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i23) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda216 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i23);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda216.f$0 = stateFlatMap16;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda216.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda216);
        this.allowNetworkSliceIndicator = stateFlatMap16;
        final int i24 = 10;
        this.numberOfLevels = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i24) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        final int i25 = 11;
        State stateFlatMap17 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i25) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda217 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i24);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda217.f$0 = stateFlatMap17;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda217.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda217);
        this.networkName = stateFlatMap17;
        State stateFlatMap18 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i7) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda218 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i25);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda218.f$0 = stateFlatMap18;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda218.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda218);
        this.carrierName = stateFlatMap18;
        this.isAllowedDuringAirplaneMode = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i10) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        this.hasPrioritizedNetworkCapabilities = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i12) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
        this.isInEcmMode = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = (MobileConnectionRepositoryKairos) obj2;
                switch (i14) {
                    case 0:
                        return mobileConnectionRepositoryKairos2.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos2.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos2.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos2.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos2.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos2.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos2.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos2.getInflateSignalStrength();
                    case 9:
                        return mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator();
                    case 10:
                        return mobileConnectionRepositoryKairos2.getNumberOfLevels();
                    case 11:
                        return mobileConnectionRepositoryKairos2.getNetworkName();
                    case 12:
                        return mobileConnectionRepositoryKairos2.getCarrierName();
                    case 13:
                        return mobileConnectionRepositoryKairos2.getCdmaRoaming();
                    case 14:
                        return mobileConnectionRepositoryKairos2.isAllowedDuringAirplaneMode();
                    case 15:
                        return mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos2.isInEcmMode();
                    case 17:
                        return mobileConnectionRepositoryKairos2.isEmergencyOnly();
                    case 18:
                        return mobileConnectionRepositoryKairos2.isNonTerrestrial();
                    case 19:
                        return mobileConnectionRepositoryKairos2.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos2.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos2.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos2.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos2.getPrimaryLevel();
                }
            }
        });
    }

    public static /* synthetic */ void getActiveRepo$annotations() {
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

    public final void dump(PrintWriter printWriter) {
        DumpCache dumpCache = this.dumpCache;
        if (dumpCache == null) {
            return;
        }
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("MobileConnectionRepository[" + getSubId() + "]");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("carrierMerged=" + dumpCache.isCarrierMerged);
        indentingPrintWriter.print("Type (cellular or carrier merged): ");
        MobileConnectionRepositoryKairos activeRepo = dumpCache.getActiveRepo();
        if (activeRepo instanceof CarrierMergedConnectionRepositoryKairos) {
            indentingPrintWriter.println("Carrier merged");
        } else if (activeRepo instanceof MobileConnectionRepositoryKairosImpl) {
            indentingPrintWriter.println("Cellular");
        }
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("Provider: " + dumpCache.getActiveRepo());
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.decreaseIndent();
    }

    public final State getActiveRepo() {
        return this.activeRepo;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierId() {
        return this.carrierId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCdmaLevel() {
        return this.cdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCdmaRoaming() {
        return this.cdmaRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataActivityDirection() {
        return this.dataActivityDirection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataConnectionState() {
        return this.dataConnectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataEnabled() {
        return this.dataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getInflateSignalStrength() {
        return this.inflateSignalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getNumberOfLevels() {
        return this.numberOfLevels;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getOperatorAlphaShort() {
        return this.operatorAlphaShort;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getPrimaryLevel() {
        return this.primaryLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getResolvedNetworkType() {
        return this.resolvedNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getSatelliteLevel() {
        return this.satelliteLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isGsm() {
        return this.isGsm;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isInEcmMode() {
        return this.isInEcmMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public void setDataEnabled(boolean z) {
        this.mobileRepo.setDataEnabled(z);
    }
}
