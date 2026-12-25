package com.oplus.systemui.notification.clearall;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Vibrator;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.LargeScreenUtils;
import com.android.systemui.util.SeparateModeHelper;
import com.android.systemui.util.animation.ScreenOffAnimationGuardKt;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplus.systemui.notification.base.OplusNotificationQsInteractor;
import com.oplus.systemui.notification.base.radius.SmoothRoundEx;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.utlils.DeviceStateUtils;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.shade.AnimationType;
import com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager;
import com.oplus.systemui.shade.NotificationPanelSeparateAnimationManagerImpl;
import com.oplus.systemui.statusbar.notification.util.ViewStatisticUtil;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.MaskBlurDrawable;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.HapticSettingObserver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ClearAllController implements StatusBarStateController.StateListener, ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClearAllController";
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    public Handler bgHandler;
    private OplusClearAllButton clearAll;
    public int clearButtonMarginEnd;
    public ConfigurationController configurationController;
    private final Context context;
    public int defaultMarginBottom;
    private DisposableHandle disposableHandle;
    public int distanceToStackScroller;
    private final ClearAllController$elementShowStateChangeListener$1 elementShowStateChangeListener;
    public HeadsUpManager headsUpManagerPhone;
    public int horizontalMarginStackLayout;
    public int iconHeight;
    public int iconWidth;
    public boolean isLandInSeparateMode;
    public boolean isLayoutRtl;
    private Integer lastScreenState;
    private LinearmotorVibrator linearmotorVibrator;
    private final Lazy materialColorChangeCallback$delegate;
    private final MaterialColorManager materialColorManager;
    private final dagger.Lazy notificationEffectRepository;
    private final dagger.Lazy notificationMaterialColorEx;
    private final OplusNotificationQsInteractor notificationQsInteractor;
    private final PanelAnimationEx panelAnimationEx;
    private ViewGroup panelView;
    public boolean playingAnimation;
    private Boolean qsFullyExpanded;
    public int qsNotificationPadding;
    public int scrollLayoutWidth;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    public boolean showDismiss;
    public boolean showingCustomizer;
    private OplusClearAllButton showingView;
    public boolean splitShadeEnabled;
    private NotificationStackScrollLayout stackScroller;
    public int stackScrollerSidePadding;
    private Integer statusBarState;
    private final SysuiStatusBarStateController statusBarStateController;
    private final SuperPowerSaveRepository superPowerSaveRepository;
    public float targetAlpha;
    private Vibrator vibrator;
    private final ViewBlurManager viewBlurManager;
    public boolean portrait = true;
    private final Interpolator expansionInterpolator = new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f);
    public float lastExpansion = 1.0f;
    public float lastQsExpansion = 1.0f;
    private final long[] clickPattern = {0, 65};
    public int mLastVisibility = 8;
    public int mCurrentOrientation = 1;
    private final NotificationPanelSeparateAnimationManager clearAllAnimationManager = NotificationPanelSeparateAnimationManager.Companion.create(true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ClearAllController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ClearAllController clearAllController = this.this$0;
            if (HapticSettingObserver.getInstance().mSystemHapticEnabled) {
                Handler bgHandler = clearAllController.getBgHandler();
                ClearAllController$performHapticFeedback$1 clearAllController$performHapticFeedback$1 = new ClearAllController$performHapticFeedback$1();
                clearAllController$performHapticFeedback$1.this$0 = clearAllController;
                VarHandle.storeStoreFence();
                bgHandler.post(clearAllController$performHapticFeedback$1);
            }
            this.this$0.getHeadsUpManagerPhone().releaseAllImmediately("ClearAllController.bindViews");
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.stackScroller;
            if (notificationStackScrollLayout != null) {
                notificationStackScrollLayout.clearNotifications(true);
            }
            ClearAllController.access$executeOnClickAnimator(this.this$0, (OplusClearAllButton) view);
            ViewStatisticUtil.clearAllButtonClicked(this.this$0.context, String.valueOf(this.this$0.activeNotificationsInteractor.getAllNotificationsCountValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ClearAllController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C07491 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ ClearAllController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$2$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes3.dex */
                final class C07501 extends SuspendLambda implements Function5 {
                    int label;

                    @Override // kotlin.jvm.functions.Function5
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                        ((Boolean) obj).booleanValue();
                        ((Boolean) obj2).booleanValue();
                        ((Boolean) obj3).booleanValue();
                        return new C07501(5, (Continuation) obj5).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$2$1$1$2, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                final class C07512 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ ClearAllController this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C07512(ClearAllController clearAllController, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = clearAllController;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C07512(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C07512) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        ClearAllController.updatePlatformBlurDrawable$default(this.this$0);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07491(ClearAllController clearAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = clearAllController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07491(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07491) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowCombine = FlowKt.combine(((NotificationEffectRepository) this.this$0.notificationEffectRepository.get()).isStrokeLineEnable(), this.this$0.superPowerSaveRepository.getSuperPowerSaveMode(), ScrimControllerEx.Companion.isThirdThemeMode(), ((NotificationMaterialColorEx) this.this$0.notificationMaterialColorEx.get()).getBlurMode(), new C07501(5, null));
                        C07512 c07512 = new C07512(this.this$0, null);
                        this.label = 1;
                        if (FlowKt.collectLatest(flowCombine, c07512, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C07522 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ ClearAllController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$2$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C07531 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ ClearAllController this$0;

                    public /* synthetic */ C07531(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Boolean) obj).booleanValue();
                                this.this$0.updateClearAllBackgroundTint();
                                break;
                            default:
                                this.this$0.updateLayoutParams("separateMode", ((Boolean) obj).booleanValue());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07522(ClearAllController clearAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = clearAllController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07522(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07522) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlowIsMaterialColor = ((NotificationMaterialColorEx) this.this$0.notificationMaterialColorEx.get()).isMaterialColor();
                        ClearAllController clearAllController = this.this$0;
                        C07531 c07531 = new C07531(0);
                        c07531.this$0 = clearAllController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsMaterialColor.collect(c07531, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.notification.clearall.ClearAllController$bindViews$2$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ ClearAllController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(ClearAllController clearAllController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = clearAllController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow enableSeparateNotificationAndQS = this.this$0.separateNotificationAndQSState.getEnableSeparateNotificationAndQS();
                        ClearAllController clearAllController = this.this$0;
                        C07522.C07531 c07531 = new C07522.C07531(i2);
                        c07531.this$0 = clearAllController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (enableSeparateNotificationAndQS.collect(c07531, this) == coroutine_suspended) {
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
            public AnonymousClass1(ClearAllController clearAllController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = clearAllController;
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
                BuildersKt.launch$default(coroutineScope, null, null, new C07491(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new C07522(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = ClearAllController.this.new AnonymousClass2((Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ClearAllController.this, null);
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

    public static Unit $r8$lambda$VqtnCZFAaAnWrQWogdOOZMnxgEw(OplusClearAllButton oplusClearAllButton, ClearAllController clearAllController, AnimationType animationType, float f) {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "clearAllhide onAnimationEnd: " + animationType.name() + " " + f, null, 8);
        if (animationType == AnimationType.ALPHA || animationType == AnimationType.BOTH) {
            if (f == 1.0f) {
                oplusClearAllButton.setVisibility(8);
                clearAllController.setMLastVisibility(8);
            }
            clearAllController.playingAnimation = false;
        }
        return Unit.INSTANCE;
    }

    public ClearAllController(Context context, SysuiStatusBarStateController sysuiStatusBarStateController, PanelAnimationEx panelAnimationEx, OplusNotificationQsInteractor oplusNotificationQsInteractor, ViewBlurManager viewBlurManager, MaterialColorManager materialColorManager, ActiveNotificationsInteractor activeNotificationsInteractor, dagger.Lazy lazy, SuperPowerSaveRepository superPowerSaveRepository, dagger.Lazy lazy2, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState) {
        this.context = context;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.panelAnimationEx = panelAnimationEx;
        this.notificationQsInteractor = oplusNotificationQsInteractor;
        this.viewBlurManager = viewBlurManager;
        this.materialColorManager = materialColorManager;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.notificationEffectRepository = lazy;
        this.superPowerSaveRepository = superPowerSaveRepository;
        this.notificationMaterialColorEx = lazy2;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        ClearAllController$$ExternalSyntheticLambda0 clearAllController$$ExternalSyntheticLambda0 = new ClearAllController$$ExternalSyntheticLambda0();
        clearAllController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.materialColorChangeCallback$delegate = LazyKt__LazyJVMKt.lazy(clearAllController$$ExternalSyntheticLambda0);
        ClearAllController$elementShowStateChangeListener$1 clearAllController$elementShowStateChangeListener$1 = new ClearAllController$elementShowStateChangeListener$1();
        clearAllController$elementShowStateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.elementShowStateChangeListener = clearAllController$elementShowStateChangeListener$1;
    }

    public static final void access$executeOnClickAnimator(final ClearAllController clearAllController, final OplusClearAllButton oplusClearAllButton) {
        clearAllController.playingAnimation = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.getClass();
        ScreenOffAnimationGuardKt.enableScreenOffAnimationGuard(valueAnimatorOfFloat, clearAllController.context);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.17f, 0.0f, 0.83f, 1.0f));
        ClearAllController$executeOnClickAnimator$1 clearAllController$executeOnClickAnimator$1 = new ClearAllController$executeOnClickAnimator$1();
        clearAllController$executeOnClickAnimator$1.$view = oplusClearAllButton;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(clearAllController$executeOnClickAnimator$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.notification.clearall.ClearAllController$executeOnClickAnimator$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.this$0.setVisible(oplusClearAllButton, false, false);
                this.this$0.playingAnimation = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.setVisible(oplusClearAllButton, false, false);
                this.this$0.playingAnimation = false;
            }
        });
        valueAnimatorOfFloat.setDuration(417L);
        valueAnimatorOfFloat.start();
    }

    public static /* synthetic */ void getBgHandler$annotations() {
    }

    private final int getClearAllMaskOverlayColor() {
        if (ScrimUtil.isMiddleOrHighAnimLevel(this.context, false)) {
            return 0;
        }
        return this.context.getColor(R.color.overlay_blur_color);
    }

    private final ClearAllController$materialColorChangeCallback$2$1 getMaterialColorChangeCallback() {
        return (ClearAllController$materialColorChangeCallback$2$1) this.materialColorChangeCallback$delegate.getValue();
    }

    private final int getScreenState() {
        if (Intrinsics.areEqual(this.qsFullyExpanded, Boolean.TRUE) && !this.splitShadeEnabled) {
            return 1;
        }
        if (this.showingCustomizer) {
            return 4;
        }
        Integer num = this.statusBarState;
        if (num != null && num.intValue() == 2) {
            return 2;
        }
        Integer num2 = this.statusBarState;
        return ((num2 != null && num2.intValue() == 1) || KeyguardUtils.Companion.isSystemFbeMode(this.context)) ? 0 : 3;
    }

    private final void setLastScreenState(Integer num) {
        if (Intrinsics.areEqual(this.lastScreenState, num)) {
            return;
        }
        this.lastScreenState = num;
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "lastScreenState: " + num, null, 8);
    }

    private final void setMLastVisibility(int i) {
        if (this.mLastVisibility == i) {
            return;
        }
        this.mLastVisibility = i;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.mLastVisibility, "mLastVisibility changed: ", "ClearAllController-->", "SystemUi--Notification");
        }
    }

    private final void setTargetAlpha(float f) {
        if (this.targetAlpha == f) {
            return;
        }
        this.targetAlpha = f;
        if (f == 0.0f || f == 1.0f) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, Protection$$ExternalSyntheticOutline0.m(f, "targetAlpha: "), null, 8);
        }
    }

    public static void updatePlatformBlurDrawable$default(ClearAllController clearAllController) throws Resources.NotFoundException {
        Drawable background;
        OplusClearAllButton oplusClearAllButton;
        Drawable drawable = clearAllController.context.getDrawable(R.drawable.oplus_clear_all_bg);
        clearAllController.updateClearAllBackgroundTint();
        OplusClearAllButton oplusClearAllButton2 = clearAllController.clearAll;
        if (oplusClearAllButton2 != null) {
            oplusClearAllButton2.setClipToOutline(true);
        }
        if (!SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            ScrimControllerEx.Companion.getClass();
            if (!ScrimControllerEx.isThirdTheme) {
                if (ScrimUtil.isBAnimLevel(false)) {
                    int currentButtonMaterialColor = clearAllController.materialColorManager.getCurrentButtonMaterialColor();
                    if (currentButtonMaterialColor != 0) {
                        if (drawable != null) {
                            drawable.setTint(currentButtonMaterialColor);
                        }
                    } else if (drawable != null) {
                        drawable.setTintList(null);
                    }
                    OplusClearAllButton oplusClearAllButton3 = clearAllController.clearAll;
                    if (oplusClearAllButton3 != null) {
                        oplusClearAllButton3.setBackground(drawable);
                        return;
                    }
                    return;
                }
                OplusClearAllButton oplusClearAllButton4 = clearAllController.clearAll;
                if (oplusClearAllButton4 == null) {
                    return;
                }
                ViewBlurProxy viewBlurProxyRequireBlurProxyForView = clearAllController.viewBlurManager.requireBlurProxyForView(oplusClearAllButton4, ViewBlurManager.CardType.CLEAR_ALL);
                viewBlurProxyRequireBlurProxyForView.setBlurType(ScrimUtil.isBPAnimLevel(false) ? ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE : GaussBlurUtils.isGaussBlurDisabled() ? ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE : ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE);
                if (Intrinsics.areEqual(viewBlurProxyRequireBlurProxyForView.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE) && (oplusClearAllButton = clearAllController.clearAll) != null) {
                    oplusClearAllButton.setClipToOutline(false);
                }
                int dimensionPixelSize = clearAllController.context.getResources().getDimensionPixelSize(R.dimen.notification_panel_clear_all_icon_height);
                BlurConfig blurConfig = viewBlurProxyRequireBlurProxyForView.getBlurConfig();
                blurConfig.setCornerRadius(dimensionPixelSize >> 1);
                blurConfig.setRadiusWeight(null);
                blurConfig.setGradientStrokeCornerParam(SmoothRoundEx.INSTANCE.createDecoratorCornerParams(blurConfig.getCornerRadius()));
                viewBlurProxyRequireBlurProxyForView.applyBlurConfig();
                int clearAllMaskOverlayColor = clearAllController.getClearAllMaskOverlayColor();
                Drawable background2 = oplusClearAllButton4.getBackground();
                MaskBlurDrawable maskBlurDrawable = background2 instanceof MaskBlurDrawable ? (MaskBlurDrawable) background2 : null;
                if (maskBlurDrawable == null) {
                    oplusClearAllButton4.setBackground(new MaskBlurDrawable(viewBlurProxyRequireBlurProxyForView, drawable, clearAllMaskOverlayColor));
                    return;
                }
                maskBlurDrawable.setDefaultDrawable(drawable);
                maskBlurDrawable.setViewBlurProxy(viewBlurProxyRequireBlurProxyForView);
                maskBlurDrawable.setMaskColor(clearAllMaskOverlayColor);
                return;
            }
        }
        if (drawable != null) {
            drawable.setTintList(null);
        }
        OplusClearAllButton oplusClearAllButton5 = clearAllController.clearAll;
        if (oplusClearAllButton5 != null) {
            oplusClearAllButton5.setBackground(drawable);
        }
        OplusClearAllButton oplusClearAllButton6 = clearAllController.clearAll;
        if (oplusClearAllButton6 == null || (background = oplusClearAllButton6.getBackground()) == null) {
            return;
        }
        background.invalidateSelf();
    }

    public final DisposableHandle bindViews(ViewGroup viewGroup, NotificationStackScrollLayout notificationStackScrollLayout) {
        this.panelView = viewGroup;
        View viewFindViewById = viewGroup.findViewById(R.id.clear_all);
        OplusClearAllButton oplusClearAllButton = viewFindViewById instanceof OplusClearAllButton ? (OplusClearAllButton) viewFindViewById : null;
        this.clearAll = oplusClearAllButton;
        this.stackScroller = notificationStackScrollLayout;
        if (oplusClearAllButton != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusClearAllButton.setOnClickListener(anonymousClass1);
        }
        ((StatusBarStateControllerImpl) this.statusBarStateController).addCallback(this, 3);
        this.mCurrentOrientation = this.context.getResources().getConfiguration().orientation;
        updateResource(notificationStackScrollLayout.getResources());
        getConfigurationController().addCallback(this);
        if (this.panelAnimationEx.getUseLayeredAnimation()) {
            this.panelAnimationEx.getElementShowState().addCallback(this.elementShowStateChangeListener);
        }
        if (ScrimUtil.isBAnimLevel(false)) {
            this.materialColorManager.removeMaterialColorCallback(getMaterialColorChangeCallback());
            this.materialColorManager.addMaterialColorCallback(getMaterialColorChangeCallback());
        }
        DisposableHandle disposableHandle = this.disposableHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
        }
        DisposableHandle disposableHandleRepeatWhenAttached$default = RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass2(null), 3);
        this.disposableHandle = disposableHandleRepeatWhenAttached$default;
        return disposableHandleRepeatWhenAttached$default == null ? new DisposableHandles() : disposableHandleRepeatWhenAttached$default;
    }

    public final Handler getBgHandler() {
        Handler handler = this.bgHandler;
        if (handler != null) {
            return handler;
        }
        return null;
    }

    public final ConfigurationController getConfigurationController() {
        ConfigurationController configurationController = this.configurationController;
        if (configurationController != null) {
            return configurationController;
        }
        return null;
    }

    public final HeadsUpManager getHeadsUpManagerPhone() {
        HeadsUpManager headsUpManager = this.headsUpManagerPhone;
        if (headsUpManager != null) {
            return headsUpManager;
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        OplusClearAllButton oplusClearAllButton;
        int i = configuration.orientation;
        if (i != this.mCurrentOrientation) {
            this.mCurrentOrientation = i;
            boolean zShouldUseSplitNotificationShade = LargeScreenUtils.shouldUseSplitNotificationShade(this.context.getResources());
            int i2 = configuration.orientation;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                KeyguardService$$ExternalSyntheticOutline0.m(i2, "updateOrientation orientation: ", "ClearAllController-->", "SystemUi--Notification");
            }
            this.portrait = i2 == 1;
            updateLayoutParams("updateOrientation", SeparateModeHelper.INSTANCE.getSeparateMode());
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet() && !this.portrait && zShouldUseSplitNotificationShade && (oplusClearAllButton = this.showingView) != null) {
                oplusClearAllButton.setAlpha(1.0f);
            }
        }
        updatePlatformBlurDrawable$default(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHeightUpdated(float r18, float r19, float r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.clearall.ClearAllController.onHeightUpdated(float, float, float, boolean, boolean):void");
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLayoutDirectionChanged(boolean z) {
        this.isLayoutRtl = z;
        updateClearAllPosition(this.splitShadeEnabled);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        this.statusBarState = Integer.valueOf(i);
        int screenState = getScreenState();
        if (screenState == 0) {
            this.playingAnimation = false;
        }
        Integer num = this.lastScreenState;
        if (num != null && screenState == num.intValue()) {
            return;
        }
        setLastScreenState(Integer.valueOf(screenState));
        updateVisibility(false);
    }

    public final void setBgHandler(Handler handler) {
        this.bgHandler = handler;
    }

    public final void setConfigurationController(ConfigurationController configurationController) {
        this.configurationController = configurationController;
    }

    public final void setHeadsUpManagerPhone(HeadsUpManager headsUpManager) {
        this.headsUpManagerPhone = headsUpManager;
    }

    public final void setQsCustomizerShowing(boolean z) {
        this.showingCustomizer = z;
        int screenState = getScreenState();
        Integer num = this.lastScreenState;
        if (num != null && screenState == num.intValue()) {
            return;
        }
        setLastScreenState(Integer.valueOf(screenState));
        updateVisibility(true);
    }

    public final void setShowDismiss(boolean z) {
        if (z != this.showDismiss) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setShowDismiss ", z), null, 8);
            this.showDismiss = z;
            updateVisibility(this.lastExpansion == 1.0f && !this.playingAnimation);
            if (this.showDismiss) {
                return;
            }
            this.playingAnimation = false;
        }
    }

    public final void setVisible(OplusClearAllButton oplusClearAllButton, boolean z, boolean z2) {
        if (oplusClearAllButton != null ? Intrinsics.areEqual(oplusClearAllButton.getTargetVisible(), Boolean.valueOf(z)) : false) {
            return;
        }
        float f = this.targetAlpha;
        Integer num = this.lastScreenState;
        boolean z3 = this.showDismiss;
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("setVisible  visible ", z, "  targetAlpha ", f, " mDialogShowing false lastScreenState ");
        sbM.append(num);
        sbM.append(" showDismiss ");
        sbM.append(z3);
        sbM.append(" animated ");
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(" ", sbM, z2), null, 8);
        if (oplusClearAllButton != null) {
            oplusClearAllButton.setTargetVisible(Boolean.valueOf(z));
        }
        if (!z2) {
            OplusClearAllButton oplusClearAllButton2 = this.clearAll;
            if (oplusClearAllButton2 != null) {
                ((NotificationPanelSeparateAnimationManagerImpl) this.clearAllAnimationManager).cancelViewAnimation(oplusClearAllButton2, "clearAllAnimation cancel");
            }
            if (oplusClearAllButton != null) {
                oplusClearAllButton.setAlpha(this.targetAlpha);
            }
            setMLastVisibility(z ? 0 : 8);
            if (oplusClearAllButton != null) {
                oplusClearAllButton.setVisibility(this.mLastVisibility);
                return;
            }
            return;
        }
        if (oplusClearAllButton == null) {
            return;
        }
        int i = 1;
        this.playingAnimation = true;
        if (!z) {
            boolean z4 = (oplusClearAllButton.getAlpha() == 0.0f || this.panelAnimationEx.shouldSnapHideAfterCollapse()) ? false : true;
            NotificationPanelSeparateAnimationManager notificationPanelSeparateAnimationManager = this.clearAllAnimationManager;
            ClearAllController$$ExternalSyntheticLambda1 clearAllController$$ExternalSyntheticLambda1 = new ClearAllController$$ExternalSyntheticLambda1(3);
            clearAllController$$ExternalSyntheticLambda1.f$0 = oplusClearAllButton;
            VarHandle.storeStoreFence();
            ClearAllController$$ExternalSyntheticLambda1 clearAllController$$ExternalSyntheticLambda12 = new ClearAllController$$ExternalSyntheticLambda1(4);
            clearAllController$$ExternalSyntheticLambda12.f$0 = oplusClearAllButton;
            VarHandle.storeStoreFence();
            ClearAllController$$ExternalSyntheticLambda1 clearAllController$$ExternalSyntheticLambda13 = new ClearAllController$$ExternalSyntheticLambda1(5);
            clearAllController$$ExternalSyntheticLambda13.f$0 = oplusClearAllButton;
            VarHandle.storeStoreFence();
            ClearAllController$$ExternalSyntheticLambda4 clearAllController$$ExternalSyntheticLambda4 = new ClearAllController$$ExternalSyntheticLambda4(i);
            clearAllController$$ExternalSyntheticLambda4.f$1 = oplusClearAllButton;
            clearAllController$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            ((NotificationPanelSeparateAnimationManagerImpl) notificationPanelSeparateAnimationManager).clearAllhide(oplusClearAllButton, z4, clearAllController$$ExternalSyntheticLambda1, clearAllController$$ExternalSyntheticLambda12, clearAllController$$ExternalSyntheticLambda13, clearAllController$$ExternalSyntheticLambda4);
            return;
        }
        setMLastVisibility(0);
        oplusClearAllButton.setVisibility(0);
        NotificationPanelSeparateAnimationManager notificationPanelSeparateAnimationManager2 = this.clearAllAnimationManager;
        ClearAllController$$ExternalSyntheticLambda1 clearAllController$$ExternalSyntheticLambda14 = new ClearAllController$$ExternalSyntheticLambda1(0);
        clearAllController$$ExternalSyntheticLambda14.f$0 = oplusClearAllButton;
        VarHandle.storeStoreFence();
        ClearAllController$$ExternalSyntheticLambda1 clearAllController$$ExternalSyntheticLambda15 = new ClearAllController$$ExternalSyntheticLambda1(1);
        clearAllController$$ExternalSyntheticLambda15.f$0 = oplusClearAllButton;
        VarHandle.storeStoreFence();
        ClearAllController$$ExternalSyntheticLambda1 clearAllController$$ExternalSyntheticLambda16 = new ClearAllController$$ExternalSyntheticLambda1(2);
        clearAllController$$ExternalSyntheticLambda16.f$0 = oplusClearAllButton;
        VarHandle.storeStoreFence();
        ClearAllController$$ExternalSyntheticLambda4 clearAllController$$ExternalSyntheticLambda42 = new ClearAllController$$ExternalSyntheticLambda4(i);
        clearAllController$$ExternalSyntheticLambda42.f$0 = this;
        clearAllController$$ExternalSyntheticLambda42.f$1 = oplusClearAllButton;
        VarHandle.storeStoreFence();
        ((NotificationPanelSeparateAnimationManagerImpl) notificationPanelSeparateAnimationManager2).clearAllshow(oplusClearAllButton, true, clearAllController$$ExternalSyntheticLambda14, clearAllController$$ExternalSyntheticLambda15, clearAllController$$ExternalSyntheticLambda16, clearAllController$$ExternalSyntheticLambda42);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateClearAllBackgroundTint() throws android.content.res.Resources.NotFoundException {
        /*
            r3 = this;
            android.content.Context r0 = r3.context
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131235934(0x7f08145e, float:1.8088076E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver$Companion r1 = com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver.Companion
            com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver r1 = r1.getInstance()
            boolean r1 = r1.isSuperPowerSaveState
            if (r1 != 0) goto L51
            com.android.systemui.statusbar.phone.ScrimControllerEx$Companion r1 = com.android.systemui.statusbar.phone.ScrimControllerEx.Companion
            r1.getClass()
            boolean r1 = com.android.systemui.statusbar.phone.ScrimControllerEx.isThirdTheme
            if (r1 == 0) goto L21
            goto L51
        L21:
            android.content.Context r1 = r3.context
            r2 = 0
            boolean r1 = com.oplusos.systemui.common.util.ScrimUtil.isLowGaussianLevel(r1, r2)
            if (r1 == 0) goto L34
            android.content.Context r1 = r3.context
            r2 = 2131102955(0x7f060ceb, float:1.7818363E38)
            int r1 = r1.getColor(r2)
            goto L5a
        L34:
            dagger.Lazy r1 = r3.notificationMaterialColorEx
            java.lang.Object r1 = r1.get()
            com.oplus.systemui.notification.row.material.NotificationMaterialColorEx r1 = (com.oplus.systemui.notification.row.material.NotificationMaterialColorEx) r1
            kotlinx.coroutines.flow.StateFlow r1 = r1.getCurrentMaterialColor()
            java.lang.Object r1 = r1.getValue()
            com.oplus.systemui.notification.row.material.MaterialColorMode r1 = (com.oplus.systemui.notification.row.material.MaterialColorMode) r1
            com.oplus.systemui.notification.row.material.NotificationColorPalette$Companion r2 = com.oplus.systemui.notification.row.material.NotificationColorPalette.Companion
            com.oplus.systemui.notification.row.material.NotificationColorPalette r1 = r2.from(r1)
            int r1 = r1.getPrimaryColor()
            goto L5a
        L51:
            android.content.Context r1 = r3.context
            r2 = 2131102903(0x7f060cb7, float:1.7818257E38)
            int r1 = r1.getColor(r2)
        L5a:
            r0.setTint(r1)
            com.oplus.systemui.notification.clearall.OplusClearAllButton r3 = r3.clearAll
            if (r3 == 0) goto L64
            r3.setImageDrawable(r0)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.clearall.ClearAllController.updateClearAllBackgroundTint():void");
    }

    public final void updateClearAllPosition(boolean z) {
        OplusClearAllButton oplusClearAllButton;
        int i = this.scrollLayoutWidth;
        if (i == 0) {
            return;
        }
        float f = i - (this.stackScrollerSidePadding * 2.0f);
        float f2 = 0.0f;
        if (z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MobileInputLogger$$ExternalSyntheticOutline0.m(this.horizontalMarginStackLayout, "ClearAllController-->", "SystemUi--Notification", KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(f, this.distanceToStackScroller, "clearAll land translation: 0.0, width: ", "  distanceToStackScroller: ", " horizontalMarginStackLayout: "));
            }
            boolean z2 = this.isLayoutRtl;
            int i2 = this.horizontalMarginStackLayout;
            f2 = z2 ? (0.0f - (f / 2.0f)) - i2 : (f / 2.0f) + i2;
        }
        OplusClearAllButton oplusClearAllButton2 = this.clearAll;
        if (Intrinsics.areEqual(f2, oplusClearAllButton2 != null ? Float.valueOf(oplusClearAllButton2.getTranslationX()) : null) || (oplusClearAllButton = this.clearAll) == null) {
            return;
        }
        oplusClearAllButton.setTranslationX(f2);
    }

    public final void updateLayoutParams(String str, boolean z) {
        boolean z2 = z && DeviceStateUtils.isLandInSmallScreen(this.context, this.portrait ^ true);
        if (this.isLandInSeparateMode == z2) {
            OplusClearAllButton oplusClearAllButton = this.clearAll;
            if (oplusClearAllButton != null) {
                ViewGroup.LayoutParams layoutParams = oplusClearAllButton.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = this.iconWidth;
                    layoutParams.height = this.iconHeight;
                } else {
                    layoutParams = null;
                }
                oplusClearAllButton.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.isLandInSeparateMode = z2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("updateLayoutParams, reason: ", str, ", isLandInSeparateMode: ", this.isLandInSeparateMode, "ClearAllController-->"));
        }
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.iconHeight;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.iconWidth;
        if (this.isLandInSeparateMode) {
            layoutParams2.topToTop = 0;
            layoutParams2.bottomToBottom = 0;
            layoutParams2.endToEnd = 0;
            layoutParams2.setMarginEnd(this.clearButtonMarginEnd);
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                KeyguardService$$ExternalSyntheticOutline0.m(((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, "clearAllButton isLandInSeparateMode lp.bottomMargin: ", "ClearAllController-->", "SystemUi--Notification");
            }
        } else {
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
            layoutParams2.bottomToBottom = 0;
            boolean zIsLandInSmallScreen = DeviceStateUtils.isLandInSmallScreen(this.context, !this.portrait);
            int navigationBarHeight = this.defaultMarginBottom;
            if (!zIsLandInSmallScreen) {
                navigationBarHeight += NavBarUtils.getNavigationBarHeight(this.context);
            }
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = navigationBarHeight;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("clearAllButton defaultMarginBottom= ", this.defaultMarginBottom, ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, " lp.bottomMargin: ", "ClearAllController-->"));
            }
        }
        OplusClearAllButton oplusClearAllButton2 = this.clearAll;
        if (oplusClearAllButton2 != null) {
            oplusClearAllButton2.setLayoutParams(layoutParams2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateQsExpansion(com.android.systemui.plugins.qs.QS r17, float r18) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.clearall.ClearAllController.updateQsExpansion(com.android.systemui.plugins.qs.QS, float):void");
    }

    @SuppressLint({"ResourceType"})
    public final void updateResource(Resources resources) {
        resources.getDimensionPixelSize(R.dimen.clean_all_btn_center_offset);
        this.qsNotificationPadding = resources.getDimensionPixelSize(R.dimen.qs_notification_padding);
        this.iconWidth = resources.getDimensionPixelSize(R.dimen.notification_panel_clear_all_icon_width);
        this.iconHeight = resources.getDimensionPixelSize(R.dimen.notification_panel_clear_all_icon_height);
        this.distanceToStackScroller = resources.getDimensionPixelSize(R.dimen.distance_between_clear_icon_and_stack_scroller);
        this.stackScrollerSidePadding = resources.getDimensionPixelSize(R.dimen.notification_side_paddings);
        this.horizontalMarginStackLayout = resources.getDimensionPixelSize(R.dimen.quick_setting_container_horizontal_margin);
        this.clearButtonMarginEnd = resources.getDimensionPixelSize(R.dimen.clear_all_icon_margin_end_land);
        this.defaultMarginBottom = this.context.getResources().getDimensionPixelSize(R.dimen.clear_all_icon_margin_bottom);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.mCurrentOrientation, "updateResource mCurrentOrientation: ", "ClearAllController-->", "SystemUi--Notification");
        }
        this.portrait = this.mCurrentOrientation == 1;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.clear_all_icon_padding);
        OplusClearAllButton oplusClearAllButton = this.clearAll;
        if (oplusClearAllButton != null) {
            oplusClearAllButton.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        }
        updateLayoutParams("updateResource", SeparateModeHelper.INSTANCE.getSeparateMode());
    }

    public final void updateVisibility(boolean z) {
        setLastScreenState(Integer.valueOf(getScreenState()));
        boolean z2 = this.showDismiss && (!this.panelAnimationEx.getUseLayeredAnimation() || this.panelAnimationEx.isElementShowing());
        Integer num = this.lastScreenState;
        if ((num != null && num.intValue() == 0) || ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 2))) {
            setVisible(false, z);
            return;
        }
        if (num != null && num.intValue() == 3) {
            setVisible(z2, z);
            return;
        }
        if (num != null && num.intValue() == 4) {
            setVisible(!this.showingCustomizer, z);
        } else if (num != null && num.intValue() == 5) {
            setVisible(true, z);
        }
    }

    public final void updateClearAllPosition(int i, boolean z) {
        if (this.splitShadeEnabled == z && this.scrollLayoutWidth == i) {
            return;
        }
        this.splitShadeEnabled = z;
        int screenState = getScreenState();
        Integer num = this.lastScreenState;
        if (num == null || screenState != num.intValue()) {
            setLastScreenState(Integer.valueOf(screenState));
            updateVisibility(false);
        }
        this.scrollLayoutWidth = i;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet() && !z) {
            updateClearAllPosition(false);
        } else {
            updateClearAllPosition(z);
        }
    }

    public final void updateLayoutParams(int i) {
        OplusClearAllButton oplusClearAllButton = this.clearAll;
        ViewGroup.LayoutParams layoutParams = oplusClearAllButton != null ? oplusClearAllButton.getLayoutParams() : null;
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            if (DeviceStateUtils.isLandInSmallScreen(this.context, !this.portrait) && SeparateModeHelper.INSTANCE.getSeparateMode()) {
                i = 0;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = i;
        }
        OplusClearAllButton oplusClearAllButton2 = this.clearAll;
        if (oplusClearAllButton2 != null) {
            oplusClearAllButton2.setLayoutParams(layoutParams2);
        }
    }

    public final void setVisible(boolean z, boolean z2) {
        OplusClearAllButton oplusClearAllButton;
        OplusClearAllButton oplusClearAllButton2 = this.clearAll;
        if (z) {
            setVisible(oplusClearAllButton2, true, z2);
            oplusClearAllButton = this.clearAll;
        } else {
            setVisible(oplusClearAllButton2, false, z2);
            oplusClearAllButton = null;
        }
        this.showingView = oplusClearAllButton;
    }
}
