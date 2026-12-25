package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BigTypeStatusBarMobileViewBinderLegacy implements ICustStatusBarMobileViewBinder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BigTypeStatusBarMobileViewBinder";
    private final Context context;
    private final OplusMobileIconsViewModel oplusMobileIconsViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ImageView $dataActivity;
        final /* synthetic */ ImageView $dataActiviyAlone;
        final /* synthetic */ StateFlow $iconTint;
        final /* synthetic */ Ref$BooleanRef $isCollecting;
        final /* synthetic */ ViewGroup $mobileComboReal;
        final /* synthetic */ ViewGroup $mobileGroupView;
        final /* synthetic */ ImageView $mobileRoaming;
        final /* synthetic */ ImageView $mobileType;
        final /* synthetic */ ImageView $mobileTypeAlone;
        final /* synthetic */ ImageView $moblieSignal;
        final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
        final /* synthetic */ Space $roamingSpace;
        final /* synthetic */ Flow $vState;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ LocationBasedMobileViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$1, reason: invalid class name and collision with other inner class name */
        final class C09541 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
            final /* synthetic */ ViewGroup $view;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C09551 extends SuspendLambda implements Function2 {
                final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                final /* synthetic */ ViewGroup $view;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$1$1$1, reason: invalid class name and collision with other inner class name */
                final class C09561 extends SuspendLambda implements Function2 {
                    final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                    final /* synthetic */ ViewGroup $view;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class C09571 implements FlowCollector {
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ Object $view;

                        public /* synthetic */ C09571(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                            switch (this.$r8$classId) {
                                case 0:
                                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                    LogUtil.i$default(LogUtil.TAG_STATUSBAR, BigTypeStatusBarMobileViewBinderLegacy.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isVisible:", zBooleanValue), null, 8);
                                    ((ViewGroup) this.$view).setVisibility(zBooleanValue ? 0 : 8);
                                    ((ViewGroup) this.$view).requestLayout();
                                    break;
                                case 1:
                                    MobileContentDescriptionViewBinder.INSTANCE.bind((MobileContentDescription) obj, (ViewGroup) this.$view);
                                    break;
                                default:
                                    BigTypeStatusBarMobileViewBinderLegacy.bindCustEx$updateSignalIcon((ImageView) this.$view, (SignalIconModel) obj);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C09561(OplusMobileIconViewModel oplusMobileIconViewModel, ViewGroup viewGroup, Continuation continuation) {
                        super(2, continuation);
                        this.$oplusViewModel = oplusMobileIconViewModel;
                        this.$view = viewGroup;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C09561(this.$oplusViewModel, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C09561) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow stateFlowIsVisible = this.$oplusViewModel.isVisible();
                            ViewGroup viewGroup = this.$view;
                            C09571 c09571 = new C09571(0);
                            c09571.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (stateFlowIsVisible.collect(c09571, this) == coroutine_suspended) {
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
                public C09551(OplusMobileIconViewModel oplusMobileIconViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$oplusViewModel = oplusMobileIconViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C09551 c09551 = new C09551(this.$oplusViewModel, this.$view, continuation);
                    c09551.L$0 = obj;
                    return c09551;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09551) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    BuildersKt.launch$default(coroutineScope, null, null, new C09561(this.$oplusViewModel, this.$view, null), 3);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C09541(LifecycleOwner lifecycleOwner, OplusMobileIconViewModel oplusMobileIconViewModel, ViewGroup viewGroup, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$oplusViewModel = oplusMobileIconViewModel;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C09541(this.$$this$repeatWhenAttached, this.$oplusViewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09541) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C09551 c09551 = new C09551(this.$oplusViewModel, this.$view, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09551, this) == coroutine_suspended) {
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
        /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ ImageView $dataActivity;
            final /* synthetic */ ImageView $dataActiviyAlone;
            final /* synthetic */ StateFlow $iconTint;
            final /* synthetic */ Ref$BooleanRef $isCollecting;
            final /* synthetic */ ViewGroup $mobileComboReal;
            final /* synthetic */ ViewGroup $mobileGroupView;
            final /* synthetic */ ImageView $mobileRoaming;
            final /* synthetic */ ImageView $mobileType;
            final /* synthetic */ ImageView $mobileTypeAlone;
            final /* synthetic */ ImageView $moblieSignal;
            final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
            final /* synthetic */ Space $roamingSpace;
            final /* synthetic */ Flow $vState;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ LocationBasedMobileViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C09581 extends SuspendLambda implements Function2 {
                final /* synthetic */ ImageView $dataActivity;
                final /* synthetic */ ImageView $dataActiviyAlone;
                final /* synthetic */ StateFlow $iconTint;
                final /* synthetic */ Ref$BooleanRef $isCollecting;
                final /* synthetic */ ViewGroup $mobileComboReal;
                final /* synthetic */ ViewGroup $mobileGroupView;
                final /* synthetic */ ImageView $mobileRoaming;
                final /* synthetic */ ImageView $mobileType;
                final /* synthetic */ ImageView $mobileTypeAlone;
                final /* synthetic */ ImageView $moblieSignal;
                final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                final /* synthetic */ Space $roamingSpace;
                final /* synthetic */ Flow $vState;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$1, reason: invalid class name and collision with other inner class name */
                final class C09591 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ViewGroup $mobileComboReal;
                    final /* synthetic */ ViewGroup $mobileGroupView;
                    final /* synthetic */ Flow $vState;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                    public final class C09601 implements FlowCollector {
                        public /* synthetic */ Object $mobileComboReal;
                        public /* synthetic */ Object $mobileGroupView;
                        public final /* synthetic */ int $r8$classId;

                        public /* synthetic */ C09601(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    int iIntValue = ((Number) obj).intValue();
                                    ViewGroup viewGroup = (ViewGroup) this.$mobileGroupView;
                                    if (iIntValue == 0) {
                                        if (viewGroup != null) {
                                            viewGroup.setVisibility(0);
                                        }
                                        ViewGroup viewGroup2 = (ViewGroup) this.$mobileComboReal;
                                        if (viewGroup2 != null) {
                                            viewGroup2.setVisibility(0);
                                        }
                                    } else {
                                        if (viewGroup != null) {
                                            viewGroup.setVisibility(4);
                                        }
                                        ViewGroup viewGroup3 = (ViewGroup) this.$mobileComboReal;
                                        if (viewGroup3 != null) {
                                            viewGroup3.setVisibility(4);
                                        }
                                    }
                                    break;
                                default:
                                    BigTypeStatusBarMobileViewBinderLegacy.bindCustEx$updateMobileRoaming((ImageView) this.$mobileGroupView, (Space) this.$mobileComboReal, ((Number) obj).intValue());
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C09591(Flow flow, ViewGroup viewGroup, ViewGroup viewGroup2, Continuation continuation) {
                        super(2, continuation);
                        this.$vState = flow;
                        this.$mobileGroupView = viewGroup;
                        this.$mobileComboReal = viewGroup2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C09591(this.$vState, this.$mobileGroupView, this.$mobileComboReal, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C09591) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow flow = this.$vState;
                            ViewGroup viewGroup = this.$mobileGroupView;
                            ViewGroup viewGroup2 = this.$mobileComboReal;
                            C09601 c09601 = new C09601(0);
                            c09601.$mobileGroupView = viewGroup;
                            c09601.$mobileComboReal = viewGroup2;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flow.collect(c09601, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$2, reason: invalid class name and collision with other inner class name */
                final class C09612 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $moblieSignal;
                    final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C09612(OplusMobileIconViewModel oplusMobileIconViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$oplusViewModel = oplusMobileIconViewModel;
                        this.$moblieSignal = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C09612(this.$oplusViewModel, this.$moblieSignal, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C09612) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow icon = this.$oplusViewModel.getIcon();
                            ImageView imageView = this.$moblieSignal;
                            C09541.C09551.C09561.C09571 c09571 = new C09541.C09551.C09561.C09571(2);
                            c09571.$view = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (icon.collect(c09571, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$3, reason: invalid class name */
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
                            C09541.C09551.C09561.C09571 c09571 = new C09541.C09551.C09561.C09571(i2);
                            c09571.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowDistinctUntilChanged.collect(c09571, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$4, reason: invalid class name */
                final class AnonymousClass4 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $dataActivity;
                    final /* synthetic */ ImageView $dataActiviyAlone;
                    final /* synthetic */ ImageView $mobileType;
                    final /* synthetic */ ImageView $mobileTypeAlone;
                    final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$4$1, reason: invalid class name and collision with other inner class name */
                    public final class C09621 implements FlowCollector {
                        public /* synthetic */ ImageView $dataActivity;
                        public /* synthetic */ ImageView $dataActiviyAlone;
                        public /* synthetic */ ImageView $mobileType;
                        public /* synthetic */ ImageView $mobileTypeAlone;
                        public /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                        public final /* synthetic */ int $r8$classId;

                        public /* synthetic */ C09621(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                            switch (this.$r8$classId) {
                                case 0:
                                    BigTypeStatusBarMobileViewBinderLegacy.bindCustEx$updateCustIconFully(this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, (Icon.Resource) this.$oplusViewModel.getNetworkTypeIcon().getValue(), ((Number) obj).intValue());
                                    break;
                                default:
                                    BigTypeStatusBarMobileViewBinderLegacy.bindCustEx$updateCustIconFully(this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, (Icon.Resource) obj, ((Number) this.$oplusViewModel.getMobileActivityResId().getValue()).intValue());
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(OplusMobileIconViewModel oplusMobileIconViewModel, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, Continuation continuation) {
                        super(2, continuation);
                        this.$oplusViewModel = oplusMobileIconViewModel;
                        this.$mobileTypeAlone = imageView;
                        this.$dataActiviyAlone = imageView2;
                        this.$mobileType = imageView3;
                        this.$dataActivity = imageView4;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass4(this.$oplusViewModel, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, continuation);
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
                            OplusMobileIconViewModel oplusMobileIconViewModel = this.$oplusViewModel;
                            ImageView imageView = this.$mobileTypeAlone;
                            ImageView imageView2 = this.$dataActiviyAlone;
                            ImageView imageView3 = this.$mobileType;
                            ImageView imageView4 = this.$dataActivity;
                            C09621 c09621 = new C09621(0);
                            c09621.$oplusViewModel = oplusMobileIconViewModel;
                            c09621.$mobileTypeAlone = imageView;
                            c09621.$dataActiviyAlone = imageView2;
                            c09621.$mobileType = imageView3;
                            c09621.$dataActivity = imageView4;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (mobileActivityResId.collect(c09621, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$5, reason: invalid class name */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $dataActivity;
                    final /* synthetic */ ImageView $dataActiviyAlone;
                    final /* synthetic */ ImageView $mobileType;
                    final /* synthetic */ ImageView $mobileTypeAlone;
                    final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(OplusMobileIconViewModel oplusMobileIconViewModel, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, Continuation continuation) {
                        super(2, continuation);
                        this.$oplusViewModel = oplusMobileIconViewModel;
                        this.$mobileTypeAlone = imageView;
                        this.$dataActiviyAlone = imageView2;
                        this.$mobileType = imageView3;
                        this.$dataActivity = imageView4;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.$oplusViewModel, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, continuation);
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
                            StateFlow networkTypeIcon = this.$oplusViewModel.getNetworkTypeIcon();
                            OplusMobileIconViewModel oplusMobileIconViewModel = this.$oplusViewModel;
                            ImageView imageView = this.$mobileTypeAlone;
                            ImageView imageView2 = this.$dataActiviyAlone;
                            ImageView imageView3 = this.$mobileType;
                            ImageView imageView4 = this.$dataActivity;
                            AnonymousClass4.C09621 c09621 = new AnonymousClass4.C09621(i2);
                            c09621.$oplusViewModel = oplusMobileIconViewModel;
                            c09621.$mobileTypeAlone = imageView;
                            c09621.$dataActiviyAlone = imageView2;
                            c09621.$mobileType = imageView3;
                            c09621.$dataActivity = imageView4;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (networkTypeIcon.collect(c09621, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$6, reason: invalid class name */
                final class AnonymousClass6 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $mobileRoaming;
                    final /* synthetic */ OplusMobileIconViewModel $oplusViewModel;
                    final /* synthetic */ Space $roamingSpace;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(OplusMobileIconViewModel oplusMobileIconViewModel, ImageView imageView, Space space, Continuation continuation) {
                        super(2, continuation);
                        this.$oplusViewModel = oplusMobileIconViewModel;
                        this.$mobileRoaming = imageView;
                        this.$roamingSpace = space;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass6(this.$oplusViewModel, this.$mobileRoaming, this.$roamingSpace, continuation);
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
                            StateFlow roamId = this.$oplusViewModel.getRoamId();
                            ImageView imageView = this.$mobileRoaming;
                            Space space = this.$roamingSpace;
                            C09591.C09601 c09601 = new C09591.C09601(i2);
                            c09601.$mobileGroupView = imageView;
                            c09601.$mobileComboReal = space;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (roamId.collect(c09601, this) == coroutine_suspended) {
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
                /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$7, reason: invalid class name */
                final class AnonymousClass7 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $dataActivity;
                    final /* synthetic */ ImageView $dataActiviyAlone;
                    final /* synthetic */ StateFlow $iconTint;
                    final /* synthetic */ ImageView $mobileRoaming;
                    final /* synthetic */ ImageView $mobileType;
                    final /* synthetic */ ImageView $mobileTypeAlone;
                    final /* synthetic */ ImageView $moblieSignal;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$1$2$1$7$1, reason: invalid class name and collision with other inner class name */
                    public final class C09631 implements FlowCollector {
                        public /* synthetic */ ImageView $dataActivity;
                        public /* synthetic */ ImageView $dataActiviyAlone;
                        public /* synthetic */ ImageView $mobileRoaming;
                        public /* synthetic */ ImageView $mobileType;
                        public /* synthetic */ ImageView $mobileTypeAlone;
                        public /* synthetic */ ImageView $moblieSignal;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            BigTypeStatusBarMobileViewBinderLegacy.bindCustEx$updateTint(this.$dataActivity, this.$dataActiviyAlone, this.$mobileType, this.$mobileTypeAlone, this.$moblieSignal, this.$mobileRoaming, ((Number) obj).intValue());
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass7(StateFlow stateFlow, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, Continuation continuation) {
                        super(2, continuation);
                        this.$iconTint = stateFlow;
                        this.$dataActivity = imageView;
                        this.$dataActiviyAlone = imageView2;
                        this.$mobileType = imageView3;
                        this.$mobileTypeAlone = imageView4;
                        this.$moblieSignal = imageView5;
                        this.$mobileRoaming = imageView6;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass7(this.$iconTint, this.$dataActivity, this.$dataActiviyAlone, this.$mobileType, this.$mobileTypeAlone, this.$moblieSignal, this.$mobileRoaming, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow stateFlow = this.$iconTint;
                            ImageView imageView = this.$dataActivity;
                            ImageView imageView2 = this.$dataActiviyAlone;
                            ImageView imageView3 = this.$mobileType;
                            ImageView imageView4 = this.$mobileTypeAlone;
                            ImageView imageView5 = this.$moblieSignal;
                            ImageView imageView6 = this.$mobileRoaming;
                            C09631 c09631 = new C09631();
                            c09631.$dataActivity = imageView;
                            c09631.$dataActiviyAlone = imageView2;
                            c09631.$mobileType = imageView3;
                            c09631.$mobileTypeAlone = imageView4;
                            c09631.$moblieSignal = imageView5;
                            c09631.$mobileRoaming = imageView6;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (stateFlow.collect(c09631, this) == coroutine_suspended) {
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
                public C09581(ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, Space space, LocationBasedMobileViewModel locationBasedMobileViewModel, OplusMobileIconViewModel oplusMobileIconViewModel, Continuation continuation, Ref$BooleanRef ref$BooleanRef, Flow flow, StateFlow stateFlow) {
                    super(2, continuation);
                    this.$isCollecting = ref$BooleanRef;
                    this.$vState = flow;
                    this.$mobileGroupView = viewGroup;
                    this.$mobileComboReal = viewGroup2;
                    this.$oplusViewModel = oplusMobileIconViewModel;
                    this.$moblieSignal = imageView;
                    this.$viewModel = locationBasedMobileViewModel;
                    this.$view = viewGroup3;
                    this.$mobileTypeAlone = imageView2;
                    this.$dataActiviyAlone = imageView3;
                    this.$mobileType = imageView4;
                    this.$dataActivity = imageView5;
                    this.$mobileRoaming = imageView6;
                    this.$roamingSpace = space;
                    this.$iconTint = stateFlow;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
                    Flow flow = this.$vState;
                    ViewGroup viewGroup = this.$mobileGroupView;
                    ViewGroup viewGroup2 = this.$mobileComboReal;
                    OplusMobileIconViewModel oplusMobileIconViewModel = this.$oplusViewModel;
                    C09581 c09581 = new C09581(viewGroup, viewGroup2, this.$view, this.$moblieSignal, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, this.$mobileRoaming, this.$roamingSpace, this.$viewModel, oplusMobileIconViewModel, continuation, ref$BooleanRef, flow, this.$iconTint);
                    c09581.L$0 = obj;
                    return c09581;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09581) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                            BuildersKt.launch$default(coroutineScope, null, null, new C09591(this.$vState, this.$mobileGroupView, this.$mobileComboReal, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new C09612(this.$oplusViewModel, this.$moblieSignal, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$oplusViewModel, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$oplusViewModel, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$oplusViewModel, this.$mobileRoaming, this.$roamingSpace, null), 3);
                            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(this.$iconTint, this.$dataActivity, this.$dataActiviyAlone, this.$mobileType, this.$mobileTypeAlone, this.$moblieSignal, this.$mobileRoaming, null), 3);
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
            public AnonymousClass2(LifecycleOwner lifecycleOwner, Ref$BooleanRef ref$BooleanRef, Flow flow, ViewGroup viewGroup, ViewGroup viewGroup2, OplusMobileIconViewModel oplusMobileIconViewModel, ImageView imageView, LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup3, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, Space space, StateFlow stateFlow, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$isCollecting = ref$BooleanRef;
                this.$vState = flow;
                this.$mobileGroupView = viewGroup;
                this.$mobileComboReal = viewGroup2;
                this.$oplusViewModel = oplusMobileIconViewModel;
                this.$moblieSignal = imageView;
                this.$viewModel = locationBasedMobileViewModel;
                this.$view = viewGroup3;
                this.$mobileTypeAlone = imageView2;
                this.$dataActiviyAlone = imageView3;
                this.$mobileType = imageView4;
                this.$dataActivity = imageView5;
                this.$mobileRoaming = imageView6;
                this.$roamingSpace = space;
                this.$iconTint = stateFlow;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$$this$repeatWhenAttached, this.$isCollecting, this.$vState, this.$mobileGroupView, this.$mobileComboReal, this.$oplusViewModel, this.$moblieSignal, this.$viewModel, this.$view, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, this.$mobileRoaming, this.$roamingSpace, this.$iconTint, continuation);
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
                    Flow flow = this.$vState;
                    ViewGroup viewGroup = this.$mobileGroupView;
                    ViewGroup viewGroup2 = this.$mobileComboReal;
                    OplusMobileIconViewModel oplusMobileIconViewModel = this.$oplusViewModel;
                    C09581 c09581 = new C09581(viewGroup, viewGroup2, this.$view, this.$moblieSignal, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, this.$mobileRoaming, this.$roamingSpace, this.$viewModel, oplusMobileIconViewModel, null, ref$BooleanRef, flow, this.$iconTint);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c09581, this) == coroutine_suspended) {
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
        public AnonymousClass1(ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, Space space, LocationBasedMobileViewModel locationBasedMobileViewModel, OplusMobileIconViewModel oplusMobileIconViewModel, Continuation continuation, Ref$BooleanRef ref$BooleanRef, Flow flow, StateFlow stateFlow) {
            super(3, continuation);
            this.$oplusViewModel = oplusMobileIconViewModel;
            this.$view = viewGroup;
            this.$isCollecting = ref$BooleanRef;
            this.$vState = flow;
            this.$mobileGroupView = viewGroup2;
            this.$mobileComboReal = viewGroup3;
            this.$moblieSignal = imageView;
            this.$viewModel = locationBasedMobileViewModel;
            this.$mobileTypeAlone = imageView2;
            this.$dataActiviyAlone = imageView3;
            this.$mobileType = imageView4;
            this.$dataActivity = imageView5;
            this.$mobileRoaming = imageView6;
            this.$roamingSpace = space;
            this.$iconTint = stateFlow;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            OplusMobileIconViewModel oplusMobileIconViewModel = this.$oplusViewModel;
            ViewGroup viewGroup = this.$view;
            Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
            Flow flow = this.$vState;
            ViewGroup viewGroup2 = this.$mobileGroupView;
            ViewGroup viewGroup3 = this.$mobileComboReal;
            ImageView imageView = this.$moblieSignal;
            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(viewGroup, viewGroup2, viewGroup3, imageView, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, this.$mobileRoaming, this.$roamingSpace, locationBasedMobileViewModel, oplusMobileIconViewModel, (Continuation) obj3, ref$BooleanRef, flow, this.$iconTint);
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
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C09541(lifecycleOwner, this.$oplusViewModel, this.$view, null), 3);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass2(lifecycleOwner, this.$isCollecting, this.$vState, this.$mobileGroupView, this.$mobileComboReal, this.$oplusViewModel, this.$moblieSignal, this.$viewModel, this.$view, this.$mobileTypeAlone, this.$dataActiviyAlone, this.$mobileType, this.$dataActivity, this.$mobileRoaming, this.$roamingSpace, this.$iconTint, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.BigTypeStatusBarMobileViewBinderLegacy$bindCustEx$2, reason: invalid class name */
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

    public BigTypeStatusBarMobileViewBinderLegacy(Context context, OplusMobileIconsViewModel oplusMobileIconsViewModel) {
        this.context = context;
        this.oplusMobileIconsViewModel = oplusMobileIconsViewModel;
    }

    public static final void bindCustEx$updateCustIconFully(ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, Icon.Resource resource, int i) throws Resources.NotFoundException {
        int iIntValue = resource != null ? resource.getResId().intValue() : 0;
        if (iIntValue == R.drawable.stat_signal_connected_big_5g || iIntValue == R.drawable.stat_signal_connected_big_4g || iIntValue == R.drawable.stat_signal_connected_big_4g_plus || iIntValue == R.drawable.stat_sys_data_fully_connected_5g_uc || iIntValue == R.drawable.stat_sys_data_fully_connected_5g_uwb_global) {
            if (imageView != null) {
                if (resource != null) {
                    IconViewBinder.INSTANCE.bind(resource, imageView);
                }
                imageView.setVisibility(resource != null ? 0 : 8);
            }
            if (i > 0) {
                if (imageView2 != null) {
                    imageView2.setImageResource(i);
                }
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            } else if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            if (imageView4 != null) {
                imageView4.setVisibility(8);
                return;
            }
            return;
        }
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (imageView3 != null) {
            if (resource != null) {
                IconViewBinder.INSTANCE.bind(resource, imageView3);
            }
            imageView3.setVisibility(resource != null ? 0 : 8);
        }
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (i <= 0) {
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
        } else {
            if (imageView4 != null) {
                imageView4.setImageResource(i);
            }
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
        }
    }

    public static final void bindCustEx$updateMobileRoaming(ImageView imageView, Space space, int i) {
        if (i <= 0) {
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (space != null) {
                space.setVisibility(8);
                return;
            }
            return;
        }
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (space != null) {
            space.setVisibility(0);
        }
    }

    public static final void bindCustEx$updateSignalIcon(ImageView imageView, SignalIconModel signalIconModel) throws Resources.NotFoundException {
        if (!(signalIconModel instanceof SignalIconModel.CellularTypeIconModel.Cellular)) {
            if (signalIconModel instanceof SignalIconModel.Satellite) {
                IconViewBinder.INSTANCE.bind(((SignalIconModel.Satellite) signalIconModel).getIcon(), imageView);
            }
        } else {
            int signalDrawableState = ((SignalIconModel.CellularTypeIconModel.Cellular) signalIconModel).toSignalDrawableState();
            if (signalDrawableState > 0) {
                imageView.setImageResource(signalDrawableState);
            }
        }
    }

    public static final void bindCustEx$updateTint(ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        if (imageView != null) {
            imageView.setImageTintList(colorStateListValueOf);
        }
        if (imageView2 != null) {
            imageView2.setImageTintList(colorStateListValueOf);
        }
        if (imageView3 != null) {
            imageView3.setImageTintList(colorStateListValueOf);
        }
        if (imageView4 != null) {
            imageView4.setImageTintList(colorStateListValueOf);
        }
        if (imageView5 != null) {
            imageView5.setImageTintList(colorStateListValueOf);
        }
        if (imageView6 != null) {
            imageView6.setImageTintList(colorStateListValueOf);
        }
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.ICustStatusBarMobileViewBinder
    public OplusMobileSignalEx.OplusMobileViewBinding bindCustEx(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Flow flow, StateFlow stateFlow, MobileViewLogger mobileViewLogger) throws Resources.NotFoundException {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.mobile_group);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup.requireViewById(R.id.mobile_combo_real);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.mobile_roaming);
        Space space = (Space) viewGroup.requireViewById(R.id.mobile_roaming_space);
        ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.mobile_type_alone);
        ImageView imageView3 = (ImageView) viewGroup.findViewById(R.id.mobile_type);
        ImageView imageView4 = (ImageView) viewGroup.findViewById(R.id.data_inout_alone);
        ImageView imageView5 = (ImageView) viewGroup.findViewById(R.id.data_inout);
        ImageView imageView6 = (ImageView) viewGroup.requireViewById(R.id.mobile_signal);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        OplusMobileIconViewModel oplusMobileIconViewModelViewModelForSub = this.oplusMobileIconsViewModel.viewModelForSub(locationBasedMobileViewModel.getSubscriptionId());
        bindCustEx$updateMobileRoaming(imageView, space, ((Number) oplusMobileIconViewModelViewModelForSub.getRoamId().getValue()).intValue());
        bindCustEx$updateCustIconFully(imageView2, imageView4, imageView3, imageView5, (Icon.Resource) oplusMobileIconViewModelViewModelForSub.getNetworkTypeIcon().getValue(), ((Number) oplusMobileIconViewModelViewModelForSub.getMobileActivityResId().getValue()).intValue());
        bindCustEx$updateSignalIcon(imageView6, (SignalIconModel) oplusMobileIconViewModelViewModelForSub.getIcon().getValue());
        bindCustEx$updateTint(imageView5, imageView4, imageView3, imageView2, imageView6, imageView, ((Number) stateFlow.getValue()).intValue());
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass1(viewGroup, viewGroup2, viewGroup3, imageView6, imageView2, imageView4, imageView3, imageView5, imageView, space, locationBasedMobileViewModel, oplusMobileIconViewModelViewModelForSub, null, ref$BooleanRef, flow, stateFlow), 3);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$oplusViewModel = oplusMobileIconViewModelViewModelForSub;
        anonymousClass2.$isCollecting = ref$BooleanRef;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.ui.view.ICustStatusBarMobileViewBinder
    public OplusModernStatusBarMobileView fromContext(Context context) {
        return (OplusModernStatusBarMobileView) LayoutInflater.from(context).inflate(R.layout.oplus_status_bar_mobile_signal_group_big_fiveg_legacy, (ViewGroup) null);
    }
}
