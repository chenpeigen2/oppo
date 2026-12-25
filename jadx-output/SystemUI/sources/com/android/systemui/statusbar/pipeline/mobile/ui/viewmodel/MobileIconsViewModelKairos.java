package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.BooleansKt;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Deprecated;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsViewModelKairos implements KairosBuilder {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State activeSubscriptionId;
    private final AirplaneModeInteractor airplaneModeInteractor;
    private final ConnectivityConstants constants;
    private final Context context;
    private final State firstMobileSubShowingNetworkTypeIcon;
    private final Incremental icons;
    private final State iconsAreAllVisible;
    private final MobileIconsInteractorKairos interactor;
    private final State isStackable;

    @SuppressLint({"FlowExposedFromViewModel"})
    private final Flow isStackableFlow;
    private final TableLogBufferFactory logFactory;
    private final MobileViewLogger logger;
    private final State subscriptionIds;
    private final VerboseMobileViewLogger verboseLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Module {
        public static final Module INSTANCE = new Module();

        public final Set<KairosActivatable> bindKairosActivatable(Provider provider) {
            return SetsKt__SetsKt.emptySet();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedCommonViewModel$1, reason: invalid class name */
    public final class AnonymousClass1 implements MobileIconViewModelKairosCommon {
        public State activityContainerVisible;
        public State activityInVisible;
        public State activityOutVisible;
        public State commonViewModelState;
        public State contentDescription;
        public State icon;
        public MobileIconsViewModelKairos$trackedInteractor$1 iconInteractor;
        public State isVisible;
        public State networkTypeBackground;
        public State networkTypeIcon;
        public State roaming;
        public int subscriptionId;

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

        public final State getCommonViewModelState() {
            return this.commonViewModelState;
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
        public final State isVisible() {
            return this.isVisible;
        }

        public final State latest(Object obj, Function1 function1) {
            State state = this.commonViewModelState;
            MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19 mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19 = new MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19(1);
            mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19.f$0 = function1;
            mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19.f$1 = obj;
            VarHandle.storeStoreFence();
            return StateKt.flatMap(state, mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19);
        }
    }

    public static Incremental $r8$lambda$qodmPqE2RgNJZuyNFKpiovxJ3JQ(MobileIconsViewModelKairos mobileIconsViewModelKairos, BuildScope buildScope) {
        Incremental icons = mobileIconsViewModelKairos.interactor.getIcons();
        MobileIconsViewModelKairos$$ExternalSyntheticLambda5 mobileIconsViewModelKairos$$ExternalSyntheticLambda5 = new MobileIconsViewModelKairos$$ExternalSyntheticLambda5();
        mobileIconsViewModelKairos$$ExternalSyntheticLambda5.f$0 = mobileIconsViewModelKairos;
        VarHandle.storeStoreFence();
        return buildScope.applyLatestSpecForKey(IncrementalKt.mapValues(icons, mobileIconsViewModelKairos$$ExternalSyntheticLambda5), (Integer) null, TaggingKt.nameTag("MobileIconsViewModelKairos.icons"));
    }

    public MobileIconsViewModelKairos(MobileViewLogger mobileViewLogger, VerboseMobileViewLogger verboseMobileViewLogger, MobileIconsInteractorKairos mobileIconsInteractorKairos, AirplaneModeInteractor airplaneModeInteractor, ConnectivityConstants connectivityConstants, TableLogBufferFactory tableLogBufferFactory, Context context) {
        this.logger = mobileViewLogger;
        this.verboseLogger = verboseMobileViewLogger;
        this.interactor = mobileIconsInteractorKairos;
        this.airplaneModeInteractor = airplaneModeInteractor;
        this.constants = connectivityConstants;
        this.logFactory = tableLogBufferFactory;
        this.context = context;
        int i = 0;
        this.activeSubscriptionId = StateKt.map(mobileIconsInteractorKairos.getActiveDataIconInteractor(), new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(i));
        this.subscriptionIds = StateKt.map(mobileIconsInteractorKairos.getFilteredSubscriptions(), new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(2));
        MobileIconsViewModelKairos$$ExternalSyntheticLambda2 mobileIconsViewModelKairos$$ExternalSyntheticLambda2 = new MobileIconsViewModelKairos$$ExternalSyntheticLambda2(i);
        mobileIconsViewModelKairos$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        Incremental incrementalBuildIncremental = buildIncremental(mobileIconsViewModelKairos$$ExternalSyntheticLambda2);
        this.icons = incrementalBuildIncremental;
        MobileIconsViewModelKairos$$ExternalSyntheticLambda2 mobileIconsViewModelKairos$$ExternalSyntheticLambda22 = new MobileIconsViewModelKairos$$ExternalSyntheticLambda2(1);
        mobileIconsViewModelKairos$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.firstMobileSubShowingNetworkTypeIcon = buildState(mobileIconsViewModelKairos$$ExternalSyntheticLambda22);
        State stateFlatMap = StateKt.flatMap(incrementalBuildIncremental, new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(3));
        this.iconsAreAllVisible = stateFlatMap;
        State stateAllOf = BooleansKt.allOf(stateFlatMap, mobileIconsInteractorKairos.isStackable());
        this.isStackable = stateAllOf;
        this.isStackableFlow = KairosBuilderKt.buildColdConflatedFlow(this, stateAllOf);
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

    public final State getActiveSubscriptionId() {
        return this.activeSubscriptionId;
    }

    public final State getFirstMobileSubShowingNetworkTypeIcon() {
        return this.firstMobileSubShowingNetworkTypeIcon;
    }

    public final Incremental getIcons() {
        return this.icons;
    }

    public final MobileViewLogger getLogger() {
        return this.logger;
    }

    public final State getSubscriptionIds() {
        return this.subscriptionIds;
    }

    public final State isStackable() {
        return this.isStackable;
    }

    public final Flow isStackableFlow() {
        return this.isStackableFlow;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }

    @Deprecated
    public final ShadeCarrierGroupMobileIconViewModelKairos shadeCarrierGroupIcon(int i) {
        AnonymousClass1 anonymousClass1TrackedCommonViewModel = trackedCommonViewModel(i);
        return new ShadeCarrierGroupMobileIconViewModelKairos(anonymousClass1TrackedCommonViewModel, anonymousClass1TrackedCommonViewModel.getIconInteractor());
    }

    public final AnonymousClass1 trackedCommonViewModel(int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        MobileIconsViewModelKairos$trackedInteractor$1 mobileIconsViewModelKairos$trackedInteractor$1 = new MobileIconsViewModelKairos$trackedInteractor$1();
        Incremental icons = this.interactor.getIcons();
        final int i2 = 0;
        MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda0 mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda0 = new MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda0(0);
        mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        mobileIconsViewModelKairos$trackedInteractor$1.iconInteractorState = StateKt.map(icons, mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda0);
        mobileIconsViewModelKairos$trackedInteractor$1.tableLogBuffer = this.logFactory.getOrCreate(FullMobileConnectionRepository.Factory.Companion.tableBufferLogName(i), 100);
        mobileIconsViewModelKairos$trackedInteractor$1.subscriptionId = i;
        final int i3 = 10;
        mobileIconsViewModelKairos$trackedInteractor$1.activity = mobileIconsViewModelKairos$trackedInteractor$1.latest(new DataActivityModel(false, false), new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        Boolean bool = Boolean.FALSE;
        final int i4 = 11;
        mobileIconsViewModelKairos$trackedInteractor$1.mobileIsDefault = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i5 = 12;
        mobileIconsViewModelKairos$trackedInteractor$1.isDataConnected = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i5) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i6 = 13;
        mobileIconsViewModelKairos$trackedInteractor$1.isInService = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i6) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i7 = 14;
        mobileIconsViewModelKairos$trackedInteractor$1.isEmergencyOnly = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i7) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i8 = 15;
        mobileIconsViewModelKairos$trackedInteractor$1.isDataEnabled = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i8) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i9 = 16;
        mobileIconsViewModelKairos$trackedInteractor$1.alwaysShowDataRatIcon = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i9) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        SignalIconModel.Companion companion = SignalIconModel.Companion;
        final int i10 = 17;
        mobileIconsViewModelKairos$trackedInteractor$1.signalLevelIcon = mobileIconsViewModelKairos$trackedInteractor$1.latest(companion.getDEFAULT(), new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i11 = 18;
        mobileIconsViewModelKairos$trackedInteractor$1.networkTypeIconGroup = mobileIconsViewModelKairos$trackedInteractor$1.latest(new NetworkTypeIconModel.DefaultIcon(TelephonyIcons.G), new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        mobileIconsViewModelKairos$trackedInteractor$1.showSliceAttribution = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i12 = 19;
        mobileIconsViewModelKairos$trackedInteractor$1.isNonTerrestrial = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i12) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        String string = this.context.getString(R.string.mobile_provisioning_apn);
        mobileIconsViewModelKairos$trackedInteractor$1.defaultName = string;
        final int i13 = 20;
        mobileIconsViewModelKairos$trackedInteractor$1.networkName = mobileIconsViewModelKairos$trackedInteractor$1.latest(new NetworkNameModel.Default(string), new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i13) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i14 = 21;
        mobileIconsViewModelKairos$trackedInteractor$1.carrierName = mobileIconsViewModelKairos$trackedInteractor$1.latest(string, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i14) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i15 = 22;
        mobileIconsViewModelKairos$trackedInteractor$1.isSingleCarrier = mobileIconsViewModelKairos$trackedInteractor$1.latest(Boolean.TRUE, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i15) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i16 = 23;
        mobileIconsViewModelKairos$trackedInteractor$1.isRoaming = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i16) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i17 = 24;
        mobileIconsViewModelKairos$trackedInteractor$1.isForceHidden = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i17) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i18 = 25;
        mobileIconsViewModelKairos$trackedInteractor$1.isAllowedDuringAirplaneMode = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i18) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i19 = 26;
        mobileIconsViewModelKairos$trackedInteractor$1.carrierNetworkChangeActive = mobileIconsViewModelKairos$trackedInteractor$1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i19) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        VarHandle.storeStoreFence();
        anonymousClass1.iconInteractor = mobileIconsViewModelKairos$trackedInteractor$1;
        Incremental icons2 = getIcons();
        final int i20 = 1;
        MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda0 mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda02 = new MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda0(1);
        mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda02.f$0 = i;
        VarHandle.storeStoreFence();
        anonymousClass1.commonViewModelState = StateKt.map(icons2, mobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda02);
        anonymousClass1.subscriptionId = i;
        anonymousClass1.isVisible = anonymousClass1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i20) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i21 = 2;
        anonymousClass1.icon = anonymousClass1.latest(companion.getDEFAULT(), new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i21) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i22 = 3;
        anonymousClass1.contentDescription = anonymousClass1.latest(null, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i22) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i23 = 4;
        anonymousClass1.roaming = anonymousClass1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i23) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i24 = 5;
        anonymousClass1.networkTypeIcon = anonymousClass1.latest(null, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i24) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i25 = 6;
        anonymousClass1.networkTypeBackground = anonymousClass1.latest(null, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i25) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i26 = 7;
        anonymousClass1.activityInVisible = anonymousClass1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i26) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i27 = 8;
        anonymousClass1.activityOutVisible = anonymousClass1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i27) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        final int i28 = 9;
        anonymousClass1.activityContainerVisible = anonymousClass1.latest(bool, new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i28) {
                    case 0:
                        return ((MobileIconInteractorKairos) obj).getShowSliceAttribution();
                    case 1:
                        return ((MobileIconViewModelKairosCommon) obj).isVisible();
                    case 2:
                        return ((MobileIconViewModelKairosCommon) obj).getIcon();
                    case 3:
                        return ((MobileIconViewModelKairosCommon) obj).getContentDescription();
                    case 4:
                        return ((MobileIconViewModelKairosCommon) obj).getRoaming();
                    case 5:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeIcon();
                    case 6:
                        return ((MobileIconViewModelKairosCommon) obj).getNetworkTypeBackground();
                    case 7:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityInVisible();
                    case 8:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityOutVisible();
                    case 9:
                        return ((MobileIconViewModelKairosCommon) obj).getActivityContainerVisible();
                    case 10:
                        return ((MobileIconInteractorKairos) obj).getActivity();
                    case 11:
                        return ((MobileIconInteractorKairos) obj).getMobileIsDefault();
                    case 12:
                        return ((MobileIconInteractorKairos) obj).isDataConnected();
                    case 13:
                        return ((MobileIconInteractorKairos) obj).isInService();
                    case 14:
                        return ((MobileIconInteractorKairos) obj).isEmergencyOnly();
                    case 15:
                        return ((MobileIconInteractorKairos) obj).isDataEnabled();
                    case 16:
                        return ((MobileIconInteractorKairos) obj).getAlwaysShowDataRatIcon();
                    case 17:
                        return ((MobileIconInteractorKairos) obj).getSignalLevelIcon();
                    case 18:
                        return ((MobileIconInteractorKairos) obj).getNetworkTypeIconGroup();
                    case 19:
                        return ((MobileIconInteractorKairos) obj).isNonTerrestrial();
                    case 20:
                        return ((MobileIconInteractorKairos) obj).getNetworkName();
                    case 21:
                        return ((MobileIconInteractorKairos) obj).getCarrierName();
                    case 22:
                        return ((MobileIconInteractorKairos) obj).isSingleCarrier();
                    case 23:
                        return ((MobileIconInteractorKairos) obj).isRoaming();
                    case 24:
                        return ((MobileIconInteractorKairos) obj).isForceHidden();
                    case 25:
                        return ((MobileIconInteractorKairos) obj).isAllowedDuringAirplaneMode();
                    default:
                        return ((MobileIconInteractorKairos) obj).getCarrierNetworkChangeActive();
                }
            }
        });
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Deprecated
    public final LocationBasedMobileViewModelKairos viewModelForSub(int i, StatusBarLocation statusBarLocation) {
        AnonymousClass1 anonymousClass1TrackedCommonViewModel = trackedCommonViewModel(i);
        return LocationBasedMobileViewModelKairos.Companion.viewModelForLocation(anonymousClass1TrackedCommonViewModel, anonymousClass1TrackedCommonViewModel.getIconInteractor(), this.verboseLogger, statusBarLocation);
    }
}
