package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.content.res.Resources;
import android.graphics.RectF;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TrackGroupUtils;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.display.domain.interactor.ShadeExpansionTargetDisplayInteractor;
import com.android.systemui.shade.domain.interactor.DisplayAwareShadeElementToggleInteractor;
import com.android.systemui.shade.domain.interactor.NotificationShadeElement;
import com.android.systemui.shade.domain.interactor.QSShadeElement;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.domain.interactor.ScrollToTopInteractor;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel;
import com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel;
import com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarContentInsetsViewModel;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.icon.domain.interactor.StatusBarNotificationIconsInteractor;
import com.android.systemui.statusbar.phone.domain.interactor.DarkIconInteractor;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.phone.domain.interactor.LightsOutInteractor;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarIconBlockListInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.model.StatusBarDisableFlagsVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SystemInfoCombinedVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.statusbar.quickactions.ime.domain.interactor.ImeIndicatorChipInteractor;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipsViewModel;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.SystemStatusIconBlocklistInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HomeStatusBarViewModelImpl extends HydratedActivatable implements HomeStatusBarViewModel {
    private static final String COL_LOCK_TO_OCCLUDED = "Lock->Occluded";
    private static final String COL_NOTIF_LIGHTS_OUT = "notifLightsOut";
    private static final String COL_PREFIX_CLOCK = "clock";
    private static final String COL_PREFIX_NOTIF_CONTAINER = "notifContainer";
    private static final String COL_PREFIX_SYSTEM_INFO = "systemInfo";
    private static final String COL_SHOW_OPERATOR_NAME = "showOperatorName";
    private static final String TAG = "HomeStatusBarViewModel";
    private static final String TRACK_GROUP = "StatusBar";
    private final AppHandlesViewModel.Factory appHandlesViewModelFactory;
    private final Flow areNotificationsLightsOut;
    private final ReadOnlyProperty areaDark$delegate;
    private final Flow areaTint;
    private final StateFlow chipsVisibilityModel;
    private final Flow contentArea;
    private final DisplayAwareShadeElementToggleInteractor displayAwareShadeElementToggleInteractor;
    private final Flow hasOngoingActivityChips;
    private final ReadOnlyProperty hasStatusBarNotifications$delegate;
    private final Flow iconBlockList;
    private final ImeIndicatorChipInteractor imeIndicatorChipInteractor;
    private final Flow isAnyChipVisible;
    private final Flow isClockVisible;
    private final StateFlow isHomeStatusBarAllowed;
    private final Flow isNotificationIconContainerVisible;
    private final ReadOnlyProperty isNotificationsChipClickable$delegate;
    private final ReadOnlyProperty isNotificationsChipHighlighted$delegate;
    private final ReadOnlyProperty isQuickSettingsChipClickable$delegate;
    private final ReadOnlyProperty isQuickSettingsChipHighlighted$delegate;
    private final ReadOnlyProperty isSignOutButtonVisible$delegate;
    private final Flow isSystemInfoVisible;
    private final StateFlow isTransitioningFromLockscreenToOccluded;
    private final LogBuffer logger;
    private final StateFlow mediaProjectionStopDialogDueToCallEndedState;
    private final NotificationShadeElement notificationElement;
    private final ReadOnlyProperty ongoingActivityChips$delegate;
    private final OngoingActivityChipsViewModel ongoingActivityChipsViewModel;
    private final StatusBarOperatorNameViewModel operatorNameViewModel;
    private final QSShadeElement qsShadeElement;
    private final Resources resources;
    private final ScrollToTopInteractor scrollToTopInteractor;
    private final ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor;
    private final ShadeInteractor shadeInteractor;
    private final ShouldShowForDisplay shouldShowForDisplay;
    private final Flow shouldShowOperatorNameView;
    private final StatusBarBoundsViewModel.Factory statusBarBoundsViewModelFactory;
    private final Lazy statusBarPopupChips$delegate;
    private final StateFlow systemInfoCombinedVis;
    private final SystemStatusIconBlocklistInteractor systemStatusIconBlockListInteractor;
    private final SystemStatusIconsViewModel.Factory systemStatusIconsViewModelFactory;
    private final TableLogBuffer tableLogger;
    public final int thisDisplayId;
    private final Flow transitionFromLockscreenToDreamStartedEvent;
    private final StatusBarChipsUiEventLogger uiEventLogger;
    private final BatteryViewModel.BasedOnUserSetting.Factory unifiedBatteryViewModel;
    private final ReadOnlyProperty useDesktopStatusBar$delegate;
    private final UserLogoutInteractor userLogoutInteractor;
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(HomeStatusBarViewModelImpl.class, "areaDark", "getAreaDark()Lcom/android/systemui/statusbar/phone/domain/interactor/IsAreaDark;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, HomeStatusBarViewModelImpl.class, "useDesktopStatusBar", "getUseDesktopStatusBar()Z", 0), new PropertyReference1Impl(HomeStatusBarViewModelImpl.class, "isQuickSettingsChipHighlighted", "isQuickSettingsChipHighlighted()Z", 0), new PropertyReference1Impl(HomeStatusBarViewModelImpl.class, "isNotificationsChipHighlighted", "isNotificationsChipHighlighted()Z", 0), new PropertyReference1Impl(HomeStatusBarViewModelImpl.class, "hasStatusBarNotifications", "getHasStatusBarNotifications()Z", 0), new PropertyReference1Impl(HomeStatusBarViewModelImpl.class, "isNotificationsChipClickable", "isNotificationsChipClickable()Z", 0), new PropertyReference1Impl(HomeStatusBarViewModelImpl.class, "isQuickSettingsChipClickable", "isQuickSettingsChipClickable()Z", 0), new PropertyReference1Impl(HomeStatusBarViewModelImpl.class, "ongoingActivityChips", "getOngoingActivityChips()Lcom/android/systemui/statusbar/pipeline/shared/ui/model/ChipsVisibilityModel;", 0), new PropertyReference1Impl(HomeStatusBarViewModelImpl.class, "isSignOutButtonVisible", "isSignOutButtonVisible()Z", 0)};
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface HomeStatusBarViewModelFactoryImpl extends HomeStatusBarViewModel.HomeStatusBarViewModelFactory {
        @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel.HomeStatusBarViewModelFactory
        /* synthetic */ HomeStatusBarViewModel create();

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel.HomeStatusBarViewModelFactory
        HomeStatusBarViewModelImpl create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$isClockVisible$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass1 anonymousClass1 = HomeStatusBarViewModelImpl.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$0 = (StatusBarDisableFlagsVisibilityModel) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            StatusBarDisableFlagsVisibilityModel statusBarDisableFlagsVisibilityModel = (StatusBarDisableFlagsVisibilityModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z2 = HomeStatusBarViewModelImpl.this.shouldShowForDisplay.getShowClock() && z && statusBarDisableFlagsVisibilityModel.isClockAllowed;
            HomeStatusBarViewModelImpl.this.getClass();
            return new VisibilityModel(z2 ? 0 : 4, statusBarDisableFlagsVisibilityModel.getAnimate());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$isNotificationIconContainerVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C16621 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C16621(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C16621 c16621 = HomeStatusBarViewModelImpl.this.new C16621((Continuation) obj4);
            c16621.Z$0 = zBooleanValue;
            c16621.Z$1 = zBooleanValue2;
            c16621.L$0 = (StatusBarDisableFlagsVisibilityModel) obj3;
            return c16621.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            StatusBarDisableFlagsVisibilityModel statusBarDisableFlagsVisibilityModel = (StatusBarDisableFlagsVisibilityModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z3 = !z2 && z && statusBarDisableFlagsVisibilityModel.getAreNotificationIconsAllowed();
            HomeStatusBarViewModelImpl homeStatusBarViewModelImpl = HomeStatusBarViewModelImpl.this;
            Companion companion = HomeStatusBarViewModelImpl.Companion;
            homeStatusBarViewModelImpl.getClass();
            return new VisibilityModel(z3 ? 0 : 8, statusBarDisableFlagsVisibilityModel.getAnimate());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C16631 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16631(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeStatusBarViewModelImpl.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C05512 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ HomeStatusBarViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05512(HomeStatusBarViewModelImpl homeStatusBarViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = homeStatusBarViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05512(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05512) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = this.this$0.uiEventLogger;
                    StateFlow stateFlow = this.this$0.chipsVisibilityModel;
                    this.label = 1;
                    if (statusBarChipsUiEventLogger.hydrateUiEventLogging(stateFlow, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = HomeStatusBarViewModelImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (HomeStatusBarViewModelImpl.this.shouldShowForDisplay.getShowStatusBarChip()) {
                    BuildersKt.launch$default(coroutineScope, null, null, new C05512(HomeStatusBarViewModelImpl.this, null), 3);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public HomeStatusBarViewModelImpl(int i, BatteryViewModel.BasedOnUserSetting.Factory factory, SystemStatusIconsViewModel.Factory factory2, StatusBarBoundsViewModel.Factory factory3, AppHandlesViewModel.Factory factory4, LogBufferFactory logBufferFactory, TableLogBufferFactory tableLogBufferFactory, Resources resources, HomeStatusBarInteractor homeStatusBarInteractor, HomeStatusBarIconBlockListInteractor homeStatusBarIconBlockListInteractor, LightsOutInteractor lightsOutInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, DesktopInteractor desktopInteractor, DarkIconInteractor darkIconInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, StatusBarNotificationIconsInteractor statusBarNotificationIconsInteractor, StatusBarVisibilityInteractor statusBarVisibilityInteractor, StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, ShadeExpansionTargetDisplayInteractor shadeExpansionTargetDisplayInteractor, DisplayAwareShadeElementToggleInteractor displayAwareShadeElementToggleInteractor, QSShadeElement qSShadeElement, NotificationShadeElement notificationShadeElement, ImeIndicatorChipInteractor imeIndicatorChipInteractor, ShareToAppChipViewModel shareToAppChipViewModel, OngoingActivityChipsViewModel ongoingActivityChipsViewModel, StatusBarPopupChipsViewModel.Factory factory5, SystemStatusEventAnimationInteractor systemStatusEventAnimationInteractor, StatusBarContentInsetsViewModel statusBarContentInsetsViewModel, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, DeviceProvisioningInteractor deviceProvisioningInteractor, UserLogoutInteractor userLogoutInteractor, ScrollToTopInteractor scrollToTopInteractor, ShouldShowForDisplay shouldShowForDisplay) {
        Flow flowOnEach;
        super(2, null, true);
        this.thisDisplayId = i;
        this.unifiedBatteryViewModel = factory;
        this.systemStatusIconsViewModelFactory = factory2;
        this.statusBarBoundsViewModelFactory = factory3;
        this.appHandlesViewModelFactory = factory4;
        this.resources = resources;
        this.operatorNameViewModel = statusBarOperatorNameViewModel;
        this.shadeInteractor = shadeInteractor;
        this.shadeExpansionTargetDisplayInteractor = shadeExpansionTargetDisplayInteractor;
        this.displayAwareShadeElementToggleInteractor = displayAwareShadeElementToggleInteractor;
        this.qsShadeElement = qSShadeElement;
        this.notificationElement = notificationShadeElement;
        this.imeIndicatorChipInteractor = imeIndicatorChipInteractor;
        this.ongoingActivityChipsViewModel = ongoingActivityChipsViewModel;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        this.userLogoutInteractor = userLogoutInteractor;
        this.scrollToTopInteractor = scrollToTopInteractor;
        this.shouldShowForDisplay = shouldShowForDisplay;
        Companion.getClass();
        this.logger = logBufferFactory.getOrCreate("HomeStatusBarViewModelLog[" + i + "]", 60, true, false, LogBuffer.DEFAULT_LOGBUFFER_TRACK_NAME);
        TableLogBuffer orCreate = tableLogBufferFactory.getOrCreate("HomeStatusBarViewModelTableLog[" + i + "]", 200);
        this.tableLogger = orCreate;
        HomeStatusBarViewModelImpl$$ExternalSyntheticLambda0 homeStatusBarViewModelImpl$$ExternalSyntheticLambda0 = new HomeStatusBarViewModelImpl$$ExternalSyntheticLambda0();
        homeStatusBarViewModelImpl$$ExternalSyntheticLambda0.f$0 = factory5;
        homeStatusBarViewModelImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.statusBarPopupChips$delegate = LazyKt__LazyJVMKt.lazy(homeStatusBarViewModelImpl$$ExternalSyntheticLambda0);
        this.systemStatusIconBlockListInteractor = homeStatusBarIconBlockListInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        Edge.StateToState stateToStateCreate = companion.create(keyguardState, KeyguardState.OCCLUDED);
        KeyguardTransitionInteractor.Companion companion2 = KeyguardTransitionInteractor.Companion;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isInTransition(stateToStateCreate, null)), orCreate, "", COL_LOCK_TO_OCCLUDED, false);
        SharingStarted.Companion companion3 = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion3, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isTransitioningFromLockscreenToOccluded = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        Flow flowTransition = keyguardTransitionInteractor.transition(companion.create(keyguardState, KeyguardState.DREAMING));
        HomeStatusBarViewModelImpl$special$$inlined$map$2 homeStatusBarViewModelImpl$special$$inlined$map$2 = new HomeStatusBarViewModelImpl$special$$inlined$map$2(1);
        homeStatusBarViewModelImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        HomeStatusBarViewModelImpl$special$$inlined$map$1 homeStatusBarViewModelImpl$special$$inlined$map$1 = new HomeStatusBarViewModelImpl$special$$inlined$map$1(0);
        homeStatusBarViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = homeStatusBarViewModelImpl$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.transitionFromLockscreenToDreamStartedEvent = FlowKt.flowOn(homeStatusBarViewModelImpl$special$$inlined$map$1, coroutineDispatcher);
        this.mediaProjectionStopDialogDueToCallEndedState = shareToAppChipViewModel.getStopDialogToShow();
        Flow areAnyNotificationsPresent = activeNotificationsInteractor.getAreAnyNotificationsPresent();
        Flow flowIsLowProfile = lightsOutInteractor.isLowProfile(i);
        this.areNotificationsLightsOut = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(areAnyNotificationsPresent, flowIsLowProfile == null ? FlowKt.flowOf(bool) : flowIsLowProfile, new HomeStatusBarViewModelImpl$areNotificationsLightsOut$1(3, null))), orCreate, "", COL_NOTIF_LIGHTS_OUT, false), coroutineDispatcher);
        Flow flowDarkState = darkIconInteractor.darkState(i);
        HomeStatusBarViewModelImpl$special$$inlined$map$2 homeStatusBarViewModelImpl$special$$inlined$map$22 = new HomeStatusBarViewModelImpl$special$$inlined$map$2(0);
        homeStatusBarViewModelImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = flowDarkState;
        VarHandle.storeStoreFence();
        this.areaTint = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.conflate(homeStatusBarViewModelImpl$special$$inlined$map$22)), coroutineDispatcher);
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(darkIconInteractor.isAreaDark(i), (Flow) HomeStatusBarViewModelImpl$areaDark$2.INSTANCE);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.areaDark$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.useDesktopStatusBar$delegate = hydratedStateOf(desktopInteractor.getUseDesktopStatusBar(), (Flow) bool).provideDelegate(this, kPropertyArr[1]);
        this.isQuickSettingsChipHighlighted$delegate = hydratedStateOf(FlowKt.combine(shadeInteractor.isQsExpanded(), statusBarVisibilityInteractor.isShadeWindowOnThisDisplay(), new HomeStatusBarViewModelImpl$isQuickSettingsChipHighlighted$2(3, null)), (Flow) bool).provideDelegate(this, kPropertyArr[2]);
        this.isNotificationsChipHighlighted$delegate = hydratedStateOf(FlowKt.combine(shadeInteractor.isNotificationsExpanded(), statusBarVisibilityInteractor.isShadeWindowOnThisDisplay(), new HomeStatusBarViewModelImpl$isNotificationsChipHighlighted$2(3, null)), (Flow) bool).provideDelegate(this, kPropertyArr[3]);
        this.hasStatusBarNotifications$delegate = hydratedStateOf(statusBarNotificationIconsInteractor.getHasStatusBarNotifications(), (Flow) bool).provideDelegate(this, kPropertyArr[4]);
        this.isNotificationsChipClickable$delegate = hydratedStateOf(deviceProvisioningInteractor.isDeviceProvisioned(), (Flow) bool).provideDelegate(this, kPropertyArr[5]);
        this.isQuickSettingsChipClickable$delegate = hydratedStateOf(deviceProvisioningInteractor.isDeviceProvisioned(), (Flow) bool).provideDelegate(this, kPropertyArr[6]);
        this.isHomeStatusBarAllowed = statusBarVisibilityInteractor.isHomeStatusBarAllowed();
        resources.getFloat(R.dimen.config_invocationGestureSplitRatio);
        this.shouldShowOperatorNameView = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(statusBarVisibilityInteractor.getShouldHomeStatusBarBeVisible(), homeStatusBarInteractor.getVisibilityViaDisableFlags(), homeStatusBarInteractor.getShouldShowOperatorName(), new HomeStatusBarViewModelImpl$shouldShowOperatorNameView$1(4, null))), orCreate, "", COL_SHOW_OPERATOR_NAME, false), coroutineDispatcher);
        if (shouldShowForDisplay.getShowStatusBarChip()) {
            FlowTracing flowTracing = FlowTracing.INSTANCE;
            flowOnEach = FlowKt.onEach(FlowKt.combine(ongoingActivityChipsViewModel.getChips(), statusBarVisibilityInteractor.getCanShowOngoingActivityChips(), new HomeStatusBarViewModelImpl$chipsVisibilityModel$1(3, null)), new HomeStatusBarViewModelImpl$special$$inlined$traceEach$default$1(new TraceStateLogger(TrackGroupUtils.trackGroup("StatusBar", "chips"), false, false, true, 6), null));
        } else {
            flowOnEach = FlowKt.flowOf(new ChipsVisibilityModel(new MultipleOngoingActivityChipsModel(), false));
        }
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowOnEach, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion3, 0L, 3), new ChipsVisibilityModel(new MultipleOngoingActivityChipsModel(), false));
        this.chipsVisibilityModel = stateFlowStateIn;
        this.ongoingActivityChips$delegate = hydratedStateOf((Flow) stateFlowStateIn, (StateFlow) new ChipsVisibilityModel(new MultipleOngoingActivityChipsModel(), false)).provideDelegate(this, kPropertyArr[7]);
        HomeStatusBarViewModelImpl$special$$inlined$map$1 homeStatusBarViewModelImpl$special$$inlined$map$12 = new HomeStatusBarViewModelImpl$special$$inlined$map$1(1);
        homeStatusBarViewModelImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.hasOngoingActivityChips = homeStatusBarViewModelImpl$special$$inlined$map$12;
        Flow flowCombine = FlowKt.combine(homeStatusBarViewModelImpl$special$$inlined$map$12, statusBarVisibilityInteractor.getCanShowOngoingActivityChips(), new HomeStatusBarViewModelImpl$isAnyChipVisible$1(3, null));
        this.isAnyChipVisible = flowCombine;
        this.isClockVisible = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(statusBarVisibilityInteractor.getShouldHomeStatusBarBeVisible(), homeStatusBarInteractor.getVisibilityViaDisableFlags(), new AnonymousClass1(null))), orCreate, COL_PREFIX_CLOCK, new VisibilityModel(4, false)), coroutineDispatcher);
        this.isNotificationIconContainerVisible = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(statusBarVisibilityInteractor.getShouldHomeStatusBarBeVisible(), flowCombine, homeStatusBarInteractor.getVisibilityViaDisableFlags(), new C16621(null))), orCreate, COL_PREFIX_NOTIF_CONTAINER, new VisibilityModel(4, false)), coroutineDispatcher);
        Flow flowCombine2 = FlowKt.combine(statusBarVisibilityInteractor.getShouldHomeStatusBarBeVisible(), homeStatusBarInteractor.getVisibilityViaDisableFlags(), new HomeStatusBarViewModelImpl$isSystemInfoVisible$1(this, null));
        this.isSystemInfoVisible = flowCombine2;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(flowCombine2, systemStatusEventAnimationInteractor.getAnimationState(), new HomeStatusBarViewModelImpl$systemInfoCombinedVis$1(3, null)));
        VisibilityModel visibilityModel = new VisibilityModel(4, false);
        SystemEventAnimationState systemEventAnimationState = SystemEventAnimationState.Idle;
        this.systemInfoCombinedVis = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(flowDistinctUntilChanged, orCreate, COL_PREFIX_SYSTEM_INFO, new SystemInfoCombinedVisibilityModel(visibilityModel, systemEventAnimationState)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion3, 0L, 3), new SystemInfoCombinedVisibilityModel(new VisibilityModel(4, false), systemEventAnimationState));
        this.iconBlockList = FlowKt.flowOn(homeStatusBarIconBlockListInteractor.getIconBlockList(), coroutineDispatcher);
        this.contentArea = FlowKt.flowOn(statusBarContentInsetsViewModel.getContentArea(), coroutineDispatcher);
        this.isSignOutButtonVisible$delegate = hydratedStateOf(FlowKt.flowOf(bool), (Flow) bool).provideDelegate(this, kPropertyArr[8]);
    }

    private final StatusBarPopupChipsViewModel getStatusBarPopupChips() {
        return (StatusBarPopupChipsViewModel) this.statusBarPopupChips$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public AppHandlesViewModel.Factory getAppHandlesViewModelFactory() {
        return this.appHandlesViewModelFactory;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getAreNotificationsLightsOut() {
        return this.areNotificationsLightsOut;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public IsAreaDark getAreaDark() {
        return (IsAreaDark) this.areaDark$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getAreaTint() {
        return this.areaTint;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getContentArea() {
        return this.contentArea;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public boolean getHasStatusBarNotifications() {
        return ((Boolean) this.hasStatusBarNotifications$delegate.getValue(this, $$delegatedProperties[4])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getIconBlockList() {
        return this.iconBlockList;
    }

    public final LogBuffer getLogger() {
        return this.logger;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StateFlow getMediaProjectionStopDialogDueToCallEndedState() {
        return this.mediaProjectionStopDialogDueToCallEndedState;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public ChipsVisibilityModel getOngoingActivityChips() {
        return (ChipsVisibilityModel) this.ongoingActivityChips$delegate.getValue(this, $$delegatedProperties[7]);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StatusBarOperatorNameViewModel getOperatorNameViewModel() {
        return this.operatorNameViewModel;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public List<QuickActionChipModel> getPopupChips() {
        return getStatusBarPopupChips().getShownQuickActionChips();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getShouldShowOperatorNameView() {
        return this.shouldShowOperatorNameView;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StatusBarBoundsViewModel.Factory getStatusBarBoundsViewModelFactory() {
        return this.statusBarBoundsViewModelFactory;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StateFlow getSystemInfoCombinedVis() {
        return this.systemInfoCombinedVis;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public SystemStatusIconBlocklistInteractor getSystemStatusIconBlockListInteractor() {
        return this.systemStatusIconBlockListInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public SystemStatusIconsViewModel.Factory getSystemStatusIconsViewModelFactory() {
        return this.systemStatusIconsViewModelFactory;
    }

    public final TableLogBuffer getTableLogger() {
        return this.tableLogger;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow getTransitionFromLockscreenToDreamStartedEvent() {
        return this.transitionFromLockscreenToDreamStartedEvent;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public BatteryViewModel.BasedOnUserSetting.Factory getUnifiedBatteryViewModel() {
        return this.unifiedBatteryViewModel;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public boolean getUseDesktopStatusBar() {
        return ((Boolean) this.useDesktopStatusBar$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow isClockVisible() {
        return this.isClockVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StateFlow isHomeStatusBarAllowed() {
        return this.isHomeStatusBarAllowed;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public Flow isNotificationIconContainerVisible() {
        return this.isNotificationIconContainerVisible;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public StateFlow isTransitioningFromLockscreenToOccluded() {
        return this.isTransitioningFromLockscreenToOccluded;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl.C16631
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$1 r0 = (com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl.C16631) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$1 r0 = new com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2 r6 = new com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel
    public void onChipBoundsChanged(String str, RectF rectF) {
        this.ongoingActivityChipsViewModel.onChipBoundsChanged(str, rectF);
    }
}
