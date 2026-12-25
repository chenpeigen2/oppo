package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TrackGroupUtils;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.ShouldShowForDisplay;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarVisibilityInteractor {
    private static final String COL_ALLOWED_BY_SCENE = "allowedByScene";

    @Deprecated
    public static final String COL_ALLOWED_LEGACY = "allowedLegacy";

    @Deprecated
    public static final String COL_GONE_TO_DREAM = "Gone->Dreaming";

    @Deprecated
    public static final String COL_KEYGUARD_STATE = "keyguardState";

    @Deprecated
    public static final String COL_SHADE_EXPANDED_ENOUGH = "shadeExpandedEnough";
    private static final String COL_VISIBLE = "visible";
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TRACK_GROUP = "StatusBar";
    private final StateFlow canShowOngoingActivityChips;
    private final StateFlow currentKeyguardState;
    private final Flow isHomeScreenStatusBarAllowedLegacy;
    private final StateFlow isHomeStatusBarAllowed;
    private final Flow isHomeStatusBarAllowedByScene;
    private final Flow isHomeStatusBarAllowedCompat;
    private final Flow isHomeStatusBarAllowedLegacyWithTopAppHideState;
    private final Flow isSceneGone;
    private final StateFlow isShadeExpandedEnough;
    private final StateFlow isShadeVisibleOnAnyDisplay;
    private final Flow isShadeVisibleOnThisDisplay;
    private final StateFlow isShadeWindowOnThisDisplay;
    private final Flow isTransitioningFromGoneToDream;
    private final OplusSeparateNotificationAndQSEx separateNotificationAndQSEx;
    private final Flow shouldHideStatusBarForLockscreenCamera;
    private final Flow shouldHideStatusBarForSecureCamera;
    private final StateFlow shouldHomeStatusBarBeVisible;
    private final ShouldShowForDisplay shouldShowForDisplay;
    private final TableLogBuffer tableLogger;
    public final int thisDisplayId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final String tableLogBufferName(int i) {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "StatusBarVisibilityViewModelTableLog[", "]");
        }
    }

    public StatusBarVisibilityInteractor(int i, HomeStatusBarInteractor homeStatusBarInteractor, CoroutineScope coroutineScope, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, ShadeInteractor shadeInteractor, Provider provider, SceneInteractor sceneInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, DesktopInteractor desktopInteractor, CoroutineDispatcher coroutineDispatcher, TableLogBufferFactory tableLogBufferFactory, OplusSeparateNotificationAndQSEx oplusSeparateNotificationAndQSEx, ShouldShowForDisplay shouldShowForDisplay, OplusStatusBarVisibilityInteractorEx oplusStatusBarVisibilityInteractorEx) {
        this.thisDisplayId = i;
        this.separateNotificationAndQSEx = oplusSeparateNotificationAndQSEx;
        this.shouldShowForDisplay = shouldShowForDisplay;
        TableLogBuffer orCreate = tableLogBufferFactory.getOrCreate(Companion.tableLogBufferName(i), 200);
        this.tableLogger = orCreate;
        Flow flowOnEach = FlowKt.onEach(keyguardTransitionInteractor.getCurrentKeyguardState(), new StatusBarVisibilityInteractor$currentKeyguardState$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowOnEach, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), keyguardTransitionInteractor.getCurrentKeyguardState().getValue());
        this.currentKeyguardState = stateFlowStateIn;
        StateFlow pendingDisplayId = ((ShadeDisplaysInteractor) provider.get()).getPendingDisplayId();
        StatusBarVisibilityInteractor$special$$inlined$map$1 statusBarVisibilityInteractor$special$$inlined$map$1 = new StatusBarVisibilityInteractor$special$$inlined$map$1();
        statusBarVisibilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = pendingDisplayId;
        statusBarVisibilityInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(statusBarVisibilityInteractor$special$$inlined$map$1, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.isShadeWindowOnThisDisplay = stateFlowStateIn2;
        StateFlow anyExpansion = shadeInteractor.getAnyExpansion();
        StatusBarVisibilityInteractor$special$$inlined$map$2 statusBarVisibilityInteractor$special$$inlined$map$2 = new StatusBarVisibilityInteractor$special$$inlined$map$2(0);
        statusBarVisibilityInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(statusBarVisibilityInteractor$special$$inlined$map$2), orCreate, "", COL_SHADE_EXPANDED_ENOUGH, false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isShadeExpandedEnough = stateFlowStateIn3;
        this.isShadeVisibleOnAnyDisplay = stateFlowStateIn3;
        this.isShadeVisibleOnThisDisplay = FlowKt.combine(stateFlowStateIn2, stateFlowStateIn3, new StatusBarVisibilityInteractor$isShadeVisibleOnThisDisplay$1(3, null));
        StatusBarVisibilityInteractor$special$$inlined$map$2 statusBarVisibilityInteractor$special$$inlined$map$22 = new StatusBarVisibilityInteractor$special$$inlined$map$2(1);
        statusBarVisibilityInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn4 = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(statusBarVisibilityInteractor$special$$inlined$map$22), orCreate, "", COL_ALLOWED_LEGACY, false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isHomeScreenStatusBarAllowedLegacy = stateFlowStateIn4;
        Flow oplusHomeStatusBarAllowed = oplusStatusBarVisibilityInteractorEx.getOplusHomeStatusBarAllowed(stateFlowStateIn4);
        this.isHomeStatusBarAllowedLegacyWithTopAppHideState = oplusHomeStatusBarAllowed;
        StateFlow currentScene = sceneInteractor.getCurrentScene();
        StatusBarVisibilityInteractor$special$$inlined$map$2 statusBarVisibilityInteractor$special$$inlined$map$23 = new StatusBarVisibilityInteractor$special$$inlined$map$2(2);
        statusBarVisibilityInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = currentScene;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(statusBarVisibilityInteractor$special$$inlined$map$23);
        this.isSceneGone = flowDistinctUntilChanged;
        this.isHomeStatusBarAllowedByScene = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged, stateFlowStateIn3, keyguardOcclusionInteractor.isKeyguardOccluded(), stateFlowStateIn2, new StatusBarVisibilityInteractor$isHomeStatusBarAllowedByScene$1(5, null))), orCreate, "", COL_ALLOWED_BY_SCENE, false);
        this.isHomeStatusBarAllowedCompat = oplusHomeStatusBarAllowed;
        Edge.Companion companion2 = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        Flow flowFlowOn = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isInTransition(companion2.create(sceneKey, keyguardState), companion2.create(KeyguardState.GONE, keyguardState))), orCreate, "", COL_GONE_TO_DREAM, false), coroutineDispatcher);
        this.isTransitioningFromGoneToDream = flowFlowOn;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        StateFlow stateFlowStateIn5 = FlowKt.stateIn(FlowKt.onEach(oplusHomeStatusBarAllowed, new StatusBarVisibilityInteractor$special$$inlined$traceEach$default$1(new TraceStateLogger(TrackGroupUtils.trackGroup(TRACK_GROUP, "isHomeStatusBarAllowed"), false, false, true, 6), null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isHomeStatusBarAllowed = stateFlowStateIn5;
        Flow shouldHideStatusBarForSecureCamera = homeStatusBarInteractor.getShouldHideStatusBarForSecureCamera();
        this.shouldHideStatusBarForSecureCamera = shouldHideStatusBarForSecureCamera;
        Flow shouldHideStatusBarForLockscreenCamera = homeStatusBarInteractor.getShouldHideStatusBarForLockscreenCamera();
        this.shouldHideStatusBarForLockscreenCamera = shouldHideStatusBarForLockscreenCamera;
        this.canShowOngoingActivityChips = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(stateFlowStateIn5, shouldHideStatusBarForSecureCamera, desktopInteractor.getUseDesktopStatusBar(), oplusStatusBarVisibilityInteractorEx.getMiniCapsuleShowing(), shouldHideStatusBarForLockscreenCamera, new StatusBarVisibilityInteractor$canShowOngoingActivityChips$1(this, null))), new StatusBarVisibilityInteractor$special$$inlined$traceEach$default$2(new TraceStateLogger(TrackGroupUtils.trackGroup(TRACK_GROUP, "canShowOngoingActivityChips"), false, false, true, 6), null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        Flow[] flowArr = {shouldHideStatusBarForLockscreenCamera, oplusSeparateNotificationAndQSEx.shouldHideStatusBar(), stateFlowStateIn5, shouldHideStatusBarForSecureCamera, flowFlowOn, keyguardInteractor.isKeyguardVisible()};
        StatusBarVisibilityInteractor$special$$inlined$map$2 statusBarVisibilityInteractor$special$$inlined$map$24 = new StatusBarVisibilityInteractor$special$$inlined$map$2(3);
        statusBarVisibilityInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        this.shouldHomeStatusBarBeVisible = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(statusBarVisibilityInteractor$special$$inlined$map$24), orCreate, "", "visible", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    public final StateFlow getCanShowOngoingActivityChips() {
        return this.canShowOngoingActivityChips;
    }

    public final Flow getShouldHideStatusBarForLockscreenCamera() {
        return this.shouldHideStatusBarForLockscreenCamera;
    }

    public final Flow getShouldHideStatusBarForSecureCamera() {
        return this.shouldHideStatusBarForSecureCamera;
    }

    public final StateFlow getShouldHomeStatusBarBeVisible() {
        return this.shouldHomeStatusBarBeVisible;
    }

    public final StateFlow isHomeStatusBarAllowed() {
        return this.isHomeStatusBarAllowed;
    }

    public final StateFlow isShadeWindowOnThisDisplay() {
        return this.isShadeWindowOnThisDisplay;
    }
}
