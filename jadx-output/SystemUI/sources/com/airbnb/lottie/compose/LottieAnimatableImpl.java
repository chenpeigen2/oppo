package com.airbnb.lottie.compose;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.airbnb.lottie.LottieComposition;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LottieAnimatableImpl implements LottieAnimatable {
    private final MutableState clipSpec$delegate;
    private final MutableState composition$delegate;
    private final State endProgress$delegate;
    private final State frameSpeed$delegate;
    private final State isAtEnd$delegate;
    private final MutableState isPlaying$delegate;
    private final MutableState iteration$delegate;
    private final MutableState iterations$delegate;
    private final MutableState lastFrameNanos$delegate;
    private final MutatorMutex mutex;
    private final MutableState progress$delegate;
    private final MutableState progressRaw$delegate;
    private final MutableState reverseOnRepeat$delegate;
    private final MutableState speed$delegate;
    private final MutableState useCompositionFrameRate$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ LottieCancellationBehavior $cancellationBehavior;
        final /* synthetic */ LottieClipSpec $clipSpec;
        final /* synthetic */ LottieComposition $composition;
        final /* synthetic */ boolean $continueFromPreviousAnimate;
        final /* synthetic */ float $initialProgress;
        final /* synthetic */ int $iteration;
        final /* synthetic */ int $iterations;
        final /* synthetic */ boolean $reverseOnRepeat;
        final /* synthetic */ float $speed;
        final /* synthetic */ boolean $useCompositionFrameRate;
        Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LottieCancellationBehavior $cancellationBehavior;
            final /* synthetic */ int $iteration;
            final /* synthetic */ int $iterations;
            final /* synthetic */ Job $parentJob;
            int I$0;
            int label;
            final /* synthetic */ LottieAnimatableImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1$WhenMappings */
            public abstract /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LottieCancellationBehavior.values().length];
                    try {
                        LottieCancellationBehavior lottieCancellationBehavior = LottieCancellationBehavior.Immediately;
                        iArr[1] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LottieCancellationBehavior lottieCancellationBehavior, Job job, int i, int i2, LottieAnimatableImpl lottieAnimatableImpl, Continuation continuation) {
                super(2, continuation);
                this.$cancellationBehavior = lottieCancellationBehavior;
                this.$parentJob = job;
                this.$iterations = i;
                this.$iteration = i2;
                this.this$0 = lottieAnimatableImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$cancellationBehavior, this.$parentJob, this.$iterations, this.$iteration, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0033 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L16
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L68
                Lf:
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                    r5 = 0
                    return r5
                L16:
                    kotlin.ResultKt.throwOnFailure(r6)
                L19:
                    com.airbnb.lottie.compose.LottieCancellationBehavior r6 = r5.$cancellationBehavior
                    int[] r1 = com.airbnb.lottie.compose.LottieAnimatableImpl.AnonymousClass2.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0
                    int r6 = r6.ordinal()
                    r6 = r1[r6]
                    if (r6 != r2) goto L33
                    kotlinx.coroutines.Job r6 = r5.$parentJob
                    boolean r6 = r6.isActive()
                    if (r6 == 0) goto L30
                    int r6 = r5.$iterations
                    goto L35
                L30:
                    int r6 = r5.$iteration
                    goto L35
                L33:
                    int r6 = r5.$iterations
                L35:
                    com.airbnb.lottie.compose.LottieAnimatableImpl r1 = r5.this$0
                    r5.I$0 = r6
                    r5.label = r2
                    r1.getClass()
                    r3 = 2147483647(0x7fffffff, float:NaN)
                    if (r6 != r3) goto L55
                    com.airbnb.lottie.compose.LottieAnimatableImpl$$ExternalSyntheticLambda0 r3 = new com.airbnb.lottie.compose.LottieAnimatableImpl$$ExternalSyntheticLambda0
                    r4 = 0
                    r3.<init>(r4)
                    r3.f$0 = r1
                    r3.f$1 = r6
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r6 = androidx.compose.animation.core.InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(r3, r5)
                    goto L65
                L55:
                    com.airbnb.lottie.compose.LottieAnimatableImpl$$ExternalSyntheticLambda0 r3 = new com.airbnb.lottie.compose.LottieAnimatableImpl$$ExternalSyntheticLambda0
                    r3.<init>(r2)
                    r3.f$0 = r1
                    r3.f$1 = r6
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.lang.Object r6 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r3, r5)
                L65:
                    if (r6 != r0) goto L68
                    return r0
                L68:
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    boolean r6 = r6.booleanValue()
                    if (r6 != 0) goto L19
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.LottieAnimatableImpl.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, int i2, boolean z, float f, LottieClipSpec lottieClipSpec, LottieComposition lottieComposition, float f2, boolean z2, boolean z3, LottieCancellationBehavior lottieCancellationBehavior, Continuation continuation) {
            super(1, continuation);
            this.$iteration = i;
            this.$iterations = i2;
            this.$reverseOnRepeat = z;
            this.$speed = f;
            this.$clipSpec = lottieClipSpec;
            this.$composition = lottieComposition;
            this.$initialProgress = f2;
            this.$useCompositionFrameRate = z2;
            this.$continueFromPreviousAnimate = z3;
            this.$cancellationBehavior = lottieCancellationBehavior;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return LottieAnimatableImpl.this.new AnonymousClass2(this.$iteration, this.$iterations, this.$reverseOnRepeat, this.$speed, this.$clipSpec, this.$composition, this.$initialProgress, this.$useCompositionFrameRate, this.$continueFromPreviousAnimate, this.$cancellationBehavior, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineContext coroutineContext;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LottieAnimatableImpl.this.setIteration(this.$iteration);
                    LottieAnimatableImpl.this.setIterations(this.$iterations);
                    LottieAnimatableImpl.this.setReverseOnRepeat(this.$reverseOnRepeat);
                    LottieAnimatableImpl.this.setSpeed(this.$speed);
                    LottieAnimatableImpl.this.setClipSpec(this.$clipSpec);
                    LottieAnimatableImpl.this.setComposition(this.$composition);
                    LottieAnimatableImpl.this.updateProgress(this.$initialProgress);
                    LottieAnimatableImpl.this.setUseCompositionFrameRate(this.$useCompositionFrameRate);
                    if (!this.$continueFromPreviousAnimate) {
                        LottieAnimatableImpl.this.setLastFrameNanos(Long.MIN_VALUE);
                    }
                    if (this.$composition == null) {
                        LottieAnimatableImpl.this.setPlaying(false);
                        return Unit.INSTANCE;
                    }
                    boolean zIsInfinite = Float.isInfinite(this.$speed);
                    LottieAnimatableImpl lottieAnimatableImpl = LottieAnimatableImpl.this;
                    if (zIsInfinite) {
                        lottieAnimatableImpl.updateProgress(lottieAnimatableImpl.getEndProgress());
                        LottieAnimatableImpl.this.setPlaying(false);
                        LottieAnimatableImpl.this.setIteration(this.$iterations);
                        return Unit.INSTANCE;
                    }
                    lottieAnimatableImpl.setPlaying(true);
                    int iOrdinal = this.$cancellationBehavior.ordinal();
                    if (iOrdinal == 0) {
                        coroutineContext = EmptyCoroutineContext.INSTANCE;
                    } else {
                        if (iOrdinal != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        coroutineContext = NonCancellable.INSTANCE;
                    }
                    Job job = JobKt.getJob(getContext());
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$cancellationBehavior, job, this.$iterations, this.$iteration, LottieAnimatableImpl.this, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineContext);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(job);
                    this.label = 1;
                    if (BuildersKt.withContext(coroutineContext, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                JobKt.ensureActive(getContext());
                LottieAnimatableImpl.this.setPlaying(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                LottieAnimatableImpl.this.setPlaying(false);
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.airbnb.lottie.compose.LottieAnimatableImpl$snapTo$2, reason: invalid class name and case insensitive filesystem */
    final class C11382 extends SuspendLambda implements Function1 {
        final /* synthetic */ LottieComposition $composition;
        final /* synthetic */ int $iteration;
        final /* synthetic */ float $progress;
        final /* synthetic */ boolean $resetLastFrameNanos;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11382(LottieComposition lottieComposition, float f, int i, boolean z, Continuation continuation) {
            super(1, continuation);
            this.$composition = lottieComposition;
            this.$progress = f;
            this.$iteration = i;
            this.$resetLastFrameNanos = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return LottieAnimatableImpl.this.new C11382(this.$composition, this.$progress, this.$iteration, this.$resetLastFrameNanos, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C11382) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            LottieAnimatableImpl.this.setComposition(this.$composition);
            LottieAnimatableImpl.this.updateProgress(this.$progress);
            LottieAnimatableImpl.this.setIteration(this.$iteration);
            LottieAnimatableImpl.this.setPlaying(false);
            if (this.$resetLastFrameNanos) {
                LottieAnimatableImpl.this.setLastFrameNanos(Long.MIN_VALUE);
            }
            return Unit.INSTANCE;
        }
    }

    public static boolean $r8$lambda$JglJo_R47z1MGHEHpYTFyIuZOqI(LottieAnimatableImpl lottieAnimatableImpl) {
        return lottieAnimatableImpl.getIteration() == lottieAnimatableImpl.getIterations() && lottieAnimatableImpl.getProgress() == lottieAnimatableImpl.getEndProgress();
    }

    public LottieAnimatableImpl() {
        Boolean bool = Boolean.FALSE;
        this.isPlaying$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.iteration$delegate = SnapshotStateKt.mutableStateOf(1, SnapshotStateKt.structuralEqualityPolicy());
        this.iterations$delegate = SnapshotStateKt.mutableStateOf(1, SnapshotStateKt.structuralEqualityPolicy());
        this.reverseOnRepeat$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.clipSpec$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.speed$delegate = SnapshotStateKt.mutableStateOf(Float.valueOf(1.0f), SnapshotStateKt.structuralEqualityPolicy());
        this.useCompositionFrameRate$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        LottieAnimatableImpl$$ExternalSyntheticLambda2 lottieAnimatableImpl$$ExternalSyntheticLambda2 = new LottieAnimatableImpl$$ExternalSyntheticLambda2(0);
        lottieAnimatableImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.frameSpeed$delegate = SnapshotStateKt.derivedStateOf(lottieAnimatableImpl$$ExternalSyntheticLambda2);
        this.composition$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        Float fValueOf = Float.valueOf(0.0f);
        this.progressRaw$delegate = SnapshotStateKt.mutableStateOf(fValueOf, SnapshotStateKt.structuralEqualityPolicy());
        this.progress$delegate = SnapshotStateKt.mutableStateOf(fValueOf, SnapshotStateKt.structuralEqualityPolicy());
        this.lastFrameNanos$delegate = SnapshotStateKt.mutableStateOf(Long.MIN_VALUE, SnapshotStateKt.structuralEqualityPolicy());
        LottieAnimatableImpl$$ExternalSyntheticLambda2 lottieAnimatableImpl$$ExternalSyntheticLambda22 = new LottieAnimatableImpl$$ExternalSyntheticLambda2(1);
        lottieAnimatableImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.endProgress$delegate = SnapshotStateKt.derivedStateOf(lottieAnimatableImpl$$ExternalSyntheticLambda22);
        LottieAnimatableImpl$$ExternalSyntheticLambda2 lottieAnimatableImpl$$ExternalSyntheticLambda23 = new LottieAnimatableImpl$$ExternalSyntheticLambda2(2);
        lottieAnimatableImpl$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.isAtEnd$delegate = SnapshotStateKt.derivedStateOf(lottieAnimatableImpl$$ExternalSyntheticLambda23);
        this.mutex = new MutatorMutex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getEndProgress() {
        return ((Number) this.endProgress$delegate.getValue()).floatValue();
    }

    private final float getFrameSpeed() {
        return ((Number) this.frameSpeed$delegate.getValue()).floatValue();
    }

    private final float getProgressRaw() {
        return ((Number) this.progressRaw$delegate.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClipSpec(LottieClipSpec lottieClipSpec) {
        this.clipSpec$delegate.setValue(lottieClipSpec);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setComposition(LottieComposition lottieComposition) {
        this.composition$delegate.setValue(lottieComposition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIteration(int i) {
        this.iteration$delegate.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIterations(int i) {
        this.iterations$delegate.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastFrameNanos(long j) {
        this.lastFrameNanos$delegate.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaying(boolean z) {
        this.isPlaying$delegate.setValue(Boolean.valueOf(z));
    }

    private void setProgress(float f) {
        this.progress$delegate.setValue(Float.valueOf(f));
    }

    private final void setProgressRaw(float f) {
        this.progressRaw$delegate.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReverseOnRepeat(boolean z) {
        this.reverseOnRepeat$delegate.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpeed(float f) {
        this.speed$delegate.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUseCompositionFrameRate(boolean z) {
        this.useCompositionFrameRate$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable
    public Object animate(LottieComposition lottieComposition, int i, int i2, boolean z, float f, LottieClipSpec lottieClipSpec, float f2, boolean z2, LottieCancellationBehavior lottieCancellationBehavior, boolean z3, boolean z4, Continuation continuation) {
        Object objMutate = this.mutex.mutate(MutatePriority.Default, new AnonymousClass2(i, i2, z, f, lottieClipSpec, lottieComposition, f2, z4, z2, lottieCancellationBehavior, null), continuation);
        return objMutate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMutate : Unit.INSTANCE;
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public LottieClipSpec getClipSpec() {
        return (LottieClipSpec) this.clipSpec$delegate.getValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public LottieComposition getComposition() {
        return (LottieComposition) this.composition$delegate.getValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public int getIteration() {
        return ((Number) this.iteration$delegate.getValue()).intValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public int getIterations() {
        return ((Number) this.iterations$delegate.getValue()).intValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public long getLastFrameNanos() {
        return ((Number) this.lastFrameNanos$delegate.getValue()).longValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public float getProgress() {
        return ((Number) this.progress$delegate.getValue()).floatValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public boolean getReverseOnRepeat() {
        return ((Boolean) this.reverseOnRepeat$delegate.getValue()).booleanValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public float getSpeed() {
        return ((Number) this.speed$delegate.getValue()).floatValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState
    public boolean getUseCompositionFrameRate() {
        return ((Boolean) this.useCompositionFrameRate$delegate.getValue()).booleanValue();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable, com.airbnb.lottie.compose.LottieAnimationState, androidx.compose.runtime.State
    public Float getValue() {
        return Float.valueOf(getProgress());
    }

    public final boolean onFrame(int i, long j) {
        LottieComposition composition = getComposition();
        if (composition == null) {
            return true;
        }
        long lastFrameNanos = getLastFrameNanos() == Long.MIN_VALUE ? 0L : j - getLastFrameNanos();
        setLastFrameNanos(j);
        LottieClipSpec clipSpec = getClipSpec();
        float minProgress$external__lottie__android_common__lottie_compose = clipSpec != null ? clipSpec.getMinProgress$external__lottie__android_common__lottie_compose(composition) : 0.0f;
        LottieClipSpec clipSpec2 = getClipSpec();
        float maxProgress$external__lottie__android_common__lottie_compose = clipSpec2 != null ? clipSpec2.getMaxProgress$external__lottie__android_common__lottie_compose(composition) : 1.0f;
        float duration = ((lastFrameNanos / 1000000) / composition.getDuration()) * getFrameSpeed();
        float progressRaw = getFrameSpeed() < 0.0f ? minProgress$external__lottie__android_common__lottie_compose - (getProgressRaw() + duration) : (getProgressRaw() + duration) - maxProgress$external__lottie__android_common__lottie_compose;
        if (progressRaw < 0.0f) {
            updateProgress(RangesKt___RangesKt.coerceIn(getProgressRaw(), minProgress$external__lottie__android_common__lottie_compose, maxProgress$external__lottie__android_common__lottie_compose) + duration);
            return true;
        }
        float f = maxProgress$external__lottie__android_common__lottie_compose - minProgress$external__lottie__android_common__lottie_compose;
        int i2 = (int) (progressRaw / f);
        int i3 = i2 + 1;
        if (getIteration() + i3 > i) {
            updateProgress(getEndProgress());
            setIteration(i);
            return false;
        }
        setIteration(getIteration() + i3);
        float f2 = progressRaw - (i2 * f);
        updateProgress(getFrameSpeed() < 0.0f ? maxProgress$external__lottie__android_common__lottie_compose - f2 : minProgress$external__lottie__android_common__lottie_compose + f2);
        return true;
    }

    @Override // com.airbnb.lottie.compose.LottieAnimatable
    public Object snapTo(LottieComposition lottieComposition, float f, int i, boolean z, Continuation continuation) {
        Object objMutate = this.mutex.mutate(MutatePriority.Default, new C11382(lottieComposition, f, i, z, null), continuation);
        return objMutate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMutate : Unit.INSTANCE;
    }

    public final void updateProgress(float f) {
        LottieComposition composition;
        setProgressRaw(f);
        if (getUseCompositionFrameRate() && (composition = getComposition()) != null) {
            f -= f % (1.0f / composition.getFrameRate());
        }
        setProgress(f);
    }
}
