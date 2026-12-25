package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableState;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BrightnessSliderKt$BrightnessSlider$8$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $iconActiveAlphaAnimatable;
    final /* synthetic */ Animatable $iconInactiveAlphaAnimatable;
    final /* synthetic */ MutableState $showIconActive$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.brightness.ui.compose.BrightnessSliderKt$BrightnessSlider$8$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Animatable $iconActiveAlphaAnimatable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Animatable animatable, Continuation continuation) {
            super(2, continuation);
            this.$iconActiveAlphaAnimatable = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$iconActiveAlphaAnimatable, continuation);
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
                Animatable animatable = this.$iconActiveAlphaAnimatable;
                this.label = 1;
                if (Animatable.animateTo$default(animatable, Boxing.boxFloat(1.0f), AnimationSpecs.INSTANCE.getIconAppearSpec(), null, null, this, 12) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.brightness.ui.compose.BrightnessSliderKt$BrightnessSlider$8$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Animatable $iconInactiveAlphaAnimatable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Animatable animatable, Continuation continuation) {
            super(2, continuation);
            this.$iconInactiveAlphaAnimatable = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$iconInactiveAlphaAnimatable, continuation);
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
                Animatable animatable = this.$iconInactiveAlphaAnimatable;
                this.label = 1;
                if (Animatable.animateTo$default(animatable, Boxing.boxFloat(0.0f), AnimationSpecs.INSTANCE.getIconDisappearSpec(), null, null, this, 12) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.brightness.ui.compose.BrightnessSliderKt$BrightnessSlider$8$1$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Animatable $iconActiveAlphaAnimatable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Animatable animatable, Continuation continuation) {
            super(2, continuation);
            this.$iconActiveAlphaAnimatable = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$iconActiveAlphaAnimatable, continuation);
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
                Animatable animatable = this.$iconActiveAlphaAnimatable;
                this.label = 1;
                if (Animatable.animateTo$default(animatable, Boxing.boxFloat(0.0f), AnimationSpecs.INSTANCE.getIconDisappearSpec(), null, null, this, 12) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.brightness.ui.compose.BrightnessSliderKt$BrightnessSlider$8$1$1$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Animatable $iconInactiveAlphaAnimatable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Animatable animatable, Continuation continuation) {
            super(2, continuation);
            this.$iconInactiveAlphaAnimatable = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.$iconInactiveAlphaAnimatable, continuation);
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
                Animatable animatable = this.$iconInactiveAlphaAnimatable;
                this.label = 1;
                if (Animatable.animateTo$default(animatable, Boxing.boxFloat(1.0f), AnimationSpecs.INSTANCE.getIconAppearSpec(), null, null, this, 12) == coroutine_suspended) {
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
    public BrightnessSliderKt$BrightnessSlider$8$1$1(MutableState mutableState, Animatable animatable, Animatable animatable2, Continuation continuation) {
        super(2, continuation);
        this.$showIconActive$delegate = mutableState;
        this.$iconActiveAlphaAnimatable = animatable;
        this.$iconInactiveAlphaAnimatable = animatable2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BrightnessSliderKt$BrightnessSlider$8$1$1 brightnessSliderKt$BrightnessSlider$8$1$1 = new BrightnessSliderKt$BrightnessSlider$8$1$1(this.$showIconActive$delegate, this.$iconActiveAlphaAnimatable, this.$iconInactiveAlphaAnimatable, continuation);
        brightnessSliderKt$BrightnessSlider$8$1$1.L$0 = obj;
        return brightnessSliderKt$BrightnessSlider$8$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BrightnessSliderKt$BrightnessSlider$8$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        if (((Boolean) this.$showIconActive$delegate.getValue()).booleanValue()) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$iconActiveAlphaAnimatable, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$iconInactiveAlphaAnimatable, null), 7);
        } else {
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$iconActiveAlphaAnimatable, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$iconInactiveAlphaAnimatable, null), 7);
        }
        return Unit.INSTANCE;
    }
}
