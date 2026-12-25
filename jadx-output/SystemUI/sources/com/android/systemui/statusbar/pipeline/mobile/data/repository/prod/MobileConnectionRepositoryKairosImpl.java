package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.UserHandle;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.domain.KeyGestureDialogInteractor$$ExternalSyntheticLambda0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.TransactionalKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionRepositoryKairosImpl implements MobileConnectionRepositoryKairos, KairosBuilder {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State allowNetworkSliceIndicator;
    private final CoroutineDispatcher bgDispatcher;
    private final Events callbackEvents;
    private final State carrierId;
    private final State carrierName;
    private final State carrierNetworkChangeActive;
    private final State carrierRoamingNtnActive;
    private final Transactional cdmaEnhancedRoamingIndicatorDisplayNumber;
    private final State cdmaLevel;
    private final State cdmaRoaming;
    private final Context context;
    private final State dataActivityDirection;
    private final State dataConnectionState;
    private final State dataEnabled;
    private final State displayInfo;

    @SuppressLint({"MissingPermission"})
    private final State hasPrioritizedNetworkCapabilities;
    private final State inflateSignalStrength;
    private final State isAllowedDuringAirplaneMode;
    private final State isEmergencyOnly;
    private final State isGsm;
    private final State isInEcmMode;
    private final State isInService;
    private final State isRoaming;
    private final MobileMappingsProxy mobileMappingsProxy;

    @SuppressLint({"RegisterReceiverViaContext"})
    private final State networkName;

    @SuppressLint({"WrongConstant"})
    private final NetworkRequest networkSliceRequest;
    private final State numberOfLevels;
    private final State operatorAlphaShort;
    private final State primaryLevel;
    private final State resolvedNetworkType;
    private final State satelliteLevel;
    private final State serviceState;
    private final State signalStrength;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;
    private final State telephonyDisplayInfo;
    private final TelephonyManager telephonyManager;
    private final Events telephonyPollingEvent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        MobileConnectionRepositoryKairosImpl create(int i, TableLogBuffer tableLogBuffer, State state, NetworkNameModel networkNameModel, String str, SystemUiCarrierConfig systemUiCarrierConfig, TelephonyManager telephonyManager);
    }

    public static State $r8$lambda$1th8x9Z4wXJFcmI62hQvpXj0McI(BroadcastDispatcher broadcastDispatcher, MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, BuildScope buildScope) {
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.telephony.action.SUBSCRIPTION_CARRIER_IDENTITY_CHANGED"), (UserHandle) null, 0, new KeyGestureDialogInteractor$$ExternalSyntheticLambda0(), 14);
        MobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$filter$1 mobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$filter$1 = new MobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$filter$1();
        mobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$filter$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        mobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$filter$1.this$0 = mobileConnectionRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$map$1 mobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$map$1 = new MobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$map$1();
        mobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$map$1.$this_unsafeTransform$inlined = mobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$filter$1;
        VarHandle.storeStoreFence();
        return buildScope.toState(mobileConnectionRepositoryKairosImpl$carrierId$lambda$45$$inlined$map$1, Integer.valueOf(mobileConnectionRepositoryKairosImpl.telephonyManager.getSimCarrierId()), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.carrierId"));
    }

    public static State $r8$lambda$2L44xoWFov0tZzREPBNiHapf22k(MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, BuildScope buildScope) {
        Events events = mobileConnectionRepositoryKairosImpl.telephonyPollingEvent;
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9(1);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9.f$0 = mobileConnectionRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        return buildScope.holdState(EventsKt.map(events, mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.cdmaRoaming"));
    }

    /* renamed from: $r8$lambda$NIFX1F96GV-cNI9sdsM2DxvYHEY, reason: not valid java name */
    public static Integer m6807$r8$lambda$NIFX1F96GVcNI9sdsM2DxvYHEY(MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl) {
        try {
            return Integer.valueOf(mobileConnectionRepositoryKairosImpl.telephonyManager.getCdmaEnhancedRoamingIndicatorDisplayNumber());
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public static ResolvedNetworkType $r8$lambda$aJSfeZorLMHmXufVC2hs54XAsd8(MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, TelephonyDisplayInfo telephonyDisplayInfo) {
        if (telephonyDisplayInfo != null) {
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            Integer numValueOf = Integer.valueOf(overrideNetworkType);
            if (overrideNetworkType == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return new ResolvedNetworkType.OverrideNetworkType(mobileConnectionRepositoryKairosImpl.mobileMappingsProxy.toIconKeyOverride(numValueOf.intValue()));
            }
        }
        if (telephonyDisplayInfo != null) {
            int networkType = telephonyDisplayInfo.getNetworkType();
            Integer numValueOf2 = networkType != 0 ? Integer.valueOf(networkType) : null;
            if (numValueOf2 != null) {
                return new ResolvedNetworkType.DefaultNetworkType(mobileConnectionRepositoryKairosImpl.mobileMappingsProxy.toIconKey(numValueOf2.intValue()));
            }
        }
        return ResolvedNetworkType.UnknownNetworkType.INSTANCE;
    }

    /* renamed from: $r8$lambda$lMUlsFoUaK9sAB8Ek7lTiXy-N_Y, reason: not valid java name */
    public static boolean m6810$r8$lambda$lMUlsFoUaK9sAB8Ek7lTiXyN_Y(MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, TransactionScope transactionScope) {
        Integer num = (Integer) transactionScope.sample(mobileConnectionRepositoryKairosImpl.cdmaEnhancedRoamingIndicatorDisplayNumber);
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return num != null && num.intValue() == 2;
    }

    public MobileConnectionRepositoryKairosImpl(int i, Context context, State state, NetworkNameModel networkNameModel, String str, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, SystemUiCarrierConfig systemUiCarrierConfig, BroadcastDispatcher broadcastDispatcher, MobileMappingsProxy mobileMappingsProxy, CoroutineDispatcher coroutineDispatcher, MobileInputLogger mobileInputLogger, TableLogBuffer tableLogBuffer, FeatureFlagsClassic featureFlagsClassic) {
        this.subId = i;
        this.context = context;
        this.telephonyManager = telephonyManager;
        this.mobileMappingsProxy = mobileMappingsProxy;
        this.bgDispatcher = coroutineDispatcher;
        this.tableLogBuffer = tableLogBuffer;
        if (telephonyManager.getSubscriptionId() != getSubId()) {
            Path$$ExternalSyntheticBUOutline0.m$1(MutableVectorKt$$ExternalSyntheticOutline0.m("MobileRepo: TelephonyManager should be created with subId(", getSubId(), telephonyManager.getSubscriptionId(), "). Found ", " instead."));
            throw null;
        }
        int i2 = 0;
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0(i2);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0.f$0 = this;
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0.f$1 = mobileInputLogger;
        VarHandle.storeStoreFence();
        Events eventsBuildEvents = buildEvents(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0);
        this.callbackEvents = eventsBuildEvents;
        int i3 = 1;
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i3);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4);
        this.serviceState = stateBuildState;
        int i4 = 3;
        this.isEmergencyOnly = StateKt.map(stateBuildState, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i4));
        int i5 = 6;
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda42 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i5);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState2 = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda42);
        this.displayInfo = stateBuildState2;
        int i6 = 5;
        int i7 = 4;
        this.isRoaming = featureFlagsClassic.isEnabled(Flags.INSTANCE.getROAMING_INDICATOR_VIA_DISPLAY_INFO()) ? StateKt.map(stateBuildState2, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i7)) : StateKt.map(stateBuildState, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i6));
        this.operatorAlphaShort = StateKt.map(stateBuildState, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i5));
        int i8 = 7;
        this.isInService = StateKt.map(stateBuildState, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i8));
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda43 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i8);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda43.f$0 = this;
        VarHandle.storeStoreFence();
        this.carrierRoamingNtnActive = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda43);
        int i9 = 8;
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda44 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i9);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda44.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState3 = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda44);
        this.signalStrength = stateBuildState3;
        this.isGsm = StateKt.map(stateBuildState3, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i2));
        this.cdmaLevel = StateKt.map(stateBuildState3, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i9));
        this.primaryLevel = StateKt.map(stateBuildState3, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(15));
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda45 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i2);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda45.f$0 = this;
        VarHandle.storeStoreFence();
        this.satelliteLevel = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda45);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda46 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(9);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda46.f$0 = this;
        VarHandle.storeStoreFence();
        this.dataConnectionState = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda46);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda47 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(10);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda47.f$0 = this;
        VarHandle.storeStoreFence();
        this.dataActivityDirection = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda47);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda48 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(11);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda48.f$0 = this;
        VarHandle.storeStoreFence();
        this.carrierNetworkChangeActive = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda48);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda49 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(12);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda49.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState4 = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda49);
        this.telephonyDisplayInfo = stateBuildState4;
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9(i2);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        this.resolvedNetworkType = StateKt.map(stateBuildState4, mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10(i2);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10.f$0 = systemUiCarrierConfig;
        VarHandle.storeStoreFence();
        this.inflateSignalStrength = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda102 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10(i3);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda102.f$0 = systemUiCarrierConfig;
        VarHandle.storeStoreFence();
        this.allowNetworkSliceIndicator = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda102);
        this.numberOfLevels = StateKt.map(getInflateSignalStrength(), new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i3));
        int i10 = 2;
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda92 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9(i10);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda92.f$0 = networkNameModel;
        VarHandle.storeStoreFence();
        this.carrierName = StateKt.map(state, mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda92);
        this.telephonyPollingEvent = EventsKt.map(eventsBuildEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(i10));
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda410 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i10);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda410.f$0 = this;
        VarHandle.storeStoreFence();
        this.cdmaEnhancedRoamingIndicatorDisplayNumber = TransactionalKt.transactionally(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda410);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda411 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i4);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda411.f$0 = this;
        VarHandle.storeStoreFence();
        this.cdmaRoaming = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda411);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda02 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0(i3);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda02.f$1 = broadcastDispatcher;
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.carrierId = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda02);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19();
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19.f$0 = networkNameModel;
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19.f$1 = this;
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19.f$2 = mobileInputLogger;
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19.f$3 = str;
        VarHandle.storeStoreFence();
        this.networkName = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda412 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i7);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda412.f$0 = this;
        VarHandle.storeStoreFence();
        this.dataEnabled = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda412);
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda413 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(i6);
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda413.f$0 = this;
        VarHandle.storeStoreFence();
        this.isInEcmMode = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda413);
        this.isAllowedDuringAirplaneMode = StateKt.stateOf(Boolean.FALSE);
        this.networkSliceRequest = new NetworkRequest.Builder().addCapability(34).setSubscriptionIds(SetsKt__SetsJVMKt.setOf(Integer.valueOf(getSubId()))).build();
        MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23();
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23.f$0 = connectivityManager;
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23.f$1 = this;
        mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23.f$2 = mobileInputLogger;
        VarHandle.storeStoreFence();
        this.hasPrioritizedNetworkCapabilities = buildState(mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23);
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
        return this.carrierRoamingNtnActive;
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
        this.telephonyManager.setDataEnabledForReason(0, z);
    }
}
