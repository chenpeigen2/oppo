package com.android.systemui.keyguard.ui.binder;

import android.content.res.ColorStateList;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardIndicationAreaViewModel;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.phone.KeyguardIndicationTextView;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardIndicationAreaBinder$bind$disposableHandle$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
    final /* synthetic */ KeyguardIndicationController $indicationController;
    final /* synthetic */ KeyguardIndicationTextView $indicationText;
    final /* synthetic */ KeyguardIndicationTextView $indicationTextBottom;
    final /* synthetic */ ViewGroup $view;
    final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
        final /* synthetic */ KeyguardIndicationController $indicationController;
        final /* synthetic */ KeyguardIndicationTextView $indicationText;
        final /* synthetic */ KeyguardIndicationTextView $indicationTextBottom;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C02641 extends SuspendLambda implements Function2 {
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C02651 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ Object $view;

                public /* synthetic */ C02651(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            ((ViewGroup) this.$view).setTranslationX(((Number) obj).floatValue());
                            break;
                        case 1:
                            int iIntValue = ((Number) obj).intValue();
                            ((ViewGroup) this.$view).setPadding(iIntValue, 0, iIntValue, 0);
                            break;
                        case 2:
                            ((ViewGroup) this.$view).setTranslationY(((Number) obj).floatValue());
                            break;
                        default:
                            ((KeyguardIndicationController) this.$view).setVisible(((Boolean) obj).booleanValue());
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02641(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, ViewGroup viewGroup, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardIndicationAreaViewModel;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02641(this.$viewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02641) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow indicationAreaTranslationX = this.$viewModel.getIndicationAreaTranslationX();
                    ViewGroup viewGroup = this.$view;
                    C02651 c02651 = new C02651(0);
                    c02651.$view = viewGroup;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (indicationAreaTranslationX.collect(c02651, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$2, reason: invalid class name and collision with other inner class name */
            final class C02662 extends SuspendLambda implements Function3 {
                /* synthetic */ int I$0;
                /* synthetic */ boolean Z$0;
                int label;

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    int iIntValue = ((Number) obj2).intValue();
                    C02662 c02662 = new C02662(3, (Continuation) obj3);
                    c02662.Z$0 = zBooleanValue;
                    c02662.I$0 = iIntValue;
                    return c02662.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean z = this.Z$0;
                    int i = this.I$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (!z) {
                        i = 0;
                    }
                    return Boxing.boxInt(i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ViewGroup viewGroup, KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, Continuation continuation, MutableStateFlow mutableStateFlow) {
                super(2, continuation);
                this.$viewModel = keyguardIndicationAreaViewModel;
                this.$configurationBasedDimensions = mutableStateFlow;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$view, this.$viewModel, continuation, this.$configurationBasedDimensions);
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
                    Flow flowIsIndicationAreaPadded = this.$viewModel.isIndicationAreaPadded();
                    MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                    KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1 keyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1 = new KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1(0);
                    keyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = mutableStateFlow;
                    VarHandle.storeStoreFence();
                    Flow flowCombine = FlowKt.combine(flowIsIndicationAreaPadded, keyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1, new C02662(3, null));
                    ViewGroup viewGroup = this.$view;
                    C02641.C02651 c02651 = new C02641.C02651(i2);
                    c02651.$view = viewGroup;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowCombine.collect(c02651, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ViewGroup viewGroup, KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, Continuation continuation, MutableStateFlow mutableStateFlow) {
                super(2, continuation);
                this.$configurationBasedDimensions = mutableStateFlow;
                this.$viewModel = keyguardIndicationAreaViewModel;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                return new AnonymousClass3(this.$view, this.$viewModel, continuation, mutableStateFlow);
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
                    MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                    KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1 keyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1 = new KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1(i2);
                    keyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = mutableStateFlow;
                    VarHandle.storeStoreFence();
                    Flow flowTransformLatest = FlowKt.transformLatest(keyguardIndicationAreaBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$map$1, new KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$3$invokeSuspend$$inlined$flatMapLatest$1(null, this.$viewModel));
                    ViewGroup viewGroup = this.$view;
                    C02641.C02651 c02651 = new C02641.C02651(2);
                    c02651.$view = viewGroup;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowTransformLatest.collect(c02651, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
            final /* synthetic */ KeyguardIndicationTextView $indicationText;
            final /* synthetic */ KeyguardIndicationTextView $indicationTextBottom;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$4$1, reason: invalid class name and collision with other inner class name */
            public final class C02671 implements FlowCollector {
                public /* synthetic */ KeyguardIndicationTextView $indicationText;
                public /* synthetic */ KeyguardIndicationTextView $indicationTextBottom;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    KeyguardIndicationAreaBinder.ConfigurationBasedDimensions configurationBasedDimensions = (KeyguardIndicationAreaBinder.ConfigurationBasedDimensions) obj;
                    KeyguardIndicationTextView keyguardIndicationTextView = this.$indicationText;
                    if (keyguardIndicationTextView != null) {
                        keyguardIndicationTextView.setTextSize(0, configurationBasedDimensions.getIndicationTextSizePx());
                    }
                    KeyguardIndicationTextView keyguardIndicationTextView2 = this.$indicationTextBottom;
                    if (keyguardIndicationTextView2 != null) {
                        keyguardIndicationTextView2.setTextSize(0, configurationBasedDimensions.getIndicationTextSizePx());
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(MutableStateFlow mutableStateFlow, KeyguardIndicationTextView keyguardIndicationTextView, KeyguardIndicationTextView keyguardIndicationTextView2, Continuation continuation) {
                super(2, continuation);
                this.$configurationBasedDimensions = mutableStateFlow;
                this.$indicationText = keyguardIndicationTextView;
                this.$indicationTextBottom = keyguardIndicationTextView2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, continuation);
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
                    MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                    KeyguardIndicationTextView keyguardIndicationTextView = this.$indicationText;
                    KeyguardIndicationTextView keyguardIndicationTextView2 = this.$indicationTextBottom;
                    C02671 c02671 = new C02671();
                    c02671.$indicationText = keyguardIndicationTextView;
                    c02671.$indicationTextBottom = keyguardIndicationTextView2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (mutableStateFlow.collect(c02671, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$5, reason: invalid class name */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ MutableStateFlow $configurationBasedDimensions;
            final /* synthetic */ KeyguardIndicationController $indicationController;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$5$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: classes2.dex */
            public final class C02681 implements FlowCollector {
                public /* synthetic */ MutableStateFlow $configurationBasedDimensions;
                public /* synthetic */ KeyguardIndicationController $indicationController;
                public /* synthetic */ ViewGroup $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                    KeyguardIndicationAreaBinder keyguardIndicationAreaBinder = KeyguardIndicationAreaBinder.INSTANCE;
                    ViewGroup viewGroup = this.$view;
                    keyguardIndicationAreaBinder.getClass();
                    mutableStateFlow.setValue(new KeyguardIndicationAreaBinder.ConfigurationBasedDimensions(viewGroup.getResources().getDimensionPixelOffset(R.dimen.default_burn_in_prevention_offset), viewGroup.getResources().getDimensionPixelOffset(R.dimen.keyguard_indication_area_padding), viewGroup.getResources().getDimensionPixelSize(R.dimen.kgd_indication_text_size)));
                    KeyguardIndicationController keyguardIndicationController = this.$indicationController;
                    keyguardIndicationController.mInitialTextColorState = ColorStateList.valueOf(Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, keyguardIndicationController.mContext));
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, MutableStateFlow mutableStateFlow, ViewGroup viewGroup, KeyguardIndicationController keyguardIndicationController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardIndicationAreaViewModel;
                this.$configurationBasedDimensions = mutableStateFlow;
                this.$view = viewGroup;
                this.$indicationController = keyguardIndicationController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$viewModel, this.$configurationBasedDimensions, this.$view, this.$indicationController, continuation);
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
                    Flow configurationChange = this.$viewModel.getConfigurationChange();
                    MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
                    ViewGroup viewGroup = this.$view;
                    KeyguardIndicationController keyguardIndicationController = this.$indicationController;
                    C02681 c02681 = new C02681();
                    c02681.$configurationBasedDimensions = mutableStateFlow;
                    c02681.$view = viewGroup;
                    c02681.$indicationController = keyguardIndicationController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (configurationChange.collect(c02681, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder$bind$disposableHandle$1$1$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardIndicationController $indicationController;
            final /* synthetic */ KeyguardIndicationAreaViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, KeyguardIndicationController keyguardIndicationController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardIndicationAreaViewModel;
                this.$indicationController = keyguardIndicationController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.$viewModel, this.$indicationController, continuation);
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
                    Flow visible = this.$viewModel.getVisible();
                    KeyguardIndicationController keyguardIndicationController = this.$indicationController;
                    C02641.C02651 c02651 = new C02641.C02651(3);
                    c02651.$view = keyguardIndicationController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (visible.collect(c02651, this) == coroutine_suspended) {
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
        public AnonymousClass1(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, ViewGroup viewGroup, MutableStateFlow mutableStateFlow, KeyguardIndicationTextView keyguardIndicationTextView, KeyguardIndicationTextView keyguardIndicationTextView2, KeyguardIndicationController keyguardIndicationController, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = keyguardIndicationAreaViewModel;
            this.$view = viewGroup;
            this.$configurationBasedDimensions = mutableStateFlow;
            this.$indicationText = keyguardIndicationTextView;
            this.$indicationTextBottom = keyguardIndicationTextView2;
            this.$indicationController = keyguardIndicationController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$view, this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, this.$indicationController, continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.indicationAreaTranslationX", null, null, new C02641(this.$viewModel, this.$view, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.isIndicationAreaPadded", null, null, new AnonymousClass2(this.$view, this.$viewModel, null, this.$configurationBasedDimensions), 6);
            MutableStateFlow mutableStateFlow = this.$configurationBasedDimensions;
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.indicationAreaTranslationY", null, null, new AnonymousClass3(this.$view, this.$viewModel, null, mutableStateFlow), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#indicationText.setTextSize", null, null, new AnonymousClass4(this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.configurationChange", null, null, new AnonymousClass5(this.$viewModel, this.$configurationBasedDimensions, this.$view, this.$indicationController, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardIndicationAreaBinder#viewModel.visible", null, null, new AnonymousClass6(this.$viewModel, this.$indicationController, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardIndicationAreaBinder$bind$disposableHandle$1(KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, ViewGroup viewGroup, MutableStateFlow mutableStateFlow, KeyguardIndicationTextView keyguardIndicationTextView, KeyguardIndicationTextView keyguardIndicationTextView2, KeyguardIndicationController keyguardIndicationController, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = keyguardIndicationAreaViewModel;
        this.$view = viewGroup;
        this.$configurationBasedDimensions = mutableStateFlow;
        this.$indicationText = keyguardIndicationTextView;
        this.$indicationTextBottom = keyguardIndicationTextView2;
        this.$indicationController = keyguardIndicationController;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardIndicationAreaBinder$bind$disposableHandle$1 keyguardIndicationAreaBinder$bind$disposableHandle$1 = new KeyguardIndicationAreaBinder$bind$disposableHandle$1(this.$viewModel, this.$view, this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, this.$indicationController, (Continuation) obj3);
        keyguardIndicationAreaBinder$bind$disposableHandle$1.L$0 = (LifecycleOwner) obj;
        return keyguardIndicationAreaBinder$bind$disposableHandle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$view, this.$configurationBasedDimensions, this.$indicationText, this.$indicationTextBottom, this.$indicationController, null);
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
