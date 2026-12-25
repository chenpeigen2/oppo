package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository;
import com.android.systemui.statusbar.notification.data.repository.HeadsUpRowRepository;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.shared.HeadsUpRowKey;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HeadsUpNotificationInteractor {
    private final Lazy activeHeadsUpRowKeys$delegate;
    private final Lazy activeHeadsUpRows$delegate;
    private final Flow canShowHeadsUp;
    private final Flow hasPinnedRows;
    private final HeadsUpRepository headsUpRepository;
    private final Lazy isHeadsUpOrAnimatingAway$delegate;
    private final Lazy pinnedHeadsUpRowKeys$delegate;
    private final Flow statusBarHeadsUpState;
    private final Flow statusBarHeadsUpStatus;
    private final Flow topHeadsUpRow;
    private final Flow topHeadsUpRowIfPinned;
    private final Flow topPinnedState;

    public HeadsUpNotificationInteractor(HeadsUpRepository headsUpRepository, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, NotificationsKeyguardInteractor notificationsKeyguardInteractor, ShadeInteractor shadeInteractor) {
        this.headsUpRepository = headsUpRepository;
        this.topHeadsUpRow = headsUpRepository.getTopHeadsUpRow();
        final int i = 3;
        this.topHeadsUpRowIfPinned = FlowKt.distinctUntilChanged(FlowKt.transformLatest(headsUpRepository.getTopHeadsUpRow(), new HeadsUpNotificationInteractor$special$$inlined$flatMapLatest$1(3, null)));
        final int i2 = 0;
        Function0 function0 = new Function0() { // from class: com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.activeHeadsUpRows$delegate = LazyKt__LazyJVMKt.lazy(function0);
        final int i3 = 1;
        Function0 function02 = new Function0() { // from class: com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.activeHeadsUpRowKeys$delegate = LazyKt__LazyJVMKt.lazy(function02);
        final int i4 = 2;
        Function0 function03 = new Function0() { // from class: com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.pinnedHeadsUpRowKeys$delegate = LazyKt__LazyJVMKt.lazy(function03);
        Flow flowTransformLatest = FlowKt.transformLatest(headsUpRepository.getActiveHeadsUpRows(), new HeadsUpNotificationInteractor$special$$inlined$flatMapLatest$2(3, null));
        this.topPinnedState = flowTransformLatest;
        HeadsUpNotificationInteractor$special$$inlined$map$1 headsUpNotificationInteractor$special$$inlined$map$1 = new HeadsUpNotificationInteractor$special$$inlined$map$1(i2);
        headsUpNotificationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        VarHandle.storeStoreFence();
        this.hasPinnedRows = headsUpNotificationInteractor$special$$inlined$map$1;
        Function0 function04 = new Function0() { // from class: com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    case 1:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    case 2:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(SetsKt__SetsKt.emptySet());
                    default:
                        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
                        return FlowKt.flowOf(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.isHeadsUpOrAnimatingAway$delegate = LazyKt__LazyJVMKt.lazy(function04);
        Flow flowCombine = FlowKt.combine(deviceEntryFaceAuthInteractor.isBypassEnabled(), shadeInteractor.isShadeFullyCollapsed(), keyguardTransitionInteractor.getCurrentKeyguardState(), notificationsKeyguardInteractor.getAreNotificationsFullyHidden(), new HeadsUpNotificationInteractor$canShowHeadsUp$1(5, null));
        this.canShowHeadsUp = flowCombine;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(flowTransformLatest, flowCombine, new HeadsUpNotificationInteractor$statusBarHeadsUpState$1(3, null)));
        this.statusBarHeadsUpState = flowDistinctUntilChanged;
        HeadsUpNotificationInteractor$special$$inlined$map$1 headsUpNotificationInteractor$special$$inlined$map$12 = new HeadsUpNotificationInteractor$special$$inlined$map$1(i3);
        headsUpNotificationInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.statusBarHeadsUpStatus = headsUpNotificationInteractor$special$$inlined$map$12;
    }

    private final Flow getActiveHeadsUpRows() {
        return (Flow) this.activeHeadsUpRows$delegate.getValue();
    }

    public final Object elementKeyFor(HeadsUpRowKey headsUpRowKey) {
        return ((HeadsUpManagerImpl.HeadsUpEntry) ((HeadsUpRowRepository) headsUpRowKey)).getElementKey();
    }

    public final Flow getActiveHeadsUpRowKeys() {
        return (Flow) this.activeHeadsUpRowKeys$delegate.getValue();
    }

    public final Flow getHasPinnedRows() {
        return this.hasPinnedRows;
    }

    public final Flow getPinnedHeadsUpRowKeys() {
        return (Flow) this.pinnedHeadsUpRowKeys$delegate.getValue();
    }

    public final Flow getStatusBarHeadsUpState() {
        return this.statusBarHeadsUpState;
    }

    public final Flow getStatusBarHeadsUpStatus() {
        return this.statusBarHeadsUpStatus;
    }

    public final Flow getTopHeadsUpRow() {
        return this.topHeadsUpRow;
    }

    public final Flow getTopHeadsUpRowIfPinned() {
        return this.topHeadsUpRowIfPinned;
    }

    public final HeadsUpRowInteractor headsUpRow(HeadsUpRowKey headsUpRowKey) {
        return new HeadsUpRowInteractor((HeadsUpRowRepository) headsUpRowKey);
    }

    public final Flow isHeadsUpOrAnimatingAway() {
        return (Flow) this.isHeadsUpOrAnimatingAway$delegate.getValue();
    }

    public final String notificationKey(HeadsUpRowKey headsUpRowKey) {
        return ((HeadsUpManagerImpl.HeadsUpEntry) ((HeadsUpRowRepository) headsUpRowKey)).getKey();
    }

    public final void onTransitionIdle() {
        ((HeadsUpManagerImpl) this.headsUpRepository).getClass();
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public final void setHeadsUpAnimatingAway(boolean z) {
        this.headsUpRepository.setHeadsUpAnimatingAway(z);
    }

    public final void snooze() {
        ((HeadsUpManagerImpl) this.headsUpRepository).snooze();
    }

    public final void unpinAll(boolean z, String str) {
        this.headsUpRepository.unpinAll(z, str);
    }
}
