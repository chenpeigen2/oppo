package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.content.Context;
import android.util.IndentingPrintWriter;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.R;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.notifications.ui.NotificationPlaceholderStateStorage;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.domain.interactor.RemoteInputInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.LockscreenNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimBounds;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimClipping;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import com.android.systemui.util.kotlin.ActivatableFlowDumper;
import com.android.systemui.util.kotlin.ActivatableFlowDumperImpl;
import com.android.systemui.util.state.ObservableState;
import com.android.systemui.util.state.ObservableStateKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NotificationScrollViewModel extends ExclusiveActivatable implements ActivatableFlowDumper {
    public final /* synthetic */ ActivatableFlowDumperImpl $$delegate_0;
    private final Function1 accessibilityScrollEventConsumer;
    private final Flow allowScrimClipping;
    private final StateFlow alphaForLockscreenFadeIn;
    private final Flow blurFraction;
    private final Flow blurRadius;
    private final Flow brightnessMirrorShowing;
    private final ConfigurationState configuration;
    private final Context context;
    private final Function1 currentGestureExpandingNotifConsumer;
    private final Function1 currentGestureInGutsConsumer;
    private final Flow expandFraction;
    private final ObservableState headsUpBounds;
    private final Flow interactive;
    private final Flow isCurrentSceneLockscreen;
    private final Lazy isDozing$delegate;
    private final Lazy isPulsing$delegate;
    private final Flow isScrollable;
    private final Flow isShowingStackOnLockscreen;
    private final Flow isSplitShade;
    private final Flow lockScreenToShadeTransitionProgress;
    private final LockscreenNotificationsInteractor lockscreenNotificationsInteractor;
    private final Flow maxAlpha;
    private final Flow qsExpandFraction;
    private final RemoteInputInteractor remoteInputInteractor;
    private final Function1 remoteInputRowBottomBoundConsumer;
    private final Flow scrimClippingRadius;
    private final ShadeInteractor shadeInteractor;
    private final Flow shadeScrimClipping;
    private final Flow shadeScrollState;
    private final Lazy shouldAnimatePulse$delegate;
    private final Flow shouldCloseGuts;
    private final Flow sidePaddingConfig;
    private final NotificationStackAppearanceInteractor stackAppearanceInteractor;
    private final ObservableState stackBounds;
    private final ObservableState stackPlaceholderAlpha;
    private final ObservableState stackScrollTop;
    private final Flow suppressHeightUpdates;
    private final Function1 syntheticScrollConsumer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        NotificationScrollViewModel create();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class HeightSuppressionState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HeightSuppressionState[] $VALUES;
        public static final HeightSuppressionState All;
        public static final HeightSuppressionState EndHeightOnly;
        public static final HeightSuppressionState None;
        private final int suppressionLevel;

        static {
            HeightSuppressionState heightSuppressionState = new HeightSuppressionState("None", 0, 0);
            None = heightSuppressionState;
            HeightSuppressionState heightSuppressionState2 = new HeightSuppressionState("EndHeightOnly", 1, 1);
            EndHeightOnly = heightSuppressionState2;
            HeightSuppressionState heightSuppressionState3 = new HeightSuppressionState("All", 2, 2);
            All = heightSuppressionState3;
            HeightSuppressionState[] heightSuppressionStateArr = {heightSuppressionState, heightSuppressionState2, heightSuppressionState3};
            $VALUES = heightSuppressionStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(heightSuppressionStateArr);
        }

        public HeightSuppressionState(String str, int i, int i2) {
            this.suppressionLevel = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static HeightSuppressionState valueOf(String str) {
            return (HeightSuppressionState) Enum.valueOf(HeightSuppressionState.class, str);
        }

        public static HeightSuppressionState[] values() {
            return (HeightSuppressionState[]) $VALUES.clone();
        }

        public final boolean forceUpdateWhenChangeTo(HeightSuppressionState heightSuppressionState) {
            return heightSuppressionState.suppressionLevel < this.suppressionLevel;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SidePaddingConfig {
        public final boolean alignToInnerQqsTiles;
        public final int basePadding;

        public SidePaddingConfig(int i, boolean z) {
            this.basePadding = i;
            this.alignToInnerQqsTiles = z;
        }

        public final SidePaddingConfig copy(int i, boolean z) {
            return new SidePaddingConfig(i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SidePaddingConfig)) {
                return false;
            }
            SidePaddingConfig sidePaddingConfig = (SidePaddingConfig) obj;
            return this.basePadding == sidePaddingConfig.basePadding && this.alignToInnerQqsTiles == sidePaddingConfig.alignToInnerQqsTiles;
        }

        public final boolean getAlignToInnerQqsTiles() {
            return this.alignToInnerQqsTiles;
        }

        public final int getBasePadding() {
            return this.basePadding;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.alignToInnerQqsTiles) + (Integer.hashCode(this.basePadding) * 31);
        }

        public String toString() {
            return "SidePaddingConfig(basePadding=" + this.basePadding + ", alignToInnerQqsTiles=" + this.alignToInnerQqsTiles + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$isScrollable$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = NotificationScrollViewModel.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (SceneKey) obj;
            anonymousClass1.L$1 = (Set) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            SceneKey sceneKey = (SceneKey) this.L$0;
            Set set = (Set) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationScrollViewModel.this.getClass();
            if (Intrinsics.areEqual(sceneKey, Overlays.NotificationsShade) || Intrinsics.areEqual(sceneKey, Scenes.Shade)) {
                z = true;
                break;
            }
            Set<OverlayKey> set2 = set;
            NotificationScrollViewModel notificationScrollViewModel = NotificationScrollViewModel.this;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                for (OverlayKey overlayKey : set2) {
                    notificationScrollViewModel.getClass();
                    if (Intrinsics.areEqual(overlayKey, Overlays.NotificationsShade) || Intrinsics.areEqual(overlayKey, Scenes.Shade)) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            return Boxing.boxBoolean(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$notificationScrimShape$1, reason: invalid class name and case insensitive filesystem */
    final class C16461 extends SuspendLambda implements Function4 {
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            int iIntValue = ((Number) obj2).intValue();
            int iIntValue2 = ((Number) obj3).intValue();
            C16461 c16461 = new C16461(4, (Continuation) obj4);
            c16461.L$0 = (ShadeScrimClipping) obj;
            c16461.I$0 = iIntValue;
            c16461.I$1 = iIntValue2;
            return c16461.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ShadeScrimClipping shadeScrimClipping = (ShadeScrimClipping) this.L$0;
            int i = this.I$0;
            int i2 = this.I$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (shadeScrimClipping == null) {
                return null;
            }
            ShadeScrimBounds shadeScrimBoundsMinus = shadeScrimClipping.getBounds().minus(i2, 0);
            Integer numBoxInt = Boxing.boxInt(i);
            numBoxInt.getClass();
            if (!shadeScrimClipping.getRounding().isTopRounded) {
                numBoxInt = null;
            }
            int iIntValue = numBoxInt != null ? numBoxInt.intValue() : 0;
            Integer numBoxInt2 = Boxing.boxInt(i);
            numBoxInt2.getClass();
            Integer num = shadeScrimClipping.getRounding().isBottomRounded ? numBoxInt2 : null;
            return new ShadeScrimShape(shadeScrimBoundsMinus, iIntValue, num != null ? num.intValue() : 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$onActivated$1, reason: invalid class name and case insensitive filesystem */
    final class C16471 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16471(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationScrollViewModel.this.onActivated(this);
        }
    }

    public NotificationScrollViewModel(DumpManager dumpManager, ConfigurationState configurationState, NotificationPlaceholderStateStorage notificationPlaceholderStateStorage, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor, LockscreenNotificationsInteractor lockscreenNotificationsInteractor, dagger.Lazy lazy, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, RemoteInputInteractor remoteInputInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, SceneInteractor sceneInteractor, dagger.Lazy lazy2, ConfigurationInteractor configurationInteractor, Context context) {
        this.$$delegate_0 = new ActivatableFlowDumperImpl(dumpManager, "NotificationScrollViewModel");
        this.configuration = configurationState;
        this.stackAppearanceInteractor = notificationStackAppearanceInteractor;
        this.lockscreenNotificationsInteractor = lockscreenNotificationsInteractor;
        this.shadeInteractor = shadeInteractor;
        this.remoteInputInteractor = remoteInputInteractor;
        this.context = context;
        this.lockScreenToShadeTransitionProgress = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(shadeInteractor.getShadeExpansion(), sceneInteractor.getTransitionStateFlow(), new NotificationScrollViewModel$lockScreenToShadeTransitionProgress$1(3, null))), "lockScreenToShadeTransitionProgress");
        this.qsExpandFraction = dumpWhileCollecting(shadeInteractor.getQsExpansion(), "qsExpandFraction");
        StateFlow transitionStateFlow = sceneInteractor.getTransitionStateFlow();
        final int i = 0;
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$1 = new NotificationScrollViewModel$special$$inlined$map$1(i);
        notificationScrollViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionStateFlow;
        VarHandle.storeStoreFence();
        this.suppressHeightUpdates = dumpWhileCollecting(notificationScrollViewModel$special$$inlined$map$1, "suppressHeightUpdates");
        this.expandFraction = dumpWhileCollecting(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(FlowKt.combine(sceneInteractor.getTransitionStateFlow(), sceneInteractor.getCurrentOverlays(), new NotificationScrollViewModel$expandFraction$1(3, null)), new NotificationScrollViewModel$expandFraction$2(this, null))), "expandFraction");
        StateFlow shadeMode = shadeModeInteractor.getShadeMode();
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$12 = new NotificationScrollViewModel$special$$inlined$map$1(4);
        notificationScrollViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = shadeMode;
        VarHandle.storeStoreFence();
        this.isSplitShade = FlowKt.distinctUntilChanged(notificationScrollViewModel$special$$inlined$map$12);
        this.sidePaddingConfig = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(shadeModeInteractor.getShadeMode(), configurationInteractor.getOnAnyConfigurationChange(), new NotificationScrollViewModel$sidePaddingConfig$1(this, null))), "sidePaddingsConfig");
        Flow flowFlowOf = FlowKt.flowOf(Float.valueOf(0.0f));
        this.blurFraction = flowFlowOf;
        this.blurRadius = FlowKt.combine(flowFlowOf, configurationState.getDimensionPixelSize(R.dimen.max_shade_content_blur_radius), new NotificationScrollViewModel$blurRadius$1(3, null));
        Flow flowFlowOf2 = FlowKt.flowOf(Boolean.FALSE);
        this.brightnessMirrorShowing = flowFlowOf2;
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$13 = new NotificationScrollViewModel$special$$inlined$map$1(7);
        notificationScrollViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        this.interactive = dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.distinctUntilChanged(notificationScrollViewModel$special$$inlined$map$13), flowFlowOf2, headsUpNotificationInteractor.getHasPinnedRows(), new NotificationScrollViewModel$interactive$2(4, null))), "interactive");
        this.shouldCloseGuts = notificationStackAppearanceInteractor.getShouldCloseGuts();
        StateFlow transitionStateFlow2 = sceneInteractor.getTransitionStateFlow();
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$14 = new NotificationScrollViewModel$special$$inlined$map$1(6);
        notificationScrollViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = transitionStateFlow2;
        VarHandle.storeStoreFence();
        this.isShowingStackOnLockscreen = FlowKt.distinctUntilChanged(notificationScrollViewModel$special$$inlined$map$14);
        this.alphaForLockscreenFadeIn = notificationStackAppearanceInteractor.getAlphaForLockscreenFadeIn();
        StateFlow currentScene = sceneInteractor.getCurrentScene();
        NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$15 = new NotificationScrollViewModel$special$$inlined$map$1(5);
        notificationScrollViewModel$special$$inlined$map$15.$this_unsafeTransform$inlined = currentScene;
        VarHandle.storeStoreFence();
        this.isCurrentSceneLockscreen = FlowKt.distinctUntilChanged(notificationScrollViewModel$special$$inlined$map$15);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(shadeModeInteractor.getShadeMode(), new NotificationScrollViewModel$allowScrimClipping$1(sceneInteractor, this, null)));
        this.allowScrimClipping = flowDistinctUntilChanged;
        this.shadeScrimClipping = dumpWhileCollecting(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(flowDistinctUntilChanged, new NotificationScrollViewModel$shadeScrimClipping$1(this, null))), "stackClipping");
        this.scrimClippingRadius = FlowKt.distinctUntilChanged(FlowKt.transformLatest(shadeModeInteractor.getShadeMode(), new NotificationScrollViewModel$special$$inlined$flatMapLatest$2(this, null)));
        this.stackScrollTop = notificationPlaceholderStateStorage.getStackScrollTop();
        this.stackBounds = notificationPlaceholderStateStorage.getStackBounds();
        this.headsUpBounds = notificationPlaceholderStateStorage.getHunBounds();
        this.stackPlaceholderAlpha = notificationPlaceholderStateStorage.getStackAlpha();
        this.maxAlpha = dumpValue(notificationStackAppearanceInteractor.getAlphaForBrightnessMirror(), "maxAlpha");
        this.shadeScrollState = notificationStackAppearanceInteractor.getShadeScrollState();
        this.syntheticScrollConsumer = new NotificationScrollViewModel$syntheticScrollConsumer$1(1, notificationStackAppearanceInteractor, NotificationStackAppearanceInteractor.class, "setSyntheticScroll", "setSyntheticScroll(F)V", 0);
        this.accessibilityScrollEventConsumer = new NotificationScrollViewModel$accessibilityScrollEventConsumer$1(1, notificationStackAppearanceInteractor, NotificationStackAppearanceInteractor.class, "sendAccessibilityScrollEvent", "sendAccessibilityScrollEvent(Lcom/android/systemui/statusbar/notification/stack/shared/model/AccessibilityScrollEvent;)V", 0);
        this.currentGestureExpandingNotifConsumer = new NotificationScrollViewModel$currentGestureExpandingNotifConsumer$1(1, notificationStackAppearanceInteractor, NotificationStackAppearanceInteractor.class, "setCurrentGestureExpandingNotif", "setCurrentGestureExpandingNotif(Z)V", 0);
        this.currentGestureInGutsConsumer = new NotificationScrollViewModel$currentGestureInGutsConsumer$1(1, notificationStackAppearanceInteractor, NotificationStackAppearanceInteractor.class, "setCurrentGestureInGuts", "setCurrentGestureInGuts(Z)V", 0);
        this.remoteInputRowBottomBoundConsumer = new NotificationScrollViewModel$remoteInputRowBottomBoundConsumer$1(1, remoteInputInteractor, RemoteInputInteractor.class, "setRemoteInputRowBottomBound", "setRemoteInputRowBottomBound(Ljava/lang/Float;)V", 0);
        this.isScrollable = dumpWhileCollecting(FlowKt.combine(sceneInteractor.getCurrentScene(), sceneInteractor.getCurrentOverlays(), new AnonymousClass1(null)), "isScrollable");
        Function0 function0 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.isDozing$delegate = LazyKt__LazyJVMKt.lazy(function0);
        final int i2 = 1;
        Function0 function02 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.isPulsing$delegate = LazyKt__LazyJVMKt.lazy(function02);
        final int i3 = 2;
        Function0 function03 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.shouldAnimatePulse$delegate = LazyKt__LazyJVMKt.lazy(function03);
    }

    public static final Flow access$expandFractionDuringOverlayTransition(NotificationScrollViewModel notificationScrollViewModel, ObservableTransitionState.Transition transition, SceneKey sceneKey, Set set) {
        Float fValueOf = Float.valueOf(1.0f);
        notificationScrollViewModel.getClass();
        if (showsNotifications(sceneKey)) {
            return FlowKt.flowOf(fValueOf);
        }
        OverlayKey overlayKey = Overlays.NotificationsShade;
        return transition.isTransitioningFromOrTo(overlayKey) ? notificationScrollViewModel.shadeInteractor.getShadeExpansion() : set.contains(overlayKey) ? FlowKt.flowOf(fValueOf) : FlowKt.flowOf(Float.valueOf(0.0f));
    }

    public static final Flow access$expandFractionDuringSceneChange(NotificationScrollViewModel notificationScrollViewModel, ObservableTransitionState.Transition.ChangeScene changeScene) {
        notificationScrollViewModel.getClass();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        if (Intrinsics.areEqual(changeScene.getKey(), TransitionKeys.INSTANCE.getToAlwaysOnDisplay()) && showsNotifications(changeScene.getFromScene())) {
            return FlowKt.flowOf(fValueOf2);
        }
        SceneKey sceneKey = Scenes.Gone;
        SceneKey sceneKey2 = Scenes.Shade;
        if (!changeScene.isTransitioningBetween(sceneKey, sceneKey2) && !changeScene.isTransitioningBetween(Scenes.Occluded, sceneKey2)) {
            SceneKey sceneKey3 = Scenes.Lockscreen;
            if (!changeScene.isTransitioning(sceneKey2, sceneKey3)) {
                if (!changeScene.isTransitioningBetween(sceneKey, Scenes.QuickSettings)) {
                    return changeScene.isTransitioning(sceneKey, sceneKey3) ? FlowKt.flowOf(fValueOf) : (changeScene.isTransitioningFromOrTo(sceneKey3) || (showsNotifications(changeScene.getFromScene()) && showsNotifications(changeScene.getToScene()))) ? FlowKt.flowOf(fValueOf2) : FlowKt.flowOf(fValueOf);
                }
                StateFlow qsExpansion = notificationScrollViewModel.shadeInteractor.getQsExpansion();
                NotificationScrollViewModel$special$$inlined$map$1 notificationScrollViewModel$special$$inlined$map$1 = new NotificationScrollViewModel$special$$inlined$map$1(3);
                notificationScrollViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = qsExpansion;
                VarHandle.storeStoreFence();
                return FlowKt.distinctUntilChanged(notificationScrollViewModel$special$$inlined$map$1);
            }
        }
        return notificationScrollViewModel.shadeInteractor.getShadeExpansion();
    }

    public static boolean showsNotifications(SceneKey sceneKey) {
        return Intrinsics.areEqual(sceneKey, Scenes.Lockscreen) || Intrinsics.areEqual(sceneKey, Scenes.Shade) || Intrinsics.areEqual(sceneKey, Scenes.QuickSettings);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper
    public Object activateFlowDumper(Continuation continuation) {
        return this.$$delegate_0.activateFlowDumper(continuation);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        this.$$delegate_0.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        this.$$delegate_0.dumpFlows(indentingPrintWriter);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends SharedFlow> F dumpReplayCache(F f, String str) {
        return (F) this.$$delegate_0.dumpReplayCache(f, str);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends StateFlow> F dumpValue(F f, String str) {
        return (F) this.$$delegate_0.dumpValue(f, str);
    }

    @Override // com.android.systemui.util.kotlin.ActivatableFlowDumper, com.android.systemui.util.kotlin.FlowDumper
    public <T> Flow dumpWhileCollecting(Flow flow, String str) {
        return this.$$delegate_0.dumpWhileCollecting(flow, str);
    }

    public final Function1 getAccessibilityScrollEventConsumer() {
        return this.accessibilityScrollEventConsumer;
    }

    public final Flow getAllowScrimClipping() {
        return this.allowScrimClipping;
    }

    public final StateFlow getAlphaForLockscreenFadeIn() {
        return this.alphaForLockscreenFadeIn;
    }

    public final Flow getAnimationsEnabled() {
        return dumpWhileCollecting(this.shadeInteractor.isShadeTouchable(), "animationsEnabled");
    }

    public final Flow getBlurRadius() {
        return this.blurRadius;
    }

    public final Function1 getCurrentGestureExpandingNotifConsumer() {
        return this.currentGestureExpandingNotifConsumer;
    }

    public final Function1 getCurrentGestureInGutsConsumer() {
        return this.currentGestureInGutsConsumer;
    }

    public final Flow getExpandFraction() {
        return this.expandFraction;
    }

    public final ObservableState getHeadsUpBounds() {
        return this.headsUpBounds;
    }

    public final Flow getInteractive() {
        return this.interactive;
    }

    public final Flow getLockScreenToShadeTransitionProgress() {
        return this.lockScreenToShadeTransitionProgress;
    }

    public final Flow getLockscreenDisplayConfig(Function2 function2) {
        LockscreenNotificationsInteractor lockscreenNotificationsInteractor = this.lockscreenNotificationsInteractor;
        NotificationScrollViewModel$$ExternalSyntheticLambda3 notificationScrollViewModel$$ExternalSyntheticLambda3 = new NotificationScrollViewModel$$ExternalSyntheticLambda3();
        notificationScrollViewModel$$ExternalSyntheticLambda3.f$0 = function2;
        VarHandle.storeStoreFence();
        return lockscreenNotificationsInteractor.getLockscreenDisplayConfig(notificationScrollViewModel$$ExternalSyntheticLambda3);
    }

    public final Flow getMaxAlpha() {
        return this.maxAlpha;
    }

    public final Flow getQsExpandFraction() {
        return this.qsExpandFraction;
    }

    public final ObservableState getQsScrimShape(ObservableState observableState) {
        return ObservableStateKt.combine(this.stackAppearanceInteractor.getQsPanelShapeInWindow(), observableState, new NotificationScrollViewModel$$ExternalSyntheticLambda4());
    }

    public final Function1 getRemoteInputRowBottomBoundConsumer() {
        return this.remoteInputRowBottomBoundConsumer;
    }

    public final Flow getScrimClippingRadius() {
        return this.scrimClippingRadius;
    }

    public final Flow getShadeScrollState() {
        return this.shadeScrollState;
    }

    public final StateFlow getShouldAnimatePulse() {
        return (StateFlow) this.shouldAnimatePulse$delegate.getValue();
    }

    public final Flow getShouldCloseGuts() {
        return this.shouldCloseGuts;
    }

    public final Flow getSidePaddingConfig() {
        return this.sidePaddingConfig;
    }

    public final ObservableState getStackBounds() {
        return this.stackBounds;
    }

    public final ObservableState getStackPlaceholderAlpha() {
        return this.stackPlaceholderAlpha;
    }

    public final ObservableState getStackScrollTop() {
        return this.stackScrollTop;
    }

    public final Flow getSuppressHeightUpdates() {
        return this.suppressHeightUpdates;
    }

    public final Function1 getSyntheticScrollConsumer() {
        return this.syntheticScrollConsumer;
    }

    public final Flow isCurrentSceneLockscreen() {
        return this.isCurrentSceneLockscreen;
    }

    public final Flow isDozing() {
        return (Flow) this.isDozing$delegate.getValue();
    }

    public final Flow isPulsing() {
        return (Flow) this.isPulsing$delegate.getValue();
    }

    public final Flow isScrollable() {
        return this.isScrollable;
    }

    public final Flow isShowingStackOnLockscreen() {
        return this.isShowingStackOnLockscreen;
    }

    public final Flow isSplitShade() {
        return this.isSplitShade;
    }

    public final Flow notificationScrimShape(Flow flow, Flow flow2) {
        return dumpWhileCollecting(FlowKt.combine(this.shadeScrimClipping, flow, flow2, new C16461(4, null)), "shadeScrimShape");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.C16471
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$onActivated$1 r0 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.C16471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$onActivated$1 r0 = new com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$onActivated$1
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
            goto L3c
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r5 = r5.activateFlowDumper(r0)
            if (r5 != r1) goto L3c
            return r1
        L3c:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
