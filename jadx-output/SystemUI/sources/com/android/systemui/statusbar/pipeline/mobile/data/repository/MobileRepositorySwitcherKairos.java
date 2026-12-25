package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.SwitchKt;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryKairosImpl;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import javax.inject.Provider;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileRepositorySwitcherKairos implements MobileConnectionsRepositoryKairos, KairosBuilder {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State activeMobileDataRepository;
    private final State activeMobileDataSubscriptionId;
    private final State activeRepo;
    private final Events activeSubChangedInGroupEvent;
    private final State defaultConnectionIsValidated;
    private final State defaultDataSubId;
    private final State defaultDataSubRatConfig;
    private final State defaultMobileIconGroup;
    private final State defaultMobileIconMapping;
    private final DemoMobileConnectionsRepositoryKairos.Factory demoRepositoryFactory;
    private final State hasCarrierMergedConnection;
    private final State isAnySimSecure;
    private final State isDemoMode;
    private final State isDeviceEmergencyCallCapable;
    private final State isInEcmMode;
    private final State mobileCellularSubId;
    private final Incremental mobileConnectionsBySubId;
    private final State mobileIsDefault;
    private final MobileConnectionsRepositoryKairosImpl realRepository;
    private final State subscriptions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Module {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public final Set<KairosActivatable> kairosActivatable(Provider provider) {
                return SetsKt__SetsKt.emptySet();
            }
        }
    }

    /* renamed from: $r8$lambda$JMWS-VAr_xBS5qLiBPY7mAmDSBs, reason: not valid java name */
    public static State m6795$r8$lambda$JMWSVAr_xBS5qLiBPY7mAmDSBs(MobileRepositorySwitcherKairos mobileRepositorySwitcherKairos, BuildScope buildScope) {
        State state = mobileRepositorySwitcherKairos.isDemoMode;
        NameTag nameTag = TaggingKt.nameTag("MobileRepositorySwitcherKairos.activeRepo");
        MobileRepositorySwitcherKairos$$ExternalSyntheticLambda18 mobileRepositorySwitcherKairos$$ExternalSyntheticLambda18 = new MobileRepositorySwitcherKairos$$ExternalSyntheticLambda18();
        mobileRepositorySwitcherKairos$$ExternalSyntheticLambda18.f$0 = mobileRepositorySwitcherKairos;
        VarHandle.storeStoreFence();
        return buildScope.mapLatestBuild(state, nameTag, mobileRepositorySwitcherKairos$$ExternalSyntheticLambda18);
    }

    public static MobileConnectionsRepositoryKairos $r8$lambda$Y1PUG3xHeY_rmHuRUA9vagJuh_Q(MobileRepositorySwitcherKairos mobileRepositorySwitcherKairos, BuildScope buildScope, boolean z) {
        Object objActivated;
        if (z) {
            MobileRepositorySwitcherKairos$activeRepo$1$1$1 mobileRepositorySwitcherKairos$activeRepo$1$1$1 = new MobileRepositorySwitcherKairos$activeRepo$1$1$1();
            mobileRepositorySwitcherKairos$activeRepo$1$1$1.this$0 = mobileRepositorySwitcherKairos;
            VarHandle.storeStoreFence();
            objActivated = KairosActivatableKt.activated(buildScope, mobileRepositorySwitcherKairos$activeRepo$1$1$1);
        } else {
            objActivated = mobileRepositorySwitcherKairos.realRepository;
        }
        return (MobileConnectionsRepositoryKairos) objActivated;
    }

    public MobileRepositorySwitcherKairos(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, DemoMobileConnectionsRepositoryKairos.Factory factory, DemoModeController demoModeController) {
        this.realRepository = mobileConnectionsRepositoryKairosImpl;
        this.demoRepositoryFactory = factory;
        final int i = 0;
        MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0 mobileRepositorySwitcherKairos$$ExternalSyntheticLambda0 = new MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0(i);
        mobileRepositorySwitcherKairos$$ExternalSyntheticLambda0.f$0 = demoModeController;
        VarHandle.storeStoreFence();
        this.isDemoMode = buildState(mobileRepositorySwitcherKairos$$ExternalSyntheticLambda0);
        final int i2 = 1;
        MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0 mobileRepositorySwitcherKairos$$ExternalSyntheticLambda02 = new MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0(i2);
        mobileRepositorySwitcherKairos$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(mobileRepositorySwitcherKairos$$ExternalSyntheticLambda02);
        this.activeRepo = stateBuildState;
        this.mobileConnectionsBySubId = SwitchKt.switchIncremental(StateKt.map(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i2) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        }));
        final int i3 = 2;
        this.subscriptions = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i3) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i4 = 3;
        this.activeMobileDataSubscriptionId = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i4) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i5 = 4;
        this.activeMobileDataRepository = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i5) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i6 = 5;
        this.activeSubChangedInGroupEvent = SwitchKt.switchEvents(StateKt.map(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i6) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        }));
        final int i7 = 6;
        this.defaultDataSubRatConfig = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i7) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i8 = 7;
        this.defaultMobileIconMapping = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i8) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i9 = 8;
        this.defaultMobileIconGroup = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i9) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        this.isDeviceEmergencyCallCapable = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i10 = 9;
        this.isAnySimSecure = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i10) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i11 = 10;
        this.defaultDataSubId = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i11) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i12 = 11;
        this.mobileIsDefault = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i12) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i13 = 12;
        this.mobileCellularSubId = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i13) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i14 = 13;
        this.hasCarrierMergedConnection = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i14) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i15 = 14;
        this.defaultConnectionIsValidated = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i15) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                }
            }
        });
        final int i16 = 15;
        this.isInEcmMode = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i16) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 8:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 9:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case 10:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case 11:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case 12:
                        return mobileConnectionsRepositoryKairos.getMobileCellularSubId();
                    case 13:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case 14:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    default:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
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

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getActiveMobileDataRepository() {
        return this.activeMobileDataRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    public final State getActiveRepo() {
        return this.activeRepo;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public Events getActiveSubChangedInGroupEvent() {
        return this.activeSubChangedInGroupEvent;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultConnectionIsValidated() {
        return this.defaultConnectionIsValidated;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultDataSubId() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultDataSubRatConfig() {
        return this.defaultDataSubRatConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public Incremental getMobileConnectionsBySubId() {
        return this.mobileConnectionsBySubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State isAnySimSecure() {
        return this.isAnySimSecure;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State isDeviceEmergencyCallCapable() {
        return this.isDeviceEmergencyCallCapable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State isInEcmMode() {
        return this.isInEcmMode;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
