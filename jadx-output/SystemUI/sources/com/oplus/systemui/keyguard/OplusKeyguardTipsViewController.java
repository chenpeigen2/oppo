package com.oplus.systemui.keyguard;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.IKeyguardTipsViewController;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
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
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialTipsUtil;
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
/* loaded from: classes.dex */
public final class OplusKeyguardTipsViewController extends ViewController implements IKeyguardTipsViewController, ColorChangeCallback, ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardTipsViewController";
    private OplusKeyguardTipsViewAnimController animController;
    private final Lazy bottomAreaController;
    private final OplusKeyguardTipsViewController$clickListener$1 clickListener;
    private final Lazy configurationController;
    private final Context context;
    public int curTextColor;
    private ClockSize currentClockSize;
    private final OplusKeyguardTipsViewController$defaultKeyguardInSettingsListener$1 defaultKeyguardInSettingsListener;
    private final Lazy defaultKeyguardInSettingsObserver;
    public int density;
    private String disclosureInfo;
    private final Handler handler;
    public boolean isFullyAwake;
    public boolean isKgdNotificationCenter;
    public boolean isQsExpand;
    private final OplusKeyguardClockViewModel keyguardClockViewModel;
    private final KeyguardIndicationController keyguardIndicatorController;
    private final Lazy keyguardStateController;
    private final KeyguardStateController.Callback keyguardStateControllerCallback;
    private final Lazy keyguardUpdateMonitor;
    private final StatusBarKeyguardViewManager.KeyguardViewManagerCallback keyguardViewManagerCallback;
    private final LockPatternUtils lockPatternUtils;
    private String magezineContent;
    private final Lazy oplusBiometricAuthController;
    private OplusKeyguardTipsView oplusKeyguardTipsView;
    public int orientation;
    private final PictorialMediator pictorialMediator;
    private String signatureInfo;
    private String space;
    private final Lazy statusBarKeyguardViewManager;
    private final Lazy statusBarStateController;
    private final StatusBarStateController.StateListener statusBarStateListener;
    private final PictorialMediator.TipsChangeWatcher tipsChangeWatcher;
    private final KeyguardUpdateMonitorCallback updateMonitorCallback;
    private final WakefulnessLifecycle.Observer wakeUpObserver;
    private final Lazy wakefulnessLifecycle;
    private final WallpaperChangeWatcher.Observer wallpaperChangeWatcher;
    private KeyguardWallpaperInfo wallpaperInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardTipsViewController$onInit$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardTipsViewController$onInit$1$1, reason: invalid class name and collision with other inner class name */
        final class C07091 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusKeyguardTipsViewController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardTipsViewController$onInit$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C07101 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusKeyguardTipsViewController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardTipsViewController$onInit$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C07111 implements FlowCollector {
                    public /* synthetic */ OplusKeyguardTipsViewController this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        OplusKeyguardClockViewModel.ClockSizeState clockSizeState = (OplusKeyguardClockViewModel.ClockSizeState) obj;
                        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
                        ClockSize clockSize = clockSizeState.getClockSize();
                        ClockSize clockSize2 = ClockSize.IMMERSED;
                        if (clockSize == clockSize2 && oplusKeyguardTipsViewController.currentClockSize != clockSize2) {
                            OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = oplusKeyguardTipsViewController.animController;
                            if (oplusKeyguardTipsViewAnimController != null) {
                                oplusKeyguardTipsViewAnimController.stopTipsAnimator();
                            }
                            OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController2 = oplusKeyguardTipsViewController.animController;
                            if (oplusKeyguardTipsViewAnimController2 != null) {
                                oplusKeyguardTipsViewAnimController2.immersiveAnimateTo(100.0f, 0.0f);
                            }
                        } else if (clockSizeState.getClockSize() != clockSize2 && oplusKeyguardTipsViewController.currentClockSize == clockSize2) {
                            oplusKeyguardTipsViewController.showTips("exitImmersive", false);
                            OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController3 = oplusKeyguardTipsViewController.animController;
                            if (oplusKeyguardTipsViewAnimController3 != null) {
                                oplusKeyguardTipsViewAnimController3.immersiveAnimateTo(0.0f, 100.0f);
                            }
                        }
                        oplusKeyguardTipsViewController.currentClockSize = clockSizeState.getClockSize();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07101(OplusKeyguardTipsViewController oplusKeyguardTipsViewController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusKeyguardTipsViewController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07101(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07101) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow clockSizeStateFlow = this.this$0.keyguardClockViewModel.getClockSizeStateFlow();
                        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
                        C07111 c07111 = new C07111();
                        c07111.this$0 = oplusKeyguardTipsViewController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (clockSizeStateFlow.collect(c07111, this) == coroutine_suspended) {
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
            public C07091(OplusKeyguardTipsViewController oplusKeyguardTipsViewController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusKeyguardTipsViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C07091 c07091 = new C07091(this.this$0, continuation);
                c07091.L$0 = obj;
                return c07091;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07091) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C07101(this.this$0, null), 2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = OplusKeyguardTipsViewController.this.new AnonymousClass1((Continuation) obj3);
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
                C07091 c07091 = new C07091(OplusKeyguardTipsViewController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c07091, this) == coroutine_suspended) {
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

    public OplusKeyguardTipsViewController(Context context, OplusKeyguardTipsView oplusKeyguardTipsView, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, PictorialMediator pictorialMediator, LockPatternUtils lockPatternUtils, KeyguardIndicationController keyguardIndicationController, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, OplusKeyguardClockViewModel oplusKeyguardClockViewModel) {
        super(oplusKeyguardTipsView);
        this.context = context;
        this.oplusKeyguardTipsView = oplusKeyguardTipsView;
        this.statusBarStateController = lazy;
        this.keyguardUpdateMonitor = lazy2;
        this.keyguardStateController = lazy3;
        this.wakefulnessLifecycle = lazy4;
        this.pictorialMediator = pictorialMediator;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardIndicatorController = keyguardIndicationController;
        this.statusBarKeyguardViewManager = lazy5;
        this.oplusBiometricAuthController = lazy6;
        this.defaultKeyguardInSettingsObserver = lazy7;
        this.bottomAreaController = lazy8;
        this.configurationController = lazy9;
        this.keyguardClockViewModel = oplusKeyguardClockViewModel;
        this.currentClockSize = ClockSize.SMALL;
        this.space = context.getString(R.string.kgd_pictorial_space);
        this.curTextColor = getResources().getColor(R.color.kgd_bottom_text_light_color, context.getTheme());
        OplusKeyguardTipsViewController$wallpaperChangeWatcher$1 oplusKeyguardTipsViewController$wallpaperChangeWatcher$1 = new OplusKeyguardTipsViewController$wallpaperChangeWatcher$1();
        oplusKeyguardTipsViewController$wallpaperChangeWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperChangeWatcher = oplusKeyguardTipsViewController$wallpaperChangeWatcher$1;
        OplusKeyguardTipsViewController$tipsChangeWatcher$1 oplusKeyguardTipsViewController$tipsChangeWatcher$1 = new OplusKeyguardTipsViewController$tipsChangeWatcher$1();
        oplusKeyguardTipsViewController$tipsChangeWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.tipsChangeWatcher = oplusKeyguardTipsViewController$tipsChangeWatcher$1;
        this.isFullyAwake = true;
        OplusKeyguardTipsViewController$wakeUpObserver$1 oplusKeyguardTipsViewController$wakeUpObserver$1 = new OplusKeyguardTipsViewController$wakeUpObserver$1();
        oplusKeyguardTipsViewController$wakeUpObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakeUpObserver = oplusKeyguardTipsViewController$wakeUpObserver$1;
        OplusKeyguardTipsViewController$updateMonitorCallback$1 oplusKeyguardTipsViewController$updateMonitorCallback$1 = new OplusKeyguardTipsViewController$updateMonitorCallback$1();
        oplusKeyguardTipsViewController$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = oplusKeyguardTipsViewController$updateMonitorCallback$1;
        OplusKeyguardTipsViewController$statusBarStateListener$1 oplusKeyguardTipsViewController$statusBarStateListener$1 = new OplusKeyguardTipsViewController$statusBarStateListener$1();
        oplusKeyguardTipsViewController$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = oplusKeyguardTipsViewController$statusBarStateListener$1;
        OplusKeyguardTipsViewController$keyguardStateControllerCallback$1 oplusKeyguardTipsViewController$keyguardStateControllerCallback$1 = new OplusKeyguardTipsViewController$keyguardStateControllerCallback$1();
        oplusKeyguardTipsViewController$keyguardStateControllerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStateControllerCallback = oplusKeyguardTipsViewController$keyguardStateControllerCallback$1;
        OplusKeyguardTipsViewController$keyguardViewManagerCallback$1 oplusKeyguardTipsViewController$keyguardViewManagerCallback$1 = new OplusKeyguardTipsViewController$keyguardViewManagerCallback$1();
        oplusKeyguardTipsViewController$keyguardViewManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardViewManagerCallback = oplusKeyguardTipsViewController$keyguardViewManagerCallback$1;
        OplusKeyguardTipsViewController$defaultKeyguardInSettingsListener$1 oplusKeyguardTipsViewController$defaultKeyguardInSettingsListener$1 = new OplusKeyguardTipsViewController$defaultKeyguardInSettingsListener$1();
        oplusKeyguardTipsViewController$defaultKeyguardInSettingsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.defaultKeyguardInSettingsListener = oplusKeyguardTipsViewController$defaultKeyguardInSettingsListener$1;
        final Looper mainLooper = SystemUIThreadUtil.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.oplus.systemui.keyguard.OplusKeyguardTipsViewController$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 1) {
                    OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
                    if (oplusKeyguardTipsViewController.oplusKeyguardTipsView.getVisibility() == 0) {
                        oplusKeyguardTipsViewController.oplusKeyguardTipsView.startMarqueue((String) message.obj);
                    }
                }
            }
        };
        OplusKeyguardTipsViewController$clickListener$1 oplusKeyguardTipsViewController$clickListener$1 = new OplusKeyguardTipsViewController$clickListener$1();
        oplusKeyguardTipsViewController$clickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clickListener = oplusKeyguardTipsViewController$clickListener$1;
    }

    public static final void access$updateTipsInfo(OplusKeyguardTipsViewController oplusKeyguardTipsViewController, String str) {
        String signatureInfo = oplusKeyguardTipsViewController.getSignatureInfo();
        oplusKeyguardTipsViewController.signatureInfo = signatureInfo;
        if (!TextUtils.isEmpty(signatureInfo) && !isEngineWallpaper()) {
            KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("updateTipsInfo,reason=", str, ",signatureInfo=", oplusKeyguardTipsViewController.signatureInfo, TAG);
        }
        if (hasWorkProfile()) {
            CharSequence disclosureInfo = oplusKeyguardTipsViewController.keyguardIndicatorController.getDisclosureInfo();
            String string = !TextUtils.isEmpty(disclosureInfo) ? disclosureInfo.toString() : "";
            oplusKeyguardTipsViewController.disclosureInfo = string;
            KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("updateTipsInfo,reason=", str, ",disclosureInfo=", string, TAG);
        }
    }

    private final CharSequence getDisclosureInfo() {
        return this.keyguardIndicatorController.getDisclosureInfo();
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

    public static boolean hasWorkProfile() {
        return ((SecurityControllerImpl) ((SecurityController) Dependency.sDependency.getDependencyInner(SecurityController.class))).mDevicePolicyManager.isDeviceManaged() || ((SecurityControllerImpl) ((SecurityController) Dependency.sDependency.getDependencyInner(SecurityController.class))).mDevicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile();
    }

    public static boolean isEngineWallpaper() {
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().getWallpaperType() == 2;
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public /* bridge */ /* synthetic */ float getKgdTipsBottomInset() {
        return super.getKgdTipsBottomInset();
    }

    public final Triple getTipsInfo(boolean z) {
        boolean z2 = this.isQsExpand;
        boolean z3 = this.isKgdNotificationCenter;
        int state = ((StatusBarStateControllerImpl) this.statusBarStateController.get()).getState();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("shouldHideTipsCommon-isQsExpand = ", ",isKgdNotificationCenter = ", ",state = ", z2, z3);
        sbM.append(state);
        KgdLogUtil.i(TAG, sbM.toString());
        if (!isAttachedToWindow() || !this.isFullyAwake || !((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isKeyguardVisible$1() || ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mKeyguardGoingAway || ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mPrimaryBouncerShowing || this.isQsExpand || ((StatusBarStateControllerImpl) this.statusBarStateController.get()).getState() != 1 || this.isKgdNotificationCenter || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).getIsSecureLockDeviceEnabled() || (z && this.currentClockSize == ClockSize.IMMERSED)) {
            KgdLogUtil.i(TAG, "getTipsInfo-TYPE_NOTHING,hide,currentClockSize = " + this.currentClockSize);
            return new Triple(0, Boolean.FALSE, null);
        }
        if (!TextUtils.isEmpty(this.signatureInfo) && !isEngineWallpaper()) {
            KgdLogUtil.i(TAG, "getTipsInfo-TYPE_KEYGUARD_SIGNATURE,signatureInfo=" + this.signatureInfo);
            return new Triple(2, Boolean.FALSE, this.signatureInfo);
        }
        if (hasWorkProfile()) {
            if (!TextUtils.isEmpty(this.disclosureInfo) && !isEngineWallpaper()) {
                KgdLogUtil.i(TAG, "getTipsInfo-TYPE_DISCLOSURE_MESSAGE,disClosureInfo=" + this.disclosureInfo);
                return new Triple(3, Boolean.FALSE, this.disclosureInfo);
            }
        } else if (!TextUtils.isEmpty(this.magezineContent) && this.wallpaperInfo != null) {
            if (!this.pictorialMediator.isPictorialTipsFeatherSupport() || !this.pictorialMediator.isSupportPictorialTips()) {
                KgdLogUtil.i(TAG, "getTipsInfo-TYPE_NOTHING,pictorial tips not allowed");
                return new Triple(0, Boolean.FALSE, null);
            }
            if (!"com.heytap.pictorial".equals(this.pictorialMediator.getPictorialPackageName())) {
                boolean zHasMore = PictorialTipsUtil.hasMore(this.wallpaperInfo);
                KgdLogUtil.i(TAG, "getTipsInfo-TYPE_PICTORIAL_MESSAGE,hasMore=" + zHasMore + ",magezineContent=" + this.magezineContent);
                return new Triple(4, Boolean.valueOf(zHasMore), this.magezineContent);
            }
            PictorialMediator.RecommendationState recommendationState = this.pictorialMediator.mRecommendationState;
            if (!recommendationState.show || !recommendationState.selected) {
                return new Triple(0, Boolean.FALSE, null);
            }
            boolean zHasMore2 = PictorialTipsUtil.hasMore(this.wallpaperInfo);
            KgdLogUtil.i(TAG, "getTipsInfo-TYPE_PICTORIAL_MESSAGE,hasMore=" + zHasMore2 + ",magezineContent=" + this.magezineContent);
            this.oplusKeyguardTipsView.setPictorialMediator(this.pictorialMediator);
            this.oplusKeyguardTipsView.setKeyguardWallpaperInfo(this.wallpaperInfo);
            return new Triple(4, Boolean.valueOf(zHasMore2), this.magezineContent);
        }
        KgdLogUtil.i(TAG, "getTipsInfo-TYPE_NOTHING,default");
        return new Triple(0, Boolean.FALSE, null);
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public void hideKgdTips(String str) {
        hideTips(str);
    }

    public final void hideTips(String str) {
        KeyguardVFXController$$ExternalSyntheticOutline0.m("hideTips,reason=", str, TAG);
        OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = this.animController;
        if (oplusKeyguardTipsViewAnimController != null) {
            oplusKeyguardTipsViewAnimController.stopTipsAnimator();
        }
        this.handler.removeMessages(1);
        this.oplusKeyguardTipsView.setVisibility(8);
        this.oplusKeyguardTipsView.stopMarqueue(str);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        int color = z ? getResources().getColor(R.color.kgd_bottom_text_dark_color, this.context.getTheme()) : getResources().getColor(R.color.kgd_bottom_text_light_color, this.context.getTheme());
        this.curTextColor = color;
        this.oplusKeyguardTipsView.setTextColor(color);
        this.oplusKeyguardTipsView.setInverseColorTextShadow(z);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        this.oplusKeyguardTipsView.onConfigChanged(configuration);
        if (this.isFullyAwake && (configuration == null || this.orientation != configuration.orientation || this.density != configuration.densityDpi)) {
            showTips("onConfigChanged", true);
        }
        this.orientation = configuration != null ? configuration.orientation : 0;
        this.density = configuration != null ? configuration.densityDpi : 0;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        KgdLogUtil.i(TAG, "onInit");
        this.animController = new OplusKeyguardTipsViewAnimController(this.context, this.oplusKeyguardTipsView);
        this.oplusKeyguardTipsView.setOnClickListener(this.clickListener);
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.oplusKeyguardTipsView, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public final void onStatusBarStateAnimtionStart(boolean z) {
        if (z) {
            this.isKgdNotificationCenter = true;
            hideTips("kgdNotificationCenterVisible");
        } else {
            this.isKgdNotificationCenter = false;
            showTips("kgdNotificationCenterVisible", true);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        this.oplusKeyguardTipsView.setTextColor(this.curTextColor);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        KgdLogUtil.i(TAG, "onViewAttached");
        WallpaperChangeWatcher.getInstance().addCallback(this.wallpaperChangeWatcher);
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(this.updateMonitorCallback);
        ((StatusBarStateControllerImpl) this.statusBarStateController.get()).addCallback(this.statusBarStateListener);
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        KeyguardStateController.Callback callback = this.keyguardStateControllerCallback;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback(callback);
        ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).addObserver(this.wakeUpObserver);
        ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManager.get()).addCallback(this.keyguardViewManagerCallback);
        ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).addListener(this.defaultKeyguardInSettingsListener);
        ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).addColorChangeCallback(this);
        ((ConfigurationController) this.configurationController.get()).addCallback(this);
        this.pictorialMediator.setTipsChangeWatcher(this.tipsChangeWatcher);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        KgdLogUtil.i(TAG, "onViewDetached");
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).removeCallback(this.updateMonitorCallback);
        ((StatusBarStateControllerImpl) this.statusBarStateController.get()).removeCallback(this.statusBarStateListener);
        ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).removeCallback(this.keyguardStateControllerCallback);
        ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).removeObserver(this.wakeUpObserver);
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) this.statusBarKeyguardViewManager.get();
        statusBarKeyguardViewManager.mCallbacks.remove(this.keyguardViewManagerCallback);
        ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).removeListener(this.defaultKeyguardInSettingsListener);
        ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).removeColorChangeCallback(this);
        ((ConfigurationController) this.configurationController.get()).removeCallback(this);
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public void setVisibleForAffordanceSwipe(boolean z) {
        if (!z) {
            if (this.oplusKeyguardTipsView.getVisibility() == 0) {
                this.oplusKeyguardTipsView.setVisibility(8);
            }
        } else {
            Triple tipsInfo = getTipsInfo(true);
            ((Number) tipsInfo.component1()).intValue();
            ((Boolean) tipsInfo.component2()).getClass();
            if (TextUtils.isEmpty((String) tipsInfo.component3())) {
                return;
            }
            this.oplusKeyguardTipsView.setVisibility(0);
        }
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public void showAffordanceTip(String str, String str2, boolean z) {
        String string;
        if (TalkbackObserver.Companion.isTalkbackEnabled(this.context) || ((OplusKeyguardClockViewModel.ClockSizeState) this.keyguardClockViewModel.getClockSizeStateFlow().getValue()).getClockSize() == ClockSize.IMMERSED) {
            return;
        }
        if (((StatusBarStateControllerImpl) this.statusBarStateController.get()).getState() != 1) {
            KgdLogUtil.i(TAG, "showAffordanceTip return,state not KEYGUARD");
            return;
        }
        if (this.isKgdNotificationCenter) {
            KgdLogUtil.i(TAG, "showAffordanceTip return,isKgdNotificationCenter");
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
        Triple tipsInfo = getTipsInfo(true);
        int iIntValue = ((Number) tipsInfo.component1()).intValue();
        boolean zBooleanValue = ((Boolean) tipsInfo.component2()).booleanValue();
        String str4 = (String) tipsInfo.component3();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("showAffordanceTip,reason=", str, ",affordanceInfo=", str3, ",type=");
        sbM.append(iIntValue);
        sbM.append(",tipsInfo=");
        sbM.append(str4);
        KgdLogUtil.i(TAG, sbM.toString());
        OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = this.animController;
        if (oplusKeyguardTipsViewAnimController != null) {
            oplusKeyguardTipsViewAnimController.showAffordanceTip(str, str3, iIntValue, zBooleanValue, str4);
        }
    }

    public final void showTips(String str, boolean z) {
        if (this.pictorialMediator.mSkipLockScreenUpdateForCaptionClick) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("showTips skip for caption click, reason=", str, TAG);
            return;
        }
        Triple tipsInfo = getTipsInfo(z);
        int iIntValue = ((Number) tipsInfo.component1()).intValue();
        boolean zBooleanValue = ((Boolean) tipsInfo.component2()).booleanValue();
        String str2 = (String) tipsInfo.component3();
        KeyguardVFXController$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m(iIntValue, "showTips,type=", ",reason=", str, ",tipsInfo="), str2, TAG);
        OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = this.animController;
        if (oplusKeyguardTipsViewAnimController != null) {
            oplusKeyguardTipsViewAnimController.stopTipsAnimator();
        }
        this.handler.removeMessages(1);
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        OplusKeyguardTipsView oplusKeyguardTipsView = this.oplusKeyguardTipsView;
        if (zIsEmpty) {
            oplusKeyguardTipsView.setVisibility(8);
            return;
        }
        oplusKeyguardTipsView.setVisibility(0);
        OplusKeyguardTipsView oplusKeyguardTipsView2 = this.oplusKeyguardTipsView;
        if (str2 == null) {
            str2 = "";
        }
        oplusKeyguardTipsView2.setText(iIntValue, str2);
        this.oplusKeyguardTipsView.setHasMore(zBooleanValue);
        this.oplusKeyguardTipsView.startMarqueue(str);
    }

    public final void showTipsDelayMarqueue(String str) {
        if (this.pictorialMediator.mSkipLockScreenUpdateForCaptionClick) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("showTipsDelayMarqueue skip for caption click, reason=", str, TAG);
            return;
        }
        Triple tipsInfo = getTipsInfo(true);
        int iIntValue = ((Number) tipsInfo.component1()).intValue();
        boolean zBooleanValue = ((Boolean) tipsInfo.component2()).booleanValue();
        String str2 = (String) tipsInfo.component3();
        KeyguardVFXController$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m(iIntValue, "showTipsDelayMarqueue,type=", ",reason=", str, ",tipsInfo="), str2, TAG);
        OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = this.animController;
        if (oplusKeyguardTipsViewAnimController != null) {
            oplusKeyguardTipsViewAnimController.stopTipsAnimator();
        }
        this.handler.removeMessages(1);
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        OplusKeyguardTipsView oplusKeyguardTipsView = this.oplusKeyguardTipsView;
        if (zIsEmpty) {
            oplusKeyguardTipsView.setVisibility(8);
            this.oplusKeyguardTipsView.stopMarqueue(str);
            return;
        }
        oplusKeyguardTipsView.setVisibility(0);
        OplusKeyguardTipsView oplusKeyguardTipsView2 = this.oplusKeyguardTipsView;
        if (str2 == null) {
            str2 = "";
        }
        oplusKeyguardTipsView2.setText(iIntValue, str2);
        this.oplusKeyguardTipsView.setHasMore(zBooleanValue);
        this.oplusKeyguardTipsView.refreshNoMarqueue(str);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = str;
        this.handler.sendMessageDelayed(messageObtain, 3000L);
    }

    @Override // com.android.systemui.keyguard.IKeyguardTipsViewController
    public final void updateKgdTipsAlpha(float f) {
        if (this.currentClockSize != ClockSize.IMMERSED) {
            this.oplusKeyguardTipsView.setAlpha(f);
        }
    }
}
