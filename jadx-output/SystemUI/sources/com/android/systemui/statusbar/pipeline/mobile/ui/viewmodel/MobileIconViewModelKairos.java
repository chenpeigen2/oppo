package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.KairosActivatableKt;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconViewModelKairos implements MobileIconViewModelKairosCommon, KairosBuilder {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State activityContainerVisible;
    private final State activityInVisible;
    private final State activityOutVisible;
    private final AirplaneModeInteractor airplaneModeInteractor;
    private final ConnectivityConstants constants;
    private final State contentDescription;
    private final State icon;
    private final MobileIconInteractorKairos iconInteractor;
    private final State isAirplaneMode;
    private final State isVisible;
    private final State networkTypeBackground;
    private final State networkTypeIcon;
    private final State roaming;
    private final Lazy satelliteProvider$delegate;
    public final int subscriptionId;
    private final State vmProvider;

    public static CarrierBasedSatelliteViewModelKairosImpl $r8$lambda$CHnevnHPQk4m9aPOdHLsd9TL1d4(MobileIconViewModelKairos mobileIconViewModelKairos) {
        return new CarrierBasedSatelliteViewModelKairosImpl(mobileIconViewModelKairos.getSubscriptionId(), mobileIconViewModelKairos.getIconInteractor(), mobileIconViewModelKairos.isAirplaneMode);
    }

    public static MobileIconViewModelKairosCommon $r8$lambda$Xgza0y6cLsyuUkGGMUXqImkiex8(MobileIconViewModelKairos mobileIconViewModelKairos, BuildScope buildScope, boolean z) {
        if (z) {
            return mobileIconViewModelKairos.getSatelliteProvider();
        }
        MobileIconViewModelKairos$vmProvider$1$1$1 mobileIconViewModelKairos$vmProvider$1$1$1 = new MobileIconViewModelKairos$vmProvider$1$1$1();
        mobileIconViewModelKairos$vmProvider$1$1$1.this$0 = mobileIconViewModelKairos;
        VarHandle.storeStoreFence();
        return (MobileIconViewModelKairosCommon) KairosActivatableKt.activated(buildScope, mobileIconViewModelKairos$vmProvider$1$1$1);
    }

    public MobileIconViewModelKairos(int i, MobileIconInteractorKairos mobileIconInteractorKairos, AirplaneModeInteractor airplaneModeInteractor, ConnectivityConstants connectivityConstants) {
        this.subscriptionId = i;
        this.iconInteractor = mobileIconInteractorKairos;
        this.airplaneModeInteractor = airplaneModeInteractor;
        this.constants = connectivityConstants;
        final int i2 = 0;
        MobileIconViewModelKairos$$ExternalSyntheticLambda0 mobileIconViewModelKairos$$ExternalSyntheticLambda0 = new MobileIconViewModelKairos$$ExternalSyntheticLambda0(i2);
        mobileIconViewModelKairos$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isAirplaneMode = buildState(mobileIconViewModelKairos$$ExternalSyntheticLambda0);
        MobileIconViewModelKairos$$ExternalSyntheticLambda3 mobileIconViewModelKairos$$ExternalSyntheticLambda3 = new MobileIconViewModelKairos$$ExternalSyntheticLambda3();
        mobileIconViewModelKairos$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.satelliteProvider$delegate = LazyKt__LazyJVMKt.lazy(mobileIconViewModelKairos$$ExternalSyntheticLambda3);
        final int i3 = 1;
        MobileIconViewModelKairos$$ExternalSyntheticLambda0 mobileIconViewModelKairos$$ExternalSyntheticLambda02 = new MobileIconViewModelKairos$$ExternalSyntheticLambda0(i3);
        mobileIconViewModelKairos$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(mobileIconViewModelKairos$$ExternalSyntheticLambda02);
        this.vmProvider = stateBuildState;
        final int i4 = 4;
        this.isVisible = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i4) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i5 = 5;
        this.icon = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i5) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i6 = 6;
        this.contentDescription = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i6) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i7 = 7;
        this.roaming = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i7) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i8 = 8;
        this.networkTypeIcon = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i8) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        this.networkTypeBackground = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i3) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i9 = 2;
        this.activityInVisible = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i9) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        this.activityOutVisible = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i2) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i10 = 3;
        this.activityContainerVisible = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj2;
                switch (i10) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
    }

    private final CarrierBasedSatelliteViewModelKairosImpl getSatelliteProvider() {
        return (CarrierBasedSatelliteViewModelKairosImpl) this.satelliteProvider$delegate.getValue();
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

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityContainerVisible() {
        return this.activityContainerVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityInVisible() {
        return this.activityInVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getActivityOutVisible() {
        return this.activityOutVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getIcon() {
        return this.icon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public MobileIconInteractorKairos getIconInteractor() {
        return this.iconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getNetworkTypeBackground() {
        return this.networkTypeBackground;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getNetworkTypeIcon() {
        return this.networkTypeIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State getRoaming() {
        return this.roaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public int getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State isVisible() {
        return this.isVisible;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
