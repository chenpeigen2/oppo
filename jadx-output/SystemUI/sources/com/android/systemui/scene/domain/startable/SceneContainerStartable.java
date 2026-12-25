package com.android.systemui.scene.domain.startable;

import android.util.IndentingPrintWriter;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.keyguard.AuthInteractionProperties;
import com.android.systemui.CoreStartable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockSource;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.WindowManagerLockscreenVisibilityManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardSurfaceBehindInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor;
import com.android.systemui.keyguard.domain.interactor.TrustInteractor;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.DisabledContentInteractor;
import com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.session.shared.SessionStorage;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.scene.shared.logger.SceneLogger;
import com.android.systemui.scene.shared.logger.SceneLogger$$ExternalSyntheticLambda28;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.util.DumpUtilsKt;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneContainerStartable implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SceneContainerStartable";
    private final ActivityTransitionAnimator activityTransitionAnimator;
    private final AlternateBouncerInteractor alternateBouncerInteractor;
    private final CoroutineScope applicationScope;
    private final AuthInteractionProperties authInteractionProperties = new AuthInteractionProperties();
    private final Lazy authenticationInteractor;
    private final OnBootTransitionInteractor bootInteractor;
    private final BouncerInteractor bouncerInteractor;
    private final Lazy centralSurfacesOptLazy;
    private final DeviceEntryHapticsInteractor deviceEntryHapticsInteractor;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final DeviceUnlockedInteractor deviceUnlockedInteractor;
    private final DisabledContentInteractor disabledContentInteractor;
    private final DismissCallbackRegistry dismissCallbackRegistry;
    private final DeviceEntryFaceAuthInteractor faceUnlockInteractor;
    private final FalsingCollector falsingCollector;
    private final FalsingManager falsingManager;
    private final HeadsUpNotificationInteractor headsUpInteractor;
    private final KeyguardEnabledInteractor keyguardEnabledInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor;
    private final NotificationLockscreenUserManager lockscreenUserManager;
    private final MSDLPlayer msdlPlayer;
    private final KeyguardOcclusionInteractor occlusionInteractor;
    private final PowerInteractor powerInteractor;
    private final SceneBackInteractor sceneBackInteractor;
    private final SceneInteractor sceneInteractor;
    private final SceneLogger sceneLogger;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final Flow shadePendingDisplayId;
    private final SessionStorage shadeSessionStorage;
    private final Lazy simBouncerInteractor;
    private final SysuiStatusBarStateController statusBarStateController;
    private final KeyguardSurfaceBehindInteractor surfaceBehindInteractor;
    private final SysUIStateDisplaysInteractor sysuiStateInteractor;
    private final TableLogBuffer tableLogBuffer;
    private final TrustInteractor trustInteractor;
    private final VibratorHelper vibratorHelper;
    private final KeyguardWakeDirectlyToGoneInteractor wakeDirectlyToGoneInteractor;
    private final NotificationShadeWindowController windowController;
    private final WindowManagerLockscreenVisibilityManager windowManagerLockscreenVisibilityManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.startable.SceneContainerStartable$hydrateLockScreenUserManager$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.scene.domain.startable.SceneContainerStartable$hydrateLockScreenUserManager$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SceneContainerStartable this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.scene.domain.startable.SceneContainerStartable$hydrateLockScreenUserManager$1$2$2, reason: invalid class name and collision with other inner class name */
            final class C03952 extends SuspendLambda implements Function2 {
                /* synthetic */ boolean Z$0;
                int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C03952 c03952 = new C03952(2, continuation);
                    c03952.Z$0 = ((Boolean) obj).booleanValue();
                    return c03952;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C03952) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(z);
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(SceneContainerStartable sceneContainerStartable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sceneContainerStartable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((DeviceUnlockStatus) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                DeviceUnlockSource deviceUnlockSource;
                DeviceUnlockStatus deviceUnlockStatus = (DeviceUnlockStatus) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (deviceUnlockStatus.isUnlocked && (deviceUnlockSource = deviceUnlockStatus.getDeviceUnlockSource()) != null && deviceUnlockSource.getDismissesLockscreen()) {
                        SceneContainerStartable sceneContainerStartable = this.this$0;
                        SceneContainerStartable$hydrateLockScreenUserManager$1$2$$ExternalSyntheticLambda0 sceneContainerStartable$hydrateLockScreenUserManager$1$2$$ExternalSyntheticLambda0 = new SceneContainerStartable$hydrateLockScreenUserManager$1$2$$ExternalSyntheticLambda0();
                        sceneContainerStartable$hydrateLockScreenUserManager$1$2$$ExternalSyntheticLambda0.f$0 = sceneContainerStartable;
                        VarHandle.storeStoreFence();
                        Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(sceneContainerStartable$hydrateLockScreenUserManager$1$2$$ExternalSyntheticLambda0);
                        C03952 c03952 = new C03952(2, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(deviceUnlockStatus);
                        this.label = 1;
                        if (FlowKt.first(flowSnapshotFlow, c03952, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ((NotificationLockscreenUserManagerImpl) this.this$0.lockscreenUserManager).updatePublicMode();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SceneContainerStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(SceneContainerStartable.this.deviceUnlockedInteractor.getDeviceUnlockStatus(), new SceneContainerStartable$hydrateLockScreenUserManager$1$$ExternalSyntheticLambda0());
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(SceneContainerStartable.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowDistinctUntilChanged, anonymousClass2, this) == coroutine_suspended) {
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

    public SceneContainerStartable(ActivityTransitionAnimator activityTransitionAnimator, AlternateBouncerInteractor alternateBouncerInteractor, CoroutineScope coroutineScope, Lazy lazy, OnBootTransitionInteractor onBootTransitionInteractor, BouncerInteractor bouncerInteractor, Lazy lazy2, DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, DeviceEntryInteractor deviceEntryInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor, DeviceUnlockedInteractor deviceUnlockedInteractor, DisabledContentInteractor disabledContentInteractor, DismissCallbackRegistry dismissCallbackRegistry, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, FalsingCollector falsingCollector, FalsingManager falsingManager, HeadsUpNotificationInteractor headsUpNotificationInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, KeyguardInteractor keyguardInteractor, KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor, NotificationLockscreenUserManager notificationLockscreenUserManager, MSDLPlayer mSDLPlayer, KeyguardOcclusionInteractor keyguardOcclusionInteractor, PowerInteractor powerInteractor, SceneBackInteractor sceneBackInteractor, SceneInteractor sceneInteractor, SceneLogger sceneLogger, Lazy lazy3, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, SessionStorage sessionStorage, Lazy lazy4, SysuiStatusBarStateController sysuiStatusBarStateController, KeyguardSurfaceBehindInteractor keyguardSurfaceBehindInteractor, SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor, TableLogBuffer tableLogBuffer, TrustInteractor trustInteractor, VibratorHelper vibratorHelper, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, NotificationShadeWindowController notificationShadeWindowController, WindowManagerLockscreenVisibilityManager windowManagerLockscreenVisibilityManager) {
        this.activityTransitionAnimator = activityTransitionAnimator;
        this.alternateBouncerInteractor = alternateBouncerInteractor;
        this.applicationScope = coroutineScope;
        this.authenticationInteractor = lazy;
        this.bootInteractor = onBootTransitionInteractor;
        this.bouncerInteractor = bouncerInteractor;
        this.centralSurfacesOptLazy = lazy2;
        this.deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.deviceUnlockedInteractor = deviceUnlockedInteractor;
        this.disabledContentInteractor = disabledContentInteractor;
        this.dismissCallbackRegistry = dismissCallbackRegistry;
        this.faceUnlockInteractor = deviceEntryFaceAuthInteractor;
        this.falsingCollector = falsingCollector;
        this.falsingManager = falsingManager;
        this.headsUpInteractor = headsUpNotificationInteractor;
        this.keyguardEnabledInteractor = keyguardEnabledInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardShowWhileAwakeInteractor = keyguardShowWhileAwakeInteractor;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.msdlPlayer = mSDLPlayer;
        this.occlusionInteractor = keyguardOcclusionInteractor;
        this.powerInteractor = powerInteractor;
        this.sceneBackInteractor = sceneBackInteractor;
        this.sceneInteractor = sceneInteractor;
        this.sceneLogger = sceneLogger;
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.shadeSessionStorage = sessionStorage;
        this.simBouncerInteractor = lazy4;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.surfaceBehindInteractor = keyguardSurfaceBehindInteractor;
        this.sysuiStateInteractor = sysUIStateDisplaysInteractor;
        this.tableLogBuffer = tableLogBuffer;
        this.trustInteractor = trustInteractor;
        this.vibratorHelper = vibratorHelper;
        this.wakeDirectlyToGoneInteractor = keyguardWakeDirectlyToGoneInteractor;
        this.windowController = notificationShadeWindowController;
        this.windowManagerLockscreenVisibilityManager = windowManagerLockscreenVisibilityManager;
        this.shadePendingDisplayId = ((ShadeDisplaysInteractor) lazy3.get()).getPendingDisplayId();
    }

    public static final boolean access$onNotifShadeOverlay(SceneContainerStartable sceneContainerStartable) {
        Set<OverlayKey> currentOverlays = sceneContainerStartable.sceneInteractor.getTransitionState().getCurrentOverlays();
        OverlayKey overlayKey = Overlays.NotificationsShade;
        return currentOverlays.contains(overlayKey) && !TransitionState.isTransitioning$default(sceneContainerStartable.sceneInteractor.getTransitionState(), overlayKey, null, 2);
    }

    public static final boolean access$onOrLeavingKeyguard(SceneContainerStartable sceneContainerStartable) {
        TransitionState transitionState = sceneContainerStartable.sceneInteractor.getTransitionState();
        SceneKey sceneKey = Scenes.Lockscreen;
        if (transitionState.isIdle(sceneKey) || TransitionState.isTransitioning$default(transitionState, sceneKey, null, 2)) {
            return true;
        }
        OverlayKey overlayKey = Overlays.Bouncer;
        return transitionState.isIdle(overlayKey) || TransitionState.isTransitioning$default(transitionState, overlayKey, null, 2);
    }

    private final CentralSurfaces getCentralSurfaces() {
        return (CentralSurfaces) ((Optional) this.centralSurfacesOptLazy.get()).orElse(null);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.append(SceneContainerFlag.DESCRIPTION).println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            indentingPrintWriterAsIndenting.append("Framework availability").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            indentingPrintWriterAsIndenting.increaseIndent();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isEnabled", Boolean.FALSE);
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isEnabledOnVariant", Boolean.TRUE);
            indentingPrintWriterAsIndenting.decreaseIndent();
        } catch (Throwable th) {
            throw th;
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final void hydrateLockScreenUserManager() {
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        SceneLogger sceneLogger = this.sceneLogger;
        sceneLogger.getClass();
        SceneLogger$$ExternalSyntheticLambda28 sceneLogger$$ExternalSyntheticLambda28 = new SceneLogger$$ExternalSyntheticLambda28();
        sceneLogger$$ExternalSyntheticLambda28.f$0 = sceneLogger;
        VarHandle.storeStoreFence();
        sceneLogger.withQueue(sceneLogger$$ExternalSyntheticLambda28);
    }
}
