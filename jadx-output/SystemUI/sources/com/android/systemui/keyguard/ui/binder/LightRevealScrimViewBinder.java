package com.android.systemui.keyguard.ui.binder;

import android.animation.ValueAnimator;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.ui.viewmodel.LightRevealScrimViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.LightRevealEffect;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.wallpapers.ui.viewmodel.WallpaperViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LightRevealScrimViewBinder {
    public static final LightRevealScrimViewBinder INSTANCE = new LightRevealScrimViewBinder();
    private static final String TAG = "LightRevealScrimViewBinder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ LightRevealScrim $revealScrim;
        final /* synthetic */ LightRevealScrimViewModel $viewModel;
        final /* synthetic */ WallpaperViewModel $wallpaperViewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C03041 extends SuspendLambda implements Function2 {
            final /* synthetic */ LightRevealScrim $revealScrim;
            final /* synthetic */ LightRevealScrimViewModel $viewModel;
            final /* synthetic */ WallpaperViewModel $wallpaperViewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C03051 extends SuspendLambda implements Function2 {
                final /* synthetic */ LightRevealScrimViewModel $viewModel;
                final /* synthetic */ WallpaperViewModel $wallpaperViewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03051(WallpaperViewModel wallpaperViewModel, LightRevealScrimViewModel lightRevealScrimViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$wallpaperViewModel = wallpaperViewModel;
                    this.$viewModel = lightRevealScrimViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C03051(this.$wallpaperViewModel, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03051) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow wallpaperSupportsAmbientMode = this.$wallpaperViewModel.getWallpaperSupportsAmbientMode();
                        LightRevealScrimViewModel lightRevealScrimViewModel = this.$viewModel;
                        AnonymousClass3.C03071 c03071 = new AnonymousClass3.C03071(2);
                        c03071.$revealScrim = lightRevealScrimViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (wallpaperSupportsAmbientMode.collect(c03071, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ LightRevealScrim $revealScrim;
                final /* synthetic */ LightRevealScrimViewModel $viewModel;
                Object L$0;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$2$1, reason: invalid class name and collision with other inner class name */
                public final class C03061 implements FlowCollector {
                    public /* synthetic */ Ref$ObjectRef $animator;
                    public /* synthetic */ LightRevealScrim $revealScrim;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r4v7, types: [T, android.animation.ValueAnimator] */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Pair pair = (Pair) obj;
                        LightRevealScrim lightRevealScrim = this.$revealScrim;
                        float fFloatValue = ((Number) pair.component1()).floatValue();
                        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                        Ref$ObjectRef ref$ObjectRef = this.$animator;
                        ValueAnimator valueAnimator = (ValueAnimator) ref$ObjectRef.element;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (zBooleanValue) {
                            ?? OfFloat = ValueAnimator.ofFloat(lightRevealScrim.getAlpha(), fFloatValue);
                            OfFloat.setStartDelay(333L);
                            OfFloat.setDuration(733L);
                            OfFloat.setInterpolator(Interpolators.ALPHA_IN);
                            LightRevealScrimViewBinder$bind$1$1$2$1$1$1 lightRevealScrimViewBinder$bind$1$1$2$1$1$1 = new LightRevealScrimViewBinder$bind$1$1$2$1$1$1();
                            lightRevealScrimViewBinder$bind$1$1$2$1$1$1.$revealScrim = lightRevealScrim;
                            VarHandle.storeStoreFence();
                            OfFloat.addUpdateListener(lightRevealScrimViewBinder$bind$1$1$2$1$1$1);
                            OfFloat.start();
                            ref$ObjectRef.element = OfFloat;
                        } else {
                            lightRevealScrim.setAlpha(fFloatValue);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = lightRevealScrimViewModel;
                    this.$revealScrim = lightRevealScrim;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$revealScrim, continuation);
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
                        Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                        Flow maxAlpha = this.$viewModel.getMaxAlpha();
                        LightRevealScrim lightRevealScrim = this.$revealScrim;
                        C03061 c03061 = new C03061();
                        c03061.$animator = ref$ObjectRefM;
                        c03061.$revealScrim = lightRevealScrim;
                        VarHandle.storeStoreFence();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                        this.label = 1;
                        if (maxAlpha.collect(c03061, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ LightRevealScrim $revealScrim;
                final /* synthetic */ LightRevealScrimViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$3$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C03071 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $revealScrim;

                    public /* synthetic */ C03071(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((LightRevealScrim) this.$revealScrim).setRevealAmount(((Number) obj).floatValue());
                                break;
                            case 1:
                                ((LightRevealScrim) this.$revealScrim).setRevealEffect((LightRevealEffect) obj);
                                break;
                            default:
                                ((LightRevealScrimViewModel) this.$revealScrim).setWallpaperSupportsAmbientMode(((Boolean) obj).booleanValue());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = lightRevealScrimViewModel;
                    this.$revealScrim = lightRevealScrim;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$revealScrim, continuation);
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
                        Flow revealAmount = this.$viewModel.getRevealAmount();
                        LightRevealScrim lightRevealScrim = this.$revealScrim;
                        C03071 c03071 = new C03071(0);
                        c03071.$revealScrim = lightRevealScrim;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (revealAmount.collect(c03071, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder$bind$1$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ LightRevealScrim $revealScrim;
                final /* synthetic */ LightRevealScrimViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = lightRevealScrimViewModel;
                    this.$revealScrim = lightRevealScrim;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$revealScrim, continuation);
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
                        Flow lightRevealEffect = this.$viewModel.getLightRevealEffect();
                        LightRevealScrim lightRevealScrim = this.$revealScrim;
                        AnonymousClass3.C03071 c03071 = new AnonymousClass3.C03071(i2);
                        c03071.$revealScrim = lightRevealScrim;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (lightRevealEffect.collect(c03071, this) == coroutine_suspended) {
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
            public C03041(WallpaperViewModel wallpaperViewModel, LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
                super(2, continuation);
                this.$wallpaperViewModel = wallpaperViewModel;
                this.$viewModel = lightRevealScrimViewModel;
                this.$revealScrim = lightRevealScrim;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03041 c03041 = new C03041(this.$wallpaperViewModel, this.$viewModel, this.$revealScrim, continuation);
                c03041.L$0 = obj;
                return c03041;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03041) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, "LightRevealScrimViewBinder#wallpaperViewModel.wallpaperSupportsAmbientMode", null, null, new C03051(this.$wallpaperViewModel, this.$viewModel, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "LightRevealScrimViewBinder#viewModel.maxAlpha", null, null, new AnonymousClass2(this.$viewModel, this.$revealScrim, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "LightRevealScrimViewBinder#viewModel.revealAmount", null, null, new AnonymousClass3(this.$viewModel, this.$revealScrim, null), 6);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "LightRevealScrimViewBinder#viewModel.lightRevealEffect", null, null, new AnonymousClass4(this.$viewModel, this.$revealScrim, null), 6);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WallpaperViewModel wallpaperViewModel, LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, Continuation continuation) {
            super(3, continuation);
            this.$wallpaperViewModel = wallpaperViewModel;
            this.$viewModel = lightRevealScrimViewModel;
            this.$revealScrim = lightRevealScrim;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$wallpaperViewModel, this.$viewModel, this.$revealScrim, (Continuation) obj3);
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
                C03041 c03041 = new C03041(this.$wallpaperViewModel, this.$viewModel, this.$revealScrim, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03041, this) == coroutine_suspended) {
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

    public static final void bind(LightRevealScrim lightRevealScrim, LightRevealScrimViewModel lightRevealScrimViewModel, WallpaperViewModel wallpaperViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(lightRevealScrim, null, new AnonymousClass1(wallpaperViewModel, lightRevealScrimViewModel, lightRevealScrim, null), 3);
    }
}
