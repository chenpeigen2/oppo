package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import android.content.res.Resources;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileIconCarrierIdOverrides;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.satellite.ui.model.SatelliteIconModel;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconInteractorKairosImpl implements MobileIconInteractorKairos, KairosBuilder {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State alwaysShowDataRatIcon;
    private final MobileIconCarrierIdOverrides carrierIdOverrides;
    private final State carrierName;
    private final State cellularIcon;
    private final State cellularShownLevel;
    private final MobileConnectionRepositoryKairos connectionRepository;
    private final Context context;
    private final State defaultNetworkType;
    private final State isDataConnected;
    private final State isDataEnabled;
    private final State isForceHidden;
    private final State isRoaming;
    private final State isSingleCarrier;
    private final State level;
    private final State mobileIsDefault;
    private final State networkName;
    private final State networkTypeIconGroup;
    private final State satelliteIcon;
    private final State satelliteIconV2;
    private final State satelliteShownLevel;
    private final State satelliteShownLevelV2;
    private final State showExclamationMarkForCellular;
    private final State showExclamationMarkForSatellite;
    private final State showSliceAttribution;
    private final State signalLevelIcon;

    public static NetworkTypeIconModel $r8$lambda$6YhabpyRbrjiExS4le0FXVE1DH8(MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl, SignalIcon$MobileIconGroup signalIcon$MobileIconGroup, int i) throws Resources.NotFoundException {
        if (!((MobileIconCarrierIdOverridesImpl) mobileIconInteractorKairosImpl.carrierIdOverrides).carrierIdEntryExists(i)) {
            return new NetworkTypeIconModel.DefaultIcon(signalIcon$MobileIconGroup);
        }
        int overrideFor = ((MobileIconCarrierIdOverridesImpl) mobileIconInteractorKairosImpl.carrierIdOverrides).getOverrideFor(i, signalIcon$MobileIconGroup.name, mobileIconInteractorKairosImpl.context.getResources());
        return overrideFor > 0 ? new NetworkTypeIconModel.OverriddenIcon(signalIcon$MobileIconGroup, overrideFor) : new NetworkTypeIconModel.DefaultIcon(signalIcon$MobileIconGroup);
    }

    public static State $r8$lambda$Gb37YtDYXEaHYYWzo4JK6KAkGKo(MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl, boolean z) {
        return z ? mobileIconInteractorKairosImpl.satelliteIcon : mobileIconInteractorKairosImpl.cellularIcon;
    }

    public MobileIconInteractorKairosImpl(State state, State state2, State state3, State state4, State state5, State state6, State state7, State state8, State state9, MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos, Context context, MobileIconCarrierIdOverrides mobileIconCarrierIdOverrides) {
        this.alwaysShowDataRatIcon = state2;
        this.isSingleCarrier = state4;
        this.mobileIsDefault = state5;
        this.isForceHidden = state9;
        this.connectionRepository = mobileConnectionRepositoryKairos;
        this.context = context;
        this.carrierIdOverrides = mobileIconCarrierIdOverrides;
        this.isDataEnabled = mobileConnectionRepositoryKairos.getDataEnabled();
        final int i = 0;
        this.networkName = CombineKt.combine(mobileConnectionRepositoryKairos.getOperatorAlphaShort(), mobileConnectionRepositoryKairos.getNetworkName(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        String str = (String) obj2;
                        NetworkNameModel networkNameModel = (NetworkNameModel) obj3;
                        return (!(networkNameModel instanceof NetworkNameModel.Default) || str == null) ? networkNameModel : new NetworkNameModel.IntentDerived(str);
                    case 1:
                        String str2 = (String) obj2;
                        NetworkNameModel networkNameModel2 = (NetworkNameModel) obj3;
                        return (!(networkNameModel2 instanceof NetworkNameModel.Default) || str2 == null) ? networkNameModel2.getName() : str2;
                    default:
                        return Boolean.valueOf(((Boolean) obj2).booleanValue() && ((Boolean) obj3).booleanValue());
                }
            }
        });
        final int i2 = 1;
        this.carrierName = CombineKt.combine(mobileConnectionRepositoryKairos.getOperatorAlphaShort(), mobileConnectionRepositoryKairos.getCarrierName(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        String str = (String) obj2;
                        NetworkNameModel networkNameModel = (NetworkNameModel) obj3;
                        return (!(networkNameModel instanceof NetworkNameModel.Default) || str == null) ? networkNameModel : new NetworkNameModel.IntentDerived(str);
                    case 1:
                        String str2 = (String) obj2;
                        NetworkNameModel networkNameModel2 = (NetworkNameModel) obj3;
                        return (!(networkNameModel2 instanceof NetworkNameModel.Default) || str2 == null) ? networkNameModel2.getName() : str2;
                    default:
                        return Boolean.valueOf(((Boolean) obj2).booleanValue() && ((Boolean) obj3).booleanValue());
                }
            }
        });
        State stateCombine = CombineKt.combine(mobileConnectionRepositoryKairos.getResolvedNetworkType(), state6, state7, new Function4() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf((((Boolean) obj2).booleanValue() && !((Boolean) obj3).booleanValue() && ((Boolean) obj4).booleanValue()) ? false : true);
                    case 1:
                        ResolvedNetworkType resolvedNetworkType = (ResolvedNetworkType) obj2;
                        Map map = (Map) obj3;
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj4;
                        if (resolvedNetworkType instanceof ResolvedNetworkType.CarrierMergedNetworkType) {
                            return ((ResolvedNetworkType.CarrierMergedNetworkType) resolvedNetworkType).getIconGroupOverride();
                        }
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = (SignalIcon$MobileIconGroup) map.get(resolvedNetworkType.getLookupKey());
                        return signalIcon$MobileIconGroup2 == null ? signalIcon$MobileIconGroup : signalIcon$MobileIconGroup2;
                    case 2:
                        int iIntValue = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue + 1 : iIntValue : 0);
                    case 3:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue2 + 1 : iIntValue2 : 0);
                    default:
                        return new SignalIconModel.CellularTypeIconModel.SatelliteV2(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue());
                }
            }
        });
        this.defaultNetworkType = stateCombine;
        State carrierId = mobileConnectionRepositoryKairos.getCarrierId();
        MobileIconInteractorKairosImpl$$ExternalSyntheticLambda12 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda12 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda12();
        mobileIconInteractorKairosImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        State stateCombine2 = CombineKt.combine(stateCombine, carrierId, mobileIconInteractorKairosImpl$$ExternalSyntheticLambda12);
        MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda9 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9(i2);
        mobileIconInteractorKairosImpl$$ExternalSyntheticLambda9.f$0 = stateCombine2;
        mobileIconInteractorKairosImpl$$ExternalSyntheticLambda9.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda9);
        this.networkTypeIconGroup = stateCombine2;
        final int i3 = 2;
        this.showSliceAttribution = CombineKt.combine(mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator(), mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i3) {
                    case 0:
                        String str = (String) obj2;
                        NetworkNameModel networkNameModel = (NetworkNameModel) obj3;
                        return (!(networkNameModel instanceof NetworkNameModel.Default) || str == null) ? networkNameModel : new NetworkNameModel.IntentDerived(str);
                    case 1:
                        String str2 = (String) obj2;
                        NetworkNameModel networkNameModel2 = (NetworkNameModel) obj3;
                        return (!(networkNameModel2 instanceof NetworkNameModel.Default) || str2 == null) ? networkNameModel2.getName() : str2;
                    default:
                        return Boolean.valueOf(((Boolean) obj2).booleanValue() && ((Boolean) obj3).booleanValue());
                }
            }
        });
        this.isRoaming = CombineKt.combine(mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive(), mobileConnectionRepositoryKairos.isGsm(), mobileConnectionRepositoryKairos.isRoaming(), mobileConnectionRepositoryKairos.getCdmaRoaming(), new Function5() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                switch (i2) {
                    case 0:
                        return new SignalIconModel.CellularTypeIconModel.Cellular(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue(), ((Boolean) obj5).booleanValue());
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                        if (zBooleanValue) {
                            zBooleanValue3 = false;
                        } else if (!zBooleanValue2) {
                            zBooleanValue3 = zBooleanValue4;
                        }
                        return Boolean.valueOf(zBooleanValue3);
                    default:
                        boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                        int iIntValue = ((Integer) obj3).intValue();
                        int iIntValue2 = ((Integer) obj4).intValue();
                        boolean zBooleanValue6 = ((Boolean) obj5).booleanValue();
                        if (!zBooleanValue5 && zBooleanValue6) {
                            iIntValue = iIntValue2;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        State stateCombine3 = CombineKt.combine(mobileConnectionRepositoryKairos.isGsm(), mobileConnectionRepositoryKairos.getPrimaryLevel(), mobileConnectionRepositoryKairos.getCdmaLevel(), state3, new Function5() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                switch (i3) {
                    case 0:
                        return new SignalIconModel.CellularTypeIconModel.Cellular(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue(), ((Boolean) obj5).booleanValue());
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                        if (zBooleanValue) {
                            zBooleanValue3 = false;
                        } else if (!zBooleanValue2) {
                            zBooleanValue3 = zBooleanValue4;
                        }
                        return Boolean.valueOf(zBooleanValue3);
                    default:
                        boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                        int iIntValue = ((Integer) obj3).intValue();
                        int iIntValue2 = ((Integer) obj4).intValue();
                        boolean zBooleanValue6 = ((Boolean) obj5).booleanValue();
                        if (!zBooleanValue5 && zBooleanValue6) {
                            iIntValue = iIntValue2;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.level = stateCombine3;
        State map = StateKt.map(mobileConnectionRepositoryKairos.getDataConnectionState(), new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(!((Boolean) obj2).booleanValue());
                    case 1:
                        return Boolean.valueOf(((DataConnectionState) obj2) == DataConnectionState.Connected);
                    default:
                        int iIntValue = ((Integer) obj2).intValue();
                        SatelliteIconModel satelliteIconModel = SatelliteIconModel.INSTANCE;
                        Icon.Resource resourceFromSignalStrength = satelliteIconModel.fromSignalStrength(iIntValue);
                        if (resourceFromSignalStrength == null) {
                            resourceFromSignalStrength = satelliteIconModel.fromSignalStrength(0);
                            resourceFromSignalStrength.getClass();
                        }
                        return new SignalIconModel.Satellite(iIntValue, resourceFromSignalStrength);
                }
            }
        });
        MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda92 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9(i3);
        mobileIconInteractorKairosImpl$$ExternalSyntheticLambda92.f$0 = map;
        mobileIconInteractorKairosImpl$$ExternalSyntheticLambda92.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda92);
        this.isDataConnected = map;
        State stateCombine4 = CombineKt.combine(state, state8, isInService(), new Function4() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                switch (i) {
                    case 0:
                        return Boolean.valueOf((((Boolean) obj2).booleanValue() && !((Boolean) obj3).booleanValue() && ((Boolean) obj4).booleanValue()) ? false : true);
                    case 1:
                        ResolvedNetworkType resolvedNetworkType = (ResolvedNetworkType) obj2;
                        Map map2 = (Map) obj3;
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj4;
                        if (resolvedNetworkType instanceof ResolvedNetworkType.CarrierMergedNetworkType) {
                            return ((ResolvedNetworkType.CarrierMergedNetworkType) resolvedNetworkType).getIconGroupOverride();
                        }
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = (SignalIcon$MobileIconGroup) map2.get(resolvedNetworkType.getLookupKey());
                        return signalIcon$MobileIconGroup2 == null ? signalIcon$MobileIconGroup : signalIcon$MobileIconGroup2;
                    case 2:
                        int iIntValue = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue + 1 : iIntValue : 0);
                    case 3:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue2 + 1 : iIntValue2 : 0);
                    default:
                        return new SignalIconModel.CellularTypeIconModel.SatelliteV2(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue());
                }
            }
        });
        this.showExclamationMarkForCellular = stateCombine4;
        State map2 = StateKt.map(isInService(), new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(!((Boolean) obj2).booleanValue());
                    case 1:
                        return Boolean.valueOf(((DataConnectionState) obj2) == DataConnectionState.Connected);
                    default:
                        int iIntValue = ((Integer) obj2).intValue();
                        SatelliteIconModel satelliteIconModel = SatelliteIconModel.INSTANCE;
                        Icon.Resource resourceFromSignalStrength = satelliteIconModel.fromSignalStrength(iIntValue);
                        if (resourceFromSignalStrength == null) {
                            resourceFromSignalStrength = satelliteIconModel.fromSignalStrength(0);
                            resourceFromSignalStrength.getClass();
                        }
                        return new SignalIconModel.Satellite(iIntValue, resourceFromSignalStrength);
                }
            }
        });
        this.showExclamationMarkForSatellite = map2;
        State stateCombine5 = CombineKt.combine(stateCombine3, isInService(), mobileConnectionRepositoryKairos.getInflateSignalStrength(), new Function4() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                switch (i3) {
                    case 0:
                        return Boolean.valueOf((((Boolean) obj2).booleanValue() && !((Boolean) obj3).booleanValue() && ((Boolean) obj4).booleanValue()) ? false : true);
                    case 1:
                        ResolvedNetworkType resolvedNetworkType = (ResolvedNetworkType) obj2;
                        Map map22 = (Map) obj3;
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj4;
                        if (resolvedNetworkType instanceof ResolvedNetworkType.CarrierMergedNetworkType) {
                            return ((ResolvedNetworkType.CarrierMergedNetworkType) resolvedNetworkType).getIconGroupOverride();
                        }
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = (SignalIcon$MobileIconGroup) map22.get(resolvedNetworkType.getLookupKey());
                        return signalIcon$MobileIconGroup2 == null ? signalIcon$MobileIconGroup : signalIcon$MobileIconGroup2;
                    case 2:
                        int iIntValue = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue + 1 : iIntValue : 0);
                    case 3:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue2 + 1 : iIntValue2 : 0);
                    default:
                        return new SignalIconModel.CellularTypeIconModel.SatelliteV2(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue());
                }
            }
        });
        this.cellularShownLevel = stateCombine5;
        final int i4 = 3;
        State stateCombine6 = CombineKt.combine(mobileConnectionRepositoryKairos.getSatelliteLevel(), isInService(), mobileConnectionRepositoryKairos.getInflateSignalStrength(), new Function4() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                switch (i4) {
                    case 0:
                        return Boolean.valueOf((((Boolean) obj2).booleanValue() && !((Boolean) obj3).booleanValue() && ((Boolean) obj4).booleanValue()) ? false : true);
                    case 1:
                        ResolvedNetworkType resolvedNetworkType = (ResolvedNetworkType) obj2;
                        Map map22 = (Map) obj3;
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj4;
                        if (resolvedNetworkType instanceof ResolvedNetworkType.CarrierMergedNetworkType) {
                            return ((ResolvedNetworkType.CarrierMergedNetworkType) resolvedNetworkType).getIconGroupOverride();
                        }
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = (SignalIcon$MobileIconGroup) map22.get(resolvedNetworkType.getLookupKey());
                        return signalIcon$MobileIconGroup2 == null ? signalIcon$MobileIconGroup : signalIcon$MobileIconGroup2;
                    case 2:
                        int iIntValue = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue + 1 : iIntValue : 0);
                    case 3:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue2 + 1 : iIntValue2 : 0);
                    default:
                        return new SignalIconModel.CellularTypeIconModel.SatelliteV2(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue());
                }
            }
        });
        this.satelliteShownLevelV2 = stateCombine6;
        State satelliteLevel = mobileConnectionRepositoryKairos.getSatelliteLevel();
        this.satelliteShownLevel = satelliteLevel;
        this.cellularIcon = CombineKt.combine(stateCombine5, getNumberOfLevels(), stateCombine4, getCarrierNetworkChangeActive(), new Function5() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                switch (i) {
                    case 0:
                        return new SignalIconModel.CellularTypeIconModel.Cellular(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue(), ((Boolean) obj5).booleanValue());
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                        if (zBooleanValue) {
                            zBooleanValue3 = false;
                        } else if (!zBooleanValue2) {
                            zBooleanValue3 = zBooleanValue4;
                        }
                        return Boolean.valueOf(zBooleanValue3);
                    default:
                        boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                        int iIntValue = ((Integer) obj3).intValue();
                        int iIntValue2 = ((Integer) obj4).intValue();
                        boolean zBooleanValue6 = ((Boolean) obj5).booleanValue();
                        if (!zBooleanValue5 && zBooleanValue6) {
                            iIntValue = iIntValue2;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.satelliteIcon = StateKt.map(satelliteLevel, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(!((Boolean) obj2).booleanValue());
                    case 1:
                        return Boolean.valueOf(((DataConnectionState) obj2) == DataConnectionState.Connected);
                    default:
                        int iIntValue = ((Integer) obj2).intValue();
                        SatelliteIconModel satelliteIconModel = SatelliteIconModel.INSTANCE;
                        Icon.Resource resourceFromSignalStrength = satelliteIconModel.fromSignalStrength(iIntValue);
                        if (resourceFromSignalStrength == null) {
                            resourceFromSignalStrength = satelliteIconModel.fromSignalStrength(0);
                            resourceFromSignalStrength.getClass();
                        }
                        return new SignalIconModel.Satellite(iIntValue, resourceFromSignalStrength);
                }
            }
        });
        final int i5 = 4;
        this.satelliteIconV2 = CombineKt.combine(stateCombine6, getNumberOfLevels(), map2, new Function4() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                switch (i5) {
                    case 0:
                        return Boolean.valueOf((((Boolean) obj2).booleanValue() && !((Boolean) obj3).booleanValue() && ((Boolean) obj4).booleanValue()) ? false : true);
                    case 1:
                        ResolvedNetworkType resolvedNetworkType = (ResolvedNetworkType) obj2;
                        Map map22 = (Map) obj3;
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj4;
                        if (resolvedNetworkType instanceof ResolvedNetworkType.CarrierMergedNetworkType) {
                            return ((ResolvedNetworkType.CarrierMergedNetworkType) resolvedNetworkType).getIconGroupOverride();
                        }
                        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = (SignalIcon$MobileIconGroup) map22.get(resolvedNetworkType.getLookupKey());
                        return signalIcon$MobileIconGroup2 == null ? signalIcon$MobileIconGroup : signalIcon$MobileIconGroup2;
                    case 2:
                        int iIntValue = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue + 1 : iIntValue : 0);
                    case 3:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        return Integer.valueOf(((Boolean) obj3).booleanValue() ? ((Boolean) obj4).booleanValue() ? iIntValue2 + 1 : iIntValue2 : 0);
                    default:
                        return new SignalIconModel.CellularTypeIconModel.SatelliteV2(((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue());
                }
            }
        });
        State stateIsNonTerrestrial = isNonTerrestrial();
        MobileIconInteractorKairosImpl$$ExternalSyntheticLambda8 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda8 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda8();
        mobileIconInteractorKairosImpl$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        State stateFlatMap = StateKt.flatMap(stateIsNonTerrestrial, mobileIconInteractorKairosImpl$$ExternalSyntheticLambda8);
        MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda93 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9(i);
        mobileIconInteractorKairosImpl$$ExternalSyntheticLambda93.f$0 = stateFlatMap;
        mobileIconInteractorKairosImpl$$ExternalSyntheticLambda93.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda93);
        this.signalLevelIcon = stateFlatMap;
    }

    private final State getNumberOfLevels() {
        return this.connectionRepository.getNumberOfLevels();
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

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getActivity() {
        return this.connectionRepository.getDataActivityDirection();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getAlwaysShowDataRatIcon() {
        return this.alwaysShowDataRatIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getCarrierNetworkChangeActive() {
        return this.connectionRepository.getCarrierNetworkChangeActive();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getNetworkTypeIconGroup() {
        return this.networkTypeIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getShowSliceAttribution() {
        return this.showSliceAttribution;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State getSignalLevelIcon() {
        return this.signalLevelIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public int getSubscriptionId() {
        return this.connectionRepository.getSubId();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public TableLogBuffer getTableLogBuffer() {
        return this.connectionRepository.getTableLogBuffer();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isAllowedDuringAirplaneMode() {
        return this.connectionRepository.isAllowedDuringAirplaneMode();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isDataConnected() {
        return this.isDataConnected;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isDataEnabled() {
        return this.isDataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isEmergencyOnly() {
        return this.connectionRepository.isEmergencyOnly();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isForceHidden() {
        return this.isForceHidden;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isInService() {
        return this.connectionRepository.isInService();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isNonTerrestrial() {
        return this.connectionRepository.isNonTerrestrial();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos
    public State isSingleCarrier() {
        return this.isSingleCarrier;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
