package com.oplus.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.Log;
import android.util.MathUtils;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLegacyLockIconViewController;
import com.android.keyguard.OplusLockIconView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconViewControllerEx;
import com.android.keyguard.OplusLockIconViewEx;
import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.helper.ColorChangeCallback;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.tips.OplusKeyguardTipsController;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ToastPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.face.anim.FaceAnimationSet;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.common.helper.ResponsiveUIModelHelper;
import com.oplus.systemui.keyguard.helper.OplusKeyguardTopAreaColorHelper;
import com.oplus.systemui.keyguard.tips.view.LockIconTipsView;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.toast.OplusToastFactory;
import com.oplus.util.OplusTypeCastingHelper;
import com.oplusos.keyguard.OplusLockIconViewController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.observer.TalkbackObserver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import okio.Path$$ExternalSyntheticBUOutline0;
import oplus.content.res.OplusExtraConfiguration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusLockIconViewControllerExImpl extends OplusLockIconViewControllerEx implements ColorChangeCallback {
    public static final Companion Companion = new Companion();
    private static final String DEBUG_SYSTEMUI_FACEANIMATIONSET = "debug.systemui.faceanimationset";
    private static final String DEBUG_SYSTEMUI_LOCKICONVIEW = "debug.systemui.lockiconview";
    private static final String IMMERSIVE_EXIT_TIPS_TIMES = "immersive_exit_tips_times";
    private static final String KEY_CAST_LOCK_SCREEN_VERSION = "cast_lockscreen_version";
    private static final String LOCK_SCREEN_METHOD = "SyncPullLockStatus";
    private static final String LOCK_SCREEN_TYPE = "lock_screen_type";
    private static final String LOCK_SCREEN_URL = "content://com.oplus.linker.synergy.provider.lock_screen";
    private static final String TAG = "OplusLockIconViewController";
    private final Handler bgHandler;
    private final Lazy centralSurfacesImpl;
    public int colorFromWallpaper;
    private final Context context;
    private Animator currentAnimator;
    private ClockSize currentClockSize;
    public float distanceY;
    public final FaceSwitchHelper faceSwitchHelper;
    private final Runnable hideToastRunnable;
    public float iconAlphaForPanel;
    public float iconAlphaForPanelAnim;
    public float iconScaleForPanel;
    public float iconScaleForPanelAnim;
    public final boolean isDebugLog;
    public final boolean isDebugTest;
    public boolean isLightMode;
    public boolean isLightModeFromWallpaper;
    public volatile boolean isSleep;
    public boolean isUpdateShadow;
    private final Lazy keyguardClockViewModel;
    public int keyguardLockHeight;
    public final int keyguardLockTOStatusBarOffset;
    public int keyguardLockWidth;
    private final KeyguardStateController keyguardStateController;
    private final Lazy keyguardTopAreaColorHelper;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private ViewMediatorCallback keyguardViewMediatorCallback;
    public int lastFont;
    private String lastFontVariation;
    public int lastLockAnimIndex;
    public volatile long lastToastShowTime;
    private final Lazy lockIconTipsController;
    private OplusLockIconView lockIconView;
    private final LockPatternUtils lockPatternUtils;
    private Animator loopAnimator;
    private final KeyguardViewMediator mKeyguardViewMediator;
    private final Handler mainHandler;
    private OplusAnimationDrawable newAnim;
    private final Lazy npvc;
    private final Lazy oplusBiometricAuthController;
    private final Lazy oplusFlavorManagerLazy;
    private OplusLockIconViewController oplusLockIconViewController;
    private final OplusLockScreenWallpaperController oplusLockScreenWallpaperController;
    private final OplusLockscreenShadeTransitionControllerExImpl oplusLockscreenShadeTransitionController;
    private final Lazy oplusPanelKeyguardAnimControllerImpl;
    private final Lazy oplusSubDisplayUiController;
    private final OplusLockIconViewControllerExImpl$outAnimationListener$1 outAnimationListener;
    private final kotlin.Lazy powerManager$delegate;
    private final Lazy primaryBouncerInteractor;
    public float qsExpansionFraction;
    private final Runnable showToastRunnable;
    public int statusBarHeight;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final StatusBarStateController statusBarStateController;
    private volatile ToastPlugin.Toast systemUIToast;
    private LockIconTipsView tipsView;
    private final OplusToastFactory toastFactory;
    private volatile View toastView;
    private Runnable updateAnimationRun;
    private final OplusLockIconViewControllerExImpl$updateMonitorCallback$1 updateMonitorCallback;
    private ObjectAnimator verticalMoveAnim;
    private final StatusBarKeyguardViewManager.KeyguardViewManagerCallback viewManagerCallback;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;
    private WindowManager windowManager;
    public int lastState = -1;
    private SparseBooleanArray userFaceAuthFailed = new SparseBooleanArray();
    public float bouncerHiddenAmount = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$getAnimatorList$1, reason: invalid class name */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public /* synthetic */ ConcurrentLinkedDeque $animationDrawableList;
        public /* synthetic */ int $curIndex;
        public /* synthetic */ Drawable $hideDrawable;
        public /* synthetic */ Drawable $showDrawable;
        public /* synthetic */ int $state;
        public /* synthetic */ EffectiveAnimationView $view;
        public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.$showDrawable.setAlpha(255);
            this.$view.setImageDrawable(this.$showDrawable);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusLockIconViewController-->crossfadeAnimator: cancel");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusLockIconViewController-->crossfadeAnimator: end");
            }
            this.$showDrawable.setAlpha(255);
            this.$view.setImageDrawable(this.$showDrawable);
            Animator animator2 = this.this$0.currentAnimator;
            if (animator2 != null) {
                animator2.cancel();
            }
            if (this.$animationDrawableList.isEmpty()) {
                if (this.$state == 2) {
                    OplusLockIconViewControllerExImpl.access$setAlphaLoopAnimation(this.this$0, this.$view, this.$curIndex);
                }
            } else {
                OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                oplusLockIconViewControllerExImpl.currentAnimator = oplusLockIconViewControllerExImpl.getAnimatorList(this.$animationDrawableList, this.$view, this.$state, this.$curIndex);
                Animator animator3 = this.this$0.currentAnimator;
                if (animator3 != null) {
                    animator3.start();
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.$hideDrawable.setAlpha(255);
            this.$showDrawable.setAlpha(0);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusLockIconViewController-->crossfadeAnimator: start");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$setWallpaperColor$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC19781 implements Runnable {
        public /* synthetic */ boolean $isLight;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

        public /* synthetic */ RunnableC19781(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            EffectiveAnimationView lockIcon;
            switch (this.$r8$classId) {
                case 0:
                    OplusLockIconView oplusLockIconView = this.this$0.lockIconView;
                    if (oplusLockIconView != null && (lockIcon = oplusLockIconView.getLockIcon()) != null && lockIcon.getVisibility() == 0) {
                        OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                        boolean z = this.$isLight;
                        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                        RunnableC19781 runnableC19781 = new RunnableC19781(1);
                        runnableC19781.this$0 = oplusLockIconViewControllerExImpl;
                        runnableC19781.$isLight = z;
                        VarHandle.storeStoreFence();
                        companion.runOnIOThread(runnableC19781);
                        this.this$0.isUpdateShadow = true;
                        break;
                    } else {
                        this.this$0.isUpdateShadow = false;
                        break;
                    }
                    break;
                default:
                    Bitmap bitmapCopyWallpaperBitmap = this.this$0.oplusLockScreenWallpaperController.copyWallpaperBitmap();
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl2 = this.this$0;
                    boolean z2 = this.$isLight;
                    OplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1 oplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1 = new OplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1();
                    oplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1.this$0 = oplusLockIconViewControllerExImpl2;
                    oplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1.$isLight = z2;
                    oplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1.$wallpaper = bitmapCopyWallpaperBitmap;
                    VarHandle.storeStoreFence();
                    SystemUIThreadUtil.runOnWorkThread(oplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusLockIconViewControllerExImpl$updateAnimation$1, reason: invalid class name and case insensitive filesystem */
    final class C19791 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $index;
        final /* synthetic */ int $newState;
        final /* synthetic */ int $oldState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19791(int i, int i2, int i3, Continuation continuation) {
            super(2, continuation);
            this.$oldState = i;
            this.$newState = i2;
            this.$index = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusLockIconViewControllerExImpl.this.new C19791(this.$oldState, this.$newState, this.$index, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C19791) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int iAccess$getAnimationIndexForTransition = OplusLockIconViewControllerExImpl.access$getAnimationIndexForTransition(OplusLockIconViewControllerExImpl.this, this.$oldState, this.$newState);
            int i = OplusLockIconViewControllerExImpl.this.lastLockAnimIndex;
            int i2 = this.$oldState;
            int i3 = this.$newState;
            int i4 = this.$index;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateAnimation, lastLockAnimIndex=", i, iAccess$getAnimationIndexForTransition, ", curLockAnimIndex=", ", oldState=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", newState=", ", index=", sbM);
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(i4, OplusLockIconViewControllerExImpl.TAG, sbM);
            Context unused = OplusLockIconViewControllerExImpl.this.context;
            Boolean bool = FaceAnimationSet.IS_DEBUG_TEST;
            OplusLockIconViewControllerExImpl.access$updateFrameAnimation(OplusLockIconViewControllerExImpl.this, this.$oldState, this.$newState, iAccess$getAnimationIndexForTransition);
            return Unit.INSTANCE;
        }
    }

    public static PowerManager $r8$lambda$c5l_4LlFVZLbAAgCrwfzEV53dIw(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl) {
        Object systemService = oplusLockIconViewControllerExImpl.context.getSystemService("power");
        if (systemService instanceof PowerManager) {
            return (PowerManager) systemService;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [com.oplus.keyguard.OplusLockIconViewControllerExImpl$outAnimationListener$1] */
    public OplusLockIconViewControllerExImpl(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, StatusBarStateController statusBarStateController, KeyguardStateController keyguardStateController, LockPatternUtils lockPatternUtils, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, WakefulnessLifecycle wakefulnessLifecycle, Lazy lazy6, Lazy lazy7, Lazy lazy8, KeyguardViewMediator keyguardViewMediator, Lazy lazy9, OplusLockScreenWallpaperController oplusLockScreenWallpaperController, OplusLockscreenShadeTransitionControllerExImpl oplusLockscreenShadeTransitionControllerExImpl, Handler handler, Handler handler2, Lazy lazy10, Lazy lazy11, OplusToastFactory oplusToastFactory) {
        this.context = context;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.statusBarStateController = statusBarStateController;
        this.keyguardStateController = keyguardStateController;
        this.lockPatternUtils = lockPatternUtils;
        this.oplusBiometricAuthController = lazy;
        this.lockIconTipsController = lazy2;
        this.oplusSubDisplayUiController = lazy3;
        this.primaryBouncerInteractor = lazy4;
        this.statusBarKeyguardViewManagerLazy = lazy5;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.centralSurfacesImpl = lazy6;
        this.oplusFlavorManagerLazy = lazy7;
        this.keyguardTopAreaColorHelper = lazy8;
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.oplusPanelKeyguardAnimControllerImpl = lazy9;
        this.oplusLockScreenWallpaperController = oplusLockScreenWallpaperController;
        this.oplusLockscreenShadeTransitionController = oplusLockscreenShadeTransitionControllerExImpl;
        this.bgHandler = handler;
        this.mainHandler = handler2;
        this.npvc = lazy10;
        this.keyguardClockViewModel = lazy11;
        this.toastFactory = oplusToastFactory;
        this.faceSwitchHelper = FaceSwitchHelper.getInstance(context);
        OplusLockIconViewControllerExImpl$$ExternalSyntheticLambda1 oplusLockIconViewControllerExImpl$$ExternalSyntheticLambda1 = new OplusLockIconViewControllerExImpl$$ExternalSyntheticLambda1();
        oplusLockIconViewControllerExImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.powerManager$delegate = LazyKt__LazyJVMKt.lazy(oplusLockIconViewControllerExImpl$$ExternalSyntheticLambda1);
        this.lastFontVariation = "";
        this.statusBarHeight = context.getResources().getDimensionPixelSize(17105798);
        this.keyguardLockWidth = context.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_width);
        this.keyguardLockHeight = context.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_height);
        this.keyguardLockTOStatusBarOffset = context.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_to_statusbar_offset);
        this.isDebugLog = SystemProperties.getBoolean(DEBUG_SYSTEMUI_LOCKICONVIEW, false);
        this.isDebugTest = SystemProperties.getBoolean(DEBUG_SYSTEMUI_FACEANIMATIONSET, false);
        this.currentClockSize = ClockSize.SMALL;
        this.iconAlphaForPanel = 1.0f;
        this.iconScaleForPanel = 1.0f;
        this.iconAlphaForPanelAnim = 1.0f;
        this.iconScaleForPanelAnim = 1.0f;
        OplusLockIconViewControllerExImpl$hideToastRunnable$1 oplusLockIconViewControllerExImpl$hideToastRunnable$1 = new OplusLockIconViewControllerExImpl$hideToastRunnable$1(5);
        oplusLockIconViewControllerExImpl$hideToastRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.showToastRunnable = oplusLockIconViewControllerExImpl$hideToastRunnable$1;
        this.outAnimationListener = new AnimatorListenerAdapter() { // from class: com.oplus.keyguard.OplusLockIconViewControllerExImpl$outAnimationListener$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.hideHint();
            }
        };
        OplusLockIconViewControllerExImpl$hideToastRunnable$1 oplusLockIconViewControllerExImpl$hideToastRunnable$12 = new OplusLockIconViewControllerExImpl$hideToastRunnable$1(0);
        oplusLockIconViewControllerExImpl$hideToastRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.hideToastRunnable = oplusLockIconViewControllerExImpl$hideToastRunnable$12;
        OplusLockIconViewControllerExImpl$viewManagerCallback$1 oplusLockIconViewControllerExImpl$viewManagerCallback$1 = new OplusLockIconViewControllerExImpl$viewManagerCallback$1();
        oplusLockIconViewControllerExImpl$viewManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.viewManagerCallback = oplusLockIconViewControllerExImpl$viewManagerCallback$1;
        OplusLockIconViewControllerExImpl$wakefulnessObserver$1 oplusLockIconViewControllerExImpl$wakefulnessObserver$1 = new OplusLockIconViewControllerExImpl$wakefulnessObserver$1();
        oplusLockIconViewControllerExImpl$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = oplusLockIconViewControllerExImpl$wakefulnessObserver$1;
        OplusLockIconViewControllerExImpl$updateMonitorCallback$1 oplusLockIconViewControllerExImpl$updateMonitorCallback$1 = new OplusLockIconViewControllerExImpl$updateMonitorCallback$1();
        oplusLockIconViewControllerExImpl$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = oplusLockIconViewControllerExImpl$updateMonitorCallback$1;
    }

    public static final void access$createLoopAnimation(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, int i) {
        OplusAnimationDrawable oplusAnimationDrawable = oplusLockIconViewControllerExImpl.newAnim;
        if (oplusAnimationDrawable != null) {
            oplusAnimationDrawable.stop();
        }
        OplusLockIconView oplusLockIconView = oplusLockIconViewControllerExImpl.lockIconView;
        OplusAnimationDrawable oplusAnimationDrawableCreateAnimation = FaceAnimationSet.createAnimation(i, i, oplusLockIconView != null ? oplusLockIconView.getContext() : null);
        oplusLockIconViewControllerExImpl.newAnim = oplusAnimationDrawableCreateAnimation;
        if (oplusAnimationDrawableCreateAnimation != null) {
            oplusAnimationDrawableCreateAnimation.setOneShot(false);
        }
    }

    public static final int access$getAnimationIndexForTransition(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, int i, int i2) {
        oplusLockIconViewControllerExImpl.getClass();
        if (i2 == 3) {
            return 6;
        }
        if (i2 == 4) {
            return 3;
        }
        if (i != 1 && i2 == 1) {
            return 5;
        }
        if (i == 1 && i2 == 0) {
            return 4;
        }
        return i2 == 2 ? oplusLockIconViewControllerExImpl.getAnimationIndexForScanning() : i2 == 1 ? 1 : 0;
    }

    public static final void access$onClickLockIcon(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl) {
        ViewMediatorCallback viewMediatorCallback;
        KgdLogUtil.i(TAG, "call onClickLockIcon");
        KeyguardUpdateMonitor keyguardUpdateMonitor = oplusLockIconViewControllerExImpl.keyguardUpdateMonitor;
        if (keyguardUpdateMonitor.getUserHasTrust(keyguardUpdateMonitor.getUserId())) {
            oplusLockIconViewControllerExImpl.processLockWhenTrustEnable(1);
        } else if ((FaceSwitchHelper.getInstance(oplusLockIconViewControllerExImpl.context).mFaceUnlockEnable && oplusLockIconViewControllerExImpl.keyguardUpdateMonitor.isUnlockWithFacePossible()) || ((OplusFlavorManager) oplusLockIconViewControllerExImpl.oplusFlavorManagerLazy.get()).getPalmUnlockController().isPalmUnlockValid()) {
            oplusLockIconViewControllerExImpl.keyguardUpdateMonitor.requestFaceAuth("Face auth start because enter into security container");
        } else if (TalkbackObserver.Companion.isTalkbackEnabled(oplusLockIconViewControllerExImpl.context) && oplusLockIconViewControllerExImpl.statusBarStateController.getState() == 1 && !((KeyguardStateControllerImpl) oplusLockIconViewControllerExImpl.keyguardStateController).mCanDismissLockScreen && (viewMediatorCallback = oplusLockIconViewControllerExImpl.keyguardViewMediatorCallback) != null) {
            KgdLogUtil.i("KeyguardViewMediator", "dismissKeyguard callback");
            ((KeyguardViewMediator.AnonymousClass5) viewMediatorCallback).this$0.dismiss(null, null);
        }
        ViewMediatorCallback viewMediatorCallback2 = oplusLockIconViewControllerExImpl.keyguardViewMediatorCallback;
        if (viewMediatorCallback2 != null) {
            ((KeyguardViewMediator.AnonymousClass5) viewMediatorCallback2).this$0.userActivity();
        }
    }

    public static final void access$setAlphaLoopAnimation(OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl, EffectiveAnimationView effectiveAnimationView, int i) {
        if (i == 2 || i == 7 || i == 8) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusLockIconViewController-->setAlphaLoopAnimation: start loop");
            }
            Animator animator = oplusLockIconViewControllerExImpl.loopAnimator;
            if (animator != null) {
                animator.removeAllListeners();
            }
            Animator animator2 = oplusLockIconViewControllerExImpl.loopAnimator;
            if (animator2 != null) {
                OplusLockIconViewControllerExImpl$setAlphaLoopAnimation$2 oplusLockIconViewControllerExImpl$setAlphaLoopAnimation$2 = new OplusLockIconViewControllerExImpl$setAlphaLoopAnimation$2();
                oplusLockIconViewControllerExImpl$setAlphaLoopAnimation$2.this$0 = oplusLockIconViewControllerExImpl;
                oplusLockIconViewControllerExImpl$setAlphaLoopAnimation$2.$view = effectiveAnimationView;
                VarHandle.storeStoreFence();
                animator2.addListener(oplusLockIconViewControllerExImpl$setAlphaLoopAnimation$2);
            }
            Animator animator3 = oplusLockIconViewControllerExImpl.loopAnimator;
            oplusLockIconViewControllerExImpl.currentAnimator = animator3;
            if (animator3 != null) {
                animator3.start();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$updateFrameAnimation(com.oplus.keyguard.OplusLockIconViewControllerExImpl r16, int r17, int r18, int r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.OplusLockIconViewControllerExImpl.access$updateFrameAnimation(com.oplus.keyguard.OplusLockIconViewControllerExImpl, int, int, int):void");
    }

    private final int getAnimationIndexForScanning() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportFaceUnlock()) {
            return 2;
        }
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.isSupportPalmUnlock()) {
            return 2;
        }
        boolean z = FaceSwitchHelper.getInstance(this.context).mFaceUnlockEnable;
        boolean zIsFaceEnrolled = this.keyguardUpdateMonitor.isFaceEnrolled();
        boolean z2 = z && zIsFaceEnrolled;
        boolean zIsPalmUnlockValid = ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().isPalmUnlockValid();
        boolean zIsRequestPalmUnlockOnly = ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().isRequestPalmUnlockOnly();
        boolean zIsSupportFaceUnlock = KeyguardFeatureOption.isSupportFaceUnlock();
        boolean zIsSupportPalmUnlock = FlavorOneFeatureOption.isSupportPalmUnlock();
        boolean z3 = this.faceSwitchHelper.mFaceUnlockEnable;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("getAnimationIndexForScanning() called , faceSupport = ", " , palmSupport = ", " , faceEnable = ", zIsSupportFaceUnlock, zIsSupportPalmUnlock);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", faceEnrolled = ", ", palmPossible = ", sbM, z3, zIsFaceEnrolled);
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(", handUpRequest = ", TAG, sbM, zIsPalmUnlockValid, zIsRequestPalmUnlockOnly);
        if (zIsRequestPalmUnlockOnly && zIsPalmUnlockValid) {
            return 7;
        }
        if (z2 && zIsPalmUnlockValid) {
            return 8;
        }
        return zIsPalmUnlockValid ? 7 : 2;
    }

    private final Pair<Float, Float> getLockIconViewScalePivotForAnim() {
        NotificationShadeWindowView notificationShadeWindowView;
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.centralSurfacesImpl.get();
        if (centralSurfacesImpl == null || (notificationShadeWindowView = centralSurfacesImpl.getNotificationShadeWindowView()) == null) {
            return null;
        }
        int[] iArr = new int[2];
        OplusLockIconView oplusLockIconView = this.lockIconView;
        if (oplusLockIconView != null) {
            oplusLockIconView.getLocationInWindow(iArr);
        }
        return new Pair<>(Float.valueOf((notificationShadeWindowView.getWidth() / 2.0f) - iArr[0]), Float.valueOf((notificationShadeWindowView.getHeight() / 2.0f) - iArr[1]));
    }

    private final PowerManager getPowerManager() {
        return (PowerManager) this.powerManager$delegate.getValue();
    }

    private final int getState() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
        if (keyguardStateControllerImpl.mCanDismissLockScreen || !keyguardStateControllerImpl.mShowing || keyguardStateControllerImpl.mKeyguardGoingAway || keyguardStateControllerImpl.mKeyguardFadingAway || this.mKeyguardViewMediator.getHideAnimationRunState()) {
            return 1;
        }
        if (this.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning()) {
            return 2;
        }
        if (!this.userFaceAuthFailed.get(this.keyguardUpdateMonitor.getUserId(), false) || ((OplusBiometricAuthController) this.oplusBiometricAuthController.get()).getShouldBiometricLockoutAttemptDeadline()) {
            return 0;
        }
        this.userFaceAuthFailed.clear();
        return 4;
    }

    private final void setIconAlphaForPanel(float f) {
        this.iconAlphaForPanel = f;
        updateLockIconViewAlpha();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIconAlphaForPanelAnim(float f) {
        this.iconAlphaForPanelAnim = f;
        updateLockIconViewAlpha();
    }

    private final void setIconScaleForPanel(float f) {
        this.iconScaleForPanel = f;
        updateLockIconViewScale();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIconScaleForPanelAnim(float f) {
        this.iconScaleForPanelAnim = f;
        updateLockIconViewScale();
    }

    private final void setVerticalExpansion(float f) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.verticalMoveAnim;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.verticalMoveAnim) != null) {
            objectAnimator.cancel();
        }
        OplusLockIconView oplusLockIconView = this.lockIconView;
        if (oplusLockIconView != null) {
            float translationY = oplusLockIconView.getTranslationY();
            float f2 = ((KeyguardStateControllerImpl) this.keyguardStateController).mCanDismissLockScreen ? 0.0f : this.distanceY * (1.0f - f);
            if (oplusLockIconView.getVisibility() != 0 || ((NotificationPanelViewController) this.npvc.get()).isTracking() || ((int) this.distanceY) == 0 || Math.abs(translationY - f2) < this.distanceY / 2.0f) {
                oplusLockIconView.setTranslationY(f2);
            } else {
                startMovingAnimIfScrimChange(oplusLockIconView.getTranslationY(), f2);
            }
        }
    }

    public final boolean canSkipLockAnimation(int i, int i2, boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(((OplusKeyguardTipsController) this.lockIconTipsController.get()).getTipsState(), "canSkipLockAnimation, getTipsState=", TAG);
        return ((OplusKeyguardTipsController) this.lockIconTipsController.get()).getTipsState() != 4 && i == 1 && i2 == 0 && !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkUpdateLockAreaVisibility() {
        /*
            r11 = this;
            com.android.keyguard.OplusLockIconView r0 = r11.lockIconView
            if (r0 == 0) goto Lba
            com.android.systemui.plugins.statusbar.StatusBarStateController r1 = r11.statusBarStateController
            boolean r1 = r1.isDozing()
            boolean r2 = r11.isDebugLog
            java.lang.String r3 = "OplusLockIconViewController"
            if (r1 == 0) goto L27
            dagger.Lazy r1 = r11.oplusPanelKeyguardAnimControllerImpl
            java.lang.Object r1 = r1.get()
            com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl r1 = (com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl) r1
            boolean r1 = r1.isPanelKydAnimEnable()
            if (r1 != 0) goto L27
            if (r2 == 0) goto La2
            java.lang.String r11 = "allowLockAreaShow, isNotShowWhileDozing"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r11)
            goto La2
        L27:
            com.android.systemui.statusbar.policy.KeyguardStateController r1 = r11.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r1 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r1
            boolean r4 = r1.mShowing
            if (r4 != 0) goto L38
            if (r2 == 0) goto La2
            java.lang.String r11 = "allowLockAreaShow, keyguardStateController.isShowing"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r11)
            goto La2
        L38:
            boolean r1 = r1.mKeyguardFadingAway
            if (r1 == 0) goto L44
            if (r2 == 0) goto La2
            java.lang.String r11 = "allowLockAreaShow, keyguardStateController.isKeyguardFadingAway"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r11)
            goto La2
        L44:
            com.android.systemui.plugins.statusbar.StatusBarStateController r1 = r11.statusBarStateController
            int r1 = r1.getState()
            float r4 = r11.qsExpansionFraction
            com.oplus.keyguard.security.OplusKeyguardSecurityModel r5 = com.oplus.keyguard.security.OplusKeyguardSecurityModel.INSTANCE
            android.content.Context r6 = r11.context
            com.android.internal.widget.LockPatternUtils r7 = r11.lockPatternUtils
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r5 = r5.getSecurityMode(r6, r7)
            com.android.systemui.statusbar.policy.KeyguardStateController r11 = r11.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r11 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r11
            boolean r11 = r11.mPrimaryBouncerShowing
            r6 = 0
            r7 = 1
            if (r11 == 0) goto L6e
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r11 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.LOCK_DEAD
            if (r5 == r11) goto L6e
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r11 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.SimPin
            if (r5 == r11) goto L6e
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r11 = com.android.keyguard.KeyguardSecurityModel.SecurityMode.SimPuk
            if (r5 == r11) goto L6e
            r11 = r7
            goto L6f
        L6e:
            r11 = r6
        L6f:
            if (r1 != r7) goto L78
            r5 = 0
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 > 0) goto L78
            r5 = r7
            goto L79
        L78:
            r5 = r6
        L79:
            r8 = 2
            if (r1 != r8) goto L7d
            goto L7e
        L7d:
            r7 = r6
        L7e:
            if (r2 == 0) goto L9c
            java.lang.String r8 = ", keyguardWithoutQs = "
            java.lang.String r9 = ", canShowInShadeLock = "
            java.lang.String r10 = "visibleInBouncer:"
            java.lang.StringBuilder r8 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r10, r8, r9, r11, r5)
            java.lang.String r9 = ", state = "
            java.lang.String r10 = ", qsExpansionFraction = "
            com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0.m(r1, r9, r10, r8, r7)
            r8.append(r4)
            java.lang.String r1 = r8.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r1)
        L9c:
            if (r11 != 0) goto La3
            if (r5 != 0) goto La3
            if (r7 != 0) goto La3
        La2:
            r6 = 4
        La3:
            if (r2 == 0) goto Lb1
            int r11 = r0.getVisibility()
            java.lang.String r1 = "visibility = "
            java.lang.String r2 = ", newVisibility = "
            com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(r1, r11, r6, r2, r3)
        Lb1:
            int r11 = r0.getVisibility()
            if (r11 == r6) goto Lba
            r0.setVisibility(r6)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.OplusLockIconViewControllerExImpl.checkUpdateLockAreaVisibility():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkUpdateStateAndVisibility(boolean r9) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.OplusLockIconViewControllerExImpl.checkUpdateStateAndVisibility(boolean):void");
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public boolean dragDownToLock(MotionEvent motionEvent, boolean z, float f) {
        if (z || motionEvent.getY() > f) {
            return processLockWhenTrustEnable(0);
        }
        return false;
    }

    public final Animator getAnimatorList(ConcurrentLinkedDeque concurrentLinkedDeque, EffectiveAnimationView effectiveAnimationView, int i, int i2) {
        if (concurrentLinkedDeque.isEmpty()) {
            return null;
        }
        Animator animator = this.currentAnimator;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.loopAnimator;
        if (animator2 != null) {
            animator2.cancel();
        }
        Drawable drawable = effectiveAnimationView.getDrawable();
        if (drawable == null) {
            Drawable drawable2 = (Drawable) concurrentLinkedDeque.pollFirst();
            if (drawable2 == null) {
                return null;
            }
            drawable2.setAlpha(255);
            effectiveAnimationView.setImageDrawable(drawable2);
            KgdLogUtil.i(TAG, "playAnimatorList, view.drawable was null");
            if (concurrentLinkedDeque.isEmpty()) {
                return null;
            }
            return getAnimatorList(concurrentLinkedDeque, effectiveAnimationView, i, i2);
        }
        Drawable drawable3 = (Drawable) concurrentLinkedDeque.pollFirst();
        if (drawable3 == null) {
            return null;
        }
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(75L);
        OplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1 oplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1 = new OplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1();
        oplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1.$crossfadeLastUpdateTime = ref$LongRef;
        oplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1.$hideDrawable = drawable;
        oplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1.$showDrawable = drawable3;
        oplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1.$view = effectiveAnimationView;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$hideDrawable = drawable;
        anonymousClass1.$showDrawable = drawable3;
        anonymousClass1.$view = effectiveAnimationView;
        anonymousClass1.this$0 = this;
        anonymousClass1.$animationDrawableList = concurrentLinkedDeque;
        anonymousClass1.$state = i;
        anonymousClass1.$curIndex = i2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(anonymousClass1);
        return valueAnimatorOfFloat;
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public float getBottom() {
        return this.keyguardLockHeight + this.statusBarHeight;
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public int getLockHeight() {
        return this.keyguardLockHeight;
    }

    public final void hideHint() {
        View view;
        Object objM10817constructorimpl;
        Unit unit;
        Animator outAnimation;
        Animator inAnimation;
        this.mainHandler.removeCallbacks(this.showToastRunnable);
        this.mainHandler.removeCallbacks(this.hideToastRunnable);
        ToastPlugin.Toast toast = this.systemUIToast;
        if (toast != null && (inAnimation = toast.getInAnimation()) != null) {
            inAnimation.cancel();
        }
        ToastPlugin.Toast toast2 = this.systemUIToast;
        if (toast2 != null && (outAnimation = toast2.getOutAnimation()) != null) {
            outAnimation.cancel();
        }
        if (this.toastView != null && (view = this.toastView) != null && view.isAttachedToWindow()) {
            try {
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(this.toastView);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                objM10817constructorimpl = Result.m10817constructorimpl(unit);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("removeView error: ", TAG, thM10818exceptionOrNullimpl);
            }
        }
        this.toastView = null;
        this.systemUIToast = null;
        this.lastToastShowTime = 0L;
        KgdLogUtil.i(TAG, "hideHintImmediate");
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public final void hideHintImmediate() {
        this.mainHandler.post(this.hideToastRunnable);
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public void init(OplusLockIconView oplusLockIconView, OplusLockIconViewController oplusLockIconViewController) {
        this.lockIconView = oplusLockIconView;
        if (oplusLockIconView != null) {
            OplusLockIconViewControllerExImpl$init$1$1 oplusLockIconViewControllerExImpl$init$1$1 = new OplusLockIconViewControllerExImpl$init$1$1();
            oplusLockIconViewControllerExImpl$init$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusLockIconView.setOnClickListener(oplusLockIconViewControllerExImpl$init$1$1);
            ((OplusKeyguardTipsController) this.lockIconTipsController.get()).init(oplusLockIconView, null, null);
            OplusLockIconView oplusLockIconView2 = this.lockIconView;
            this.tipsView = oplusLockIconView2 != null ? (LockIconTipsView) oplusLockIconView2.findViewById(R.id.lockicon_tips_view) : null;
            oplusLockIconView.setClickable(true);
            RepeatWhenAttachedKt.repeatWhenAttached$default(oplusLockIconView, Dispatchers.getMain().getImmediate(), new OplusLockIconViewControllerExImpl$init$1$2(this, oplusLockIconView, null), 2);
        }
        PowerManager powerManager = getPowerManager();
        this.isSleep = (powerManager == null || powerManager.isInteractive()) ? false : true;
        this.keyguardUpdateMonitor.registerCallback(this.updateMonitorCallback);
        this.oplusLockIconViewController = oplusLockIconViewController;
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.android.systemui.keyguard.helper.ColorChangeCallback
    public final void onColorChanged(int i, boolean z) {
        this.isLightModeFromWallpaper = z;
        this.colorFromWallpaper = i;
        if (((OplusKeyguardClockViewModel.ClockSizeState) ((OplusKeyguardClockViewModel) this.keyguardClockViewModel.get()).getClockSizeStateFlow().getValue()).getClockSize() == ClockSize.IMMERSED) {
            KgdLogUtil.i(TAG, "onColorChanged immersive return");
        } else {
            setWallpaperColor(i, "onColorChanged", z);
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public final void onResolutionChanged() {
        OplusLockIconView oplusLockIconView = this.lockIconView;
        if (oplusLockIconView != null) {
            OplusLockIconViewControllerExImpl$hideToastRunnable$1 oplusLockIconViewControllerExImpl$hideToastRunnable$1 = new OplusLockIconViewControllerExImpl$hideToastRunnable$1(3);
            oplusLockIconViewControllerExImpl$hideToastRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusLockIconView.postDelayed(oplusLockIconViewControllerExImpl$hideToastRunnable$1, 100L);
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public final void onSmallestScreenWidthChanged() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            updateDisplaySize();
            boolean z = ((KeyguardStateControllerImpl) this.keyguardStateController).mPrimaryBouncerShowing;
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onSmallestScreenWidthChanged, visibleInBouncer: ", TAG, z);
            setVerticalExpansion(z ? 0.0f : 1.0f);
        }
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public final void onViewAttached() {
        OplusExtraConfiguration oplusExtraConfiguration;
        updateDisplaySize();
        OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, this.context.getResources().getConfiguration());
        int i = (oplusBaseConfiguration == null || (oplusExtraConfiguration = oplusBaseConfiguration.getOplusExtraConfiguration()) == null) ? -1 : oplusExtraConfiguration.mFlipFont;
        if (i != this.lastFont) {
            this.lastFont = i;
            LockIconTipsView lockIconTipsView = this.tipsView;
            if (lockIconTipsView != null) {
                lockIconTipsView.setTypeface(Typeface.DEFAULT);
            }
        }
        String fontVariationSettings = new Paint().getFontVariationSettings();
        if (!Intrinsics.areEqual(fontVariationSettings, this.lastFontVariation)) {
            this.lastFontVariation = fontVariationSettings;
            LockIconTipsView lockIconTipsView2 = this.tipsView;
            if (lockIconTipsView2 != null) {
                if (fontVariationSettings == null) {
                    fontVariationSettings = "'wght' 550";
                }
                lockIconTipsView2.setFontVariationSettings(fontVariationSettings);
            }
        }
        ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).addCallback(this.viewManagerCallback);
        this.wakefulnessLifecycle.addObserver(this.wakefulnessObserver);
        ((OplusKeyguardTopAreaColorHelper) this.keyguardTopAreaColorHelper.get()).addCallback(this);
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public final void onViewDetached() {
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get();
        statusBarKeyguardViewManager.mCallbacks.remove(this.viewManagerCallback);
        this.wakefulnessLifecycle.removeObserver(this.wakefulnessObserver);
        ((OplusKeyguardTopAreaColorHelper) this.keyguardTopAreaColorHelper.get()).removeCallback(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean processLockWhenTrustEnable(int r5) {
        /*
            r4 = this;
            com.android.systemui.plugins.statusbar.StatusBarStateController r0 = r4.statusBarStateController
            int r0 = r0.getState()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto Lc
        La:
            r0 = r1
            goto L23
        Lc:
            com.android.keyguard.KeyguardUpdateMonitor r0 = r4.keyguardUpdateMonitor
            int r3 = r0.getUserId()
            boolean r0 = r0.getUserCanSkipBouncer(r3)
            if (r0 != 0) goto L19
            goto La
        L19:
            com.android.keyguard.KeyguardUpdateMonitor r0 = r4.keyguardUpdateMonitor
            int r3 = r0.getUserId()
            boolean r0 = r0.getUserHasTrust(r3)
        L23:
            if (r0 != 0) goto L26
            return r1
        L26:
            com.oplusos.keyguard.utils.KeyguardThreadUtil$Companion r0 = com.oplusos.keyguard.utils.KeyguardThreadUtil.Companion
            com.oplus.keyguard.OplusLockIconViewControllerExImpl$notifyLockScreenStateToOp$1 r1 = new com.oplus.keyguard.OplusLockIconViewControllerExImpl$notifyLockScreenStateToOp$1
            r1.<init>()
            r1.this$0 = r4
            r1.$type = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.runOnWorkThread(r1)
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportSmartLock
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "processLockWhenTrustEnable type "
            r1.<init>(r3)
            r1.append(r5)
            java.lang.String r3 = ", isSupportSmartlock = "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "OplusLockIconViewController"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r0)
            r0 = 0
            if (r5 != 0) goto L65
            android.content.Context r5 = r4.context
            java.lang.String r1 = "counts_pull_down_lock"
            com.oplusos.keyguard.statistic.KeyguardStatistic.sendEventData(r5, r1, r0)
            goto L6e
        L65:
            if (r2 != r5) goto L6e
            android.content.Context r5 = r4.context
            java.lang.String r1 = "counts_click_lock"
            com.oplusos.keyguard.statistic.KeyguardStatistic.sendEventData(r5, r1, r0)
        L6e:
            com.android.systemui.statusbar.policy.KeyguardStateController r5 = r4.keyguardStateController
            com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx r5 = r5.getEx()
            r0 = 2
            r5.setKeyguardFpSuppressionFlags(r0)
            boolean r5 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportSmartLock
            if (r5 != 0) goto La1
            com.android.keyguard.KeyguardUpdateMonitor r5 = r4.keyguardUpdateMonitor
            r5.clearFaceRecognized()
            com.android.keyguard.KeyguardUpdateMonitor r5 = r4.keyguardUpdateMonitor
            r5.clearFingerprintRecognized()
            com.android.keyguard.KeyguardUpdateMonitor r5 = r4.keyguardUpdateMonitor
            com.android.keyguard.KeyguardUpdateMonitor$StrongAuthTracker r5 = r5.getStrongAuthTracker()
            com.android.keyguard.KeyguardUpdateMonitor r0 = r4.keyguardUpdateMonitor
            int r0 = r0.getUserId()
            r5.onStrongAuthRequiredChanged(r0)
            com.android.internal.widget.LockPatternUtils r5 = r4.lockPatternUtils
            com.android.keyguard.KeyguardUpdateMonitor r4 = r4.keyguardUpdateMonitor
            int r4 = r4.getUserId()
            r5.requireCredentialEntry(r4)
            return r2
        La1:
            com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$Companion r5 = com.oplus.systemui.keyguard.smartlock.OplusSmartlockController.Companion
            android.content.Context r4 = r4.context
            com.oplus.systemui.keyguard.smartlock.OplusSmartlockController r4 = r5.getInstance(r4)
            java.lang.String r5 = "revoke_trust"
            r4.requestTrustAgent(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.OplusLockIconViewControllerExImpl.processLockWhenTrustEnable(int):boolean");
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public void setBouncerHideAmount(float f) {
        float f2 = this.bouncerHiddenAmount;
        this.bouncerHiddenAmount = f;
        if (f == 0.0f && (f2 == 1.0f || f == f2)) {
            return;
        }
        setVerticalExpansion(f);
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public void setLockIconAlpha(float f) {
        setIconAlphaForPanel(f);
    }

    public final void setLockIconViewAnimFraction(float f, float f2) {
        setIconScaleForPanel(f2);
        setIconAlphaForPanel(f);
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public void setViewMediatorCallback(ViewMediatorCallback viewMediatorCallback) {
        this.keyguardViewMediatorCallback = viewMediatorCallback;
    }

    public final void setWallpaperColor(int i, String str, boolean z) {
        OplusLockIconViewEx ext;
        KeyguardVFXController$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("setWallpaperColor-isLight=", i, ",color=", ",reason=", z), str, TAG);
        OplusLockIconView oplusLockIconView = this.lockIconView;
        if (oplusLockIconView != null && (ext = oplusLockIconView.getExt()) != null) {
            ext.onColorChanged(i);
        }
        this.isLightMode = z;
        Handler handler = this.bgHandler;
        RunnableC19781 runnableC19781 = new RunnableC19781(0);
        runnableC19781.this$0 = this;
        runnableC19781.$isLight = z;
        VarHandle.storeStoreFence();
        handler.post(runnableC19781);
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public final void showImmersiveToastIfNeed() {
        Configuration configuration;
        View view;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Handler handler = this.mainHandler;
            OplusLockIconViewControllerExImpl$hideToastRunnable$1 oplusLockIconViewControllerExImpl$hideToastRunnable$1 = new OplusLockIconViewControllerExImpl$hideToastRunnable$1(4);
            oplusLockIconViewControllerExImpl$hideToastRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(oplusLockIconViewControllerExImpl$hideToastRunnable$1);
            return;
        }
        if (((OplusKeyguardClockViewModel.ClockSizeState) ((OplusKeyguardClockViewModel) this.keyguardClockViewModel.get()).getClockSizeStateFlow().getValue()).getClockSize() != ClockSize.IMMERSED) {
            return;
        }
        if (KeyguardUtils.Companion.getIntSpValues(this.context, IMMERSIVE_EXIT_TIPS_TIMES, 0) >= 3 || this.isSleep || (!(this.toastView == null || (view = this.toastView) == null || !view.isAttachedToWindow()) || this.mainHandler.hasCallbacks(this.showToastRunnable) || System.currentTimeMillis() - this.lastToastShowTime < 2000)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusLockIconViewController-->toast reject");
                return;
            }
            return;
        }
        Resources resources = this.context.getResources();
        this.systemUIToast = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : this.toastFactory.createToast(this.context, resources.getString(R.string.keyguard_immersive_exit_tips), this.context.getPackageName(), UserHandle.myUserId(), configuration.orientation, new ResponsiveUIModelHelper());
        ToastPlugin.Toast toast = this.systemUIToast;
        this.toastView = toast != null ? toast.getView() : null;
        boolean supportDoubleClickSleep = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDoubleClickSleep().getSupportDoubleClickSleep();
        Handler handler2 = this.mainHandler;
        Runnable runnable = this.showToastRunnable;
        if (supportDoubleClickSleep) {
            handler2.postDelayed(runnable, 350L);
        } else {
            handler2.post(runnable);
        }
    }

    public final void startMovingAnimIfScrimChange(float f, float f2) {
        ObjectAnimator objectAnimator;
        OplusLockIconView oplusLockIconView = this.lockIconView;
        if (oplusLockIconView != null) {
            KgdLogUtil.i(TAG, "startMovingAnimIfScrimChange  start " + f + ", end = " + f2);
            ObjectAnimator objectAnimator2 = this.verticalMoveAnim;
            if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.verticalMoveAnim) != null) {
                objectAnimator.cancel();
            }
            if (f == f2) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(oplusLockIconView, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f, f2);
            this.verticalMoveAnim = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(200L);
            }
            ObjectAnimator objectAnimator3 = this.verticalMoveAnim;
            if (objectAnimator3 != null) {
                objectAnimator3.start();
            }
        }
    }

    public final void updateAnimation(int i, int i2, int i3) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new C19791(i, i2, i3, null), 2);
    }

    public final void updateDisplaySize() {
        EffectiveAnimationView lockIcon;
        EffectiveAnimationView lockIcon2;
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, this.context, false, 6);
        if (contextUpdateDisplayConfiguration$default == null) {
            return;
        }
        this.statusBarHeight = this.context.getResources().getDimensionPixelSize(17105798);
        this.keyguardLockHeight = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_height);
        this.keyguardLockWidth = contextUpdateDisplayConfiguration$default.getResources().getDimensionPixelSize(R.dimen.keyguard_lock_width);
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("LockIcon update display size, statusBarHeight:", this.statusBarHeight, contextUpdateDisplayConfiguration$default.getResources().getConfiguration().smallestScreenWidthDp, ",sw:", TAG);
        OplusLockIconView oplusLockIconView = this.lockIconView;
        ViewGroup.LayoutParams layoutParams = null;
        ViewGroup.LayoutParams layoutParams2 = oplusLockIconView != null ? oplusLockIconView.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            layoutParams3.topMargin = this.statusBarHeight + this.keyguardLockTOStatusBarOffset;
            OplusLockIconView oplusLockIconView2 = this.lockIconView;
            if (oplusLockIconView2 != null) {
                oplusLockIconView2.setLayoutParams(layoutParams3);
            }
        }
        OplusLockIconView oplusLockIconView3 = this.lockIconView;
        if (oplusLockIconView3 != null && (lockIcon2 = oplusLockIconView3.getLockIcon()) != null) {
            layoutParams = lockIcon2.getLayoutParams();
        }
        if (layoutParams != null) {
            layoutParams.width = this.keyguardLockWidth;
            layoutParams.height = this.keyguardLockHeight;
            OplusLockIconView oplusLockIconView4 = this.lockIconView;
            if (oplusLockIconView4 != null && (lockIcon = oplusLockIconView4.getLockIcon()) != null) {
                lockIcon.setLayoutParams(layoutParams);
            }
        }
        this.distanceY = this.context.getResources().getDimension(R.dimen.keyguard_lock_icon_moving_distance_height);
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public final void updateFaceAuthFailed(boolean z) {
        SparseBooleanArray sparseBooleanArray = this.userFaceAuthFailed;
        if (z) {
            sparseBooleanArray.clear();
        } else {
            sparseBooleanArray.put(this.keyguardUpdateMonitor.getUserId(), true);
        }
    }

    public final void updateLockIconViewAlpha() {
        float fMin = MathUtils.min(this.iconAlphaForPanel, this.iconAlphaForPanelAnim);
        OplusLockIconView oplusLockIconView = this.lockIconView;
        if (oplusLockIconView != null) {
            oplusLockIconView.setAlpha(fMin);
        }
        if (this.isDebugLog) {
            OplusLockIconView oplusLockIconView2 = this.lockIconView;
            Float fValueOf = oplusLockIconView2 != null ? Float.valueOf(oplusLockIconView2.getAlpha()) : null;
            KgdLogUtil.i(TAG, "lockIconView?.alpha = " + fValueOf + ", iconAlphaForPanel = " + this.iconAlphaForPanel + ", iconAlphaForPanelAnim = " + this.iconAlphaForPanelAnim);
        }
    }

    public final void updateLockIconViewScale() {
        float fMin = this.iconScaleForPanelAnim;
        if (fMin <= 1.0f) {
            fMin = MathUtils.min(this.iconScaleForPanel, fMin);
        }
        OplusLockIconView oplusLockIconView = this.lockIconView;
        if (oplusLockIconView == null || oplusLockIconView.getScaleX() == fMin) {
            return;
        }
        Pair<Float, Float> lockIconViewScalePivotForAnim = getLockIconViewScalePivotForAnim();
        if (lockIconViewScalePivotForAnim == null) {
            oplusLockIconView.resetPivot();
        } else {
            oplusLockIconView.setPivotX(lockIconViewScalePivotForAnim.getFirst().floatValue());
            oplusLockIconView.setPivotY(lockIconViewScalePivotForAnim.getSecond().floatValue());
        }
        oplusLockIconView.setScaleX(fMin);
        oplusLockIconView.setScaleY(fMin);
    }

    @Override // com.android.keyguard.OplusLockIconViewControllerEx
    public final void updateVisibility$2() {
        OplusLockIconViewController oplusLockIconViewController = this.oplusLockIconViewController;
        if (oplusLockIconViewController != null) {
            ((OplusLegacyLockIconViewController) oplusLockIconViewController).updateVisibility$2();
        }
    }
}
