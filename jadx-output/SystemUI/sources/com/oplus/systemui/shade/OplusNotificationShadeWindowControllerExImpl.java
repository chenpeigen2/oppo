package com.oplus.systemui.shade;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.OplusNotificationShadeWindowControllerEx;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeWindowLogger;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeDepthControllerEx;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.heytap.accessory.bean.AdvertiseSetting;
import com.oplus.keyguard.OplusPowerBlockController;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.common.OplusHdrUIController;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusNotificationShadeWindowControllerExImpl extends OplusNotificationShadeWindowControllerEx implements OplusNotificationEx {
    public static final Companion Companion = new Companion();
    public static final String SHADE_TOP_UI_TAG = "NotificationShadeWindowController";
    public static final String TAG = "OplusNotificationShadeWindowControllerExImpl";
    private final Context context;
    public boolean delayCancelUxForUnlockScene;
    private final Lazy dozeParameters;
    private final Lazy flavorManager;
    private final OplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1 keyguardStateCallback;
    private final Lazy keyguardStateController;
    private final Lazy keyguardStyleClockController;
    private final Lazy keyguardViewMediator;
    private final Lazy lockScreenNotificationExtStateManager;
    private View mAodRootView;
    public boolean mDebugBackGestureLog;
    public int mKeepKeyguardOn;
    public volatile boolean mPowerBlock;
    private View mPowerBlockView;
    private final Lazy notificationShadeDepthControllerEx;
    private final Lazy notificationShadeWindowController;
    private final Lazy oplusHdrUIController;
    private final Lazy oplusKeyguardViewMediatorExImpl;
    private final Lazy oplusLockScreenWallpaperController;
    private final Lazy oplusPowerBlockController;
    private final PanelAnimationEx panelAnimationEx;
    private final Lazy powerInteractor;
    private final Lazy remoteInputManager;
    private final Lazy separateNotificationAndQSEx;
    private final Lazy shadeWindowLogger;
    private final Lazy switchUserUtilLazy;
    private final Runnable timeoutUnlockSceneDelayRunnable;
    private final Lazy topUiController;
    public boolean upgradeUxFlag;
    private final Runnable uxFlagUpdateRunnable;
    private final SysUIViewDialogInteractor viewDialogInteractor;
    private final Lazy wakefulnessLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl$attach$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ NotificationShadeWindowControllerImpl $nswc;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl$attach$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        final class C08911 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationShadeWindowControllerImpl $nswc;
            int label;
            final /* synthetic */ OplusNotificationShadeWindowControllerExImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl$attach$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C08921 implements FlowCollector {
                public /* synthetic */ NotificationShadeWindowControllerImpl $nswc;
                public /* synthetic */ OplusNotificationShadeWindowControllerExImpl this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ((Boolean) obj).booleanValue();
                    this.this$0.tryToShowWallpaperAndRelayoutWhileWakingUp(this.$nswc);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08911(OplusNotificationShadeWindowControllerExImpl oplusNotificationShadeWindowControllerExImpl, NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusNotificationShadeWindowControllerExImpl;
                this.$nswc = notificationShadeWindowControllerImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08911(this.this$0, this.$nswc, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08911) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowIsAwake = ((PowerInteractor) this.this$0.powerInteractor.get()).isAwake();
                    OplusNotificationShadeWindowControllerExImpl oplusNotificationShadeWindowControllerExImpl = this.this$0;
                    NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.$nswc;
                    C08921 c08921 = new C08921();
                    c08921.this$0 = oplusNotificationShadeWindowControllerExImpl;
                    c08921.$nswc = notificationShadeWindowControllerImpl;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowIsAwake.collect(c08921, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl, Continuation continuation) {
            super(3, continuation);
            this.$nswc = notificationShadeWindowControllerImpl;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = OplusNotificationShadeWindowControllerExImpl.this.new AnonymousClass1(this.$nswc, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C08911 c08911 = new C08911(OplusNotificationShadeWindowControllerExImpl.this, this.$nswc, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c08911, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl$attach$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl$attach$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusNotificationShadeWindowControllerExImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl$attach$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C08931 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusNotificationShadeWindowControllerExImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl$attach$2$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C08941 implements FlowCollector {
                    public /* synthetic */ OplusNotificationShadeWindowControllerExImpl this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) obj;
                        OplusNotificationShadeWindowControllerExImpl oplusNotificationShadeWindowControllerExImpl = this.this$0;
                        if (oplusNotificationShadeWindowControllerExImpl.mDebugBackGestureLog) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("extStateEvent: enter EXT_STATE_IMMERSIVE  ", OplusNotificationShadeWindowControllerExImpl.TAG, extStateEvent.getNewState() == 2);
                        }
                        NotificationShadeWindowState currentShadeWindowState = ((NotificationShadeWindowController) oplusNotificationShadeWindowControllerExImpl.notificationShadeWindowController.get()).getCurrentShadeWindowState();
                        currentShadeWindowState.getClass();
                        oplusNotificationShadeWindowControllerExImpl.updateBackGestureEnable(currentShadeWindowState);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08931(OplusNotificationShadeWindowControllerExImpl oplusNotificationShadeWindowControllerExImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusNotificationShadeWindowControllerExImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08931(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08931) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow extStateEvent = ((LockScreenNotificationExtStateManager) this.this$0.lockScreenNotificationExtStateManager.get()).getExtStateEvent();
                        OplusNotificationShadeWindowControllerExImpl oplusNotificationShadeWindowControllerExImpl = this.this$0;
                        C08941 c08941 = new C08941();
                        c08941.this$0 = oplusNotificationShadeWindowControllerExImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (extStateEvent.collect(c08941, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OplusNotificationShadeWindowControllerExImpl oplusNotificationShadeWindowControllerExImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusNotificationShadeWindowControllerExImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C08931(this.this$0, null), 2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = OplusNotificationShadeWindowControllerExImpl.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(OplusNotificationShadeWindowControllerExImpl.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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

    public OplusNotificationShadeWindowControllerExImpl(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, PanelAnimationEx panelAnimationEx, SysUIViewDialogInteractor sysUIViewDialogInteractor, Lazy lazy12, Lazy lazy13, Lazy lazy14, Lazy lazy15, Lazy lazy16, Lazy lazy17, Lazy lazy18, Lazy lazy19) {
        this.context = context;
        this.oplusPowerBlockController = lazy;
        this.wakefulnessLifecycle = lazy2;
        this.flavorManager = lazy3;
        this.oplusKeyguardViewMediatorExImpl = lazy4;
        this.switchUserUtilLazy = lazy5;
        this.notificationShadeDepthControllerEx = lazy6;
        this.shadeWindowLogger = lazy7;
        this.powerInteractor = lazy8;
        this.dozeParameters = lazy9;
        this.keyguardViewMediator = lazy10;
        this.separateNotificationAndQSEx = lazy11;
        this.panelAnimationEx = panelAnimationEx;
        this.viewDialogInteractor = sysUIViewDialogInteractor;
        this.oplusLockScreenWallpaperController = lazy12;
        this.remoteInputManager = lazy13;
        this.notificationShadeWindowController = lazy14;
        this.lockScreenNotificationExtStateManager = lazy15;
        this.oplusHdrUIController = lazy16;
        this.topUiController = lazy17;
        this.keyguardStateController = lazy18;
        this.keyguardStyleClockController = lazy19;
        OplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1 oplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1 = new OplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1(0);
        oplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.uxFlagUpdateRunnable = oplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1;
        OplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1 oplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$12 = new OplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$1(1);
        oplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.timeoutUnlockSceneDelayRunnable = oplusNotificationShadeWindowControllerExImpl$uxFlagUpdateRunnable$12;
        OplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1 oplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1 = new OplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1();
        oplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStateCallback = oplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void adjustShadeUxFlag(android.content.Context r4, boolean r5) {
        /*
            r3 = this;
            r3.upgradeUxFlag = r5
            android.os.Handler r0 = r4.getMainThreadHandler()
            java.lang.Runnable r1 = r3.uxFlagUpdateRunnable
            r0.removeCallbacks(r1)
            if (r5 == 0) goto L13
            java.lang.Runnable r3 = r3.uxFlagUpdateRunnable
            r3.run()
            return
        L13:
            boolean r5 = r3.delayCancelUxForUnlockScene
            if (r5 == 0) goto L25
            com.oplusos.systemui.common.feature.FeatureOption r5 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r5.getClass()
            boolean r5 = com.oplusos.systemui.common.feature.FeatureOption.isLightOs()
            if (r5 != 0) goto L25
            r0 = 3000(0xbb8, double:1.482E-320)
            goto L27
        L25:
            r0 = 500(0x1f4, double:2.47E-321)
        L27:
            boolean r5 = r3.delayCancelUxForUnlockScene
            if (r5 == 0) goto L37
            r5 = 0
            r3.delayCancelUxForUnlockScene = r5
            android.os.Handler r5 = r4.getMainThreadHandler()
            java.lang.Runnable r2 = r3.timeoutUnlockSceneDelayRunnable
            r5.removeCallbacks(r2)
        L37:
            android.os.Handler r4 = r4.getMainThreadHandler()
            java.lang.Runnable r3 = r3.uxFlagUpdateRunnable
            r4.postDelayed(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl.adjustShadeUxFlag(android.content.Context, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void applyWindowColorMode(NotificationShadeWindowState notificationShadeWindowState, WindowManager.LayoutParams layoutParams) {
        ((OplusHdrUIController) this.oplusHdrUIController.get()).setIsAod(notificationShadeWindowState.dozing);
        boolean zIsHdrEffectEnabled = ((OplusHdrUIController) this.oplusHdrUIController.get()).isHdrEffectEnabled();
        Object[] objArr = notificationShadeWindowState.keyguardShowing && !notificationShadeWindowState.keyguardOccluded;
        if (zIsHdrEffectEnabled) {
            layoutParams.setColorMode(objArr != false ? 2 : 0);
            ((OplusHdrUIController) this.oplusHdrUIController.get()).getClass();
            layoutParams.setDesiredHdrHeadroom(objArr != false ? 1.1f : 0.0f);
        } else if (KeyguardFeatureOption.INSTANCE.getSSupportWcgColorMode()) {
            layoutParams.setColorMode(notificationShadeWindowState.keyguardShowing ? 1 : 0);
        }
        ((OplusHdrUIController) this.oplusHdrUIController.get()).notifyHdrEffectChangedCallbacks(layoutParams.getColorMode() == 2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(layoutParams.getColorMode(), "applyWindowColorMode: ", "OplusNotificationShadeWindowControllerExImpl-->", "SystemUi--Keyguard");
        }
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void attach(NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        ViewGroup windowRootView;
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        OplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1 oplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1 = this.keyguardStateCallback;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) oplusNotificationShadeWindowControllerExImpl$keyguardStateCallback$1);
        ((OplusPowerBlockController) this.oplusPowerBlockController.get()).onStart();
        ((OplusHdrUIController) this.oplusHdrUIController.get()).onStart();
        if (isEarlyShowWallpaperFeatureEnable() && (windowRootView = notificationShadeWindowControllerImpl.getWindowRootView()) != null) {
            RepeatWhenAttachedKt.repeatWhenAttached$default(windowRootView, null, new AnonymousClass1(notificationShadeWindowControllerImpl, null), 3);
        }
        AODDisplayUtil.getInstance(this.context).mOplusAODRefreshRateController.registerDisplayStateListener();
        ViewGroup windowRootView2 = notificationShadeWindowControllerImpl.getWindowRootView();
        if (windowRootView2 != null) {
            RepeatWhenAttachedKt.repeatWhenAttached$default(windowRootView2, null, new AnonymousClass2(null), 3);
        }
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void dump(PrintWriter printWriter, String[] strArr) {
        try {
            if (strArr.length == 2 && "backgesturelog".equals(strArr[0])) {
                String str = strArr[1];
                if ("enable".equals(str)) {
                    this.mDebugBackGestureLog = true;
                    printWriter.println("OplusNotificationShadeWindowControllerExImpl: Enable updateBackGestureEnable log;");
                } else if ("disable".equals(str)) {
                    this.mDebugBackGestureLog = false;
                    printWriter.println("OplusNotificationShadeWindowControllerExImpl: Disable updateBackGestureEnable log;");
                }
            }
            printWriter.println("OplusNotificationShadeWindowControllerExImpl:");
            printWriter.println("\tmDebugBackGestureLog=" + this.mDebugBackGestureLog);
        } catch (NullPointerException e) {
            Log.e(TAG, "dump: NullPointerException caught, writer or args may be null", e);
        } catch (Exception e2) {
            Log.e(TAG, "dump: Unexpected exception", e2);
        }
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public int getKeepKeyguardOnDuration() {
        return AdvertiseSetting.LIMITED_ADVETISING_MAX_MILLIS;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public int getKeyguardTurnOffDurationWhenWakingByNotification() {
        return 7000;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public final void hideViewIfNeeded() {
        ((NotificationRemoteInputManager) this.remoteInputManager.get()).closeRemoteInputs();
        this.viewDialogInteractor.dismissDialog("instant");
    }

    public final boolean isEarlyShowWallpaperFeatureEnable() {
        return ScrimUtil.getAnimLevel() == 4 || ScrimUtil.getAnimLevel() == 3 || !((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).isLiveWallpaper;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public boolean isErrorFpTouchWhenScreenOff(NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        View view;
        View viewFindViewById = this.mAodRootView;
        if (viewFindViewById == null) {
            ViewGroup windowRootView = notificationShadeWindowControllerImpl.getWindowRootView();
            viewFindViewById = windowRootView != null ? windowRootView.findViewById(R.id.aod_off_layout) : null;
        }
        this.mAodRootView = viewFindViewById;
        return ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).getLastWakeReason() == 98 && (view = this.mAodRootView) != null && view.getVisibility() == 0;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public final boolean isKeepKeyguardOn() {
        return this.mKeepKeyguardOn == 1;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public final boolean isOneshotFollowHandle() {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = (KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get();
        return keyguardStyleClockControllerImpl.getCachedOneShotSessionActive() && keyguardStyleClockControllerImpl.getFollowHandProgress() > 0.0f;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public final boolean isPowerBlock() {
        return this.mPowerBlock;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public boolean isShadeExpandedFromOtherScene(NotificationShadeWindowState notificationShadeWindowState, NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        boolean zIsErrorFpTouchWhenScreenOff = isErrorFpTouchWhenScreenOff(notificationShadeWindowControllerImpl);
        boolean zCheckMaskShow = AODDisplayUtil.getInstance(this.context).mOplusAODMaskAnimController.checkMaskShow(notificationShadeWindowControllerImpl.getWindowRootView());
        boolean z = (this.mPowerBlock && zIsErrorFpTouchWhenScreenOff) || notificationShadeWindowState.qsPanelVisible || zCheckMaskShow;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("isExpanded: isPowerBlock=", " ,isErrorFpTouchWhenScreenOff=", " ,qsPanelVisible=", this.mPowerBlock, zIsErrorFpTouchWhenScreenOff), notificationShadeWindowState.qsPanelVisible, ", isAodMaskShow=", zCheckMaskShow), null, 8);
        ((ShadeWindowLogger) this.shadeWindowLogger.get()).logIsExpandedEx(z, this.mPowerBlock, zIsErrorFpTouchWhenScreenOff, notificationShadeWindowState.qsPanelVisible, zCheckMaskShow);
        return z;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public final boolean isWakingByNotification() {
        return AODDisplayUtil.getInstance(this.context).getPmWakeReason() == 999;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void logShadeFocusable(NotificationShadeWindowState notificationShadeWindowState, int i) {
        boolean z = notificationShadeWindowState.notificationShadeFocusable;
        boolean z2 = notificationShadeWindowState.shadeOrQsExpanded;
        boolean z3 = notificationShadeWindowState.bouncerShowing;
        boolean z4 = notificationShadeWindowState.keyguardShowing;
        boolean z5 = notificationShadeWindowState.keyguardOccluded;
        boolean z6 = notificationShadeWindowState.keyguardNeedsInput;
        boolean z7 = NotificationRemoteInputManager.ENABLE_REMOTE_INPUT;
        boolean z8 = notificationShadeWindowState.remoteInputActive;
        boolean z9 = notificationShadeWindowState.glanceableHubShowing;
        boolean z10 = notificationShadeWindowState.keyguardIsAboutToOccluded;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("mNotificationShadeFocusable= ", ", mPanelExpanded= ", ", mBouncerShowing= ", z, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", mKeyguardShowing= ", ", mKeyguardOccluded= ", sbM, z3, z4);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", mKeyguardNeedsInput= ", ", ENABLE_REMOTE_INPUT= ", sbM, z5, z6);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", mRemoteInputActive= ", ", glanceableHubShowing= ", sbM, z7, z8);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", keyguardIsAboutToOccluded= ", ", layoutFlags= ", sbM, z9, z10);
        sbM.append(i);
        String string = sbM.toString();
        Handler handler = OplusNotificationLogger.LOG_HANDLER;
        LogUtil.i(LogUtil.TAG_NOTIFICATION, TAG, "SHADE_FOCUSABLE-->".concat(string));
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void logShadeVisible(NotificationShadeWindowState notificationShadeWindowState, boolean z) {
        boolean z2 = notificationShadeWindowState.keyguardShowing;
        boolean z3 = notificationShadeWindowState.keyguardOccluded;
        boolean z4 = notificationShadeWindowState.panelVisible;
        boolean z5 = notificationShadeWindowState.keyguardFadingAway;
        boolean z6 = notificationShadeWindowState.keyguardGoingAway;
        boolean z7 = notificationShadeWindowState.bouncerShowing;
        int i = notificationShadeWindowState.scrimsVisibility;
        int i2 = notificationShadeWindowState.backgroundBlurRadius;
        boolean z8 = notificationShadeWindowState.forcePluginOpen;
        boolean z9 = notificationShadeWindowState.mediaBackdropShowing;
        float blurFraction = ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).getBlurFraction();
        float blurFraction2 = this.panelAnimationEx.getPanelExpandFraction().getBlurFraction();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("mKeyguardShowing= ", ", mKeyguardOccluded= ", ", mPanelVisible= ", z2, z3);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", mKeyguardFadingAway= ", ", mKeyguardGoingAway= ", sbM, z4, z5);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", mBouncerShowing= ", ", mScrimsVisibility= ", sbM, z6, z7);
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", mBackgroundBlurRadius= ", ", mForcePluginOpen= ", sbM);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", mediaBackdropShowing= ", ", viewVisibility= ", sbM, z8, z9);
        sbM.append(z);
        sbM.append(", qsBlurFraction= ");
        sbM.append(blurFraction);
        sbM.append(", panelBlurFraction= ");
        sbM.append(blurFraction2);
        String string = sbM.toString();
        Handler handler = OplusNotificationLogger.LOG_HANDLER;
        LogUtil.i(LogUtil.TAG_NOTIFICATION, TAG, "SHADE_VISIBLE-->".concat(string));
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void refreshRealPowerBlock(boolean z, NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        View viewFindViewById;
        boolean z2 = this.mPowerBlock && z;
        ViewGroup windowRootView = notificationShadeWindowControllerImpl.getWindowRootView();
        if (windowRootView != null && (viewFindViewById = windowRootView.findViewById(R.id.powerblock_mask)) != null) {
            viewFindViewById.setVisibility(z2 ? 0 : 8);
        }
        Log.i(TAG, "mPowerBlock: block=" + z + " refreshRealBlock=" + z2);
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public final void restrainNavigationBarInvertColor(boolean z, boolean z2) {
        if (z2 != z) {
            ((NotificationShadeDepthControllerEx) this.notificationShadeDepthControllerEx.get()).restrainNavigationBarInvertColor(4, z2);
        }
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void setKeepKeyguardOn(int i) {
        this.mKeepKeyguardOn = i;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void setNotificationShadeSurfaceAlpha(float f) {
        OplusNotificationShadeWindowControllerExImpl$setNotificationShadeSurfaceAlpha$showAction$1 oplusNotificationShadeWindowControllerExImpl$setNotificationShadeSurfaceAlpha$showAction$1 = new OplusNotificationShadeWindowControllerExImpl$setNotificationShadeSurfaceAlpha$showAction$1();
        oplusNotificationShadeWindowControllerExImpl$setNotificationShadeSurfaceAlpha$showAction$1.this$0 = this;
        oplusNotificationShadeWindowControllerExImpl$setNotificationShadeSurfaceAlpha$showAction$1.$alpha = f;
        VarHandle.storeStoreFence();
        if (f == 1.0f && OplusAODMaskAnimController.Companion.getInstance(this.context).runReshowShadeAfterMaskDrawn(oplusNotificationShadeWindowControllerExImpl$setNotificationShadeSurfaceAlpha$showAction$1)) {
            return;
        }
        oplusNotificationShadeWindowControllerExImpl$setNotificationShadeSurfaceAlpha$showAction$1.run();
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void setPowerBlock(boolean z, NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        if (this.mPowerBlock == z) {
            return;
        }
        this.mPowerBlock = z;
        notificationShadeWindowControllerImpl.reapplyCurrentState();
        boolean z2 = z && ((OplusPowerBlockController) this.oplusPowerBlockController.get()).shouldRealBlock();
        View viewFindViewById = this.mPowerBlockView;
        if (viewFindViewById == null) {
            ViewGroup windowRootView = notificationShadeWindowControllerImpl.getWindowRootView();
            viewFindViewById = windowRootView != null ? windowRootView.findViewById(R.id.powerblock_mask) : null;
        }
        this.mPowerBlockView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z2 ? 0 : 8);
        }
        Log.i(TAG, "mPowerBlock: block=" + z + " shouldRealBlock=" + z2);
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void setSoftInputMode(WindowManager.LayoutParams layoutParams) {
        layoutParams.softInputMode = 16;
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void setUpNotificationShadeView(ViewGroup viewGroup) {
        ((OplusFlavorManager) this.flavorManager.get()).getMiniCapsuleManager().injectNotificationShade(viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a2  */
    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldShowWallpaper(boolean r18, com.android.systemui.shade.NotificationShadeWindowState r19, com.android.systemui.keyguard.KeyguardViewMediator r20) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl.shouldShowWallpaper(boolean, com.android.systemui.shade.NotificationShadeWindowState, com.android.systemui.keyguard.KeyguardViewMediator):boolean");
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void showWallpaperBeforeScreenOn(NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        tryToShowWallpaperAndRelayoutWhileWakingUp(notificationShadeWindowControllerImpl);
    }

    public final void tryToShowWallpaperAndRelayoutWhileWakingUp(NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl) {
        ViewGroup windowRootView = notificationShadeWindowControllerImpl.getWindowRootView();
        ViewGroup.LayoutParams layoutParams = windowRootView != null ? windowRootView.getLayoutParams() : null;
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        int i = layoutParams2.flags & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE;
        boolean z = false;
        boolean z2 = i == 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("tryToShowWallpaperAndRelayout: isNotShowWallpaper=", "OplusNotificationShadeWindowControllerExImpl-->", "SystemUi--Keyguard", z2);
        }
        if (z2) {
            NotificationShadeWindowState currentShadeWindowState = notificationShadeWindowControllerImpl.getCurrentShadeWindowState();
            if (currentShadeWindowState.keyguardShowing || (currentShadeWindowState.dozing && ((DozeParameters) this.dozeParameters.get()).getAlwaysOn())) {
                z = true;
            }
            if (shouldShowWallpaper(z, currentShadeWindowState, (KeyguardViewMediator) this.keyguardViewMediator.get())) {
                notificationShadeWindowControllerImpl.reapplyCurrentState();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateBackGestureEnable(com.android.systemui.shade.NotificationShadeWindowState r10) {
        /*
            r9 = this;
            dagger.Lazy r0 = r9.lockScreenNotificationExtStateManager
            java.lang.Object r0 = r0.get()
            com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager r0 = (com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager) r0
            boolean r0 = r0.isImmersiveState()
            boolean r1 = r10.keyguardShowing
            if (r1 == 0) goto L28
            boolean r2 = r10.keyguardOccluded
            if (r2 != 0) goto L28
            boolean r2 = r10.bouncerShowing
            if (r2 != 0) goto L28
            boolean r2 = r10.qsPanelVisible
            if (r2 != 0) goto L28
            int r2 = r10.statusBarState
            r3 = 1
            if (r2 != r3) goto L28
            boolean r2 = r10.dozing
            if (r2 != 0) goto L28
            if (r0 == 0) goto L28
            goto L29
        L28:
            r3 = 0
        L29:
            boolean r9 = r9.mDebugBackGestureLog
            if (r9 == 0) goto L57
            boolean r9 = r10.keyguardOccluded
            boolean r2 = r10.bouncerShowing
            boolean r4 = r10.qsPanelVisible
            int r5 = r10.statusBarState
            boolean r10 = r10.dozing
            java.lang.String r6 = ", keyguardShowing="
            java.lang.String r7 = ", keyguardOccluded="
            java.lang.String r8 = "updateBackGestureEnable: enable="
            java.lang.StringBuilder r1 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r8, r6, r7, r3, r1)
            java.lang.String r6 = ", bouncerShowing="
            java.lang.String r7 = ", qsPanelVisible="
            com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r6, r7, r1, r9, r2)
            java.lang.String r9 = ", statusBarState="
            java.lang.String r2 = ", dozing="
            com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0.m(r5, r9, r2, r1, r4)
            java.lang.String r9 = ", isImmersive="
            java.lang.String r2 = "OplusNotificationShadeWindowControllerExImpl"
            com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(r9, r2, r1, r10, r0)
        L57:
            java.lang.Class<com.android.systemui.model.SysUiState> r9 = com.android.systemui.model.SysUiState.class
            com.android.systemui.Dependency r10 = com.android.systemui.Dependency.sDependency
            java.lang.Object r9 = r10.getDependencyInner(r9)
            com.android.systemui.model.SysUiState r9 = (com.android.systemui.model.SysUiState) r9
            r0 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            com.android.systemui.model.SysUiState r9 = r9.setFlag(r0, r3)
            r9.commitUpdate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl.updateBackGestureEnable(com.android.systemui.shade.NotificationShadeWindowState):void");
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void updateColorMode(boolean z, WindowManager.LayoutParams layoutParams) {
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public void updatePrivateFlags(WindowManager.LayoutParams layoutParams) {
    }

    @Override // com.android.systemui.shade.OplusNotificationShadeWindowControllerEx
    public boolean useCustomScreenOffTimeout(Context context) {
        return OplusSubDisplayUtils.Companion.getInstance(context).getSupportSubDisplay() && !DeviceStateController.getInstance().isOpenOrHalfOpen();
    }
}
