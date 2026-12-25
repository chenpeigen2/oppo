package com.android.systemui.deviceentry.domain.interactor;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.keyguard.logging.DeviceEntryLogger;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissActionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardTransitionKeys;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.scene.data.model.SceneStack;
import com.android.systemui.scene.data.model.SceneStackKt;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.BaseShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryInteractor {
    private final Lazy alternateBouncerInteractor;
    private final CoroutineScope applicationScope;
    private final Lazy authenticationInteractor;
    private final kotlin.Lazy canSwipeToEnter$delegate;
    private final DeviceEntryLogger deviceEntryLogger;
    private final Lazy deviceUnlockedInteractor;
    private final Lazy dismissCallbackRegistry;
    private final kotlin.Lazy isDeviceEntered$delegate;
    private final kotlin.Lazy isDeviceEnteredDirectly$delegate;
    private final kotlin.Lazy isDeviceEnteredOnBackStack$delegate;
    private final kotlin.Lazy isUnlocked$delegate;
    private final Lazy keyguardDismissActionInteractor;
    private final Lazy keyguardEnabledInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final Lazy repository;
    private final Lazy sceneBackInteractor;
    private final Lazy sceneInteractor;
    private final Lazy shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final SimBouncerInteractor simBouncerInteractor;
    private final SysuiStatusBarStateController statusBarStateController;
    private final Lazy tableLogBuffer;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor$attemptDeviceEntry$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $loggingReason;
        final /* synthetic */ boolean $skipShowingAlternateBouncer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, String str, Continuation continuation) {
            super(2, continuation);
            this.$skipShowingAlternateBouncer = z;
            this.$loggingReason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceEntryInteractor.this.new AnonymousClass2(this.$skipShowingAlternateBouncer, this.$loggingReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!DeviceEntryInteractor.this.isAuthenticationRequired()) {
                boolean zBooleanValue = ((Boolean) ((KeyguardDismissActionInteractor) DeviceEntryInteractor.this.keyguardDismissActionInteractor.get()).getWillAnimateDismissActionOnLockscreen().getValue()).booleanValue();
                SceneKey sceneKey = (SceneKey) ((SceneInteractor) DeviceEntryInteractor.this.sceneInteractor.get()).getCurrentScene().getValue();
                if (zBooleanValue || (!(Intrinsics.areEqual(sceneKey, Scenes.Shade) || Intrinsics.areEqual(sceneKey, Scenes.QuickSettings)) || SceneStackKt.peek((SceneStack) ((SceneBackInteractor) DeviceEntryInteractor.this.sceneBackInteractor.get()).getBackStack().getValue()) == null)) {
                    boolean zLeaveOpenOnKeyguardHide = ((StatusBarStateControllerImpl) DeviceEntryInteractor.this.statusBarStateController).leaveOpenOnKeyguardHide();
                    DeviceEntryInteractor deviceEntryInteractor = DeviceEntryInteractor.this;
                    if (zLeaveOpenOnKeyguardHide) {
                        DeviceEntryInteractor.access$enterDeviceAndShowShade(deviceEntryInteractor, FileProvider$$ExternalSyntheticOutline0.m("request to unlock and transition to shade (leaveOpenOnKeyguardHide) while authentication isn't required, original reason for request: ", this.$loggingReason), zBooleanValue, DeviceEntryInteractor.this.shadeModeInteractor.isDualShade(), (Set) ((SceneInteractor) DeviceEntryInteractor.this.sceneInteractor.get()).getCurrentOverlays().getValue(), (SceneKey) ((SceneInteractor) DeviceEntryInteractor.this.sceneInteractor.get()).getCurrentScene().getValue(), ((Boolean) ((ShadeInteractor) DeviceEntryInteractor.this.shadeInteractor.get()).isAnyFullyExpanded().getValue()).booleanValue());
                    } else {
                        SceneInteractor.changeScene$default((SceneInteractor) deviceEntryInteractor.sceneInteractor.get(), Scenes.Gone, FileProvider$$ExternalSyntheticOutline0.m("request to unlock device while authentication isn't required, original reason for request: ", this.$loggingReason), zBooleanValue ? KeyguardTransitionKeys.INSTANCE.getWithAnimationOverLockscreen() : null, null, false, null, 56);
                    }
                } else {
                    DeviceEntryInteractor.this.attemptToEnterDeviceByReplacingLockscreenOnBackStack("unlocking while on shade or qs, and animation isn't needed, original reason for request: " + this.$loggingReason);
                }
            } else if (!this.$skipShowingAlternateBouncer && ((Boolean) ((AlternateBouncerInteractor) DeviceEntryInteractor.this.alternateBouncerInteractor.get()).getCanShowAlternateBouncer().getValue()).booleanValue()) {
                ((AlternateBouncerInteractor) DeviceEntryInteractor.this.alternateBouncerInteractor.get()).forceShow();
            } else if (!Intrinsics.areEqual(((SceneInteractor) DeviceEntryInteractor.this.sceneInteractor.get()).getCurrentScene().getValue(), Scenes.Occluded) || !((Boolean) DeviceEntryInteractor.this.simBouncerInteractor.isAnySimSecure().getValue()).booleanValue()) {
                ((SceneInteractor) DeviceEntryInteractor.this.sceneInteractor.get()).showOverlay(Overlays.Bouncer, "request to unlock device while authentication required, original reason for request: " + this.$loggingReason, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor$lockNow$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $debuggingReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$debuggingReason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceEntryInteractor.this.new AnonymousClass1(this.$debuggingReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlowResolveSceneFamilyOrNull;
            SceneKey sceneKey;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardEnabledInteractor keyguardEnabledInteractor = (KeyguardEnabledInteractor) DeviceEntryInteractor.this.keyguardEnabledInteractor.get();
                this.label = 1;
                obj = keyguardEnabledInteractor.isKeyguardEnabledAndNotSuppressed(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue() && !DeviceEntryInteractor.this.isAuthenticationRequired() && (stateFlowResolveSceneFamilyOrNull = ((SceneInteractor) DeviceEntryInteractor.this.sceneInteractor.get()).resolveSceneFamilyOrNull(SceneFamilies.Home)) != null && (sceneKey = (SceneKey) stateFlowResolveSceneFamilyOrNull.getValue()) != null) {
                DeviceEntryInteractor deviceEntryInteractor = DeviceEntryInteractor.this;
                String str = this.$debuggingReason;
                SceneKey sceneKey2 = sceneKey.equals(Scenes.Gone) ? null : sceneKey;
                if (sceneKey2 == null) {
                    sceneKey2 = Scenes.Lockscreen;
                }
                SceneKey sceneKey3 = sceneKey2;
                if (!Intrinsics.areEqual(sceneKey3, Scenes.Lockscreen)) {
                    ((SceneBackInteractor) deviceEntryInteractor.sceneBackInteractor.get()).addLockscreenToBackStack("lock requested when authentication is not required");
                }
                SceneInteractor.changeScene$default((SceneInteractor) deviceEntryInteractor.sceneInteractor.get(), sceneKey3, FileProvider$$ExternalSyntheticOutline0.m("lock now with SWIPE auth method, reason: ", str), null, null, false, null, 60);
            }
            return Unit.INSTANCE;
        }
    }

    public static StateFlow $r8$lambda$4wW_QjVzFFRiDcNQE65hC7elO0Q(DeviceEntryInteractor deviceEntryInteractor) {
        StateFlow deviceUnlockStatus = ((DeviceUnlockedInteractor) deviceEntryInteractor.deviceUnlockedInteractor.get()).getDeviceUnlockStatus();
        DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 = new DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1(0);
        deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = deviceUnlockStatus;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1, deviceEntryInteractor.applicationScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.valueOf(((DeviceUnlockStatus) ((DeviceUnlockedInteractor) deviceEntryInteractor.deviceUnlockedInteractor.get()).getDeviceUnlockStatus().getValue()).isUnlocked));
    }

    public static StateFlow $r8$lambda$CaKSaqh7yauzqkYqELFtT8l127k(DeviceEntryInteractor deviceEntryInteractor) {
        StateFlow backStack = ((SceneBackInteractor) deviceEntryInteractor.sceneBackInteractor.get()).getBackStack();
        DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 = new DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1(3);
        deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = backStack;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1);
        DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$12 = new DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1(4);
        deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$12, deviceEntryInteractor.applicationScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    public static StateFlow $r8$lambda$EPvFvdarYgeHOh8FI44gAtIOr54(DeviceEntryInteractor deviceEntryInteractor) {
        StateFlow currentScene = ((SceneInteractor) deviceEntryInteractor.sceneInteractor.get()).getCurrentScene();
        DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 = new DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1(2);
        deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = currentScene;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(LatestConflatedKt.mapLatestConflated(deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1, new DeviceEntryInteractor$isDeviceEnteredDirectly$2$2(deviceEntryInteractor, null)), deviceEntryInteractor.applicationScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    /* renamed from: $r8$lambda$mWjK61u-eMmMsyEzEheqSPcRE5c, reason: not valid java name */
    public static StateFlow m5711$r8$lambda$mWjK61ueMmMsyEzEheqSPcRE5c(DeviceEntryInteractor deviceEntryInteractor) {
        StateFlow authenticationMethod = ((AuthenticationInteractor) deviceEntryInteractor.authenticationInteractor.get()).getAuthenticationMethod();
        DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 = new DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1(1);
        deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = authenticationMethod;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.combine(deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1, ((KeyguardEnabledInteractor) deviceEntryInteractor.keyguardEnabledInteractor.get()).isKeyguardEnabled(), ((DeviceUnlockedInteractor) deviceEntryInteractor.deviceUnlockedInteractor.get()).getDeviceUnlockStatus(), deviceEntryInteractor.isDeviceEntered(), new DeviceEntryInteractor$canSwipeToEnter$2$2(5, null)), (TableLogBuffer) deviceEntryInteractor.tableLogBuffer.get(), "", "canSwipeToEnter", false), deviceEntryInteractor.applicationScope, SharingStarted.Companion.getEagerly(), null);
    }

    public DeviceEntryInteractor(CoroutineScope coroutineScope, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, SysuiStatusBarStateController sysuiStatusBarStateController, UiEventLogger uiEventLogger, KeyguardInteractor keyguardInteractor, Lazy lazy11, ShadeModeInteractor shadeModeInteractor, DeviceEntryLogger deviceEntryLogger, SimBouncerInteractor simBouncerInteractor) {
        this.applicationScope = coroutineScope;
        this.repository = lazy;
        this.authenticationInteractor = lazy2;
        this.sceneInteractor = lazy3;
        this.deviceUnlockedInteractor = lazy4;
        this.alternateBouncerInteractor = lazy5;
        this.dismissCallbackRegistry = lazy6;
        this.sceneBackInteractor = lazy7;
        this.tableLogBuffer = lazy8;
        this.keyguardDismissActionInteractor = lazy9;
        this.keyguardEnabledInteractor = lazy10;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.uiEventLogger = uiEventLogger;
        this.keyguardInteractor = keyguardInteractor;
        this.shadeInteractor = lazy11;
        this.shadeModeInteractor = shadeModeInteractor;
        this.deviceEntryLogger = deviceEntryLogger;
        this.simBouncerInteractor = simBouncerInteractor;
        DeviceEntryInteractor$$ExternalSyntheticLambda0 deviceEntryInteractor$$ExternalSyntheticLambda0 = new DeviceEntryInteractor$$ExternalSyntheticLambda0(0);
        deviceEntryInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isUnlocked$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda0);
        DeviceEntryInteractor$$ExternalSyntheticLambda0 deviceEntryInteractor$$ExternalSyntheticLambda02 = new DeviceEntryInteractor$$ExternalSyntheticLambda0(1);
        deviceEntryInteractor$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceEnteredDirectly$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda02);
        DeviceEntryInteractor$$ExternalSyntheticLambda0 deviceEntryInteractor$$ExternalSyntheticLambda03 = new DeviceEntryInteractor$$ExternalSyntheticLambda0(2);
        deviceEntryInteractor$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceEnteredOnBackStack$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda03);
        DeviceEntryInteractor$$ExternalSyntheticLambda0 deviceEntryInteractor$$ExternalSyntheticLambda04 = new DeviceEntryInteractor$$ExternalSyntheticLambda0(3);
        deviceEntryInteractor$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceEntered$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda04);
        DeviceEntryInteractor$$ExternalSyntheticLambda0 deviceEntryInteractor$$ExternalSyntheticLambda05 = new DeviceEntryInteractor$$ExternalSyntheticLambda0(4);
        deviceEntryInteractor$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.canSwipeToEnter$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryInteractor$$ExternalSyntheticLambda05);
    }

    public static final void access$enterDeviceAndShowShade(DeviceEntryInteractor deviceEntryInteractor, String str, boolean z, boolean z2, Set set, SceneKey sceneKey, boolean z3) {
        boolean z4;
        deviceEntryInteractor.getClass();
        OverlayKey overlayKey = Overlays.Bouncer;
        boolean zContains = set.contains(overlayKey);
        if (zContains) {
            z4 = true;
            if (!z2 ? !(Intrinsics.areEqual(sceneKey, Scenes.Shade) || Intrinsics.areEqual(sceneKey, Scenes.QuickSettings)) : !(set.contains(Overlays.QuickSettingsShade) || set.contains(Overlays.NotificationsShade))) {
                z4 = false;
            }
        } else {
            z4 = z3;
        }
        if (z2) {
            if (zContains) {
                ((SceneInteractor) deviceEntryInteractor.sceneInteractor.get()).hideOverlay(overlayKey, str, null);
            }
            if (!z4) {
                ((BaseShadeInteractor) deviceEntryInteractor.shadeInteractor.get()).expandNotificationsShade(str, null);
            }
            SceneInteractor sceneInteractor = (SceneInteractor) deviceEntryInteractor.sceneInteractor.get();
            TransitionKey transitionKey = null;
            SceneKey sceneKey2 = Scenes.Gone;
            TransitionKey withAnimationOverLockscreen = KeyguardTransitionKeys.INSTANCE.getWithAnimationOverLockscreen();
            if (z) {
                transitionKey = withAnimationOverLockscreen;
            }
            SceneInteractor.changeScene$default(sceneInteractor, sceneKey2, str, transitionKey, null, false, SceneInteractor.HideOverlayCommand.HideNone.INSTANCE, 24);
            return;
        }
        TransitionKey transitionKey2 = null;
        if (z4) {
            deviceEntryInteractor.attemptToEnterDeviceByReplacingLockscreenOnBackStack(str);
            ((SceneInteractor) deviceEntryInteractor.sceneInteractor.get()).hideOverlay(overlayKey, str, null);
            return;
        }
        SceneInteractor sceneInteractor2 = (SceneInteractor) deviceEntryInteractor.sceneInteractor.get();
        SceneKey sceneKey3 = Scenes.Shade;
        TransitionKey withAnimationOverLockscreen2 = KeyguardTransitionKeys.INSTANCE.getWithAnimationOverLockscreen();
        if (z) {
            transitionKey2 = withAnimationOverLockscreen2;
        }
        SceneInteractor.changeScene$default(sceneInteractor2, sceneKey3, str, transitionKey2, null, false, SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, 24);
    }

    public final void attemptDeviceEntry(String str, IKeyguardDismissCallback iKeyguardDismissCallback, boolean z) {
        if (iKeyguardDismissCallback != null) {
            ((DismissCallbackRegistry) this.dismissCallbackRegistry.get()).addCallback(iKeyguardDismissCallback);
        }
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass2(z, str, null), 3);
    }

    public final void attemptToEnterDeviceByReplacingLockscreenOnBackStack(String str) {
        ((SceneBackInteractor) this.sceneBackInteractor.get()).replaceLockscreenSceneOnBackStack(str);
    }

    public final StateFlow getCanSwipeToEnter() {
        return (StateFlow) this.canSwipeToEnter$delegate.getValue();
    }

    public final boolean isAuthenticationRequired() {
        return !((DeviceUnlockStatus) ((DeviceUnlockedInteractor) this.deviceUnlockedInteractor.get()).getDeviceUnlockStatus().getValue()).isUnlocked && ((AuthenticationMethodModel) ((AuthenticationInteractor) this.authenticationInteractor.get()).getAuthenticationMethod().getValue()).isSecure;
    }

    public final StateFlow isDeviceEntered() {
        return (StateFlow) this.isDeviceEntered$delegate.getValue();
    }

    public final StateFlow isDeviceEnteredDirectly() {
        return (StateFlow) this.isDeviceEnteredDirectly$delegate.getValue();
    }

    public final StateFlow isUnlocked() {
        return (StateFlow) this.isUnlocked$delegate.getValue();
    }

    public final void lockNow(String str) {
        ((DeviceUnlockedInteractor) this.deviceUnlockedInteractor.get()).lockNow(str);
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(str, null), 3);
    }

    public final void attemptDeviceEntry(String str, IKeyguardDismissCallback iKeyguardDismissCallback) {
        attemptDeviceEntry(str, iKeyguardDismissCallback, false);
    }

    public final void attemptDeviceEntry(String str) {
        attemptDeviceEntry(str, null, false);
    }
}
