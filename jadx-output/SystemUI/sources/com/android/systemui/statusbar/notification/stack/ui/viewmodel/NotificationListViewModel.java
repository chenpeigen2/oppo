package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.statusbar.domain.interactor.RemoteInputInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import com.android.systemui.statusbar.notification.shared.HeadsUpRowKey;
import com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel;
import com.android.systemui.statusbar.notification.stack.NotificationSeedlingInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.UserSetupInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.ui.AnimatedValueKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationListViewModel extends FlowDumperImpl {
    public static final Companion Companion = new Companion();
    private final Lazy activeHeadsUpRowKeys$delegate;
    private final BundleOnboardingViewModel bundleOnboarding;
    private final EmptyShadeViewModel.Factory emptyShadeViewModelFactory;
    private final FooterViewModel.Factory footerViewModelFactory;
    private final Flow hasClearableAlertingNotifications;
    private final Flow hasNonClearableSilentNotifications;
    private final Lazy hasPinnedHeadsUpRow$delegate;
    private final Lazy headsUpAnimationsEnabled$delegate;
    private final HeadsUpNotificationInteractor headsUpNotificationInteractor;
    private final HideListViewModel hideListViewModel;
    private final Flow isImportantForAccessibility;
    private final Flow isQsOverlayVisible;
    private final NotificationLoggerViewModel logger;
    private final MediaCarouselInteractor mediaCarouselInteractor;
    private final NotificationSeedlingInteractor notificationSeedlingInteractor;
    private final Lazy pinnedHeadsUpRowKeys$delegate;
    private final SceneInteractor sceneInteractor;
    private final ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor;
    private final NotificationShelfViewModel shelf;
    private final Lazy shouldHideFooterView$delegate;
    private final Lazy shouldIncludeFooterView$delegate;
    private final Lazy shouldShowEmptyShadeView$delegate;
    private final Lazy shouldShowFooterView$delegate;
    private final SummarizationOnboardingViewModel summarizationOnboarding;
    private final Lazy topHeadsUpRow$delegate;
    private final Flow visibleStatusBarNotificationChips;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class VisibilityChange {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VisibilityChange[] $VALUES;
        public static final VisibilityChange APPEAR_WITH_ANIMATION;
        public static final VisibilityChange DISAPPEAR_WITHOUT_ANIMATION;
        public static final VisibilityChange DISAPPEAR_WITH_ANIMATION;
        private final boolean canAnimate;
        private final boolean visible;

        static {
            VisibilityChange visibilityChange = new VisibilityChange("DISAPPEAR_WITHOUT_ANIMATION", 0, false, false);
            DISAPPEAR_WITHOUT_ANIMATION = visibilityChange;
            VisibilityChange visibilityChange2 = new VisibilityChange("DISAPPEAR_WITH_ANIMATION", 1, false, true);
            DISAPPEAR_WITH_ANIMATION = visibilityChange2;
            VisibilityChange visibilityChange3 = new VisibilityChange("APPEAR_WITH_ANIMATION", 2, true, true);
            APPEAR_WITH_ANIMATION = visibilityChange3;
            VisibilityChange[] visibilityChangeArr = {visibilityChange, visibilityChange2, visibilityChange3};
            $VALUES = visibilityChangeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(visibilityChangeArr);
        }

        public VisibilityChange(String str, int i, boolean z, boolean z2) {
            this.visible = z;
            this.canAnimate = z2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static VisibilityChange valueOf(String str) {
            return (VisibilityChange) Enum.valueOf(VisibilityChange.class, str);
        }

        public static VisibilityChange[] values() {
            return (VisibilityChange[]) $VALUES.clone();
        }

        public final boolean getCanAnimate() {
            return this.canAnimate;
        }

        public final boolean getVisible() {
            return this.visible;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$isImportantForAccessibility$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z || !z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public static Flow $r8$lambda$Q6SAhxftibEGFgLw44vpIgxGywE(NotificationListViewModel notificationListViewModel, ActiveNotificationsInteractor activeNotificationsInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, NotificationStackInteractor notificationStackInteractor, CoroutineDispatcher coroutineDispatcher) {
        Flow areAnyNotificationsPresent = activeNotificationsInteractor.getAreAnyNotificationsPresent();
        StateFlow hasActiveMedia = notificationListViewModel.mediaCarouselInteractor.getHasActiveMedia();
        StateFlow qsExpansion = shadeInteractor.getQsExpansion();
        NotificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1 notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1 = new NotificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1(1);
        notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1.$this_unsafeTransform$inlined = qsExpansion;
        VarHandle.storeStoreFence();
        Flow[] flowArr = {areAnyNotificationsPresent, hasActiveMedia, FlowKt.distinctUntilChanged(notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1), shadeModeInteractor.getShadeMode(), notificationStackInteractor.isShowingOnLockscreen(), notificationListViewModel.notificationSeedlingInteractor.getHasSeedingOrMediaContainer()};
        NotificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1 notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$12 = new NotificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1(2);
        notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$12.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(notificationListViewModel.dumpWhileCollecting(AnimatedValueKt.toAnimatedValueFlow(com.android.systemui.util.kotlin.FlowKt.sample(FlowKt.distinctUntilChanged(notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$12, new NotificationListViewModel$$ExternalSyntheticLambda9(1)), FlowKt.onStart(FlowKt.combine(shadeInteractor.isShadeFullyExpanded(), shadeInteractor.isShadeTouchable(), NotificationListViewModel$shouldShowEmptyShadeView$2$6.INSTANCE), new NotificationListViewModel$shouldShowEmptyShadeView$2$7(2, null)), new NotificationListViewModel$shouldShowEmptyShadeView$2$8(3, null))), "shouldShowEmptyShadeViewAnimated"), coroutineDispatcher);
    }

    public NotificationListViewModel(NotificationShelfViewModel notificationShelfViewModel, HideListViewModel hideListViewModel, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor, FooterViewModel.Factory factory, EmptyShadeViewModel.Factory factory2, BundleOnboardingViewModel bundleOnboardingViewModel, SummarizationOnboardingViewModel summarizationOnboardingViewModel, NotificationLoggerViewModel notificationLoggerViewModel, SceneInteractor sceneInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, NotificationStackInteractor notificationStackInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, MediaCarouselInteractor mediaCarouselInteractor, RemoteInputInteractor remoteInputInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, UserSetupInteractor userSetupInteractor, CoroutineDispatcher coroutineDispatcher, DumpManager dumpManager, NotificationSeedlingInteractor notificationSeedlingInteractor) {
        super(dumpManager, null);
        this.shelf = notificationShelfViewModel;
        this.hideListViewModel = hideListViewModel;
        this.shadeStatusBarComponentsInteractor = shadeStatusBarComponentsInteractor;
        this.footerViewModelFactory = factory;
        this.emptyShadeViewModelFactory = factory2;
        this.bundleOnboarding = bundleOnboardingViewModel;
        this.summarizationOnboarding = summarizationOnboardingViewModel;
        this.logger = notificationLoggerViewModel;
        this.sceneInteractor = sceneInteractor;
        this.headsUpNotificationInteractor = headsUpNotificationInteractor;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.notificationSeedlingInteractor = notificationSeedlingInteractor;
        final int i = 3;
        this.isImportantForAccessibility = FlowKt.flowOn(dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(activeNotificationsInteractor.getAreAnyNotificationsPresent(), notificationStackInteractor.isShowingOnLockscreen(), new AnonymousClass1(3, null))), "isImportantForAccessibility"), coroutineDispatcher);
        this.isQsOverlayVisible = FlowKt.flowOf(Boolean.FALSE);
        NotificationListViewModel$$ExternalSyntheticLambda0 notificationListViewModel$$ExternalSyntheticLambda0 = new NotificationListViewModel$$ExternalSyntheticLambda0();
        notificationListViewModel$$ExternalSyntheticLambda0.f$0 = this;
        notificationListViewModel$$ExternalSyntheticLambda0.f$1 = activeNotificationsInteractor;
        notificationListViewModel$$ExternalSyntheticLambda0.f$2 = shadeInteractor;
        notificationListViewModel$$ExternalSyntheticLambda0.f$3 = shadeModeInteractor;
        notificationListViewModel$$ExternalSyntheticLambda0.f$4 = notificationStackInteractor;
        notificationListViewModel$$ExternalSyntheticLambda0.f$5 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.shouldShowEmptyShadeView$delegate = LazyKt__LazyJVMKt.lazy(notificationListViewModel$$ExternalSyntheticLambda0);
        NotificationListViewModel$$ExternalSyntheticLambda1 notificationListViewModel$$ExternalSyntheticLambda1 = new NotificationListViewModel$$ExternalSyntheticLambda1();
        notificationListViewModel$$ExternalSyntheticLambda1.f$0 = this;
        notificationListViewModel$$ExternalSyntheticLambda1.f$1 = shadeInteractor;
        notificationListViewModel$$ExternalSyntheticLambda1.f$2 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.shouldHideFooterView$delegate = LazyKt__LazyJVMKt.lazy(notificationListViewModel$$ExternalSyntheticLambda1);
        NotificationListViewModel$$ExternalSyntheticLambda2 notificationListViewModel$$ExternalSyntheticLambda2 = new NotificationListViewModel$$ExternalSyntheticLambda2();
        notificationListViewModel$$ExternalSyntheticLambda2.f$0 = this;
        notificationListViewModel$$ExternalSyntheticLambda2.f$1 = activeNotificationsInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$2 = userSetupInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$3 = notificationStackInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$4 = shadeInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$5 = remoteInputInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$6 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.shouldIncludeFooterView$delegate = LazyKt__LazyJVMKt.lazy(notificationListViewModel$$ExternalSyntheticLambda2);
        final int i2 = 0;
        Function0 function0 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 3:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 4:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.shouldShowFooterView$delegate = LazyKt__LazyJVMKt.lazy(function0);
        this.hasClearableAlertingNotifications = dumpWhileCollecting(activeNotificationsInteractor.getHasClearableAlertingNotifications(), "hasClearableAlertingNotifications");
        this.hasNonClearableSilentNotifications = dumpWhileCollecting(activeNotificationsInteractor.getHasNonClearableSilentNotifications(), "hasNonClearableSilentNotifications");
        final int i3 = 1;
        Function0 function02 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 3:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 4:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.topHeadsUpRow$delegate = LazyKt__LazyJVMKt.lazy(function02);
        final int i4 = 2;
        Function0 function03 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 3:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 4:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.activeHeadsUpRowKeys$delegate = LazyKt__LazyJVMKt.lazy(function03);
        Function0 function04 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 3:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 4:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.pinnedHeadsUpRowKeys$delegate = LazyKt__LazyJVMKt.lazy(function04);
        final int i5 = 4;
        Function0 function05 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 3:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 4:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.headsUpAnimationsEnabled$delegate = LazyKt__LazyJVMKt.lazy(function05);
        final int i6 = 5;
        Function0 function06 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 3:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    case 4:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.hasPinnedHeadsUpRow$delegate = LazyKt__LazyJVMKt.lazy(function06);
        this.visibleStatusBarNotificationChips = FlowKt.transformLatest(shadeStatusBarComponentsInteractor.getOngoingActivityChipsViewModel(), new NotificationListViewModel$special$$inlined$flatMapLatest$1(3, null));
    }

    public static /* synthetic */ void getVisibleStatusBarNotificationChips$annotations() {
    }

    public final Object elementKeyFor(HeadsUpRowKey headsUpRowKey) {
        return this.headsUpNotificationInteractor.elementKeyFor(headsUpRowKey);
    }

    public final Flow getActiveHeadsUpRowKeys() {
        return (Flow) this.activeHeadsUpRowKeys$delegate.getValue();
    }

    public final BundleOnboardingViewModel getBundleOnboarding() {
        return this.bundleOnboarding;
    }

    public final EmptyShadeViewModel.Factory getEmptyShadeViewModelFactory() {
        return this.emptyShadeViewModelFactory;
    }

    public final FooterViewModel.Factory getFooterViewModelFactory() {
        return this.footerViewModelFactory;
    }

    public final Flow getHasClearableAlertingNotifications() {
        return this.hasClearableAlertingNotifications;
    }

    public final Flow getHasNonClearableSilentNotifications() {
        return this.hasNonClearableSilentNotifications;
    }

    public final Flow getHasPinnedHeadsUpRow() {
        return (Flow) this.hasPinnedHeadsUpRow$delegate.getValue();
    }

    public final Flow getHeadsUpAnimationsEnabled() {
        return (Flow) this.headsUpAnimationsEnabled$delegate.getValue();
    }

    public final HideListViewModel getHideListViewModel() {
        return this.hideListViewModel;
    }

    public final NotificationLoggerViewModel getLogger() {
        return this.logger;
    }

    public final Flow getPinnedHeadsUpRowKeys() {
        return (Flow) this.pinnedHeadsUpRowKeys$delegate.getValue();
    }

    public final SceneInteractor getSceneInteractor() {
        return this.sceneInteractor;
    }

    public final ShadeStatusBarComponentsInteractor getShadeStatusBarComponentsInteractor() {
        return this.shadeStatusBarComponentsInteractor;
    }

    public final NotificationShelfViewModel getShelf() {
        return this.shelf;
    }

    public final Flow getShouldHideFooterView() {
        return (Flow) this.shouldHideFooterView$delegate.getValue();
    }

    public final Flow getShouldIncludeFooterView() {
        return (Flow) this.shouldIncludeFooterView$delegate.getValue();
    }

    public final Flow getShouldShowEmptyShadeView() {
        return (Flow) this.shouldShowEmptyShadeView$delegate.getValue();
    }

    public final Flow getShouldShowFooterView() {
        return (Flow) this.shouldShowFooterView$delegate.getValue();
    }

    public final SummarizationOnboardingViewModel getSummarizationOnboarding() {
        return this.summarizationOnboarding;
    }

    public final Flow getTopHeadsUpRow() {
        return (Flow) this.topHeadsUpRow$delegate.getValue();
    }

    public final Flow getVisibleStatusBarNotificationChips() {
        return this.visibleStatusBarNotificationChips;
    }

    public final HeadsUpRowViewModel headsUpRow(HeadsUpRowKey headsUpRowKey) {
        return new HeadsUpRowViewModel(this.headsUpNotificationInteractor.headsUpRow(headsUpRowKey));
    }

    public final Flow isImportantForAccessibility() {
        return this.isImportantForAccessibility;
    }

    public final Flow isQsOverlayVisible() {
        return this.isQsOverlayVisible;
    }

    public final void setHeadsUpAnimatingAway(boolean z) {
        this.headsUpNotificationInteractor.setHeadsUpAnimatingAway(z);
    }
}
