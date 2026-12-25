package com.android.systemui.statusbar.pipeline.wifi.ui.binder;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.OplusWifiSignalEx;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewVisibilityHelper;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.HomeWifiViewModel;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.KeyguardWifiViewModel;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.LocationBasedWifiViewModel;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.QsWifiViewModel;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WifiViewBinder {
    public static final WifiViewBinder INSTANCE = new WifiViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ View $activityContainerView;
        final /* synthetic */ ImageView $activityInView;
        final /* synthetic */ ImageView $activityOutView;
        final /* synthetic */ MutableStateFlow $decorTint;
        final /* synthetic */ StatusBarIconView $dotView;
        final /* synthetic */ ViewGroup $groupView;
        final /* synthetic */ MutableStateFlow $iconTint;
        final /* synthetic */ ImageView $iconView;
        final /* synthetic */ Ref$BooleanRef $isCollecting;
        final /* synthetic */ OplusWifiSignalEx.OplusWifiViewBinding $oplusBind;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ LocationBasedWifiViewModel $viewModel;
        final /* synthetic */ MutableStateFlow $visibilityState;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C05601 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $activityContainerView;
            final /* synthetic */ ImageView $activityInView;
            final /* synthetic */ ImageView $activityOutView;
            final /* synthetic */ MutableStateFlow $decorTint;
            final /* synthetic */ StatusBarIconView $dotView;
            final /* synthetic */ ViewGroup $groupView;
            final /* synthetic */ MutableStateFlow $iconTint;
            final /* synthetic */ ImageView $iconView;
            final /* synthetic */ Ref$BooleanRef $isCollecting;
            final /* synthetic */ OplusWifiSignalEx.OplusWifiViewBinding $oplusBind;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ LocationBasedWifiViewModel $viewModel;
            final /* synthetic */ MutableStateFlow $visibilityState;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C05611 extends SuspendLambda implements Function2 {
                final /* synthetic */ StatusBarIconView $dotView;
                final /* synthetic */ ViewGroup $groupView;
                final /* synthetic */ MutableStateFlow $visibilityState;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C05621 implements FlowCollector {
                    public /* synthetic */ Object $dotView;
                    public /* synthetic */ ViewGroup $groupView;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C05621(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                        switch (this.$r8$classId) {
                            case 0:
                                ModernStatusBarViewVisibilityHelper.Companion.setVisibilityState(((Number) obj).intValue(), this.$groupView, (StatusBarIconView) this.$dotView);
                                break;
                            default:
                                WifiIcon wifiIcon = (WifiIcon) obj;
                                boolean z = wifiIcon instanceof WifiIcon.Visible;
                                boolean z2 = (this.$groupView.getVisibility() == 0) != z;
                                ViewGroup viewGroup = this.$groupView;
                                ImageView imageView = (ImageView) this.$dotView;
                                viewGroup.setVisibility(z ? 0 : 8);
                                if (z) {
                                    IconViewBinder.INSTANCE.bind(((WifiIcon.Visible) wifiIcon).getIcon(), imageView);
                                }
                                if (z2) {
                                    this.$groupView.requestLayout();
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05611(MutableStateFlow mutableStateFlow, ViewGroup viewGroup, StatusBarIconView statusBarIconView, Continuation continuation) {
                    super(2, continuation);
                    this.$visibilityState = mutableStateFlow;
                    this.$groupView = viewGroup;
                    this.$dotView = statusBarIconView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05611(this.$visibilityState, this.$groupView, this.$dotView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05611) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$visibilityState;
                        ViewGroup viewGroup = this.$groupView;
                        StatusBarIconView statusBarIconView = this.$dotView;
                        C05621 c05621 = new C05621(0);
                        c05621.$groupView = viewGroup;
                        c05621.$dotView = statusBarIconView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c05621, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $iconView;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ LocationBasedWifiViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(LocationBasedWifiViewModel locationBasedWifiViewModel, ViewGroup viewGroup, ImageView imageView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedWifiViewModel;
                    this.$view = viewGroup;
                    this.$iconView = imageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$view, this.$iconView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow wifiIcon = this.$viewModel.getWifiIcon();
                        ViewGroup viewGroup = this.$view;
                        ImageView imageView = this.$iconView;
                        C05611.C05621 c05621 = new C05611.C05621(i2);
                        c05621.$groupView = viewGroup;
                        c05621.$dotView = imageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (wifiIcon.collect(c05621, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $activityInView;
                final /* synthetic */ ImageView $activityOutView;
                final /* synthetic */ StatusBarIconView $dotView;
                final /* synthetic */ MutableStateFlow $iconTint;
                final /* synthetic */ ImageView $iconView;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes4.dex */
                public final class C05631 implements FlowCollector {
                    public /* synthetic */ ImageView $activityInView;
                    public /* synthetic */ ImageView $activityOutView;
                    public /* synthetic */ StatusBarIconView $dotView;
                    public /* synthetic */ ImageView $iconView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        int iIntValue = ((Number) obj).intValue();
                        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iIntValue);
                        this.$iconView.setImageTintList(colorStateListValueOf);
                        this.$activityInView.setImageTintList(colorStateListValueOf);
                        this.$activityOutView.setImageTintList(colorStateListValueOf);
                        this.$dotView.setDecorColor(iIntValue);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(MutableStateFlow mutableStateFlow, ImageView imageView, ImageView imageView2, ImageView imageView3, StatusBarIconView statusBarIconView, Continuation continuation) {
                    super(2, continuation);
                    this.$iconTint = mutableStateFlow;
                    this.$iconView = imageView;
                    this.$activityInView = imageView2;
                    this.$activityOutView = imageView3;
                    this.$dotView = statusBarIconView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$iconTint, this.$iconView, this.$activityInView, this.$activityOutView, this.$dotView, continuation);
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
                        MutableStateFlow mutableStateFlow = this.$iconTint;
                        ImageView imageView = this.$iconView;
                        ImageView imageView2 = this.$activityInView;
                        ImageView imageView3 = this.$activityOutView;
                        StatusBarIconView statusBarIconView = this.$dotView;
                        C05631 c05631 = new C05631();
                        c05631.$iconView = imageView;
                        c05631.$activityInView = imageView2;
                        c05631.$activityOutView = imageView3;
                        c05631.$dotView = statusBarIconView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c05631, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $decorTint;
                final /* synthetic */ StatusBarIconView $dotView;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$4$1, reason: invalid class name and collision with other inner class name */
                public final class C05641 implements FlowCollector {
                    public /* synthetic */ Object $dotView;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C05641(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((StatusBarIconView) this.$dotView).setDecorColor(((Number) obj).intValue());
                                break;
                            default:
                                ((View) this.$dotView).setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(MutableStateFlow mutableStateFlow, StatusBarIconView statusBarIconView, Continuation continuation) {
                    super(2, continuation);
                    this.$decorTint = mutableStateFlow;
                    this.$dotView = statusBarIconView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$decorTint, this.$dotView, continuation);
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
                        MutableStateFlow mutableStateFlow = this.$decorTint;
                        StatusBarIconView statusBarIconView = this.$dotView;
                        C05641 c05641 = new C05641(0);
                        c05641.$dotView = statusBarIconView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c05641, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$5, reason: invalid class name */
            /* loaded from: classes7.dex */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $activityInView;
                final /* synthetic */ LocationBasedWifiViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$5$1, reason: invalid class name and collision with other inner class name */
                public final class C05651 implements FlowCollector {
                    public /* synthetic */ ImageView $activityInView;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C05651(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                this.$activityInView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                break;
                            default:
                                this.$activityInView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(LocationBasedWifiViewModel locationBasedWifiViewModel, ImageView imageView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedWifiViewModel;
                    this.$activityInView = imageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$activityInView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.$viewModel.isActivityInViewVisible());
                        ImageView imageView = this.$activityInView;
                        C05651 c05651 = new C05651(0);
                        c05651.$activityInView = imageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowDistinctUntilChanged.collect(c05651, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$6, reason: invalid class name */
            /* loaded from: classes7.dex */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $activityOutView;
                final /* synthetic */ LocationBasedWifiViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(LocationBasedWifiViewModel locationBasedWifiViewModel, ImageView imageView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedWifiViewModel;
                    this.$activityOutView = imageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, this.$activityOutView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.$viewModel.isActivityOutViewVisible());
                        ImageView imageView = this.$activityOutView;
                        AnonymousClass5.C05651 c05651 = new AnonymousClass5.C05651(i2);
                        c05651.$activityInView = imageView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowDistinctUntilChanged.collect(c05651, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$1$1$7, reason: invalid class name */
            /* loaded from: classes7.dex */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $activityContainerView;
                final /* synthetic */ LocationBasedWifiViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(LocationBasedWifiViewModel locationBasedWifiViewModel, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedWifiViewModel;
                    this.$activityContainerView = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.$viewModel, this.$activityContainerView, continuation);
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
                        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.$viewModel.isActivityContainerVisible());
                        View view = this.$activityContainerView;
                        AnonymousClass4.C05641 c05641 = new AnonymousClass4.C05641(i2);
                        c05641.$dotView = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowDistinctUntilChanged.collect(c05641, this) == coroutine_suspended) {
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
            public C05601(Ref$BooleanRef ref$BooleanRef, OplusWifiSignalEx.OplusWifiViewBinding oplusWifiViewBinding, MutableStateFlow mutableStateFlow, ViewGroup viewGroup, StatusBarIconView statusBarIconView, LocationBasedWifiViewModel locationBasedWifiViewModel, ViewGroup viewGroup2, ImageView imageView, MutableStateFlow mutableStateFlow2, ImageView imageView2, ImageView imageView3, MutableStateFlow mutableStateFlow3, View view, Continuation continuation) {
                super(2, continuation);
                this.$isCollecting = ref$BooleanRef;
                this.$oplusBind = oplusWifiViewBinding;
                this.$visibilityState = mutableStateFlow;
                this.$groupView = viewGroup;
                this.$dotView = statusBarIconView;
                this.$viewModel = locationBasedWifiViewModel;
                this.$view = viewGroup2;
                this.$iconView = imageView;
                this.$iconTint = mutableStateFlow2;
                this.$activityInView = imageView2;
                this.$activityOutView = imageView3;
                this.$decorTint = mutableStateFlow3;
                this.$activityContainerView = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05601 c05601 = new C05601(this.$isCollecting, this.$oplusBind, this.$visibilityState, this.$groupView, this.$dotView, this.$viewModel, this.$view, this.$iconView, this.$iconTint, this.$activityInView, this.$activityOutView, this.$decorTint, this.$activityContainerView, continuation);
                c05601.L$0 = obj;
                return c05601;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05601) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.$isCollecting.element = true;
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05611(this.$visibilityState, this.$groupView, this.$dotView, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$view, this.$iconView, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$iconTint, this.$iconView, this.$activityInView, this.$activityOutView, this.$dotView, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$decorTint, this.$dotView, null), 7);
                        if (!this.$oplusBind.oplusBinder()) {
                            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$activityInView, null), 7);
                            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$viewModel, this.$activityOutView, null), 7);
                            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, this.$activityContainerView, null), 7);
                        }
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
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$BooleanRef ref$BooleanRef, OplusWifiSignalEx.OplusWifiViewBinding oplusWifiViewBinding, MutableStateFlow mutableStateFlow, ViewGroup viewGroup, StatusBarIconView statusBarIconView, LocationBasedWifiViewModel locationBasedWifiViewModel, ViewGroup viewGroup2, ImageView imageView, MutableStateFlow mutableStateFlow2, ImageView imageView2, ImageView imageView3, MutableStateFlow mutableStateFlow3, View view, Continuation continuation) {
            super(3, continuation);
            this.$isCollecting = ref$BooleanRef;
            this.$oplusBind = oplusWifiViewBinding;
            this.$visibilityState = mutableStateFlow;
            this.$groupView = viewGroup;
            this.$dotView = statusBarIconView;
            this.$viewModel = locationBasedWifiViewModel;
            this.$view = viewGroup2;
            this.$iconView = imageView;
            this.$iconTint = mutableStateFlow2;
            this.$activityInView = imageView2;
            this.$activityOutView = imageView3;
            this.$decorTint = mutableStateFlow3;
            this.$activityContainerView = view;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isCollecting, this.$oplusBind, this.$visibilityState, this.$groupView, this.$dotView, this.$viewModel, this.$view, this.$iconView, this.$iconTint, this.$activityInView, this.$activityOutView, this.$decorTint, this.$activityContainerView, (Continuation) obj3);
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
                C05601 c05601 = new C05601(this.$isCollecting, this.$oplusBind, this.$visibilityState, this.$groupView, this.$dotView, this.$viewModel, this.$view, this.$iconView, this.$iconTint, this.$activityInView, this.$activityOutView, this.$decorTint, this.$activityContainerView, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05601, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder$bind$2, reason: invalid class name */
    public final class AnonymousClass2 implements ModernStatusBarViewBinding {
        public /* synthetic */ MutableStateFlow $decorTint;
        public /* synthetic */ MutableStateFlow $iconTint;
        public /* synthetic */ Ref$BooleanRef $isCollecting;
        public /* synthetic */ OplusWifiSignalEx.OplusWifiViewBinding $oplusBind;
        public /* synthetic */ LocationBasedWifiViewModel $viewModel;
        public /* synthetic */ MutableStateFlow $visibilityState;

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public boolean getShouldIconBeVisible() {
            return this.$viewModel.getWifiIcon().getValue() instanceof WifiIcon.Visible;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final boolean isCollecting() {
            return this.$isCollecting.element || this.$oplusBind.isCollecting();
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onDecorTintChanged(int i) {
            this.$decorTint.setValue(Integer.valueOf(i));
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onIconTintChanged(int i, int i2) {
            this.$iconTint.setValue(Integer.valueOf(i));
            LocationBasedWifiViewModel locationBasedWifiViewModel = this.$viewModel;
            if (locationBasedWifiViewModel instanceof HomeWifiViewModel) {
                WifiViewBinderKt.setLastHomeTint(i);
            }
            if (locationBasedWifiViewModel instanceof QsWifiViewModel) {
                WifiViewBinderKt.setLastQSTint(i);
            }
            if (locationBasedWifiViewModel instanceof KeyguardWifiViewModel) {
                WifiViewBinderKt.setLastKeyTint(i);
            }
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onVisibilityStateChanged(int i) {
            this.$visibilityState.setValue(Integer.valueOf(i));
        }
    }

    public static final ModernStatusBarViewBinding bind(ViewGroup viewGroup, LocationBasedWifiViewModel locationBasedWifiViewModel) throws Resources.NotFoundException {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.wifi_group);
        ImageView imageView = (ImageView) viewGroup.requireViewById(R.id.wifi_signal);
        StatusBarIconView statusBarIconView = (StatusBarIconView) viewGroup.requireViewById(R.id.status_bar_dot);
        ImageView imageView2 = (ImageView) viewGroup.requireViewById(R.id.wifi_in);
        ImageView imageView3 = (ImageView) viewGroup.requireViewById(R.id.wifi_out);
        View viewRequireViewById = viewGroup.requireViewById(R.id.inout_container);
        viewGroup.setVisibility(0);
        imageView.setVisibility(0);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(2);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(Integer.valueOf(locationBasedWifiViewModel.getDefaultColor()));
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(Integer.valueOf(locationBasedWifiViewModel.getDefaultColor()));
        if (locationBasedWifiViewModel instanceof HomeWifiViewModel) {
            MutableStateFlow2.setValue(Integer.valueOf(WifiViewBinderKt.getLastHomeTint()));
        }
        if (locationBasedWifiViewModel instanceof QsWifiViewModel) {
            MutableStateFlow2.setValue(Integer.valueOf(WifiViewBinderKt.getLastQSTint()));
        }
        if (locationBasedWifiViewModel instanceof KeyguardWifiViewModel) {
            MutableStateFlow2.setValue(Integer.valueOf(WifiViewBinderKt.getLastKeyTint()));
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        OplusWifiSignalEx.OplusWifiViewBinding oplusWifiViewBindingBindEx = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusWifiSignalEx().bindEx(viewGroup, MutableStateFlow2, locationBasedWifiViewModel);
        WifiIcon wifiIcon = (WifiIcon) locationBasedWifiViewModel.getWifiIcon().getValue();
        boolean z = wifiIcon instanceof WifiIcon.Visible;
        viewGroup.setVisibility(z ? 0 : 8);
        if (z) {
            IconViewBinder.INSTANCE.bind(((WifiIcon.Visible) wifiIcon).getIcon(), imageView);
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass1(ref$BooleanRef, oplusWifiViewBindingBindEx, MutableStateFlow, viewGroup2, statusBarIconView, locationBasedWifiViewModel, viewGroup, imageView, MutableStateFlow2, imageView2, imageView3, MutableStateFlow3, viewRequireViewById, null), 3);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$viewModel = locationBasedWifiViewModel;
        anonymousClass2.$visibilityState = MutableStateFlow;
        anonymousClass2.$iconTint = MutableStateFlow2;
        anonymousClass2.$decorTint = MutableStateFlow3;
        anonymousClass2.$isCollecting = ref$BooleanRef;
        anonymousClass2.$oplusBind = oplusWifiViewBindingBindEx;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }
}
