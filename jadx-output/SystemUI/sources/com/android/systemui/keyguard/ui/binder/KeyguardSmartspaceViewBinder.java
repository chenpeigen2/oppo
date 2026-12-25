package com.android.systemui.keyguard.ui.binder;

import android.content.res.Resources;
import android.view.View;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.keyguard.VRectF;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardSmartspaceViewBinder {
    public static final KeyguardSmartspaceViewBinder INSTANCE = new KeyguardSmartspaceViewBinder();
    private static final String TAG = "KeyguardSmartspaceViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
        final /* synthetic */ KeyguardClockViewModel $clockViewModel;
        final /* synthetic */ ConstraintLayout $keyguardRootView;
        final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C02951 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
            final /* synthetic */ KeyguardClockViewModel $clockViewModel;
            final /* synthetic */ ConstraintLayout $keyguardRootView;
            final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C02961 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$1$3, reason: invalid class name */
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
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$1$4, reason: invalid class name */
                public final class AnonymousClass4 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        this.$blueprintInteractor.refreshBlueprint(new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.SmartspaceVisibility, null, 8));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02961(KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, KeyguardClockViewModel keyguardClockViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02961(this.$smartspaceViewModel, this.$clockViewModel, this.$blueprintInteractor, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02961) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowCombine = FlowKt.combine(this.$smartspaceViewModel.isWeatherVisible(), this.$clockViewModel.getHasCustomWeatherDataDisplay(), AnonymousClass3.INSTANCE);
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$blueprintInteractor = keyguardBlueprintInteractor;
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C02971 implements FlowCollector {
                    public /* synthetic */ KeyguardBlueprintInteractor $blueprintInteractor;
                    public /* synthetic */ KeyguardClockViewModel $clockViewModel;
                    public /* synthetic */ ConstraintLayout $keyguardRootView;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ((Number) obj).intValue();
                        KeyguardSmartspaceViewBinder keyguardSmartspaceViewBinder = KeyguardSmartspaceViewBinder.INSTANCE;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        keyguardSmartspaceViewBinder.getClass();
                        Layer layer = (Layer) constraintLayout.findViewById(R.id.burn_in_layer);
                        if (layer != null) {
                            View viewRequireViewById = constraintLayout.requireViewById(R.id.bc_smartspace_view);
                            if (viewRequireViewById.getVisibility() == 0) {
                                layer.addView(viewRequireViewById);
                            } else {
                                layer.removeView(viewRequireViewById);
                            }
                        }
                        Layer burnInLayer = keyguardClockViewModel.getBurnInLayer();
                        if (burnInLayer != null) {
                            burnInLayer.updatePostLayout();
                        }
                        this.$blueprintInteractor.refreshBlueprint(new IntraBlueprintTransition.Config(IntraBlueprintTransition.Type.SmartspaceVisibility, null, 8));
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$blueprintInteractor = keyguardBlueprintInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                    return new AnonymousClass2(this.$keyguardRootView, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, continuation);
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
                        StateFlow bcSmartspaceVisibility = this.$smartspaceViewModel.getBcSmartspaceVisibility();
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        KeyguardBlueprintInteractor keyguardBlueprintInteractor = this.$blueprintInteractor;
                        C02971 c02971 = new C02971();
                        c02971.$keyguardRootView = constraintLayout;
                        c02971.$clockViewModel = keyguardClockViewModel;
                        c02971.$blueprintInteractor = keyguardBlueprintInteractor;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (bcSmartspaceVisibility.collect(c02971, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ int $smallViewId;
                final /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$3$3, reason: invalid class name and collision with other inner class name */
                final /* synthetic */ class C02983 extends AdaptedFunctionReference implements Function4 {
                    public static final C02983 INSTANCE = new C02983();

                    public C02983() {
                        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return new Triple(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()), Boxing.boxBoolean(((Boolean) obj3).booleanValue()));
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$3$4, reason: invalid class name */
                public final class AnonymousClass4 implements FlowCollector {
                    public /* synthetic */ KeyguardClockViewModel $clockViewModel;
                    public /* synthetic */ ConstraintLayout $keyguardRootView;
                    public /* synthetic */ int $smallViewId;
                    public /* synthetic */ KeyguardSmartspaceViewModel $smartspaceViewModel;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Triple triple = (Triple) obj;
                        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) triple.component3()).booleanValue();
                        if (zBooleanValue && (zBooleanValue2 || zBooleanValue3)) {
                            View viewFindViewById = constraintLayout.findViewById(this.$smallViewId);
                            if (viewFindViewById != null) {
                                viewFindViewById.setVisibility(8);
                            }
                            KeyguardSmartspaceViewBinder.INSTANCE.getClass();
                            Layer layer = (Layer) constraintLayout.findViewById(R.id.burn_in_layer);
                            if (layer != null && keyguardSmartspaceViewModel.isSmartspaceEnabled) {
                                layer.removeView(constraintLayout.requireViewById(R.id.date_smartspace_view));
                            }
                        } else {
                            KeyguardSmartspaceViewBinder.INSTANCE.getClass();
                            Layer layer2 = (Layer) constraintLayout.findViewById(R.id.burn_in_layer);
                            if (layer2 != null && keyguardSmartspaceViewModel.isSmartspaceEnabled) {
                                layer2.addView(constraintLayout.requireViewById(R.id.date_smartspace_view));
                            }
                        }
                        Layer burnInLayer = this.$clockViewModel.getBurnInLayer();
                        if (burnInLayer != null) {
                            burnInLayer.updatePostLayout();
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, int i, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$smallViewId = i;
                    this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$clockViewModel, this.$keyguardRootView, this.$smallViewId, this.$smartspaceViewModel, continuation);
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
                        Flow flowCombine = FlowKt.combine(this.$clockViewModel.isLargeClockVisible(), this.$clockViewModel.getShouldDateWeatherBeBelowLargeClock(), this.$clockViewModel.getHasCustomWeatherDataDisplay(), C02983.INSTANCE);
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        int i2 = this.$smallViewId;
                        KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                        KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$keyguardRootView = constraintLayout;
                        anonymousClass4.$smallViewId = i2;
                        anonymousClass4.$smartspaceViewModel = keyguardSmartspaceViewModel;
                        anonymousClass4.$clockViewModel = keyguardClockViewModel;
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ int $largeViewId;
                final /* synthetic */ int $smallViewId;
                final /* synthetic */ int $yBuffer;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$4$3, reason: invalid class name */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return new Triple(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()), VRectF.m6343boximpl(((VRectF) obj3).m6367unboximpl()));
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$4$4, reason: invalid class name and collision with other inner class name */
                public final class C02994 implements FlowCollector {
                    public /* synthetic */ ConstraintLayout $keyguardRootView;
                    public /* synthetic */ int $largeViewId;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ int $smallViewId;
                    public /* synthetic */ int $yBuffer;

                    public /* synthetic */ C02994(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                Triple triple = (Triple) obj;
                                ConstraintLayout constraintLayout = this.$keyguardRootView;
                                boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
                                long jM6367unboximpl = ((VRectF) triple.component3()).m6367unboximpl();
                                if (!zBooleanValue) {
                                    break;
                                } else {
                                    View viewFindViewById = constraintLayout.findViewById(this.$smallViewId);
                                    if (viewFindViewById != null) {
                                        viewFindViewById.setVisibility(8);
                                    }
                                    if (zBooleanValue2 && !VRectF.m6353equalsimpl0(jM6367unboximpl, VRectF.Companion.m6371getZEROqtTiCRM())) {
                                        View viewFindViewById2 = constraintLayout.findViewById(R.id.date_smartspace_view_large);
                                        int height = viewFindViewById2 != null ? viewFindViewById2.getHeight() : 0;
                                        View viewFindViewById3 = constraintLayout.findViewById(this.$largeViewId);
                                        if (viewFindViewById3 != null) {
                                            int i = this.$yBuffer;
                                            int height2 = viewFindViewById3.getHeight();
                                            viewFindViewById3.setTop((int) (VRectF.m6354getBottomimpl(jM6367unboximpl) + i + ((height - height2) / 2)));
                                            viewFindViewById3.setBottom(viewFindViewById3.getTop() + height2);
                                        }
                                        break;
                                    }
                                }
                                break;
                            default:
                                Triple triple2 = (Triple) obj;
                                ConstraintLayout constraintLayout2 = this.$keyguardRootView;
                                boolean zBooleanValue3 = ((Boolean) triple2.component1()).booleanValue();
                                boolean zBooleanValue4 = ((Boolean) triple2.component2()).booleanValue();
                                long jM6367unboximpl2 = ((VRectF) triple2.component3()).m6367unboximpl();
                                if (!zBooleanValue3) {
                                    View viewFindViewById4 = constraintLayout2.findViewById(this.$smallViewId);
                                    if (viewFindViewById4 != null) {
                                        viewFindViewById4.setVisibility(8);
                                    }
                                    if (!zBooleanValue4 && !VRectF.m6353equalsimpl0(jM6367unboximpl2, VRectF.Companion.m6371getZEROqtTiCRM())) {
                                        View viewFindViewById5 = constraintLayout2.findViewById(this.$largeViewId);
                                        if (viewFindViewById5 != null) {
                                            int i2 = this.$yBuffer;
                                            int width = viewFindViewById5.getWidth();
                                            if (viewFindViewById5.isLayoutRtl()) {
                                                viewFindViewById5.setRight((int) (VRectF.m6357getLeftimpl(jM6367unboximpl2) - i2));
                                                viewFindViewById5.setLeft(viewFindViewById5.getRight() - width);
                                            } else {
                                                viewFindViewById5.setLeft((int) (VRectF.m6358getRightimpl(jM6367unboximpl2) + i2));
                                                viewFindViewById5.setRight(viewFindViewById5.getLeft() + width);
                                            }
                                        }
                                        break;
                                    }
                                } else {
                                    break;
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, int i, int i2, int i3, Continuation continuation) {
                    super(2, continuation);
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$smallViewId = i;
                    this.$largeViewId = i2;
                    this.$yBuffer = i3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$clockViewModel, this.$keyguardRootView, this.$smallViewId, this.$largeViewId, this.$yBuffer, continuation);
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
                        Flow flowCombine = FlowKt.combine(this.$clockViewModel.isLargeClockVisible(), this.$clockViewModel.getShouldDateWeatherBeBelowLargeClock(), this.$clockViewModel.getClockEventController().getLargeClockBounds(), AnonymousClass3.INSTANCE);
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        int i2 = this.$smallViewId;
                        int i3 = this.$largeViewId;
                        int i4 = this.$yBuffer;
                        C02994 c02994 = new C02994(0);
                        c02994.$keyguardRootView = constraintLayout;
                        c02994.$smallViewId = i2;
                        c02994.$largeViewId = i3;
                        c02994.$yBuffer = i4;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c02994, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardClockViewModel $clockViewModel;
                final /* synthetic */ ConstraintLayout $keyguardRootView;
                final /* synthetic */ int $largeViewId;
                final /* synthetic */ int $smallViewId;
                final /* synthetic */ int $xBuffer;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSmartspaceViewBinder$bind$1$1$5$3, reason: invalid class name */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return new Triple(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()), VRectF.m6343boximpl(((VRectF) obj3).m6367unboximpl()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardClockViewModel keyguardClockViewModel, ConstraintLayout constraintLayout, int i, int i2, int i3, Continuation continuation) {
                    super(2, continuation);
                    this.$clockViewModel = keyguardClockViewModel;
                    this.$keyguardRootView = constraintLayout;
                    this.$largeViewId = i;
                    this.$smallViewId = i2;
                    this.$xBuffer = i3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$clockViewModel, this.$keyguardRootView, this.$largeViewId, this.$smallViewId, this.$xBuffer, continuation);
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
                        Flow flowCombine = FlowKt.combine(this.$clockViewModel.isLargeClockVisible(), this.$clockViewModel.getShouldDateWeatherBeBelowSmallClock(), this.$clockViewModel.getClockEventController().getSmallClockBounds(), AnonymousClass3.INSTANCE);
                        ConstraintLayout constraintLayout = this.$keyguardRootView;
                        int i3 = this.$largeViewId;
                        int i4 = this.$smallViewId;
                        int i5 = this.$xBuffer;
                        AnonymousClass4.C02994 c02994 = new AnonymousClass4.C02994(i2);
                        c02994.$keyguardRootView = constraintLayout;
                        c02994.$smallViewId = i3;
                        c02994.$largeViewId = i4;
                        c02994.$yBuffer = i5;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowCombine.collect(c02994, this) == coroutine_suspended) {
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
            public C02951(ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
                super(2, continuation);
                this.$keyguardRootView = constraintLayout;
                this.$smartspaceViewModel = keyguardSmartspaceViewModel;
                this.$clockViewModel = keyguardClockViewModel;
                this.$blueprintInteractor = keyguardBlueprintInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                ConstraintLayout constraintLayout = this.$keyguardRootView;
                KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                C02951 c02951 = new C02951(constraintLayout, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, continuation);
                c02951.L$0 = obj;
                return c02951;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02951) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#clockViewModel.hasCustomWeatherDataDisplay", null, null, new C02961(this.$smartspaceViewModel, this.$clockViewModel, this.$blueprintInteractor, null), 6);
                KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#smartspaceViewModel.bcSmartspaceVisibility", null, null, new AnonymousClass2(this.$keyguardRootView, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, null), 6);
                int dimensionPixelSize = this.$keyguardRootView.getContext().getResources().getDimensionPixelSize(R.dimen.smartspace_padding_horizontal);
                int dimensionPixelSize2 = this.$keyguardRootView.getContext().getResources().getDimensionPixelSize(R.dimen.smartspace_padding_vertical);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#smartspaceViewModel.isLargeClockVisible", null, null, new AnonymousClass3(this.$clockViewModel, this.$keyguardRootView, R.id.date_smartspace_view, this.$smartspaceViewModel, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#clockEventController.largeClockBounds", null, null, new AnonymousClass4(this.$clockViewModel, this.$keyguardRootView, R.id.date_smartspace_view, R.id.date_smartspace_view_large, dimensionPixelSize2, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSmartspaceViewBinder#clockEventController.smallClockBounds", null, null, new AnonymousClass5(this.$clockViewModel, this.$keyguardRootView, R.id.date_smartspace_view_large, R.id.date_smartspace_view, dimensionPixelSize, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConstraintLayout constraintLayout, KeyguardBlueprintInteractor keyguardBlueprintInteractor, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, Continuation continuation) {
            super(3, continuation);
            this.$keyguardRootView = constraintLayout;
            this.$smartspaceViewModel = keyguardSmartspaceViewModel;
            this.$clockViewModel = keyguardClockViewModel;
            this.$blueprintInteractor = keyguardBlueprintInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            ConstraintLayout constraintLayout = this.$keyguardRootView;
            KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
            KeyguardClockViewModel keyguardClockViewModel = this.$clockViewModel;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(constraintLayout, this.$blueprintInteractor, keyguardClockViewModel, keyguardSmartspaceViewModel, (Continuation) obj3);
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
                ConstraintLayout constraintLayout = this.$keyguardRootView;
                KeyguardSmartspaceViewModel keyguardSmartspaceViewModel = this.$smartspaceViewModel;
                C02951 c02951 = new C02951(constraintLayout, this.$blueprintInteractor, this.$clockViewModel, keyguardSmartspaceViewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02951, this) == coroutine_suspended) {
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

    public static final DisposableHandle bind(ConstraintLayout constraintLayout, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, KeyguardBlueprintInteractor keyguardBlueprintInteractor) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass1(constraintLayout, keyguardBlueprintInteractor, keyguardClockViewModel, keyguardSmartspaceViewModel, null), 3);
    }
}
