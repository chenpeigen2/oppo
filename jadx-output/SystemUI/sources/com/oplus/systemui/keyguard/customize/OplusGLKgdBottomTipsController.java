package com.oplus.systemui.keyguard.customize;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.IKeyguardTipsViewController;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController;
import com.oplus.systemui.keyguard.customize.OplusGLKgdAffordanceTipAnimHelper;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.TalkbackObserver;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.keyguard.view.OplusKeyguardTipsView;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Triple;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController extends ViewController implements IKeyguardTipsViewController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusGLKgdBottomTipsController";
    private final OplusKeyguardTipsView affordanceTipsView;
    private OplusKeyguardTipsViewAnimController animController;
    private final OplusKeyguardBottomAreaController bottomAreaController;
    private final OplusGLKgdBottomTipsController$colorChangeCallback$1 colorChangeCallback;
    private final OplusGLKgdBottomTipsController$configListener$1 configListener;
    private final ConfigurationController configurationController;
    private final Context context;
    public int curTextColor;
    private ClockSize currentClockSize;
    private KeyguardWallpaperInfo currentWallpaperInfo;
    private final OplusGLKgdBottomTipsController$defaultKeyguardInSettingsListener$1 defaultKeyguardInSettingsListener;
    private final Lazy defaultKeyguardInSettingsObserver;
    public int density;
    private String disclosureInfo;
    private OplusGLKgdAffordanceTipAnimHelper gLKgdAffordanceTipAnimHelper;
    private final PictorialMessageView glMessageView;
    private final Handler handler;
    public boolean isFullyAwake;
    public boolean isKgdNotificationCenter;
    public boolean isQsExpand;
    private final OplusKeyguardClockViewModel keyguardClockViewModel;
    private final KeyguardIndicationController keyguardIndicatorController;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final OplusGLKgdBottomTipsController$kgdStateCallback$1 kgdStateCallback;
    private final OplusGLKgdBottomTipsController$kgdViewManagerCallback$1 kgdViewManagerCallback;
    private final LockPatternUtils lockPatternUtils;
    public int orientation;
    private final PictorialMediator pictorialMediator;
    private String signatureInfo;
    private final OplusGLKgdBottomTipsController$stateListener$1 stateListener;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final StatusBarStateControllerImpl statusBarStateController;
    private final OplusGLKgdBottomTipsController$updateMonitorCallback$1 updateMonitorCallback;
    private final OplusGLKgdBottomTipsController$wakeObserver$1 wakeObserver;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    private final OplusGLKgdBottomTipsController$wallpaperObserver$1 wallpaperObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.customize.OplusGLKgdBottomTipsController$onInit$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.customize.OplusGLKgdBottomTipsController$onInit$1$1, reason: invalid class name and collision with other inner class name */
        final class C07181 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusGLKgdBottomTipsController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.customize.OplusGLKgdBottomTipsController$onInit$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C07191 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusGLKgdBottomTipsController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.keyguard.customize.OplusGLKgdBottomTipsController$onInit$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C07201 implements FlowCollector {
                    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        OplusKeyguardClockViewModel.ClockSizeState clockSizeState = (OplusKeyguardClockViewModel.ClockSizeState) obj;
                        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
                        ClockSize clockSize = clockSizeState.getClockSize();
                        ClockSize clockSize2 = ClockSize.IMMERSED;
                        if (clockSize == clockSize2 && oplusGLKgdBottomTipsController.currentClockSize != clockSize2) {
                            OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = oplusGLKgdBottomTipsController.animController;
                            if (oplusKeyguardTipsViewAnimController != null) {
                                oplusKeyguardTipsViewAnimController.stopTipsAnimator();
                            }
                            OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController2 = oplusGLKgdBottomTipsController.animController;
                            if (oplusKeyguardTipsViewAnimController2 != null) {
                                oplusKeyguardTipsViewAnimController2.immersiveAnimateTo(100.0f, 0.0f);
                            }
                            OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "enterImmersive", 6);
                        } else if (clockSizeState.getClockSize() != clockSize2 && oplusGLKgdBottomTipsController.currentClockSize == clockSize2) {
                            OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "exitImmersive", 4);
                            OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController3 = oplusGLKgdBottomTipsController.animController;
                            if (oplusKeyguardTipsViewAnimController3 != null) {
                                oplusKeyguardTipsViewAnimController3.immersiveAnimateTo(0.0f, 100.0f);
                            }
                        }
                        oplusGLKgdBottomTipsController.currentClockSize = clockSizeState.getClockSize();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07191(OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusGLKgdBottomTipsController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07191(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07191) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow clockSizeStateFlow = this.this$0.keyguardClockViewModel.getClockSizeStateFlow();
                        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
                        C07201 c07201 = new C07201();
                        c07201.this$0 = oplusGLKgdBottomTipsController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (clockSizeStateFlow.collect(c07201, this) == coroutine_suspended) {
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
            public C07181(OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusGLKgdBottomTipsController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C07181 c07181 = new C07181(this.this$0, continuation);
                c07181.L$0 = obj;
                return c07181;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07181) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C07191(this.this$0, null), 2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = OplusGLKgdBottomTipsController.this.new AnonymousClass1((Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.CREATED;
                C07181 c07181 = new C07181(OplusGLKgdBottomTipsController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c07181, this) == coroutine_suspended) {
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

    public OplusGLKgdBottomTipsController(Context context, PictorialMediator pictorialMediator, PictorialMessageView pictorialMessageView, OplusKeyguardTipsView oplusKeyguardTipsView, OplusKeyguardClockViewModel oplusKeyguardClockViewModel, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, WakefulnessLifecycle wakefulnessLifecycle, StatusBarStateControllerImpl statusBarStateControllerImpl, StatusBarKeyguardViewManager statusBarKeyguardViewManager, ConfigurationController configurationController, OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController, LockPatternUtils lockPatternUtils, KeyguardIndicationController keyguardIndicationController, Lazy lazy) {
        super(pictorialMessageView);
        this.context = context;
        this.pictorialMediator = pictorialMediator;
        this.glMessageView = pictorialMessageView;
        this.affordanceTipsView = oplusKeyguardTipsView;
        this.keyguardClockViewModel = oplusKeyguardClockViewModel;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.statusBarStateController = statusBarStateControllerImpl;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.configurationController = configurationController;
        this.bottomAreaController = oplusKeyguardBottomAreaController;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardIndicatorController = keyguardIndicationController;
        this.defaultKeyguardInSettingsObserver = lazy;
        this.isFullyAwake = true;
        this.currentClockSize = ClockSize.SMALL;
        PictorialFactory pictorialFactory = pictorialMediator.getPictorialFactory();
        if (pictorialFactory != null) {
            pictorialFactory.getPictorialBottomViewHelper();
        }
        OplusGLKgdBottomTipsController$wallpaperObserver$1 oplusGLKgdBottomTipsController$wallpaperObserver$1 = new OplusGLKgdBottomTipsController$wallpaperObserver$1();
        oplusGLKgdBottomTipsController$wallpaperObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperObserver = oplusGLKgdBottomTipsController$wallpaperObserver$1;
        OplusGLKgdBottomTipsController$wakeObserver$1 oplusGLKgdBottomTipsController$wakeObserver$1 = new OplusGLKgdBottomTipsController$wakeObserver$1();
        oplusGLKgdBottomTipsController$wakeObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakeObserver = oplusGLKgdBottomTipsController$wakeObserver$1;
        OplusGLKgdBottomTipsController$updateMonitorCallback$1 oplusGLKgdBottomTipsController$updateMonitorCallback$1 = new OplusGLKgdBottomTipsController$updateMonitorCallback$1();
        oplusGLKgdBottomTipsController$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = oplusGLKgdBottomTipsController$updateMonitorCallback$1;
        OplusGLKgdBottomTipsController$stateListener$1 oplusGLKgdBottomTipsController$stateListener$1 = new OplusGLKgdBottomTipsController$stateListener$1();
        oplusGLKgdBottomTipsController$stateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateListener = oplusGLKgdBottomTipsController$stateListener$1;
        OplusGLKgdBottomTipsController$kgdStateCallback$1 oplusGLKgdBottomTipsController$kgdStateCallback$1 = new OplusGLKgdBottomTipsController$kgdStateCallback$1();
        oplusGLKgdBottomTipsController$kgdStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.kgdStateCallback = oplusGLKgdBottomTipsController$kgdStateCallback$1;
        OplusGLKgdBottomTipsController$kgdViewManagerCallback$1 oplusGLKgdBottomTipsController$kgdViewManagerCallback$1 = new OplusGLKgdBottomTipsController$kgdViewManagerCallback$1();
        oplusGLKgdBottomTipsController$kgdViewManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.kgdViewManagerCallback = oplusGLKgdBottomTipsController$kgdViewManagerCallback$1;
        OplusGLKgdBottomTipsController$configListener$1 oplusGLKgdBottomTipsController$configListener$1 = new OplusGLKgdBottomTipsController$configListener$1();
        oplusGLKgdBottomTipsController$configListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configListener = oplusGLKgdBottomTipsController$configListener$1;
        OplusGLKgdBottomTipsController$defaultKeyguardInSettingsListener$1 oplusGLKgdBottomTipsController$defaultKeyguardInSettingsListener$1 = new OplusGLKgdBottomTipsController$defaultKeyguardInSettingsListener$1();
        oplusGLKgdBottomTipsController$defaultKeyguardInSettingsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.defaultKeyguardInSettingsListener = oplusGLKgdBottomTipsController$defaultKeyguardInSettingsListener$1;
        final Looper mainLooper = SystemUIThreadUtil.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.oplus.systemui.keyguard.customize.OplusGLKgdBottomTipsController$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 1) {
                    OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
                    if (oplusGLKgdBottomTipsController.affordanceTipsView.isAttachedToWindow() && oplusGLKgdBottomTipsController.affordanceTipsView.getVisibility() == 0) {
                        oplusGLKgdBottomTipsController.affordanceTipsView.startMarqueue((String) message.obj);
                    }
                }
            }
        };
        OplusGLKgdBottomTipsController$colorChangeCallback$1 oplusGLKgdBottomTipsController$colorChangeCallback$1 = new OplusGLKgdBottomTipsController$colorChangeCallback$1();
        oplusGLKgdBottomTipsController$colorChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.colorChangeCallback = oplusGLKgdBottomTipsController$colorChangeCallback$1;
    }

    public static final void access$dismissAffordanceTip(OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController, String str) {
        OplusGLKgdAffordanceTipAnimHelper oplusGLKgdAffordanceTipAnimHelper = oplusGLKgdBottomTipsController.gLKgdAffordanceTipAnimHelper;
        if (oplusGLKgdAffordanceTipAnimHelper != null) {
            OplusGLKgdAffordanceTipAnimHelper.Companion companion = OplusGLKgdAffordanceTipAnimHelper.Companion;
            oplusGLKgdAffordanceTipAnimHelper.stop(false);
        }
        oplusGLKgdBottomTipsController.affordanceTipsView.stopMarqueue(str);
    }

    public static final void access$onWallpaperChanged(OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController, KeyguardWallpaperInfo keyguardWallpaperInfo) {
        oplusGLKgdBottomTipsController.currentWallpaperInfo = keyguardWallpaperInfo;
        refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "onWallpaperChange", 6);
    }

    public static final void access$updateTipsInfo(OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController, String str) {
        String signatureInfo = oplusGLKgdBottomTipsController.getSignatureInfo();
        oplusGLKgdBottomTipsController.signatureInfo = signatureInfo;
        if (!TextUtils.isEmpty(signatureInfo) && !isEngineWallpaper$1()) {
            String str2 = oplusGLKgdBottomTipsController.signatureInfo;
            KgdLogUtil.i(TAG, "updateTipsInfo,reason=" + str + ",signatureInfo=" + (str2 != null ? Integer.valueOf(str2.length()) : null));
        }
        if (hasWorkProfile$1()) {
            CharSequence disclosureInfo = oplusGLKgdBottomTipsController.keyguardIndicatorController.getDisclosureInfo();
            String string = !TextUtils.isEmpty(disclosureInfo) ? disclosureInfo.toString() : "";
            oplusGLKgdBottomTipsController.disclosureInfo = string;
            KgdLogUtil.i(TAG, "updateTipsInfo,reason=" + str + ",disclosureInfo=" + (string != null ? Integer.valueOf(string.length()) : null));
        }
    }

    private final String getSignatureInfo() {
        String deviceOwnerInfo = this.lockPatternUtils.getDeviceOwnerInfo();
        if (deviceOwnerInfo == null) {
            int currentUser = KeyguardUpdateMonitor.getCurrentUser();
            if (this.lockPatternUtils.isOwnerInfoEnabled(currentUser)) {
                deviceOwnerInfo = this.lockPatternUtils.getOwnerInfo(currentUser);
            }
        }
        return deviceOwnerInfo == null ? "" : deviceOwnerInfo;
    }

    public static boolean hasWorkProfile$1() {
        SecurityController securityController = (SecurityController) Dependency.sDependency.getDependencyInner(SecurityController.class);
        return ((SecurityControllerImpl) securityController).mDevicePolicyManager.isDeviceManaged() || ((SecurityControllerImpl) securityController).mDevicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile();
    }

    public static boolean isEngineWallpaper$1() {
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().getWallpaperType() == 2;
    }

    public static void refreshPermanentDisplay$default(OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController, String str, int i) {
        boolean z = (i & 2) != 0;
        boolean z2 = (i & 4) == 0;
        OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = oplusGLKgdBottomTipsController.animController;
        if (oplusKeyguardTipsViewAnimController != null) {
            oplusKeyguardTipsViewAnimController.stopTipsAnimator();
        }
        oplusGLKgdBottomTipsController.handler.removeMessages(1);
        if (oplusGLKgdBottomTipsController.shouldHide() || (z && oplusGLKgdBottomTipsController.currentClockSize == ClockSize.IMMERSED)) {
            oplusGLKgdBottomTipsController.glMessageView.setVisibility(8);
            oplusGLKgdBottomTipsController.hideMarqueeTips(str);
            return;
        }
        Triple tripleTipsInfo = oplusGLKgdBottomTipsController.getTripleTipsInfo(z);
        int iIntValue = ((Number) tripleTipsInfo.component1()).intValue();
        boolean zBooleanValue = ((Boolean) tripleTipsInfo.component2()).booleanValue();
        String str2 = (String) tripleTipsInfo.component3();
        if (str2 == null || str2.length() == 0) {
            oplusGLKgdBottomTipsController.hideMarqueeTips(str);
            KeyguardWallpaperInfo keyguardWallpaperInfo = oplusGLKgdBottomTipsController.currentWallpaperInfo;
            if (keyguardWallpaperInfo != null) {
                oplusGLKgdBottomTipsController.glMessageView.applyWallpaperChange(keyguardWallpaperInfo, false);
                return;
            }
            return;
        }
        oplusGLKgdBottomTipsController.glMessageView.setVisibility(8);
        oplusGLKgdBottomTipsController.affordanceTipsView.setVisibility(0);
        oplusGLKgdBottomTipsController.affordanceTipsView.setText(iIntValue, str2);
        oplusGLKgdBottomTipsController.affordanceTipsView.setHasMore(zBooleanValue);
        OplusKeyguardTipsView oplusKeyguardTipsView = oplusGLKgdBottomTipsController.affordanceTipsView;
        if (!z2) {
            oplusKeyguardTipsView.startMarqueue(str);
            return;
        }
        oplusKeyguardTipsView.refreshNoMarqueue(str);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = str;
        oplusGLKgdBottomTipsController.handler.sendMessageDelayed(messageObtain, 3000L);
    }

    public final void adjustTipsViewLp() {
        PictorialFactory pictorialFactory = this.pictorialMediator.getPictorialFactory();
        if (pictorialFactory != null) {
            pictorialFactory.getPictorialBottomViewHelper();
        }
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public float getKgdTipsBottomInset() {
        return 0.0f;
    }

    public final Triple getTripleTipsInfo(boolean z) {
        return (shouldHide() || (z && this.currentClockSize == ClockSize.IMMERSED)) ? new Triple(0, Boolean.FALSE, null) : (TextUtils.isEmpty(this.signatureInfo) || isEngineWallpaper$1()) ? (!hasWorkProfile$1() || TextUtils.isEmpty(this.disclosureInfo) || isEngineWallpaper$1()) ? new Triple(0, Boolean.FALSE, null) : new Triple(3, Boolean.FALSE, this.disclosureInfo) : new Triple(2, Boolean.FALSE, this.signatureInfo);
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public /* bridge */ /* synthetic */ void hideKgdTips(String str) {
        super.hideKgdTips(str);
    }

    public final void hideMarqueeTips(String str) {
        OplusGLKgdAffordanceTipAnimHelper oplusGLKgdAffordanceTipAnimHelper = this.gLKgdAffordanceTipAnimHelper;
        if (oplusGLKgdAffordanceTipAnimHelper == null || !oplusGLKgdAffordanceTipAnimHelper.isAnimating()) {
            this.handler.removeMessages(1);
            this.affordanceTipsView.setVisibility(8);
            this.affordanceTipsView.stopMarqueue(str);
        }
    }

    public final void hidePermanentDisplay(String str) {
        this.glMessageView.setVisibility(8);
        hideMarqueeTips(str);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        KgdLogUtil.i(TAG, "onInit");
        this.curTextColor = getResources().getColor(R.color.kgd_bottom_text_light_color, this.context.getTheme());
        adjustTipsViewLp();
        OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = new OplusKeyguardTipsViewAnimController(this.context, this.affordanceTipsView);
        this.animController = oplusKeyguardTipsViewAnimController;
        this.gLKgdAffordanceTipAnimHelper = new OplusGLKgdAffordanceTipAnimHelper(this.affordanceTipsView, this.glMessageView, oplusKeyguardTipsViewAnimController);
        this.affordanceTipsView.setTextColor(this.curTextColor);
        this.affordanceTipsView.setOnClickListener(null);
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.glMessageView, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public final void onStatusBarStateAnimtionStart(boolean z) {
        if (z) {
            this.isKgdNotificationCenter = true;
            hidePermanentDisplay("kgdNotificationCenterExpand");
        } else {
            this.isKgdNotificationCenter = false;
            refreshPermanentDisplay$default(this, "kgdNotificationCenterCollapse", 6);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        KgdLogUtil.i(TAG, "onViewAttached");
        WallpaperChangeWatcher.getInstance().addCallback((WallpaperChangeWatcher.Observer) this.wallpaperObserver);
        this.wakefulnessLifecycle.addObserver(this.wakeObserver);
        this.keyguardUpdateMonitor.registerCallback(this.updateMonitorCallback);
        this.statusBarStateController.addCallback((StatusBarStateController.StateListener) this.stateListener);
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        OplusGLKgdBottomTipsController$kgdStateCallback$1 oplusGLKgdBottomTipsController$kgdStateCallback$1 = this.kgdStateCallback;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) oplusGLKgdBottomTipsController$kgdStateCallback$1);
        this.statusBarKeyguardViewManager.addCallback(this.kgdViewManagerCallback);
        this.configurationController.addCallback(this.configListener);
        this.bottomAreaController.addColorChangeCallback(this.colorChangeCallback);
        ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).addListener(this.defaultKeyguardInSettingsListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        KgdLogUtil.i(TAG, "onViewDetached");
        this.handler.removeCallbacksAndMessages(null);
        WallpaperChangeWatcher.getInstance().removeCallback((WallpaperChangeWatcher.Observer) this.wallpaperObserver);
        this.wakefulnessLifecycle.removeObserver(this.wakeObserver);
        this.keyguardUpdateMonitor.removeCallback(this.updateMonitorCallback);
        this.statusBarStateController.removeCallback((StatusBarStateController.StateListener) this.stateListener);
        ((KeyguardStateControllerImpl) this.keyguardStateController).removeCallback(this.kgdStateCallback);
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.statusBarKeyguardViewManager;
        statusBarKeyguardViewManager.mCallbacks.remove(this.kgdViewManagerCallback);
        this.configurationController.removeCallback(this.configListener);
        this.bottomAreaController.removeColorChangeCallback(this.colorChangeCallback);
        ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).removeListener(this.defaultKeyguardInSettingsListener);
        OplusGLKgdAffordanceTipAnimHelper oplusGLKgdAffordanceTipAnimHelper = this.gLKgdAffordanceTipAnimHelper;
        if (oplusGLKgdAffordanceTipAnimHelper != null) {
            OplusGLKgdAffordanceTipAnimHelper.Companion companion = OplusGLKgdAffordanceTipAnimHelper.Companion;
            oplusGLKgdAffordanceTipAnimHelper.stop(false);
        }
        OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = this.animController;
        if (oplusKeyguardTipsViewAnimController != null) {
            oplusKeyguardTipsViewAnimController.stopTipsAnimator();
        }
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public void setVisibleForAffordanceSwipe(boolean z) {
        OplusGLKgdAffordanceTipAnimHelper oplusGLKgdAffordanceTipAnimHelper = this.gLKgdAffordanceTipAnimHelper;
        if (z) {
            if (oplusGLKgdAffordanceTipAnimHelper == null || !oplusGLKgdAffordanceTipAnimHelper.isAnimating()) {
                refreshPermanentDisplay$default(this, "affordanceVisible", 6);
                return;
            }
            return;
        }
        if (oplusGLKgdAffordanceTipAnimHelper != null) {
            OplusGLKgdAffordanceTipAnimHelper.Companion companion = OplusGLKgdAffordanceTipAnimHelper.Companion;
            oplusGLKgdAffordanceTipAnimHelper.stop(false);
        }
        this.affordanceTipsView.setVisibility(8);
        this.glMessageView.setVisibility(8);
    }

    public final boolean shouldHide() {
        if (this.isFullyAwake && this.keyguardUpdateMonitor.isKeyguardVisible$1()) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
            if (!keyguardStateControllerImpl.mKeyguardGoingAway && !keyguardStateControllerImpl.mPrimaryBouncerShowing && !this.isQsExpand && this.statusBarStateController.getState() == 1 && !this.isKgdNotificationCenter && !this.keyguardUpdateMonitor.getIsSecureLockDeviceEnabled()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public void showAffordanceTip(String str, String str2, boolean z) {
        String string;
        if (TalkbackObserver.Companion.isTalkbackEnabled(this.context)) {
            return;
        }
        ClockSize clockSize = this.currentClockSize;
        ClockSize clockSize2 = ClockSize.IMMERSED;
        if (clockSize == clockSize2) {
            return;
        }
        if (this.statusBarStateController.getState() != 1) {
            KgdLogUtil.i(TAG, "showAffordanceTip return, state not KEYGUARD");
            return;
        }
        if (this.isKgdNotificationCenter) {
            KgdLogUtil.i(TAG, "showAffordanceTip return, isKgdNotificationCenter");
            return;
        }
        Context context = this.context;
        if (z) {
            string = context.getApplicationContext().getString(R.string.keyboard_close_affordance_tips, str2);
            string.getClass();
        } else {
            string = context.getApplicationContext().getString(R.string.keyboard_start_affordance_tips, str2);
            string.getClass();
        }
        String str3 = string;
        boolean z2 = (shouldHide() || this.currentClockSize == clockSize2 || (TextUtils.isEmpty((String) getTripleTipsInfo(false).component3()) && (this.glMessageView.getVisibility() != 0 || this.currentWallpaperInfo == null))) ? false : true;
        boolean z3 = !TextUtils.isEmpty((String) getTripleTipsInfo(false).component3());
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(" showingSignatureOrDisclosure=", TAG, ExifInterface$$ExternalSyntheticOutline1.m("showAffordanceTip reason=", str, " affordanceInfo=", str3, " useComplex="), z2, z3);
        OplusGLKgdAffordanceTipAnimHelper oplusGLKgdAffordanceTipAnimHelper = this.gLKgdAffordanceTipAnimHelper;
        if (oplusGLKgdAffordanceTipAnimHelper != null) {
            OplusGLKgdBottomTipsController$$ExternalSyntheticLambda0 oplusGLKgdBottomTipsController$$ExternalSyntheticLambda0 = new OplusGLKgdBottomTipsController$$ExternalSyntheticLambda0();
            oplusGLKgdBottomTipsController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            oplusGLKgdAffordanceTipAnimHelper.showAffordanceTip(str, str3, z2, z3, oplusGLKgdBottomTipsController$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public final void updateKgdTipsAlpha(float f) {
        if (this.currentClockSize != ClockSize.IMMERSED) {
            this.glMessageView.setAlpha(f);
            if (this.affordanceTipsView.getVisibility() == 0) {
                OplusGLKgdAffordanceTipAnimHelper oplusGLKgdAffordanceTipAnimHelper = this.gLKgdAffordanceTipAnimHelper;
                if (oplusGLKgdAffordanceTipAnimHelper == null || !oplusGLKgdAffordanceTipAnimHelper.isAnimating()) {
                    this.affordanceTipsView.setAlpha(f);
                }
            }
        }
    }
}
