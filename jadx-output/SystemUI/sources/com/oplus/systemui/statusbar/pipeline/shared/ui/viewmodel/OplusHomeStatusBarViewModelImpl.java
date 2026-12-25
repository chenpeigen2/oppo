package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.content.Context;
import android.graphics.RectF;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.model.StatusBarDisableFlagsVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.StatusBarOperatorNameViewModel;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.statusbar.clock.ClockSecondsController;
import com.oplus.systemui.statusbar.phone.fragment.CollapsedStatusBarViewModelEx;
import com.oplus.systemui.statusbar.pipeline.shared.domain.interactor.StatClockSeedlingInteractor;
import com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel;
import com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHomeStatusBarViewModelImpl implements OplusHomeStatusBarViewModel, HomeStatusBarViewModel {
    public static final Companion Companion = new Companion();
    private static final String KEY_CARRIER_INFO_SWITCH_SETTINGS = "carrier_info_settings_show";
    private static final String TAG = "OplusHomeStatusBarViewModel";
    private final StateFlow animationState;
    private final Flow areNotificationIconsAllowed;
    private final ClockSecondsController clockSecondsController;
    private final Context context;
    private final StateFlow displaySlotSettings;
    private final MutableStateFlow hasFullscreenPrivacyIcon;
    private final Flow hideSecBySeeding;
    private final HomeStatusBarViewModel homeStatusBarViewModel;
    private final Flow isClockVisibleWithSeedling;
    private final Flow isDynamicIconVisible;
    private final Flow isNotificationIconContainerVisible;
    private final Flow isPromptViewVisible;
    private final Flow isSeedlingContainerVisible;
    private final Flow isShowOperatorNameFeature;
    private final MutableStateFlow minutesArea;
    private final MobileConnectionsRepository mobileConnectionsRepository;
    private final MobileIconsInteractor mobileIconsInteractor;
    private final StateFlow operatorNameForDisplaySlot;
    private final OplusStatusBarOperatorNameViewModel oplusOperatorNameViewModel;
    private final Flow oplusShouldShowOperatorName;
    private final MutableStateFlow secArea;
    private final SecureSettings secureSettings;
    private final Flow seedlingChipVisibility;
    private final Flow seedlingIntersectsMinutesArea;
    private final OplusSeparateNotificationAndQSEx separateNotificationAndQSEx;
    private final ShouldShowForDisplay shouldShowForDisplay;
    private final Flow shouldShowOperatorNameView;
    private final StatClockSeedlingInteractor statClockSeedlingInteractor;
    private final Flow statusBarClockShowSeconds;
    private final Lazy statusBarStateController;
    private final CollapsedStatusBarViewModelEx statusBarViewModelEx;
    private final StateFlow systemInfoCombinedVis;
    private final TableLogBuffer tableLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OplusHomeStatusBarViewModelFactoryImpl extends OplusHomeStatusBarViewModel.OplusHomeStatusBarViewModelFactory {
        @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel.OplusHomeStatusBarViewModelFactory
        /* synthetic */ OplusHomeStatusBarViewModel create(HomeStatusBarViewModel homeStatusBarViewModel);

        @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel.OplusHomeStatusBarViewModelFactory
        OplusHomeStatusBarViewModelImpl create(HomeStatusBarViewModel homeStatusBarViewModel);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$isClockVisibleWithSeedling$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (VisibilityModel) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VisibilityModel visibilityModel = (VisibilityModel) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new VisibilityModel((visibilityModel.getVisibility() != 0 || z) ? 4 : 0, visibilityModel.getShouldAnimateChange());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$isNotificationIconContainerVisible$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C22851 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        public C22851(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            C22851 c22851 = OplusHomeStatusBarViewModelImpl.this.new C22851((Continuation) obj3);
            c22851.L$0 = (VisibilityModel) obj;
            c22851.Z$0 = zBooleanValue;
            return c22851.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VisibilityModel visibilityModel = (VisibilityModel) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusHomeStatusBarViewModelImpl oplusHomeStatusBarViewModelImpl = OplusHomeStatusBarViewModelImpl.this;
            boolean z2 = visibilityModel.getVisibility() == 0 && !z;
            oplusHomeStatusBarViewModelImpl.getClass();
            return visibilityModel.copy(z2 ? 0 : 8, visibilityModel.getShouldAnimateChange());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$isPromptViewVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C22861 extends SuspendLambda implements Function5 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C22861(Continuation continuation) {
            super(5, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            C22861 c22861 = OplusHomeStatusBarViewModelImpl.this.new C22861((Continuation) obj5);
            c22861.L$0 = (VisibilityModel) obj;
            c22861.Z$0 = zBooleanValue;
            c22861.Z$1 = zBooleanValue2;
            c22861.L$1 = (StatusBarDisableFlagsVisibilityModel) obj4;
            return c22861.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VisibilityModel visibilityModel = (VisibilityModel) this.L$0;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            StatusBarDisableFlagsVisibilityModel statusBarDisableFlagsVisibilityModel = (StatusBarDisableFlagsVisibilityModel) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusHomeStatusBarViewModelImpl oplusHomeStatusBarViewModelImpl = OplusHomeStatusBarViewModelImpl.this;
            boolean z3 = visibilityModel.getVisibility() == 0 && z && !z2;
            oplusHomeStatusBarViewModelImpl.getClass();
            return new VisibilityModel(z3 ? 0 : 8, statusBarDisableFlagsVisibilityModel.getAnimate());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$isSeedlingContainerVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C22871 extends SuspendLambda implements Function6 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        public C22871(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
            C22871 c22871 = OplusHomeStatusBarViewModelImpl.this.new C22871((Continuation) obj6);
            c22871.Z$0 = zBooleanValue;
            c22871.L$0 = (Pair) obj2;
            c22871.Z$1 = zBooleanValue2;
            c22871.L$1 = (StatusBarDisableFlagsVisibilityModel) obj4;
            c22871.Z$2 = zBooleanValue3;
            return c22871.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Pair pair = (Pair) this.L$0;
            boolean z2 = this.Z$1;
            StatusBarDisableFlagsVisibilityModel statusBarDisableFlagsVisibilityModel = (StatusBarDisableFlagsVisibilityModel) this.L$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            StatusBarStateControllerImpl statusBarStateControllerImpl = (StatusBarStateControllerImpl) OplusHomeStatusBarViewModelImpl.this.statusBarStateController.get();
            boolean z4 = statusBarStateControllerImpl != null && statusBarStateControllerImpl.mIsExpanded;
            SeedlingPluginManager.Companion companion = SeedlingPluginManager.Companion;
            boolean z5 = ((companion.isSupportCapsuleFake(OplusHomeStatusBarViewModelImpl.this.context) && z4) || z3) ? false : true;
            boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
            boolean animate = statusBarDisableFlagsVisibilityModel.getAnimate();
            boolean zIsSupportLAStateTransition = companion.isSupportLAStateTransition(OplusHomeStatusBarViewModelImpl.this.context);
            boolean z6 = z && !zBooleanValue && zBooleanValue2 && !z2 && !z3 && (statusBarDisableFlagsVisibilityModel.getAreNotificationIconsAllowed() || (animate && zIsSupportLAStateTransition));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("seedling binderVisible:", " iconsAllowed:", " animate:", z6, statusBarDisableFlagsVisibilityModel.getAreNotificationIconsAllowed());
                KeyguardLogger$$ExternalSyntheticOutline0.m(" supportLAStateTransition:", " shouldStatusBarBeVisible:", sbM, animate, zIsSupportLAStateTransition);
                KeyguardLogger$$ExternalSyntheticOutline0.m(" anyChipVisible:", " canShowChips:", sbM, z, zBooleanValue);
                KeyguardLogger$$ExternalSyntheticOutline0.m(" miniCapsuleShowing:", " hasFullscreenPrivacyIcon:", sbM, zBooleanValue2, z2);
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusHomeStatusBarViewModel-->", "SystemUi--Statusbar", sbM, z3);
            }
            OplusHomeStatusBarViewModelImpl.this.getClass();
            return new VisibilityModel(z6 ? 0 : 4, statusBarDisableFlagsVisibilityModel.getAnimate() && z5);
        }
    }

    public OplusHomeStatusBarViewModelImpl(HomeStatusBarViewModel homeStatusBarViewModel, Context context, int i, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, HomeStatusBarInteractor homeStatusBarInteractor, StatusBarVisibilityInteractor statusBarVisibilityInteractor, OngoingActivityChipsViewModel ongoingActivityChipsViewModel, AirplaneModeInteractor airplaneModeInteractor, MobileIconsInteractor mobileIconsInteractor, MobileConnectionsRepository mobileConnectionsRepository, TableLogBufferFactory tableLogBufferFactory, SystemStatusEventAnimationInteractor systemStatusEventAnimationInteractor, CollapsedStatusBarViewModelEx collapsedStatusBarViewModelEx, Lazy lazy, OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx, SecureSettings secureSettings, SelectedUserInteractor selectedUserInteractor, ShouldShowForDisplay shouldShowForDisplay, StatClockSeedlingInteractor statClockSeedlingInteractor, ClockSecondsController clockSecondsController) {
        Continuation continuation;
        Flow flowDistinctUntilChanged;
        Flow flowCombine;
        Flow flowFlowOf;
        this.homeStatusBarViewModel = homeStatusBarViewModel;
        this.context = context;
        this.mobileIconsInteractor = mobileIconsInteractor;
        this.mobileConnectionsRepository = mobileConnectionsRepository;
        this.statusBarViewModelEx = collapsedStatusBarViewModelEx;
        this.statusBarStateController = lazy;
        this.separateNotificationAndQSEx = oplusSeparateNotificationAndQSEx;
        this.secureSettings = secureSettings;
        this.shouldShowForDisplay = shouldShowForDisplay;
        this.statClockSeedlingInteractor = statClockSeedlingInteractor;
        this.clockSecondsController = clockSecondsController;
        TableLogBuffer orCreate = tableLogBufferFactory.getOrCreate("HomeStatusBarViewModelTableLog[" + i + "]", 200);
        this.tableLogger = orCreate;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1(2, null)));
        this.isShowOperatorNameFeature = flowDistinctUntilChanged2;
        Flow flowTransformLatest = FlowKt.transformLatest(flowDistinctUntilChanged2, new OplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1(null, selectedUserInteractor, this));
        CoroutineScope settingsScope = secureSettings.getSettingsScope();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowTransformLatest, settingsScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.displaySlotSettings = stateFlowStateIn;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.flowOn(FlowKt.transformLatest(stateFlowStateIn, new OplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$2(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.operatorNameForDisplaySlot = stateFlowStateIn2;
        this.oplusOperatorNameViewModel = new OplusStatusBarOperatorNameViewModel(stateFlowStateIn2, mobileIconsInteractor);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.minutesArea = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.secArea = MutableStateFlow2;
        this.hideSecBySeeding = !shouldShowForDisplay.getShowSeedling() ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.distinctUntilChanged(FlowKt.combine(statClockSeedlingInteractor.getSeedlingState(), MutableStateFlow2, new OplusHomeStatusBarViewModelImpl$hideSecBySeeding$1(this, null)));
        Flow flowFlowOf2 = !shouldShowForDisplay.getShowSeedling() ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.distinctUntilChanged(FlowKt.combine(statClockSeedlingInteractor.getSeedlingState(), MutableStateFlow, new OplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1(this, null)));
        this.seedlingIntersectsMinutesArea = flowFlowOf2;
        this.statusBarClockShowSeconds = clockSecondsController.getShowSeconds();
        if (shouldShowForDisplay.getShowSeedling()) {
            continuation = null;
            flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(isClockVisible(), flowFlowOf2, new AnonymousClass1(3, null)));
        } else {
            flowDistinctUntilChanged = isClockVisible();
            continuation = null;
        }
        this.isClockVisibleWithSeedling = FlowKt.flowOn(flowDistinctUntilChanged, coroutineDispatcher);
        Flow flowCombine2 = FlowKt.combine(airplaneModeInteractor.isAirplaneMode(), stateFlowStateIn, new OplusHomeStatusBarViewModelImpl$oplusShouldShowOperatorName$1(3, continuation));
        this.oplusShouldShowOperatorName = flowCombine2;
        this.shouldShowOperatorNameView = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(statusBarVisibilityInteractor.getShouldHomeStatusBarBeVisible(), homeStatusBarInteractor.getVisibilityViaDisableFlags(), flowCombine2, collapsedStatusBarViewModelEx.getMiniCapsuleShowing(), new OplusHomeStatusBarViewModelImpl$shouldShowOperatorNameView$1(5, continuation))), orCreate, "", "oplus_showOperatorName", false), coroutineDispatcher);
        this.isNotificationIconContainerVisible = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(!shouldShowForDisplay.getShowNotify() ? FlowKt.flowOf(new VisibilityModel(8, false)) : FlowKt.combine(homeStatusBarViewModel.isNotificationIconContainerVisible(), collapsedStatusBarViewModelEx.getMiniCapsuleShowing(), new C22851(null))), orCreate, "oplus_notifContainer", new VisibilityModel(4, false)), coroutineDispatcher);
        StateFlow systemInfoCombinedVis = homeStatusBarViewModel.getSystemInfoCombinedVis();
        OplusHomeStatusBarViewModelImpl$special$$inlined$map$1 oplusHomeStatusBarViewModelImpl$special$$inlined$map$1 = new OplusHomeStatusBarViewModelImpl$special$$inlined$map$1(0);
        oplusHomeStatusBarViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = systemInfoCombinedVis;
        VarHandle.storeStoreFence();
        this.systemInfoCombinedVis = FlowKt.stateIn(FlowKt.distinctUntilChanged(oplusHomeStatusBarViewModelImpl$special$$inlined$map$1), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), homeStatusBarViewModel.getSystemInfoCombinedVis().getValue());
        this.isPromptViewVisible = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(!shouldShowForDisplay.getShowPrompt() ? FlowKt.flowOf(new VisibilityModel(8, false)) : FlowKt.combine(isNotificationIconContainerVisible(), collapsedStatusBarViewModelEx.getShouldShowPromptView(), collapsedStatusBarViewModelEx.getMiniCapsuleShowing(), homeStatusBarInteractor.getVisibilityViaDisableFlags(), new C22861(null))), orCreate, "promptView", new VisibilityModel(8, false)), coroutineDispatcher);
        Boolean bool = Boolean.FALSE;
        this.hasFullscreenPrivacyIcon = StateFlowKt.MutableStateFlow(bool);
        if (shouldShowForDisplay.getShowStatusBarChip()) {
            flowCombine = FlowKt.combine(ongoingActivityChipsViewModel.getChips(), statusBarVisibilityInteractor.getCanShowOngoingActivityChips(), new OplusHomeStatusBarViewModelImpl$seedlingChipVisibility$2(3, null));
        } else {
            StateFlow canShowOngoingActivityChips = statusBarVisibilityInteractor.getCanShowOngoingActivityChips();
            OplusHomeStatusBarViewModelImpl$special$$inlined$map$1 oplusHomeStatusBarViewModelImpl$special$$inlined$map$12 = new OplusHomeStatusBarViewModelImpl$special$$inlined$map$1(1);
            oplusHomeStatusBarViewModelImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = canShowOngoingActivityChips;
            VarHandle.storeStoreFence();
            flowCombine = oplusHomeStatusBarViewModelImpl$special$$inlined$map$12;
        }
        this.seedlingChipVisibility = flowCombine;
        this.isSeedlingContainerVisible = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(!shouldShowForDisplay.getShowSeedling() ? FlowKt.flowOf(new VisibilityModel(4, false)) : FlowKt.combine(statusBarVisibilityInteractor.getShouldHomeStatusBarBeVisible(), flowCombine, collapsedStatusBarViewModelEx.getMiniCapsuleShowing(), homeStatusBarInteractor.getVisibilityViaDisableFlags(), getHasFullscreenPrivacyIcon(), new C22871(null))), orCreate, "seedlingContainer", new VisibilityModel(4, false)), coroutineDispatcher);
        Flow visibilityViaDisableFlags = homeStatusBarInteractor.getVisibilityViaDisableFlags();
        OplusHomeStatusBarViewModelImpl$special$$inlined$map$1 oplusHomeStatusBarViewModelImpl$special$$inlined$map$13 = new OplusHomeStatusBarViewModelImpl$special$$inlined$map$1(3);
        oplusHomeStatusBarViewModelImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = visibilityViaDisableFlags;
        VarHandle.storeStoreFence();
        this.areNotificationIconsAllowed = FlowKt.flowOn(FlowKt.distinctUntilChanged(oplusHomeStatusBarViewModelImpl$special$$inlined$map$13), coroutineDispatcher);
        if (shouldShowForDisplay.getShowDynamic()) {
            StateFlow systemInfoCombinedVis2 = getSystemInfoCombinedVis();
            OplusHomeStatusBarViewModelImpl$special$$inlined$map$1 oplusHomeStatusBarViewModelImpl$special$$inlined$map$14 = new OplusHomeStatusBarViewModelImpl$special$$inlined$map$1(2);
            oplusHomeStatusBarViewModelImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = systemInfoCombinedVis2;
            VarHandle.storeStoreFence();
            flowFlowOf = oplusHomeStatusBarViewModelImpl$special$$inlined$map$14;
        } else {
            flowFlowOf = FlowKt.flowOf(bool);
        }
        this.isDynamicIconVisible = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(flowFlowOf), orCreate, "", "dynamicIcon", false), coroutineDispatcher);
        this.animationState = systemStatusEventAnimationInteractor.getAnimationState();
    }

    public static final boolean access$intersectsSeedling(OplusHomeStatusBarViewModelImpl oplusHomeStatusBarViewModelImpl, List list, Pair pair) {
        oplusHomeStatusBarViewModelImpl.getClass();
        return (pair == null || list.isEmpty() || !HiddenIconDispatcher.Companion.isInAreas(new ArrayList<>(list), pair)) ? false : true;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel, com.android.systemui.lifecycle.Activatable
    public Object activate(Continuation continuation) {
        return this.homeStatusBarViewModel.activate(continuation);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public StateFlow getAnimationState() {
        return this.animationState;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public AppHandlesViewModel.Factory getAppHandlesViewModelFactory() {
        return this.homeStatusBarViewModel.getAppHandlesViewModelFactory();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public Flow getAreNotificationIconsAllowed() {
        return this.areNotificationIconsAllowed;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getAreNotificationsLightsOut() {
        return this.homeStatusBarViewModel.getAreNotificationsLightsOut();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public IsAreaDark getAreaDark() {
        return this.homeStatusBarViewModel.getAreaDark();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getAreaTint() {
        return this.homeStatusBarViewModel.getAreaTint();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getContentArea() {
        return this.homeStatusBarViewModel.getContentArea();
    }

    public final StateFlow getDisplaySlotSettings() {
        return this.displaySlotSettings;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public MutableStateFlow getHasFullscreenPrivacyIcon() {
        return this.hasFullscreenPrivacyIcon;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public boolean getHasStatusBarNotifications() {
        return this.homeStatusBarViewModel.getHasStatusBarNotifications();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public Flow getHideSecBySeeding() {
        return this.hideSecBySeeding;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getIconBlockList() {
        return this.homeStatusBarViewModel.getIconBlockList();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StateFlow getMediaProjectionStopDialogDueToCallEndedState() {
        return this.homeStatusBarViewModel.getMediaProjectionStopDialogDueToCallEndedState();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public ChipsVisibilityModel getOngoingActivityChips() {
        return this.homeStatusBarViewModel.getOngoingActivityChips();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StatusBarOperatorNameViewModel getOperatorNameViewModel() {
        return this.oplusOperatorNameViewModel;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public List<QuickActionChipModel> getPopupChips() {
        return this.homeStatusBarViewModel.getPopupChips();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getShouldShowOperatorNameView() {
        return this.shouldShowOperatorNameView;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StatusBarBoundsViewModel.Factory getStatusBarBoundsViewModelFactory() {
        return this.homeStatusBarViewModel.getStatusBarBoundsViewModelFactory();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public Flow getStatusBarClockShowSeconds() {
        return this.statusBarClockShowSeconds;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StateFlow getSystemInfoCombinedVis() {
        return this.systemInfoCombinedVis;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public SystemStatusIconBlocklistInteractor getSystemStatusIconBlockListInteractor() {
        return this.homeStatusBarViewModel.getSystemStatusIconBlockListInteractor();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public SystemStatusIconsViewModel.Factory getSystemStatusIconsViewModelFactory() {
        return this.homeStatusBarViewModel.getSystemStatusIconsViewModelFactory();
    }

    public final TableLogBuffer getTableLogger() {
        return this.tableLogger;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getTransitionFromLockscreenToDreamStartedEvent() {
        return this.homeStatusBarViewModel.getTransitionFromLockscreenToDreamStartedEvent();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public BatteryViewModel.BasedOnUserSetting.Factory getUnifiedBatteryViewModel() {
        return this.homeStatusBarViewModel.getUnifiedBatteryViewModel();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public boolean getUseDesktopStatusBar() {
        return this.homeStatusBarViewModel.getUseDesktopStatusBar();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow isClockVisible() {
        return this.homeStatusBarViewModel.isClockVisible();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public Flow isClockVisibleWithSeedling() {
        return this.isClockVisibleWithSeedling;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public Flow isDynamicIconVisible() {
        return this.isDynamicIconVisible;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StateFlow isHomeStatusBarAllowed() {
        return this.homeStatusBarViewModel.isHomeStatusBarAllowed();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow isNotificationIconContainerVisible() {
        return this.isNotificationIconContainerVisible;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public Flow isPromptViewVisible() {
        return this.isPromptViewVisible;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public Flow isSeedlingContainerVisible() {
        return this.isSeedlingContainerVisible;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StateFlow isTransitioningFromLockscreenToOccluded() {
        return this.homeStatusBarViewModel.isTransitioningFromLockscreenToOccluded();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel
    public void notifyClockLayoutAreasChanged(Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2) {
        if (!Intrinsics.areEqual(this.minutesArea.getValue(), pair)) {
            this.minutesArea.setValue(pair);
        }
        if (Intrinsics.areEqual(this.secArea.getValue(), pair2)) {
            return;
        }
        this.secArea.setValue(pair2);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel, com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public void onChipBoundsChanged(String str, RectF rectF) {
        this.homeStatusBarViewModel.onChipBoundsChanged(str, rectF);
    }
}
