package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.OplusMobileSignalEx;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewVisibilityHelper;
import com.android.systemui.util.kotlin.FlowKt;
import com.oplus.systemui.statusbar.pipeline.OplusMobileSignalExImpl;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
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
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconBinder {
    public static final MobileIconBinder INSTANCE = new MobileIconBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ModernStatusBarViewBinding {
        public /* synthetic */ MutableStateFlow $decorTint;
        public /* synthetic */ MutableStateFlow $iconTint;
        public /* synthetic */ MutableStateFlow $iconTintFlow;
        public /* synthetic */ OplusMobileSignalEx.OplusMobileViewBinding $oplusBinding;
        public /* synthetic */ LocationBasedMobileViewModel $viewModel;
        public /* synthetic */ MutableStateFlow $visibilityState;

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public boolean getShouldIconBeVisible() {
            return this.$oplusBinding.isVisible();
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final boolean isCollecting() {
            return this.$oplusBinding.isCollecting();
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onDecorTintChanged(int i) {
            this.$decorTint.setValue(Integer.valueOf(i));
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onIconTintChanged(int i, int i2) {
            this.$iconTint.setValue(new MobileIconColors(i, i2));
            this.$iconTintFlow.setValue(Integer.valueOf(i));
            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
            if (locationBasedMobileViewModel.getLocation() == StatusBarLocation.HOME) {
                MobileIconBinderKt.setLastHomeTint(i);
            }
            if (locationBasedMobileViewModel.getLocation() == StatusBarLocation.QS) {
                MobileIconBinderKt.setLastQSTint(i);
            }
            if (locationBasedMobileViewModel.getLocation() == StatusBarLocation.KEYGUARD) {
                MobileIconBinderKt.setLastKeyTint(i);
            }
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onVisibilityStateChanged(int i) {
            this.$visibilityState.setValue(Integer.valueOf(i));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ View $activityContainer;
        final /* synthetic */ ImageView $activityIn;
        final /* synthetic */ ImageView $activityOut;
        final /* synthetic */ MutableStateFlow $decorTint;
        final /* synthetic */ StatusBarIconView $dotView;
        final /* synthetic */ ImageView $endSideRoamingView;
        final /* synthetic */ MutableStateFlow $iconTint;
        final /* synthetic */ ImageView $iconView;
        final /* synthetic */ Ref$BooleanRef $isCollecting;
        final /* synthetic */ MobileViewLogger $logger;
        final /* synthetic */ SignalDrawable $mobileDrawable;
        final /* synthetic */ ViewGroup $mobileGroupView;
        final /* synthetic */ FrameLayout $networkTypeContainer;
        final /* synthetic */ ImageView $networkTypeView;
        final /* synthetic */ Space $roamingSpace;
        final /* synthetic */ ImageView $roamingView;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ LocationBasedMobileViewModel $viewModel;
        final /* synthetic */ MutableStateFlow $visibilityState;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ LocationBasedMobileViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C05071 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                final class C05081 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class C05091 implements FlowCollector {
                        public /* synthetic */ ViewGroup $view;
                        public /* synthetic */ LocationBasedMobileViewModel $viewModel;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            VerboseMobileViewLogger verboseLogger = locationBasedMobileViewModel.getVerboseLogger();
                            if (verboseLogger != null) {
                                verboseLogger.logBinderReceivedVisibility(this.$view, locationBasedMobileViewModel.getSubscriptionId(), zBooleanValue);
                            }
                            this.$view.setVisibility(zBooleanValue ? 0 : 8);
                            this.$view.requestLayout();
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C05081(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$view = viewGroup;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C05081(this.$viewModel, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C05081) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow stateFlowIsVisible = this.$viewModel.isVisible();
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            ViewGroup viewGroup = this.$view;
                            C05091 c05091 = new C05091();
                            c05091.$viewModel = locationBasedMobileViewModel;
                            c05091.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (stateFlowIsVisible.collect(c05091, this) == coroutine_suspended) {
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
                public C05071(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedMobileViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C05071 c05071 = new C05071(this.$viewModel, this.$view, continuation);
                    c05071.L$0 = obj;
                    return c05071;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05071) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    BuildersKt.launch$default(coroutineScope, null, null, new C05081(this.$viewModel, this.$view, null), 3);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LifecycleOwner lifecycleOwner, LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = locationBasedMobileViewModel;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$$this$repeatWhenAttached, this.$viewModel, this.$view, continuation);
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
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C05071 c05071 = new C05071(this.$viewModel, this.$view, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05071, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        final class C05102 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ View $activityContainer;
            final /* synthetic */ ImageView $activityIn;
            final /* synthetic */ ImageView $activityOut;
            final /* synthetic */ MutableStateFlow $decorTint;
            final /* synthetic */ StatusBarIconView $dotView;
            final /* synthetic */ ImageView $endSideRoamingView;
            final /* synthetic */ MutableStateFlow $iconTint;
            final /* synthetic */ ImageView $iconView;
            final /* synthetic */ Ref$BooleanRef $isCollecting;
            final /* synthetic */ MobileViewLogger $logger;
            final /* synthetic */ SignalDrawable $mobileDrawable;
            final /* synthetic */ ViewGroup $mobileGroupView;
            final /* synthetic */ FrameLayout $networkTypeContainer;
            final /* synthetic */ ImageView $networkTypeView;
            final /* synthetic */ Space $roamingSpace;
            final /* synthetic */ ImageView $roamingView;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ LocationBasedMobileViewModel $viewModel;
            final /* synthetic */ MutableStateFlow $visibilityState;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $activityContainer;
                final /* synthetic */ ImageView $activityIn;
                final /* synthetic */ ImageView $activityOut;
                final /* synthetic */ MutableStateFlow $decorTint;
                final /* synthetic */ StatusBarIconView $dotView;
                final /* synthetic */ ImageView $endSideRoamingView;
                final /* synthetic */ MutableStateFlow $iconTint;
                final /* synthetic */ ImageView $iconView;
                final /* synthetic */ Ref$BooleanRef $isCollecting;
                final /* synthetic */ MobileViewLogger $logger;
                final /* synthetic */ SignalDrawable $mobileDrawable;
                final /* synthetic */ ViewGroup $mobileGroupView;
                final /* synthetic */ FrameLayout $networkTypeContainer;
                final /* synthetic */ ImageView $networkTypeView;
                final /* synthetic */ Space $roamingSpace;
                final /* synthetic */ ImageView $roamingView;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                final /* synthetic */ MutableStateFlow $visibilityState;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$1, reason: invalid class name and collision with other inner class name */
                final class C05111 extends SuspendLambda implements Function2 {
                    final /* synthetic */ StatusBarIconView $dotView;
                    final /* synthetic */ ViewGroup $mobileGroupView;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ MutableStateFlow $visibilityState;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class C05121 implements FlowCollector {
                        public /* synthetic */ Object $dotView;
                        public /* synthetic */ Object $mobileGroupView;
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ Object $view;

                        public /* synthetic */ C05121(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    ModernStatusBarViewVisibilityHelper.Companion.setVisibilityState(((Number) obj).intValue(), (ViewGroup) this.$mobileGroupView, (StatusBarIconView) this.$dotView);
                                    ((ViewGroup) this.$view).requestLayout();
                                    break;
                                default:
                                    Icon.Resource resource = (Icon.Resource) obj;
                                    MutableStateFlow mutableStateFlow = (MutableStateFlow) this.$view;
                                    ((FrameLayout) this.$mobileGroupView).setBackgroundResource(resource != null ? resource.getResId().intValue() : 0);
                                    if ((resource != null ? resource.getResId() : null) != null) {
                                        ((FrameLayout) this.$mobileGroupView).setBackgroundTintList(ColorStateList.valueOf(((MobileIconColors) mutableStateFlow.getValue()).getTint()));
                                        ((ImageView) this.$dotView).setImageTintList(ColorStateList.valueOf(((MobileIconColors) mutableStateFlow.getValue()).getContrast()));
                                    } else {
                                        ((ImageView) this.$dotView).setImageTintList(ColorStateList.valueOf(((MobileIconColors) mutableStateFlow.getValue()).getTint()));
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C05111(MutableStateFlow mutableStateFlow, ViewGroup viewGroup, StatusBarIconView statusBarIconView, ViewGroup viewGroup2, Continuation continuation) {
                        super(2, continuation);
                        this.$visibilityState = mutableStateFlow;
                        this.$mobileGroupView = viewGroup;
                        this.$dotView = statusBarIconView;
                        this.$view = viewGroup2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C05111(this.$visibilityState, this.$mobileGroupView, this.$dotView, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C05111) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            MutableStateFlow mutableStateFlow = this.$visibilityState;
                            ViewGroup viewGroup = this.$mobileGroupView;
                            StatusBarIconView statusBarIconView = this.$dotView;
                            ViewGroup viewGroup2 = this.$view;
                            C05121 c05121 = new C05121(0);
                            c05121.$mobileGroupView = viewGroup;
                            c05121.$dotView = statusBarIconView;
                            c05121.$view = viewGroup2;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (mutableStateFlow.collect(c05121, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$10, reason: invalid class name */
                final class AnonymousClass10 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $activityIn;
                    final /* synthetic */ ImageView $activityOut;
                    final /* synthetic */ StatusBarIconView $dotView;
                    final /* synthetic */ ImageView $endSideRoamingView;
                    final /* synthetic */ MutableStateFlow $iconTint;
                    final /* synthetic */ ImageView $iconView;
                    final /* synthetic */ FrameLayout $networkTypeContainer;
                    final /* synthetic */ ImageView $networkTypeView;
                    final /* synthetic */ ImageView $roamingView;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$10$1, reason: invalid class name and collision with other inner class name */
                    public final class C05131 implements FlowCollector {
                        public /* synthetic */ ImageView $activityIn;
                        public /* synthetic */ ImageView $activityOut;
                        public /* synthetic */ StatusBarIconView $dotView;
                        public /* synthetic */ ImageView $endSideRoamingView;
                        public /* synthetic */ ImageView $iconView;
                        public /* synthetic */ FrameLayout $networkTypeContainer;
                        public /* synthetic */ ImageView $networkTypeView;
                        public /* synthetic */ ImageView $roamingView;
                        public /* synthetic */ LocationBasedMobileViewModel $viewModel;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            MobileIconColors mobileIconColors = (MobileIconColors) obj;
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(mobileIconColors.getTint());
                            ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(mobileIconColors.getContrast());
                            this.$iconView.setImageTintList(colorStateListValueOf);
                            if (this.$viewModel.getNetworkTypeBackground().getValue() != null) {
                                this.$networkTypeContainer.setBackgroundTintList(colorStateListValueOf);
                                this.$networkTypeView.setImageTintList(colorStateListValueOf2);
                            } else {
                                this.$networkTypeView.setImageTintList(colorStateListValueOf);
                            }
                            this.$roamingView.setImageTintList(colorStateListValueOf);
                            this.$endSideRoamingView.setImageTintList(colorStateListValueOf);
                            this.$activityIn.setImageTintList(colorStateListValueOf);
                            this.$activityOut.setImageTintList(colorStateListValueOf);
                            this.$dotView.setDecorColor(mobileIconColors.getTint());
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass10(MutableStateFlow mutableStateFlow, ImageView imageView, LocationBasedMobileViewModel locationBasedMobileViewModel, FrameLayout frameLayout, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, StatusBarIconView statusBarIconView, Continuation continuation) {
                        super(2, continuation);
                        this.$iconTint = mutableStateFlow;
                        this.$iconView = imageView;
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$networkTypeContainer = frameLayout;
                        this.$networkTypeView = imageView2;
                        this.$roamingView = imageView3;
                        this.$endSideRoamingView = imageView4;
                        this.$activityIn = imageView5;
                        this.$activityOut = imageView6;
                        this.$dotView = statusBarIconView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass10(this.$iconTint, this.$iconView, this.$viewModel, this.$networkTypeContainer, this.$networkTypeView, this.$roamingView, this.$endSideRoamingView, this.$activityIn, this.$activityOut, this.$dotView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            MutableStateFlow mutableStateFlow = this.$iconTint;
                            ImageView imageView = this.$iconView;
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            FrameLayout frameLayout = this.$networkTypeContainer;
                            ImageView imageView2 = this.$networkTypeView;
                            ImageView imageView3 = this.$roamingView;
                            ImageView imageView4 = this.$endSideRoamingView;
                            ImageView imageView5 = this.$activityIn;
                            ImageView imageView6 = this.$activityOut;
                            StatusBarIconView statusBarIconView = this.$dotView;
                            C05131 c05131 = new C05131();
                            c05131.$iconView = imageView;
                            c05131.$viewModel = locationBasedMobileViewModel;
                            c05131.$networkTypeContainer = frameLayout;
                            c05131.$networkTypeView = imageView2;
                            c05131.$roamingView = imageView3;
                            c05131.$endSideRoamingView = imageView4;
                            c05131.$activityIn = imageView5;
                            c05131.$activityOut = imageView6;
                            c05131.$dotView = statusBarIconView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (mutableStateFlow.collect(c05131, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$11, reason: invalid class name */
                final class AnonymousClass11 extends SuspendLambda implements Function2 {
                    final /* synthetic */ MutableStateFlow $decorTint;
                    final /* synthetic */ StatusBarIconView $dotView;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass11(MutableStateFlow mutableStateFlow, StatusBarIconView statusBarIconView, Continuation continuation) {
                        super(2, continuation);
                        this.$decorTint = mutableStateFlow;
                        this.$dotView = statusBarIconView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass11(this.$decorTint, this.$dotView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            MutableStateFlow mutableStateFlow = this.$decorTint;
                            StatusBarIconView statusBarIconView = this.$dotView;
                            AnonymousClass3.C05171 c05171 = new AnonymousClass3.C05171(i2);
                            c05171.$view = statusBarIconView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (mutableStateFlow.collect(c05171, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$2, reason: invalid class name and collision with other inner class name */
                final class C05142 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $iconView;
                    final /* synthetic */ SignalDrawable $mobileDrawable;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$2$1, reason: invalid class name and collision with other inner class name */
                    final class C05151 extends SuspendLambda implements Function3 {
                        /* synthetic */ Object L$0;
                        /* synthetic */ Object L$1;
                        int label;

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            C05151 c05151 = new C05151(3, (Continuation) obj3);
                            c05151.L$0 = (SignalIconModel) obj;
                            c05151.L$1 = (SignalIconModel) obj2;
                            return c05151.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            SignalIconModel signalIconModel = (SignalIconModel) this.L$0;
                            SignalIconModel signalIconModel2 = (SignalIconModel) this.L$1;
                            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                            boolean z = true;
                            if (signalIconModel != null && ((signalIconModel.getClass() == signalIconModel2.getClass() || (!(signalIconModel instanceof SignalIconModel.Satellite) && !(signalIconModel2 instanceof SignalIconModel.Satellite))) && (!(signalIconModel instanceof SignalIconModel.CellularTypeIconModel) || !(signalIconModel2 instanceof SignalIconModel.CellularTypeIconModel) || ((SignalIconModel.CellularTypeIconModel) signalIconModel).getNumberOfLevels() == ((SignalIconModel.CellularTypeIconModel) signalIconModel2).getNumberOfLevels()))) {
                                z = false;
                            }
                            return new Pair(Boxing.boxBoolean(z), signalIconModel2);
                        }
                    }

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$2$2, reason: invalid class name and collision with other inner class name */
                    public final class C05162 implements FlowCollector {
                        public /* synthetic */ ImageView $iconView;
                        public /* synthetic */ Object $mobileDrawable;
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ ViewGroup $view;
                        public /* synthetic */ LocationBasedMobileViewModel $viewModel;

                        public /* synthetic */ C05162(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                            switch (this.$r8$classId) {
                                case 0:
                                    Pair pair = (Pair) obj;
                                    SignalDrawable signalDrawable = (SignalDrawable) this.$mobileDrawable;
                                    LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                                    boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                                    SignalIconModel signalIconModel = (SignalIconModel) pair.component2();
                                    if (signalIconModel instanceof SignalIconModel.CellularTypeIconModel) {
                                        SignalIconModel.CellularTypeIconModel cellularTypeIconModel = (SignalIconModel.CellularTypeIconModel) signalIconModel;
                                        int signalDrawableState = cellularTypeIconModel.toSignalDrawableState();
                                        VerboseMobileViewLogger verboseLogger = locationBasedMobileViewModel.getVerboseLogger();
                                        if (verboseLogger != null) {
                                            verboseLogger.logBinderReceivedSignalCellularTypeIcon(this.$view, locationBasedMobileViewModel.getSubscriptionId(), cellularTypeIconModel, signalDrawableState, zBooleanValue);
                                        }
                                        this.$iconView.setImageDrawable(signalDrawable);
                                        signalDrawable.setLevel(signalDrawableState);
                                        VerboseMobileViewLogger verboseLogger2 = locationBasedMobileViewModel.getVerboseLogger();
                                        if (verboseLogger2 != null) {
                                            verboseLogger2.logBinderSignalIconResult(this.$view, locationBasedMobileViewModel.getSubscriptionId(), signalDrawable.unpackLevel(signalDrawable.getLevel()));
                                        }
                                    } else if (signalIconModel instanceof SignalIconModel.Satellite) {
                                        VerboseMobileViewLogger verboseLogger3 = locationBasedMobileViewModel.getVerboseLogger();
                                        if (verboseLogger3 != null) {
                                            verboseLogger3.logBinderReceivedSignalSatelliteIcon(this.$view, locationBasedMobileViewModel.getSubscriptionId(), (SignalIconModel.Satellite) signalIconModel);
                                        }
                                        IconViewBinder.INSTANCE.bind(((SignalIconModel.Satellite) signalIconModel).getIcon(), this.$iconView);
                                    }
                                    if (zBooleanValue) {
                                        this.$iconView.requestLayout();
                                    }
                                    break;
                                default:
                                    Icon.Resource resource = (Icon.Resource) obj;
                                    LocationBasedMobileViewModel locationBasedMobileViewModel2 = this.$viewModel;
                                    VerboseMobileViewLogger verboseLogger4 = locationBasedMobileViewModel2.getVerboseLogger();
                                    if (verboseLogger4 != null) {
                                        verboseLogger4.logBinderReceivedNetworkTypeIcon(this.$view, locationBasedMobileViewModel2.getSubscriptionId(), resource);
                                    }
                                    if (resource != null) {
                                        IconViewBinder.INSTANCE.bind(resource, this.$iconView);
                                    }
                                    int visibility = ((FrameLayout) this.$mobileDrawable).getVisibility();
                                    ((FrameLayout) this.$mobileDrawable).setVisibility(resource != null ? 0 : 8);
                                    if (visibility != ((FrameLayout) this.$mobileDrawable).getVisibility()) {
                                        this.$view.requestLayout();
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C05142(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, ImageView imageView, SignalDrawable signalDrawable, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$view = viewGroup;
                        this.$iconView = imageView;
                        this.$mobileDrawable = signalDrawable;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C05142(this.$viewModel, this.$view, this.$iconView, this.$mobileDrawable, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C05142) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow flowPairwiseBy = FlowKt.pairwiseBy(this.$viewModel.getIcon(), (Object) null, new C05151(3, null));
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            ViewGroup viewGroup = this.$view;
                            ImageView imageView = this.$iconView;
                            SignalDrawable signalDrawable = this.$mobileDrawable;
                            C05162 c05162 = new C05162(0);
                            c05162.$viewModel = locationBasedMobileViewModel;
                            c05162.$view = viewGroup;
                            c05162.$iconView = imageView;
                            c05162.$mobileDrawable = signalDrawable;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowPairwiseBy.collect(c05162, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$3, reason: invalid class name */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$3$1, reason: invalid class name and collision with other inner class name */
                    public final class C05171 implements FlowCollector {
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ Object $view;

                        public /* synthetic */ C05171(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    MobileContentDescriptionViewBinder.INSTANCE.bind((MobileContentDescription) obj, (ViewGroup) this.$view);
                                    break;
                                case 1:
                                    ((StatusBarIconView) this.$view).setDecorColor(((Number) obj).intValue());
                                    break;
                                default:
                                    ((View) this.$view).setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$view = viewGroup;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass3(this.$viewModel, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow flowDistinctUntilChanged = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.$viewModel.getContentDescription());
                            ViewGroup viewGroup = this.$view;
                            C05171 c05171 = new C05171(0);
                            c05171.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowDistinctUntilChanged.collect(c05171, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$4, reason: invalid class name */
                final class AnonymousClass4 extends SuspendLambda implements Function2 {
                    final /* synthetic */ FrameLayout $networkTypeContainer;
                    final /* synthetic */ ImageView $networkTypeView;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, FrameLayout frameLayout, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$view = viewGroup;
                        this.$networkTypeContainer = frameLayout;
                        this.$networkTypeView = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass4(this.$viewModel, this.$view, this.$networkTypeContainer, this.$networkTypeView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow flowDistinctUntilChanged = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.$viewModel.getNetworkTypeIcon());
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            ViewGroup viewGroup = this.$view;
                            FrameLayout frameLayout = this.$networkTypeContainer;
                            ImageView imageView = this.$networkTypeView;
                            C05142.C05162 c05162 = new C05142.C05162(i2);
                            c05162.$viewModel = locationBasedMobileViewModel;
                            c05162.$view = viewGroup;
                            c05162.$mobileDrawable = frameLayout;
                            c05162.$iconView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowDistinctUntilChanged.collect(c05162, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$5, reason: invalid class name */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    final /* synthetic */ MutableStateFlow $iconTint;
                    final /* synthetic */ FrameLayout $networkTypeContainer;
                    final /* synthetic */ ImageView $networkTypeView;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(LocationBasedMobileViewModel locationBasedMobileViewModel, FrameLayout frameLayout, MutableStateFlow mutableStateFlow, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$networkTypeContainer = frameLayout;
                        this.$iconTint = mutableStateFlow;
                        this.$networkTypeView = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.$viewModel, this.$networkTypeContainer, this.$iconTint, this.$networkTypeView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow networkTypeBackground = this.$viewModel.getNetworkTypeBackground();
                            FrameLayout frameLayout = this.$networkTypeContainer;
                            MutableStateFlow mutableStateFlow = this.$iconTint;
                            ImageView imageView = this.$networkTypeView;
                            C05111.C05121 c05121 = new C05111.C05121(i2);
                            c05121.$mobileGroupView = frameLayout;
                            c05121.$view = mutableStateFlow;
                            c05121.$dotView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (networkTypeBackground.collect(c05121, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$6, reason: invalid class name */
                final class AnonymousClass6 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $endSideRoamingView;
                    final /* synthetic */ Space $roamingSpace;
                    final /* synthetic */ ImageView $roamingView;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$6$1, reason: invalid class name and collision with other inner class name */
                    public final class C05181 implements FlowCollector {
                        public /* synthetic */ ImageView $endSideRoamingView;
                        public final /* synthetic */ int $r8$classId;

                        public /* synthetic */ C05181(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    this.$endSideRoamingView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                                case 1:
                                    this.$endSideRoamingView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                                default:
                                    this.$endSideRoamingView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(LocationBasedMobileViewModel locationBasedMobileViewModel, ImageView imageView, ImageView imageView2, Space space, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$endSideRoamingView = imageView;
                        this.$roamingView = imageView2;
                        this.$roamingSpace = space;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass6(this.$viewModel, this.$endSideRoamingView, this.$roamingView, this.$roamingSpace, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow flowDistinctUntilChanged = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.$viewModel.getRoaming());
                            ImageView imageView = this.$endSideRoamingView;
                            C05181 c05181 = new C05181(0);
                            c05181.$endSideRoamingView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowDistinctUntilChanged.collect(c05181, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$7, reason: invalid class name */
                final class AnonymousClass7 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $activityIn;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass7(LocationBasedMobileViewModel locationBasedMobileViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$activityIn = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass7(this.$viewModel, this.$activityIn, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow activityInVisible = this.$viewModel.getActivityInVisible();
                            ImageView imageView = this.$activityIn;
                            AnonymousClass6.C05181 c05181 = new AnonymousClass6.C05181(i2);
                            c05181.$endSideRoamingView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (activityInVisible.collect(c05181, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$8, reason: invalid class name */
                final class AnonymousClass8 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $activityOut;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass8(LocationBasedMobileViewModel locationBasedMobileViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$activityOut = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass8(this.$viewModel, this.$activityOut, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow activityOutVisible = this.$viewModel.getActivityOutVisible();
                            ImageView imageView = this.$activityOut;
                            AnonymousClass6.C05181 c05181 = new AnonymousClass6.C05181(2);
                            c05181.$endSideRoamingView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (activityOutVisible.collect(c05181, this) == coroutine_suspended) {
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
                /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2$2$1$9, reason: invalid class name */
                final class AnonymousClass9 extends SuspendLambda implements Function2 {
                    final /* synthetic */ View $activityContainer;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass9(LocationBasedMobileViewModel locationBasedMobileViewModel, View view, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$activityContainer = view;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass9(this.$viewModel, this.$activityContainer, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow activityContainerVisible = this.$viewModel.getActivityContainerVisible();
                            View view = this.$activityContainer;
                            AnonymousClass3.C05171 c05171 = new AnonymousClass3.C05171(2);
                            c05171.$view = view;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (activityContainerVisible.collect(c05171, this) == coroutine_suspended) {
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
                public AnonymousClass1(View view, ViewGroup viewGroup, ViewGroup viewGroup2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, Space space, SignalDrawable signalDrawable, StatusBarIconView statusBarIconView, MobileViewLogger mobileViewLogger, LocationBasedMobileViewModel locationBasedMobileViewModel, Continuation continuation, Ref$BooleanRef ref$BooleanRef, MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3) {
                    super(2, continuation);
                    this.$logger = mobileViewLogger;
                    this.$view = viewGroup;
                    this.$viewModel = locationBasedMobileViewModel;
                    this.$isCollecting = ref$BooleanRef;
                    this.$visibilityState = mutableStateFlow;
                    this.$mobileGroupView = viewGroup2;
                    this.$dotView = statusBarIconView;
                    this.$iconView = imageView;
                    this.$mobileDrawable = signalDrawable;
                    this.$networkTypeContainer = frameLayout;
                    this.$networkTypeView = imageView2;
                    this.$iconTint = mutableStateFlow2;
                    this.$endSideRoamingView = imageView3;
                    this.$roamingView = imageView4;
                    this.$roamingSpace = space;
                    this.$activityIn = imageView5;
                    this.$activityOut = imageView6;
                    this.$activityContainer = view;
                    this.$decorTint = mutableStateFlow3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    MobileViewLogger mobileViewLogger = this.$logger;
                    ViewGroup viewGroup = this.$view;
                    LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                    Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
                    MutableStateFlow mutableStateFlow = this.$visibilityState;
                    ViewGroup viewGroup2 = this.$mobileGroupView;
                    StatusBarIconView statusBarIconView = this.$dotView;
                    ImageView imageView = this.$iconView;
                    SignalDrawable signalDrawable = this.$mobileDrawable;
                    FrameLayout frameLayout = this.$networkTypeContainer;
                    ImageView imageView2 = this.$networkTypeView;
                    MutableStateFlow mutableStateFlow2 = this.$iconTint;
                    ImageView imageView3 = this.$endSideRoamingView;
                    ImageView imageView4 = this.$roamingView;
                    Space space = this.$roamingSpace;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activityContainer, viewGroup, viewGroup2, frameLayout, imageView, imageView2, imageView3, imageView4, this.$activityIn, this.$activityOut, space, signalDrawable, statusBarIconView, mobileViewLogger, locationBasedMobileViewModel, continuation, ref$BooleanRef, mutableStateFlow, mutableStateFlow2, this.$decorTint);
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
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.$logger.logCollectionStarted(this.$view, this.$viewModel);
                            this.$isCollecting.element = true;
                            BuildersKt.launch$default(coroutineScope, null, null, new C05111(this.$visibilityState, this.$mobileGroupView, this.$dotView, this.$view, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new C05142(this.$viewModel, this.$view, this.$iconView, this.$mobileDrawable, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$viewModel, this.$view, this.$networkTypeContainer, this.$networkTypeView, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.$networkTypeContainer, this.$iconTint, this.$networkTypeView, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$viewModel, this.$endSideRoamingView, this.$roamingView, this.$roamingSpace, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.$viewModel, this.$activityIn, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass8(this.$viewModel, this.$activityOut, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass9(this.$viewModel, this.$activityContainer, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass10(this.$iconTint, this.$iconView, this.$viewModel, this.$networkTypeContainer, this.$networkTypeView, this.$roamingView, this.$endSideRoamingView, this.$activityIn, this.$activityOut, this.$dotView, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass11(this.$decorTint, this.$dotView, null), 3);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.label = 1;
                            if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        throw new KotlinNothingValueException();
                    } catch (Throwable th) {
                        this.$isCollecting.element = false;
                        this.$logger.logCollectionStopped(this.$view, this.$viewModel);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05102(LifecycleOwner lifecycleOwner, MobileViewLogger mobileViewLogger, ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, Ref$BooleanRef ref$BooleanRef, MutableStateFlow mutableStateFlow, ViewGroup viewGroup2, StatusBarIconView statusBarIconView, ImageView imageView, SignalDrawable signalDrawable, FrameLayout frameLayout, ImageView imageView2, MutableStateFlow mutableStateFlow2, ImageView imageView3, ImageView imageView4, Space space, ImageView imageView5, ImageView imageView6, View view, MutableStateFlow mutableStateFlow3, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$logger = mobileViewLogger;
                this.$view = viewGroup;
                this.$viewModel = locationBasedMobileViewModel;
                this.$isCollecting = ref$BooleanRef;
                this.$visibilityState = mutableStateFlow;
                this.$mobileGroupView = viewGroup2;
                this.$dotView = statusBarIconView;
                this.$iconView = imageView;
                this.$mobileDrawable = signalDrawable;
                this.$networkTypeContainer = frameLayout;
                this.$networkTypeView = imageView2;
                this.$iconTint = mutableStateFlow2;
                this.$endSideRoamingView = imageView3;
                this.$roamingView = imageView4;
                this.$roamingSpace = space;
                this.$activityIn = imageView5;
                this.$activityOut = imageView6;
                this.$activityContainer = view;
                this.$decorTint = mutableStateFlow3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05102(this.$$this$repeatWhenAttached, this.$logger, this.$view, this.$viewModel, this.$isCollecting, this.$visibilityState, this.$mobileGroupView, this.$dotView, this.$iconView, this.$mobileDrawable, this.$networkTypeContainer, this.$networkTypeView, this.$iconTint, this.$endSideRoamingView, this.$roamingView, this.$roamingSpace, this.$activityIn, this.$activityOut, this.$activityContainer, this.$decorTint, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05102) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    MobileViewLogger mobileViewLogger = this.$logger;
                    ViewGroup viewGroup = this.$view;
                    LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                    Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
                    MutableStateFlow mutableStateFlow = this.$visibilityState;
                    ViewGroup viewGroup2 = this.$mobileGroupView;
                    StatusBarIconView statusBarIconView = this.$dotView;
                    ImageView imageView = this.$iconView;
                    SignalDrawable signalDrawable = this.$mobileDrawable;
                    FrameLayout frameLayout = this.$networkTypeContainer;
                    ImageView imageView2 = this.$networkTypeView;
                    MutableStateFlow mutableStateFlow2 = this.$iconTint;
                    ImageView imageView3 = this.$endSideRoamingView;
                    ImageView imageView4 = this.$roamingView;
                    Space space = this.$roamingSpace;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activityContainer, viewGroup, viewGroup2, frameLayout, imageView, imageView2, imageView3, imageView4, this.$activityIn, this.$activityOut, space, signalDrawable, statusBarIconView, mobileViewLogger, locationBasedMobileViewModel, null, ref$BooleanRef, mutableStateFlow, mutableStateFlow2, this.$decorTint);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, ViewGroup viewGroup, ViewGroup viewGroup2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, Space space, SignalDrawable signalDrawable, StatusBarIconView statusBarIconView, MobileViewLogger mobileViewLogger, LocationBasedMobileViewModel locationBasedMobileViewModel, Continuation continuation, Ref$BooleanRef ref$BooleanRef, MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3) {
            super(3, continuation);
            this.$viewModel = locationBasedMobileViewModel;
            this.$view = viewGroup;
            this.$logger = mobileViewLogger;
            this.$isCollecting = ref$BooleanRef;
            this.$visibilityState = mutableStateFlow;
            this.$mobileGroupView = viewGroup2;
            this.$dotView = statusBarIconView;
            this.$iconView = imageView;
            this.$mobileDrawable = signalDrawable;
            this.$networkTypeContainer = frameLayout;
            this.$networkTypeView = imageView2;
            this.$iconTint = mutableStateFlow2;
            this.$endSideRoamingView = imageView3;
            this.$roamingView = imageView4;
            this.$roamingSpace = space;
            this.$activityIn = imageView5;
            this.$activityOut = imageView6;
            this.$activityContainer = view;
            this.$decorTint = mutableStateFlow3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
            ViewGroup viewGroup = this.$view;
            MobileViewLogger mobileViewLogger = this.$logger;
            Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
            MutableStateFlow mutableStateFlow = this.$visibilityState;
            ViewGroup viewGroup2 = this.$mobileGroupView;
            StatusBarIconView statusBarIconView = this.$dotView;
            ImageView imageView = this.$iconView;
            SignalDrawable signalDrawable = this.$mobileDrawable;
            FrameLayout frameLayout = this.$networkTypeContainer;
            ImageView imageView2 = this.$networkTypeView;
            MutableStateFlow mutableStateFlow2 = this.$iconTint;
            ImageView imageView3 = this.$endSideRoamingView;
            ImageView imageView4 = this.$roamingView;
            Space space = this.$roamingSpace;
            ImageView imageView5 = this.$activityIn;
            ImageView imageView6 = this.$activityOut;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$activityContainer, viewGroup, viewGroup2, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, space, signalDrawable, statusBarIconView, mobileViewLogger, locationBasedMobileViewModel, (Continuation) obj3, ref$BooleanRef, mutableStateFlow, mutableStateFlow2, this.$decorTint);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass1(lifecycleOwner, this.$viewModel, this.$view, null), 3);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C05102(lifecycleOwner, this.$logger, this.$view, this.$viewModel, this.$isCollecting, this.$visibilityState, this.$mobileGroupView, this.$dotView, this.$iconView, this.$mobileDrawable, this.$networkTypeContainer, this.$networkTypeView, this.$iconTint, this.$endSideRoamingView, this.$roamingView, this.$roamingSpace, this.$activityIn, this.$activityOut, this.$activityContainer, this.$decorTint, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$3, reason: invalid class name */
    public final class AnonymousClass3 implements ModernStatusBarViewBinding {
        public /* synthetic */ MutableStateFlow $decorTint;
        public /* synthetic */ MutableStateFlow $iconTint;
        public /* synthetic */ Ref$BooleanRef $isCollecting;
        public /* synthetic */ LocationBasedMobileViewModel $viewModel;
        public /* synthetic */ MutableStateFlow $visibilityState;

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public boolean getShouldIconBeVisible() {
            return ((Boolean) this.$viewModel.isVisible().getValue()).booleanValue();
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final boolean isCollecting() {
            return this.$isCollecting.element;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onDecorTintChanged(int i) {
            this.$decorTint.setValue(Integer.valueOf(i));
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onIconTintChanged(int i, int i2) {
            this.$iconTint.setValue(new MobileIconColors(i, i2));
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onVisibilityStateChanged(int i) {
            this.$visibilityState.setValue(Integer.valueOf(i));
        }
    }

    public static final ModernStatusBarViewBinding bind(ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, int i, MobileViewLogger mobileViewLogger) {
        LocationBasedMobileViewModel locationBasedMobileViewModel2;
        OplusStatusBarDependencyInstance oplusStatusBarDependencyInstance = OplusStatusBarDependencyInstance.INSTANCE;
        OplusMobileSignalEx oplusMobileSignalEx = oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusMobileSignalEx();
        oplusMobileSignalEx.getClass();
        if (oplusMobileSignalEx instanceof OplusMobileSignalExImpl) {
            ((ImageView) viewGroup.requireViewById(R.id.mobile_signal)).setVisibility(0);
            int lastHomeTint = locationBasedMobileViewModel.getLocation() == StatusBarLocation.HOME ? MobileIconBinderKt.getLastHomeTint() : DarkIconDispatcher.DEFAULT_ICON_TINT;
            if (locationBasedMobileViewModel.getLocation() == StatusBarLocation.QS) {
                lastHomeTint = MobileIconBinderKt.getLastQSTint();
            }
            if (locationBasedMobileViewModel.getLocation() == StatusBarLocation.KEYGUARD) {
                lastHomeTint = MobileIconBinderKt.getLastKeyTint();
            }
            MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(i));
            MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(new MobileIconColors(lastHomeTint, -16777216));
            MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(Integer.valueOf(locationBasedMobileViewModel.getDefaultColor()));
            MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(Integer.valueOf(lastHomeTint));
            OplusMobileSignalEx.OplusMobileViewBinding oplusMobileViewBindingBindEx = oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().bindEx(locationBasedMobileViewModel, viewGroup, MutableStateFlow, MutableStateFlow4, mobileViewLogger);
            locationBasedMobileViewModel2 = locationBasedMobileViewModel;
            if (oplusMobileViewBindingBindEx.oplusBinder()) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$oplusBinding = oplusMobileViewBindingBindEx;
                anonymousClass1.$visibilityState = MutableStateFlow;
                anonymousClass1.$iconTint = MutableStateFlow2;
                anonymousClass1.$iconTintFlow = MutableStateFlow4;
                anonymousClass1.$viewModel = locationBasedMobileViewModel2;
                anonymousClass1.$decorTint = MutableStateFlow3;
                VarHandle.storeStoreFence();
                return anonymousClass1;
            }
        } else {
            locationBasedMobileViewModel2 = locationBasedMobileViewModel;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.mobile_group);
        View viewRequireViewById = viewGroup.requireViewById(R.id.inout_container);
        ImageView imageView = (ImageView) viewGroup.requireViewById(R.id.mobile_in);
        ImageView imageView2 = (ImageView) viewGroup.requireViewById(R.id.mobile_out);
        ImageView imageView3 = (ImageView) viewGroup.requireViewById(R.id.mobile_type);
        FrameLayout frameLayout = (FrameLayout) viewGroup.requireViewById(R.id.mobile_type_container);
        ImageView imageView4 = (ImageView) viewGroup.requireViewById(R.id.mobile_signal);
        SignalDrawable signalDrawable = new SignalDrawable(viewGroup.getContext());
        ImageView imageView5 = (ImageView) viewGroup.requireViewById(R.id.mobile_roaming);
        Space space = (Space) viewGroup.requireViewById(R.id.mobile_roaming_space);
        ImageView imageView6 = (ImageView) viewGroup.requireViewById(R.id.mobile_roaming_updated);
        StatusBarIconView statusBarIconView = (StatusBarIconView) viewGroup.requireViewById(R.id.status_bar_dot);
        viewGroup.setVisibility(((Boolean) locationBasedMobileViewModel2.isVisible().getValue()).booleanValue() ? 0 : 8);
        imageView4.setVisibility(0);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(Integer.valueOf(i));
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(new MobileIconColors(DarkIconDispatcher.DEFAULT_ICON_TINT, -16777216));
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(Integer.valueOf(locationBasedMobileViewModel2.getDefaultColor()));
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass2(viewRequireViewById, viewGroup, viewGroup2, frameLayout, imageView4, imageView3, imageView6, imageView5, imageView, imageView2, space, signalDrawable, statusBarIconView, mobileViewLogger, locationBasedMobileViewModel2, null, ref$BooleanRef, MutableStateFlow5, MutableStateFlow6, MutableStateFlow7), 3);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$viewModel = locationBasedMobileViewModel2;
        anonymousClass3.$visibilityState = MutableStateFlow5;
        anonymousClass3.$iconTint = MutableStateFlow6;
        anonymousClass3.$decorTint = MutableStateFlow7;
        anonymousClass3.$isCollecting = ref$BooleanRef;
        VarHandle.storeStoreFence();
        return anonymousClass3;
    }
}
