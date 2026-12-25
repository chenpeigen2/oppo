package com.android.systemui.keyguard.ui.binder;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.common.ui.binder.TextViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSettingsMenuViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.keyguard.util.WallpaperPickerIntentUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.VibratorHelper;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardSettingsViewBinder$bind$disposableHandle$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ActivityStarter $activityStarter;
    final /* synthetic */ KeyguardRootViewModel $rootViewModel;
    final /* synthetic */ KeyguardTouchHandlingViewModel.Factory $touchHandlingViewModelFactory;
    final /* synthetic */ VibratorHelper $vibratorHelper;
    final /* synthetic */ View $view;
    final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityStarter $activityStarter;
        final /* synthetic */ KeyguardRootViewModel $rootViewModel;
        final /* synthetic */ Lazy $touchHandlingViewModel$delegate;
        final /* synthetic */ VibratorHelper $vibratorHelper;
        final /* synthetic */ View $view;
        final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C02881 extends SuspendLambda implements Function2 {
            final /* synthetic */ VibratorHelper $vibratorHelper;
            final /* synthetic */ View $view;
            final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$1$3, reason: invalid class name */
            final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                public AnonymousClass3() {
                    super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$1$4, reason: invalid class name */
            public final class AnonymousClass4 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ View $view;
                public /* synthetic */ Object $viewModel;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$1$4$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes6.dex */
                public final class ViewOnClickListenerC02891 implements View.OnClickListener {
                    public /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.$viewModel.clickKeyguardSettingsPopupMenu();
                    }
                }

                public /* synthetic */ AnonymousClass4(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                    switch (this.$r8$classId) {
                        case 0:
                            Pair pair = (Pair) obj;
                            KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel = (KeyguardSettingsMenuViewModel) this.$viewModel;
                            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
                            KeyguardSettingsViewBinder keyguardSettingsViewBinder = KeyguardSettingsViewBinder.INSTANCE;
                            View view = this.$view;
                            keyguardSettingsViewBinder.getClass();
                            if (((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).isOplusLogic()) {
                                view.setAlpha(zBooleanValue ? 1.0f : 0.0f);
                                view.setVisibility(zBooleanValue ? 0 : 8);
                            } else {
                                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                                KeyguardSettingsViewBinder$animateVisibility$1 keyguardSettingsViewBinder$animateVisibility$1 = new KeyguardSettingsViewBinder$animateVisibility$1(0);
                                keyguardSettingsViewBinder$animateVisibility$1.$visible = zBooleanValue;
                                keyguardSettingsViewBinder$animateVisibility$1.$this_animateVisibility = view;
                                VarHandle.storeStoreFence();
                                ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.withStartAction(keyguardSettingsViewBinder$animateVisibility$1).alpha(zBooleanValue ? 1.0f : 0.0f);
                                KeyguardSettingsViewBinder$animateVisibility$1 keyguardSettingsViewBinder$animateVisibility$12 = new KeyguardSettingsViewBinder$animateVisibility$1(1);
                                keyguardSettingsViewBinder$animateVisibility$12.$visible = zBooleanValue;
                                keyguardSettingsViewBinder$animateVisibility$12.$this_animateVisibility = view;
                                VarHandle.storeStoreFence();
                                viewPropertyAnimatorAlpha.withEndAction(keyguardSettingsViewBinder$animateVisibility$12).start();
                            }
                            if (zBooleanValue) {
                                TextView textView = (TextView) this.$view.requireViewById(R.id.text);
                                this.$view.setOnTouchListener(new KeyguardSettingsButtonOnTouchListener(keyguardSettingsMenuViewModel));
                                if (zBooleanValue2) {
                                    ViewOnClickListenerC02891 viewOnClickListenerC02891 = new ViewOnClickListenerC02891();
                                    viewOnClickListenerC02891.$viewModel = keyguardSettingsMenuViewModel;
                                    VarHandle.storeStoreFence();
                                    textView.setOnClickListener(viewOnClickListenerC02891);
                                } else {
                                    textView.setOnClickListener(null);
                                }
                                IconViewBinder.INSTANCE.bind(keyguardSettingsMenuViewModel.getIcon(), (ImageView) this.$view.requireViewById(R.id.icon));
                                TextViewBinder.INSTANCE.bind(textView, keyguardSettingsMenuViewModel.getText());
                                textView.sendAccessibilityEvent(8);
                            }
                            break;
                        default:
                            Point point = (Point) obj;
                            if (this.$view.getVisibility() == 0) {
                                Rect rect = new Rect();
                                this.$view.getHitRect(rect);
                                if (!rect.contains(point.x, point.y)) {
                                    ((KeyguardTouchHandlingViewModel) ((Lazy) this.$viewModel).getValue()).onTouchedOutside();
                                }
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02881(KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, View view, VibratorHelper vibratorHelper, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardSettingsMenuViewModel;
                this.$view = view;
                this.$vibratorHelper = vibratorHelper;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02881(this.$viewModel, this.$view, this.$vibratorHelper, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02881) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowCombine = FlowKt.combine(FlowKt.distinctUntilChanged(this.$viewModel.isVisible()), this.$viewModel.getShouldAddClickListenerForA11y(), AnonymousClass3.INSTANCE);
                    View view = this.$view;
                    KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel = this.$viewModel;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(0);
                    anonymousClass4.$view = view;
                    anonymousClass4.$viewModel = keyguardSettingsMenuViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowCombine.collect(anonymousClass4, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ ActivityStarter $activityStarter;
            final /* synthetic */ View $view;
            final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$2$2, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes3.dex */
            public final class C02902 implements FlowCollector {
                public /* synthetic */ ActivityStarter $activityStarter;
                public /* synthetic */ View $view;
                public /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ((Boolean) obj).getClass();
                    KeyguardSettingsViewBinder keyguardSettingsViewBinder = KeyguardSettingsViewBinder.INSTANCE;
                    ActivityStarter activityStarter = this.$activityStarter;
                    View view = this.$view;
                    keyguardSettingsViewBinder.getClass();
                    activityStarter.postStartActivityDismissingKeyguard(WallpaperPickerIntentUtils.INSTANCE.getIntent(view.getContext(), WallpaperPickerIntentUtils.LAUNCH_SOURCE_KEYGUARD), 0, ActivityTransitionAnimator.Controller.Companion.fromView$default(ActivityTransitionAnimator.Controller.Companion, view, null, null, null, null, 62), view.getContext().getString(R.string.keyguard_unlock_to_customize_ls));
                    this.$viewModel.onSettingsShown();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, ActivityStarter activityStarter, View view, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardSettingsMenuViewModel;
                this.$activityStarter = activityStarter;
                this.$view = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$activityStarter, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow shouldOpenSettings = this.$viewModel.getShouldOpenSettings();
                    KeyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1 keyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1 = new KeyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1();
                    keyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = shouldOpenSettings;
                    VarHandle.storeStoreFence();
                    ActivityStarter activityStarter = this.$activityStarter;
                    View view = this.$view;
                    KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel = this.$viewModel;
                    C02902 c02902 = new C02902();
                    c02902.$activityStarter = activityStarter;
                    c02902.$view = view;
                    c02902.$viewModel = keyguardSettingsMenuViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (keyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1.collect(c02902, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardRootViewModel $rootViewModel;
            final /* synthetic */ Lazy $touchHandlingViewModel$delegate;
            final /* synthetic */ View $view;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(KeyguardRootViewModel keyguardRootViewModel, View view, Lazy lazy, Continuation continuation) {
                super(2, continuation);
                this.$rootViewModel = keyguardRootViewModel;
                this.$view = view;
                this.$touchHandlingViewModel$delegate = lazy;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$rootViewModel, this.$view, this.$touchHandlingViewModel$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Flow lastRootViewTapPosition;
                Flow flowFilterNotNull;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardRootViewModel keyguardRootViewModel = this.$rootViewModel;
                    if (keyguardRootViewModel != null && (lastRootViewTapPosition = keyguardRootViewModel.getLastRootViewTapPosition()) != null && (flowFilterNotNull = FlowKt.filterNotNull(lastRootViewTapPosition)) != null) {
                        View view = this.$view;
                        Lazy lazy = this.$touchHandlingViewModel$delegate;
                        C02881.AnonymousClass4 anonymousClass4 = new C02881.AnonymousClass4(i2);
                        anonymousClass4.$view = view;
                        anonymousClass4.$viewModel = lazy;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowFilterNotNull.collect(anonymousClass4, this) == coroutine_suspended) {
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
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $view;
            final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$4$1, reason: invalid class name and collision with other inner class name */
            public final class C02911 implements FlowCollector {
                public /* synthetic */ View $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ((TextView) this.$view.requireViewById(R.id.text)).setTextSize(0, ((Number) obj).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, View view, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardSettingsMenuViewModel;
                this.$view = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$viewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow textSize = this.$viewModel.getTextSize();
                    View view = this.$view;
                    C02911 c02911 = new C02911();
                    c02911.$view = view;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (textSize.collect(c02911, this) == coroutine_suspended) {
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
        public AnonymousClass1(ActivityStarter activityStarter, KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, View view, VibratorHelper vibratorHelper, KeyguardRootViewModel keyguardRootViewModel, Lazy lazy, Continuation continuation) {
            super(2, continuation);
            this.$activityStarter = activityStarter;
            this.$viewModel = keyguardSettingsMenuViewModel;
            this.$view = view;
            this.$vibratorHelper = vibratorHelper;
            this.$rootViewModel = keyguardRootViewModel;
            this.$touchHandlingViewModel$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activityStarter, this.$viewModel, this.$view, this.$vibratorHelper, this.$rootViewModel, this.$touchHandlingViewModel$delegate, continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSettingsViewBinder#viewModel.isVisible", null, null, new C02881(this.$viewModel, this.$view, this.$vibratorHelper, null), 6);
            ActivityStarter activityStarter = this.$activityStarter;
            if (activityStarter != null) {
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSettingsViewBinder#viewModel.shouldOpenSettings", null, null, new AnonymousClass2(this.$viewModel, activityStarter, this.$view, null), 6);
            }
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSettingsViewBinder#rootViewModel?.lastRootViewTapPosition", null, null, new AnonymousClass3(this.$rootViewModel, this.$view, this.$touchHandlingViewModel$delegate, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSettingsViewBinder#viewModel.textSize", null, null, new AnonymousClass4(this.$viewModel, this.$view, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardSettingsViewBinder$bind$disposableHandle$1(KeyguardTouchHandlingViewModel.Factory factory, ActivityStarter activityStarter, KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, View view, VibratorHelper vibratorHelper, KeyguardRootViewModel keyguardRootViewModel, Continuation continuation) {
        super(3, continuation);
        this.$touchHandlingViewModelFactory = factory;
        this.$activityStarter = activityStarter;
        this.$viewModel = keyguardSettingsMenuViewModel;
        this.$view = view;
        this.$vibratorHelper = vibratorHelper;
        this.$rootViewModel = keyguardRootViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardSettingsViewBinder$bind$disposableHandle$1 keyguardSettingsViewBinder$bind$disposableHandle$1 = new KeyguardSettingsViewBinder$bind$disposableHandle$1(this.$touchHandlingViewModelFactory, this.$activityStarter, this.$viewModel, this.$view, this.$vibratorHelper, this.$rootViewModel, (Continuation) obj3);
        keyguardSettingsViewBinder$bind$disposableHandle$1.L$0 = (LifecycleOwner) obj;
        return keyguardSettingsViewBinder$bind$disposableHandle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardTouchHandlingViewModel.Factory factory = this.$touchHandlingViewModelFactory;
            KeyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0 keyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0 = new KeyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0();
            keyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0.f$0 = factory;
            VarHandle.storeStoreFence();
            Lazy lazy = LazyKt__LazyJVMKt.lazy(keyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activityStarter, this.$viewModel, this.$view, this.$vibratorHelper, this.$rootViewModel, lazy, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
            this.L$1 = SpillingKt.nullOutSpilledVariable(lazy);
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
