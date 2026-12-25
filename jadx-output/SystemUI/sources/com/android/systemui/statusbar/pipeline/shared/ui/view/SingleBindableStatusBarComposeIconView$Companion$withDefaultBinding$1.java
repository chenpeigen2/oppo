package com.android.systemui.statusbar.pipeline.shared.ui.view;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewVisibilityHelper;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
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
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function5 $block;
    final /* synthetic */ MutableStateFlow $decorTint;
    final /* synthetic */ MutableStateFlow $iconTint;
    final /* synthetic */ Ref$BooleanRef $isCollecting;
    final /* synthetic */ Flow $shouldBeVisible;
    final /* synthetic */ Ref$BooleanRef $shouldBeVisibleLatestVal;
    final /* synthetic */ Flow $typefaceCallbackFlow;
    final /* synthetic */ MutableStateFlow $typefaceFlow;
    final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
    final /* synthetic */ MutableStateFlow $visibilityState;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
        final /* synthetic */ Flow $shouldBeVisible;
        final /* synthetic */ Ref$BooleanRef $shouldBeVisibleLatestVal;
        final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C05421 extends SuspendLambda implements Function2 {
            final /* synthetic */ Flow $shouldBeVisible;
            final /* synthetic */ Ref$BooleanRef $shouldBeVisibleLatestVal;
            final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C05431 implements FlowCollector {
                public /* synthetic */ Ref$BooleanRef $shouldBeVisibleLatestVal;
                public /* synthetic */ SingleBindableStatusBarComposeIconView $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    Ref$BooleanRef ref$BooleanRef = this.$shouldBeVisibleLatestVal;
                    if (ref$BooleanRef.element != zBooleanValue) {
                        ref$BooleanRef.element = zBooleanValue;
                        this.$view.requestLayout();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05421(Flow flow, Ref$BooleanRef ref$BooleanRef, SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Continuation continuation) {
                super(2, continuation);
                this.$shouldBeVisible = flow;
                this.$shouldBeVisibleLatestVal = ref$BooleanRef;
                this.$view = singleBindableStatusBarComposeIconView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05421(this.$shouldBeVisible, this.$shouldBeVisibleLatestVal, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05421) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$shouldBeVisible;
                    Ref$BooleanRef ref$BooleanRef = this.$shouldBeVisibleLatestVal;
                    SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
                    C05431 c05431 = new C05431();
                    c05431.$shouldBeVisibleLatestVal = ref$BooleanRef;
                    c05431.$view = singleBindableStatusBarComposeIconView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c05431, this) == coroutine_suspended) {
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
        public AnonymousClass1(LifecycleOwner lifecycleOwner, Flow flow, Ref$BooleanRef ref$BooleanRef, SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Continuation continuation) {
            super(2, continuation);
            this.$$this$repeatWhenAttached = lifecycleOwner;
            this.$shouldBeVisible = flow;
            this.$shouldBeVisibleLatestVal = ref$BooleanRef;
            this.$view = singleBindableStatusBarComposeIconView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$$this$repeatWhenAttached, this.$shouldBeVisible, this.$shouldBeVisibleLatestVal, this.$view, continuation);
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
                C05421 c05421 = new C05421(this.$shouldBeVisible, this.$shouldBeVisibleLatestVal, this.$view, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05421, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
        final /* synthetic */ MutableStateFlow $decorTint;
        final /* synthetic */ MutableStateFlow $iconTint;
        final /* synthetic */ Ref$BooleanRef $isCollecting;
        final /* synthetic */ Flow $typefaceCallbackFlow;
        final /* synthetic */ MutableStateFlow $typefaceFlow;
        final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
        final /* synthetic */ MutableStateFlow $visibilityState;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableStateFlow $decorTint;
            final /* synthetic */ MutableStateFlow $iconTint;
            final /* synthetic */ Ref$BooleanRef $isCollecting;
            final /* synthetic */ Flow $typefaceCallbackFlow;
            final /* synthetic */ MutableStateFlow $typefaceFlow;
            final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
            final /* synthetic */ MutableStateFlow $visibilityState;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C05441 extends SuspendLambda implements Function2 {
                final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
                final /* synthetic */ MutableStateFlow $visibilityState;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C05451 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $view;

                    public /* synthetic */ C05451(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                int iIntValue = ((Number) obj).intValue();
                                ModernStatusBarViewVisibilityHelper.Companion companion = ModernStatusBarViewVisibilityHelper.Companion;
                                SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = (SingleBindableStatusBarComposeIconView) this.$view;
                                companion.setVisibilityState(iIntValue, singleBindableStatusBarComposeIconView.getComposeView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), singleBindableStatusBarComposeIconView.getDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
                                break;
                            case 1:
                                ((SingleBindableStatusBarComposeIconView) this.$view).getDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().setDecorColor(((Number) obj).intValue());
                                break;
                            case 2:
                                ((SingleBindableStatusBarComposeIconView) this.$view).getDotView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().setDecorColor(((Number) obj).intValue());
                                break;
                            default:
                                ((MutableStateFlow) this.$view).setValue((SystemTypefaceHelper.NativeTypefaceInfo) obj);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05441(MutableStateFlow mutableStateFlow, SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Continuation continuation) {
                    super(2, continuation);
                    this.$visibilityState = mutableStateFlow;
                    this.$view = singleBindableStatusBarComposeIconView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05441(this.$visibilityState, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05441) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$visibilityState;
                        SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
                        C05451 c05451 = new C05451(0);
                        c05451.$view = singleBindableStatusBarComposeIconView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c05451, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C05462 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $iconTint;
                final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05462(MutableStateFlow mutableStateFlow, SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Continuation continuation) {
                    super(2, continuation);
                    this.$iconTint = mutableStateFlow;
                    this.$view = singleBindableStatusBarComposeIconView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05462(this.$iconTint, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05462) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$iconTint;
                        SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
                        C05441.C05451 c05451 = new C05441.C05451(i2);
                        c05451.$view = singleBindableStatusBarComposeIconView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c05451, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$2$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $decorTint;
                final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(MutableStateFlow mutableStateFlow, SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Continuation continuation) {
                    super(2, continuation);
                    this.$decorTint = mutableStateFlow;
                    this.$view = singleBindableStatusBarComposeIconView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$decorTint, this.$view, continuation);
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
                        MutableStateFlow mutableStateFlow = this.$decorTint;
                        SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
                        C05441.C05451 c05451 = new C05441.C05451(2);
                        c05451.$view = singleBindableStatusBarComposeIconView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c05451, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1$2$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ Flow $typefaceCallbackFlow;
                final /* synthetic */ MutableStateFlow $typefaceFlow;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(Continuation continuation, Flow flow, MutableStateFlow mutableStateFlow) {
                    super(2, continuation);
                    this.$typefaceCallbackFlow = flow;
                    this.$typefaceFlow = mutableStateFlow;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(continuation, this.$typefaceCallbackFlow, this.$typefaceFlow);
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
                        Flow flow = this.$typefaceCallbackFlow;
                        MutableStateFlow mutableStateFlow = this.$typefaceFlow;
                        C05441.C05451 c05451 = new C05441.C05451(3);
                        c05451.$view = mutableStateFlow;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c05451, this) == coroutine_suspended) {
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
            public AnonymousClass1(Ref$BooleanRef ref$BooleanRef, MutableStateFlow mutableStateFlow, SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3, Flow flow, MutableStateFlow mutableStateFlow4, Continuation continuation) {
                super(2, continuation);
                this.$isCollecting = ref$BooleanRef;
                this.$visibilityState = mutableStateFlow;
                this.$view = singleBindableStatusBarComposeIconView;
                this.$iconTint = mutableStateFlow2;
                this.$decorTint = mutableStateFlow3;
                this.$typefaceCallbackFlow = flow;
                this.$typefaceFlow = mutableStateFlow4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isCollecting, this.$visibilityState, this.$view, this.$iconTint, this.$decorTint, this.$typefaceCallbackFlow, this.$typefaceFlow, continuation);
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
                        this.$isCollecting.element = true;
                        BuildersKt.launch$default(coroutineScope, null, null, new C05441(this.$visibilityState, this.$view, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new C05462(this.$iconTint, this.$view, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$decorTint, this.$view, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(null, this.$typefaceCallbackFlow, this.$typefaceFlow), 3);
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
        public AnonymousClass2(LifecycleOwner lifecycleOwner, Ref$BooleanRef ref$BooleanRef, MutableStateFlow mutableStateFlow, SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3, Flow flow, MutableStateFlow mutableStateFlow4, Continuation continuation) {
            super(2, continuation);
            this.$$this$repeatWhenAttached = lifecycleOwner;
            this.$isCollecting = ref$BooleanRef;
            this.$visibilityState = mutableStateFlow;
            this.$view = singleBindableStatusBarComposeIconView;
            this.$iconTint = mutableStateFlow2;
            this.$decorTint = mutableStateFlow3;
            this.$typefaceCallbackFlow = flow;
            this.$typefaceFlow = mutableStateFlow4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$$this$repeatWhenAttached, this.$isCollecting, this.$visibilityState, this.$view, this.$iconTint, this.$decorTint, this.$typefaceCallbackFlow, this.$typefaceFlow, continuation);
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
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isCollecting, this.$visibilityState, this.$view, this.$iconTint, this.$decorTint, this.$typefaceCallbackFlow, this.$typefaceFlow, null);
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
    public SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1(Function5 function5, SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, Flow flow, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, MutableStateFlow mutableStateFlow3, MutableStateFlow mutableStateFlow4, Flow flow2, Continuation continuation) {
        super(3, continuation);
        this.$block = function5;
        this.$view = singleBindableStatusBarComposeIconView;
        this.$iconTint = mutableStateFlow;
        this.$typefaceFlow = mutableStateFlow2;
        this.$shouldBeVisible = flow;
        this.$shouldBeVisibleLatestVal = ref$BooleanRef;
        this.$isCollecting = ref$BooleanRef2;
        this.$visibilityState = mutableStateFlow3;
        this.$decorTint = mutableStateFlow4;
        this.$typefaceCallbackFlow = flow2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1 singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1 = new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1(this.$block, this.$view, this.$iconTint, this.$typefaceFlow, this.$shouldBeVisible, this.$shouldBeVisibleLatestVal, this.$isCollecting, this.$visibilityState, this.$decorTint, this.$typefaceCallbackFlow, (Continuation) obj3);
        singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.L$0 = (LifecycleOwner) obj;
        return singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1 singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function5 function5 = this.$block;
            SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
            MutableStateFlow mutableStateFlow = this.$iconTint;
            MutableStateFlow mutableStateFlow2 = this.$typefaceFlow;
            this.L$0 = lifecycleOwner;
            this.label = 1;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1 = this;
            if (function5.invoke(lifecycleOwner, singleBindableStatusBarComposeIconView, mutableStateFlow, mutableStateFlow2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1 = this;
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass1(lifecycleOwner, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$shouldBeVisible, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$shouldBeVisibleLatestVal, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$view, null), 3);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AnonymousClass2(lifecycleOwner, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$isCollecting, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$visibilityState, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$view, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$iconTint, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$decorTint, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$typefaceCallbackFlow, singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1.$typefaceFlow, null), 3);
        return Unit.INSTANCE;
    }
}
