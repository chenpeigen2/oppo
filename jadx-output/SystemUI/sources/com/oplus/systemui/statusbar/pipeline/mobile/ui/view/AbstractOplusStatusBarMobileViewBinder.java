package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.pipeline.OplusMobileSignalEx;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileContentDescriptionViewBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.oplus.systemui.statusbar.phone.signal.widget.OplusModernStatusBarMobileView;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModel;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconsViewModel;
import com.oplusos.systemui.common.util.LogUtil;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AbstractOplusStatusBarMobileViewBinder implements ICustStatusBarMobileViewBinder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AbstractOplusStatusBarMobileViewBinder";
    private final Context context;
    private final OplusMobileIconsViewModel oplusMobileIconsViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class Binding {
        private final ImageView dataActivity;
        private final ImageView iconView;
        private final ViewGroup mobileComboReal;
        private final ViewGroup mobileGroupView;
        private final OplusMobileIconViewModel oplusViewModel;
        private final Space roamingSpace;
        private final ViewGroup viewGroup;
        private final LocationBasedMobileViewModel viewModel;
        private final ImageView volteView;

        public Binding(AbstractOplusStatusBarMobileViewBinder abstractOplusStatusBarMobileViewBinder, ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, OplusMobileIconViewModel oplusMobileIconViewModel) {
            this.viewGroup = viewGroup;
            this.viewModel = locationBasedMobileViewModel;
            this.oplusViewModel = oplusMobileIconViewModel;
            this.mobileGroupView = (ViewGroup) viewGroup.requireViewById(R.id.mobile_group);
            this.mobileComboReal = (ViewGroup) viewGroup.requireViewById(R.id.mobile_combo_real);
            this.iconView = (ImageView) viewGroup.requireViewById(R.id.mobile_signal);
            this.dataActivity = (ImageView) viewGroup.findViewById(R.id.data_inout);
            this.volteView = (ImageView) viewGroup.requireViewById(R.id.mobile_volte);
            this.roamingSpace = (Space) viewGroup.findViewById(R.id.mobile_roaming_space);
        }

        public abstract void bindSubclassFlows(CoroutineScope coroutineScope);

        public final ImageView getDataActivity() {
            return this.dataActivity;
        }

        public final ImageView getIconView() {
            return this.iconView;
        }

        public final ViewGroup getMobileComboReal() {
            return this.mobileComboReal;
        }

        public final ViewGroup getMobileGroupView() {
            return this.mobileGroupView;
        }

        public final OplusMobileIconViewModel getOplusViewModel() {
            return this.oplusViewModel;
        }

        public final Space getRoamingSpace() {
            return this.roamingSpace;
        }

        public final ViewGroup getViewGroup() {
            return this.viewGroup;
        }

        public final LocationBasedMobileViewModel getViewModel() {
            return this.viewModel;
        }

        public final ImageView getVolteView() {
            return this.volteView;
        }

        public void initViews(int i) throws Resources.NotFoundException {
            updateSignalIcon((SignalIconModel) this.oplusViewModel.getIcon().getValue());
            updateDataActivity(((Number) this.oplusViewModel.getMobileActivityResId().getValue()).intValue());
            updateTint(i);
        }

        public final void updateDataActivity(int i) {
            if (i <= 0) {
                i = 0;
            }
            ImageView imageView = this.dataActivity;
            if (i <= 0) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                if (imageView != null) {
                    imageView.setImageResource(i);
                }
                ImageView imageView2 = this.dataActivity;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            }
        }

        public void updateSignalIcon(SignalIconModel signalIconModel) throws Resources.NotFoundException {
            if (!(signalIconModel instanceof SignalIconModel.CellularTypeIconModel.Cellular)) {
                if (signalIconModel instanceof SignalIconModel.Satellite) {
                    IconViewBinder.INSTANCE.bind(((SignalIconModel.Satellite) signalIconModel).getIcon(), this.iconView);
                }
            } else {
                int signalDrawableState = ((SignalIconModel.CellularTypeIconModel.Cellular) signalIconModel).toSignalDrawableState();
                if (signalDrawableState > 0) {
                    this.iconView.setImageResource(signalDrawableState);
                }
            }
        }

        public void updateTint(int i) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
            this.iconView.setImageTintList(colorStateListValueOf);
            ImageView imageView = this.dataActivity;
            if (imageView != null) {
                imageView.setImageTintList(colorStateListValueOf);
            }
            this.volteView.setImageTintList(colorStateListValueOf);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Binding $binding;
        final /* synthetic */ StateFlow $iconTint;
        final /* synthetic */ Ref$BooleanRef $isCollecting;
        final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ LocationBasedMobileViewModel $viewModel;
        final /* synthetic */ Flow $visibilityState;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$1, reason: invalid class name and collision with other inner class name */
        final class C09461 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
            final /* synthetic */ ViewGroup $view;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C09471 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                final /* synthetic */ ViewGroup $view;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$1$1$1, reason: invalid class name and collision with other inner class name */
                final class C09481 extends SuspendLambda implements Function2 {
                    final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                    final /* synthetic */ ViewGroup $view;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class C09491 implements FlowCollector {
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ ViewGroup $view;

                        public /* synthetic */ C09491(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                    LogUtil.i$default(LogUtil.TAG_STATUSBAR, AbstractOplusStatusBarMobileViewBinder.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isVisible:", zBooleanValue), null, 8);
                                    this.$view.setVisibility(zBooleanValue ? 0 : 8);
                                    this.$view.requestLayout();
                                    break;
                                default:
                                    MobileContentDescriptionViewBinder.INSTANCE.bind((MobileContentDescription) obj, this.$view);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C09481(OplusMobileIconViewModel oplusMobileIconViewModel, ViewGroup viewGroup, Continuation continuation) {
                        super(2, continuation);
                        this.$oplusViewModel = oplusMobileIconViewModel;
                        this.$view = viewGroup;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C09481(this.$oplusViewModel, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C09481) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow stateFlowIsVisible = this.$oplusViewModel.isVisible();
                            ViewGroup viewGroup = this.$view;
                            C09491 c09491 = new C09491(0);
                            c09491.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (stateFlowIsVisible.collect(c09491, this) == coroutine_suspended) {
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
                public C09471(OplusMobileIconViewModel oplusMobileIconViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$oplusViewModel = oplusMobileIconViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C09471 c09471 = new C09471(this.$oplusViewModel, this.$view, continuation);
                    c09471.L$0 = obj;
                    return c09471;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09471) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    BuildersKt.launch$default(coroutineScope, null, null, new C09481(this.$oplusViewModel, this.$view, null), 3);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C09461(LifecycleOwner lifecycleOwner, OplusMobileIconViewModel oplusMobileIconViewModel, ViewGroup viewGroup, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$oplusViewModel = oplusMobileIconViewModel;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C09461(this.$$this$repeatWhenAttached, this.$oplusViewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09461) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C09471 c09471 = new C09471(this.$oplusViewModel, this.$view, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09471, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ Binding $binding;
            final /* synthetic */ StateFlow $iconTint;
            final /* synthetic */ Ref$BooleanRef $isCollecting;
            final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ LocationBasedMobileViewModel $viewModel;
            final /* synthetic */ Flow $visibilityState;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$2$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes4.dex */
            final class C09501 extends SuspendLambda implements Function2 {
                final /* synthetic */ Binding $binding;
                final /* synthetic */ StateFlow $iconTint;
                final /* synthetic */ Ref$BooleanRef $isCollecting;
                final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                final /* synthetic */ Flow $visibilityState;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$2$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes8.dex */
                final class C09511 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Binding $binding;
                    final /* synthetic */ Flow $visibilityState;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* loaded from: classes4.dex */
                    public final class C09521 implements FlowCollector {
                        public /* synthetic */ Binding $binding;
                        public final /* synthetic */ int $r8$classId;

                        public /* synthetic */ C09521(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                            switch (this.$r8$classId) {
                                case 0:
                                    int iIntValue = ((Number) obj).intValue();
                                    Binding binding = this.$binding;
                                    if (iIntValue == 0) {
                                        binding.getMobileGroupView().setVisibility(0);
                                        binding.getMobileComboReal().setVisibility(0);
                                    } else {
                                        binding.getMobileGroupView().setVisibility(4);
                                        binding.getMobileComboReal().setVisibility(4);
                                    }
                                    break;
                                case 1:
                                    this.$binding.updateSignalIcon((SignalIconModel) obj);
                                    break;
                                case 2:
                                    this.$binding.updateDataActivity(((Number) obj).intValue());
                                    break;
                                default:
                                    this.$binding.updateTint(((Number) obj).intValue());
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C09511(Flow flow, Binding binding, Continuation continuation) {
                        super(2, continuation);
                        this.$visibilityState = flow;
                        this.$binding = binding;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C09511(this.$visibilityState, this.$binding, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C09511) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow flow = this.$visibilityState;
                            Binding binding = this.$binding;
                            C09521 c09521 = new C09521(0);
                            c09521.$binding = binding;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flow.collect(c09521, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$2$1$2, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes8.dex */
                final class C09532 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Binding $binding;
                    final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C09532(OplusMobileIconViewModel oplusMobileIconViewModel, Binding binding, Continuation continuation) {
                        super(2, continuation);
                        this.$oplusViewModel = oplusMobileIconViewModel;
                        this.$binding = binding;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C09532(this.$oplusViewModel, this.$binding, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C09532) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow icon = this.$oplusViewModel.getIcon();
                            Binding binding = this.$binding;
                            C09511.C09521 c09521 = new C09511.C09521(i2);
                            c09521.$binding = binding;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (icon.collect(c09521, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$2$1$3, reason: invalid class name */
                /* loaded from: classes8.dex */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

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
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.$viewModel.getContentDescription());
                            ViewGroup viewGroup = this.$view;
                            C09461.C09471.C09481.C09491 c09491 = new C09461.C09471.C09481.C09491(i2);
                            c09491.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowDistinctUntilChanged.collect(c09491, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$2$1$4, reason: invalid class name */
                /* loaded from: classes8.dex */
                final class AnonymousClass4 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Binding $binding;
                    final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(OplusMobileIconViewModel oplusMobileIconViewModel, Binding binding, Continuation continuation) {
                        super(2, continuation);
                        this.$oplusViewModel = oplusMobileIconViewModel;
                        this.$binding = binding;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass4(this.$oplusViewModel, this.$binding, continuation);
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
                            StateFlow mobileActivityResId = this.$oplusViewModel.getMobileActivityResId();
                            Binding binding = this.$binding;
                            C09511.C09521 c09521 = new C09511.C09521(2);
                            c09521.$binding = binding;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (mobileActivityResId.collect(c09521, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$1$2$1$5, reason: invalid class name */
                /* loaded from: classes8.dex */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    final /* synthetic */ Binding $binding;
                    final /* synthetic */ StateFlow $iconTint;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(StateFlow stateFlow, Binding binding, Continuation continuation) {
                        super(2, continuation);
                        this.$iconTint = stateFlow;
                        this.$binding = binding;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.$iconTint, this.$binding, continuation);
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
                            StateFlow stateFlow = this.$iconTint;
                            Binding binding = this.$binding;
                            C09511.C09521 c09521 = new C09511.C09521(3);
                            c09521.$binding = binding;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (stateFlow.collect(c09521, this) == coroutine_suspended) {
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
                public C09501(ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, Binding binding, OplusMobileIconViewModel oplusMobileIconViewModel, Continuation continuation, Ref$BooleanRef ref$BooleanRef, Flow flow, StateFlow stateFlow) {
                    super(2, continuation);
                    this.$isCollecting = ref$BooleanRef;
                    this.$binding = binding;
                    this.$visibilityState = flow;
                    this.$oplusViewModel = oplusMobileIconViewModel;
                    this.$viewModel = locationBasedMobileViewModel;
                    this.$view = viewGroup;
                    this.$iconTint = stateFlow;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
                    Binding binding = this.$binding;
                    Flow flow = this.$visibilityState;
                    OplusMobileIconViewModel oplusMobileIconViewModel = this.$oplusViewModel;
                    C09501 c09501 = new C09501(this.$view, this.$viewModel, binding, oplusMobileIconViewModel, continuation, ref$BooleanRef, flow, this.$iconTint);
                    c09501.L$0 = obj;
                    return c09501;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09501) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                            BuildersKt.launch$default(coroutineScope, null, null, new C09511(this.$visibilityState, this.$binding, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new C09532(this.$oplusViewModel, this.$binding, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$oplusViewModel, this.$binding, null), 3);
                            BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass5(this.$iconTint, this.$binding, null), 2);
                            this.$binding.bindSubclassFlows(coroutineScope);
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
            public AnonymousClass2(LifecycleOwner lifecycleOwner, Ref$BooleanRef ref$BooleanRef, Binding binding, Flow flow, OplusMobileIconViewModel oplusMobileIconViewModel, LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, StateFlow stateFlow, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$isCollecting = ref$BooleanRef;
                this.$binding = binding;
                this.$visibilityState = flow;
                this.$oplusViewModel = oplusMobileIconViewModel;
                this.$viewModel = locationBasedMobileViewModel;
                this.$view = viewGroup;
                this.$iconTint = stateFlow;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$$this$repeatWhenAttached, this.$isCollecting, this.$binding, this.$visibilityState, this.$oplusViewModel, this.$viewModel, this.$view, this.$iconTint, continuation);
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
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
                    Binding binding = this.$binding;
                    Flow flow = this.$visibilityState;
                    OplusMobileIconViewModel oplusMobileIconViewModel = this.$oplusViewModel;
                    C09501 c09501 = new C09501(this.$view, this.$viewModel, binding, oplusMobileIconViewModel, null, ref$BooleanRef, flow, this.$iconTint);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09501, this) == coroutine_suspended) {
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
        public AnonymousClass1(ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, Binding binding, OplusMobileIconViewModel oplusMobileIconViewModel, Continuation continuation, Ref$BooleanRef ref$BooleanRef, Flow flow, StateFlow stateFlow) {
            super(3, continuation);
            this.$oplusViewModel = oplusMobileIconViewModel;
            this.$view = viewGroup;
            this.$isCollecting = ref$BooleanRef;
            this.$binding = binding;
            this.$visibilityState = flow;
            this.$viewModel = locationBasedMobileViewModel;
            this.$iconTint = stateFlow;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            OplusMobileIconViewModel oplusMobileIconViewModel = this.$oplusViewModel;
            ViewGroup viewGroup = this.$view;
            Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
            Binding binding = this.$binding;
            Flow flow = this.$visibilityState;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(viewGroup, this.$viewModel, binding, oplusMobileIconViewModel, (Continuation) obj3, ref$BooleanRef, flow, this.$iconTint);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C09461(lifecycleOwner, this.$oplusViewModel, this.$view, null), 3);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass2(lifecycleOwner, this.$isCollecting, this.$binding, this.$visibilityState, this.$oplusViewModel, this.$viewModel, this.$view, this.$iconTint, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder$bindCustEx$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements OplusMobileSignalEx.OplusMobileViewBinding {
        public /* synthetic */ Ref$BooleanRef $isCollecting;
        public /* synthetic */ OplusMobileIconViewModel $oplusViewModel;

        @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx.OplusMobileViewBinding
        public final boolean isCollecting() {
            return this.$isCollecting.element;
        }

        @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx.OplusMobileViewBinding
        public final boolean isVisible() {
            return ((Boolean) this.$oplusViewModel.isVisible().getValue()).booleanValue();
        }

        @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx.OplusMobileViewBinding
        public final boolean oplusBinder() {
            return true;
        }
    }

    public AbstractOplusStatusBarMobileViewBinder(Context context, OplusMobileIconsViewModel oplusMobileIconsViewModel) {
        this.context = context;
        this.oplusMobileIconsViewModel = oplusMobileIconsViewModel;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.ICustStatusBarMobileViewBinder
    public final OplusMobileSignalEx.OplusMobileViewBinding bindCustEx(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Flow flow, StateFlow stateFlow, MobileViewLogger mobileViewLogger) throws Resources.NotFoundException {
        OplusMobileIconViewModel oplusMobileIconViewModelViewModelForSub = this.oplusMobileIconsViewModel.viewModelForSub(locationBasedMobileViewModel.getSubscriptionId());
        Binding bindingCreateBinding = createBinding(viewGroup, locationBasedMobileViewModel, oplusMobileIconViewModelViewModelForSub);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        bindingCreateBinding.initViews(((Number) stateFlow.getValue()).intValue());
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass1(viewGroup, locationBasedMobileViewModel, bindingCreateBinding, oplusMobileIconViewModelViewModelForSub, null, ref$BooleanRef, flow, stateFlow), 3);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$oplusViewModel = oplusMobileIconViewModelViewModelForSub;
        anonymousClass2.$isCollecting = ref$BooleanRef;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public abstract Binding createBinding(ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, OplusMobileIconViewModel oplusMobileIconViewModel);

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.ICustStatusBarMobileViewBinder
    public abstract /* synthetic */ OplusModernStatusBarMobileView fromContext(Context context);

    public final Context getContext() {
        return this.context;
    }

    public final OplusMobileIconsViewModel getOplusMobileIconsViewModel() {
        return this.oplusMobileIconsViewModel;
    }
}
