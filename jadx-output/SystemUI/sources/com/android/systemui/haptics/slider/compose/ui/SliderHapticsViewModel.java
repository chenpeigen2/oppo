package com.android.systemui.haptics.slider.compose.ui;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.unit.VelocityKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderDragVelocityProvider;
import com.android.systemui.haptics.slider.SliderEventType;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackProvider;
import com.android.systemui.haptics.slider.SliderStateProducer;
import com.android.systemui.haptics.slider.SliderStateTracker;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.time.SystemClock;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SliderHapticsViewModel extends ExclusiveActivatable {
    private final SliderDragVelocityProvider dragVelocityProvider;
    private final InteractionSource interactionSource;
    public final long maxVelocity;
    private final Orientation orientation;
    private final SliderHapticFeedbackConfig sliderHapticFeedbackConfig;
    private final SliderHapticFeedbackProvider sliderHapticFeedbackProvider;
    private final ClosedFloatingPointRange sliderRange;
    private final SliderStateProducer sliderStateProducer;
    private SliderStateTracker sliderTracker;
    private final SeekableSliderTrackerConfig sliderTrackerConfig;
    public float startingProgress;
    private SliderEventType currentSliderEventType = SliderEventType.NOTHING;
    private final VelocityTracker velocityTracker = new VelocityTracker();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SliderHapticsViewModel create(InteractionSource interactionSource, ClosedFloatingPointRange closedFloatingPointRange, Orientation orientation, SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SeekableSliderTrackerConfig seekableSliderTrackerConfig);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SliderHapticsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SliderHapticsViewModel sliderHapticsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sliderHapticsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
                SliderHapticsViewModel sliderHapticsViewModel = this.this$0;
                sliderHapticsViewModel.sliderTracker = new SliderStateTracker(sliderHapticsViewModel.sliderHapticFeedbackProvider, this.this$0.sliderStateProducer, coroutineScope, this.this$0.sliderTrackerConfig);
                SliderStateTracker sliderStateTracker = this.this$0.sliderTracker;
                if (sliderStateTracker != null) {
                    sliderStateTracker.startTracking();
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C01932 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SliderHapticsViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel$onActivated$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ SliderHapticsViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    SliderHapticsViewModel sliderHapticsViewModel = this.this$0;
                    if (((Interaction) obj) instanceof DragInteraction.Start) {
                        SliderEventType sliderEventType = SliderEventType.NOTHING;
                        SliderHapticsViewModel.access$setCurrentSliderEventType$p(sliderHapticsViewModel);
                        sliderHapticsViewModel.sliderStateProducer.onStartTracking(true);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01932(SliderHapticsViewModel sliderHapticsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = sliderHapticsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01932(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01932) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow interactions = ((MutableInteractionSourceImpl) this.this$0.interactionSource).getInteractions();
                    SliderHapticsViewModel sliderHapticsViewModel = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = sliderHapticsViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (interactions.collect(anonymousClass1, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SliderHapticsViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "SliderHapticsViewModel#SliderStateTracker", null, null, new AnonymousClass1(SliderHapticsViewModel.this, null), 6);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, "SliderHapticsViewModel#InteractionSource", null, null, new C01932(SliderHapticsViewModel.this, null), 6);
        }
    }

    public SliderHapticsViewModel(InteractionSource interactionSource, ClosedFloatingPointRange closedFloatingPointRange, Orientation orientation, SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SeekableSliderTrackerConfig seekableSliderTrackerConfig, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock) {
        this.interactionSource = interactionSource;
        this.sliderRange = closedFloatingPointRange;
        this.orientation = orientation;
        this.sliderHapticFeedbackConfig = sliderHapticFeedbackConfig;
        this.sliderTrackerConfig = seekableSliderTrackerConfig;
        this.maxVelocity = VelocityKt.Velocity(sliderHapticFeedbackConfig.getMaxVelocityToScale(), sliderHapticFeedbackConfig.getMaxVelocityToScale());
        SliderHapticsViewModel$dragVelocityProvider$1 sliderHapticsViewModel$dragVelocityProvider$1 = new SliderHapticsViewModel$dragVelocityProvider$1();
        sliderHapticsViewModel$dragVelocityProvider$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dragVelocityProvider = sliderHapticsViewModel$dragVelocityProvider$1;
        this.sliderStateProducer = new SliderStateProducer();
        this.sliderHapticFeedbackProvider = new SliderHapticFeedbackProvider(vibratorHelper, mSDLPlayer, sliderHapticsViewModel$dragVelocityProvider$1, sliderHapticFeedbackConfig, systemClock);
    }

    public static final /* synthetic */ void access$setCurrentSliderEventType$p(SliderHapticsViewModel sliderHapticsViewModel) {
        sliderHapticsViewModel.currentSliderEventType = SliderEventType.STARTED_TRACKING_TOUCH;
    }

    public final void addVelocityDataPoint(float f) {
        long jFloatToRawIntBits;
        float fNormalize = normalize(f);
        VelocityTracker velocityTracker = this.velocityTracker;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            float f2 = fNormalize - this.startingProgress;
            jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
        } else if (iOrdinal != 1) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        } else {
            jFloatToRawIntBits = (Float.floatToRawIntBits(fNormalize - this.startingProgress) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        }
        velocityTracker.m3809addPositionUv8p0NA(jCurrentTimeMillis, jFloatToRawIntBits);
    }

    public final SliderEventType getCurrentSliderEventType() {
        return this.currentSliderEventType;
    }

    public final float normalize(float f) {
        float fFloatValue = f - ((Number) this.sliderRange.getStart()).floatValue();
        ClosedFloatingPointRange closedFloatingPointRange = this.sliderRange;
        return RangesKt___RangesKt.coerceIn(fFloatValue / (((Number) closedFloatingPointRange.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRange.getStart()).floatValue()), 0.0f, 1.0f);
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onDeactivated(Continuation continuation) {
        SliderStateTracker sliderStateTracker = this.sliderTracker;
        if (sliderStateTracker != null) {
            sliderStateTracker.stopTracking();
        }
        this.sliderTracker = null;
        this.velocityTracker.resetTracking();
        return Unit.INSTANCE;
    }

    public final void onValueChange(float f) {
        float fNormalize = normalize(f);
        int iOrdinal = this.currentSliderEventType.ordinal();
        if (iOrdinal == 0) {
            this.currentSliderEventType = SliderEventType.STARTED_TRACKING_PROGRAM;
            this.startingProgress = fNormalize;
            this.sliderStateProducer.resetWithProgress(fNormalize);
            this.sliderStateProducer.onStartTracking(false);
            return;
        }
        if (iOrdinal == 1) {
            this.startingProgress = fNormalize;
            this.currentSliderEventType = SliderEventType.PROGRESS_CHANGE_BY_USER;
            this.sliderStateProducer.onProgressChanged(fNormalize, true);
            return;
        }
        if (iOrdinal == 2) {
            this.startingProgress = fNormalize;
            this.currentSliderEventType = SliderEventType.PROGRESS_CHANGE_BY_PROGRAM;
            this.sliderStateProducer.onProgressChanged(fNormalize, false);
        } else if (iOrdinal == 3) {
            addVelocityDataPoint(f);
            this.currentSliderEventType = SliderEventType.PROGRESS_CHANGE_BY_USER;
            this.sliderStateProducer.onProgressChanged(fNormalize, true);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            addVelocityDataPoint(f);
            this.currentSliderEventType = SliderEventType.PROGRESS_CHANGE_BY_PROGRAM;
            this.sliderStateProducer.onProgressChanged(fNormalize, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onValueChangeEnded() {
        /*
            r3 = this;
            com.android.systemui.haptics.slider.SliderEventType r0 = r3.currentSliderEventType
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == r1) goto L1a
            r2 = 2
            if (r0 == r2) goto L13
            r2 = 3
            if (r0 == r2) goto L1a
            r1 = 4
            if (r0 == r1) goto L13
            goto L1f
        L13:
            com.android.systemui.haptics.slider.SliderStateProducer r0 = r3.sliderStateProducer
            r1 = 0
            r0.onStopTracking(r1)
            goto L1f
        L1a:
            com.android.systemui.haptics.slider.SliderStateProducer r0 = r3.sliderStateProducer
            r0.onStopTracking(r1)
        L1f:
            com.android.systemui.haptics.slider.SliderEventType r0 = com.android.systemui.haptics.slider.SliderEventType.NOTHING
            r3.currentSliderEventType = r0
            androidx.compose.ui.input.pointer.util.VelocityTracker r3 = r3.velocityTracker
            r3.resetTracking()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel.onValueChangeEnded():void");
    }
}
