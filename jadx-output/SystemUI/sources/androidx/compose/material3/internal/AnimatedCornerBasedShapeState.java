package androidx.compose.material3.internal;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimatedCornerBasedShapeState {
    private Animatable bottomEnd;
    private Animatable bottomStart;
    private final CornerBasedShape shape;
    private final FiniteAnimationSpec spec;
    private Animatable topEnd;
    private Animatable topStart;
    public long size = Size.Companion.m2879getZeroNHjbRc();
    private Density density = DensityKt.Density(0.0f, 0.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.internal.AnimatedCornerBasedShapeState$animateToShape$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ CornerBasedShape $shape;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.internal.AnimatedCornerBasedShapeState$animateToShape$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ CornerBasedShape $shape;
            int label;
            final /* synthetic */ AnimatedCornerBasedShapeState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AnimatedCornerBasedShapeState animatedCornerBasedShapeState, CornerBasedShape cornerBasedShape, Continuation continuation) {
                super(2, continuation);
                this.this$0 = animatedCornerBasedShapeState;
                this.$shape = cornerBasedShape;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$shape, continuation);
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
                    Animatable animatable = this.this$0.topStart;
                    if (animatable != null) {
                        Float fBoxFloat = Boxing.boxFloat(this.$shape.getTopStart().mo633toPxTmRCtEA(this.this$0.m1915getSizeNHjbRc(), this.this$0.getDensity()));
                        FiniteAnimationSpec spec = this.this$0.getSpec();
                        this.label = 1;
                        obj = Animatable.animateTo$default(animatable, fBoxFloat, spec, null, null, this, 12);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.internal.AnimatedCornerBasedShapeState$animateToShape$2$2, reason: invalid class name and collision with other inner class name */
        final class C00332 extends SuspendLambda implements Function2 {
            final /* synthetic */ CornerBasedShape $shape;
            int label;
            final /* synthetic */ AnimatedCornerBasedShapeState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00332(AnimatedCornerBasedShapeState animatedCornerBasedShapeState, CornerBasedShape cornerBasedShape, Continuation continuation) {
                super(2, continuation);
                this.this$0 = animatedCornerBasedShapeState;
                this.$shape = cornerBasedShape;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00332(this.this$0, this.$shape, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00332) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Animatable animatable = this.this$0.topEnd;
                    if (animatable != null) {
                        Float fBoxFloat = Boxing.boxFloat(this.$shape.getTopEnd().mo633toPxTmRCtEA(this.this$0.m1915getSizeNHjbRc(), this.this$0.getDensity()));
                        FiniteAnimationSpec spec = this.this$0.getSpec();
                        this.label = 1;
                        obj = Animatable.animateTo$default(animatable, fBoxFloat, spec, null, null, this, 12);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.internal.AnimatedCornerBasedShapeState$animateToShape$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ CornerBasedShape $shape;
            int label;
            final /* synthetic */ AnimatedCornerBasedShapeState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(AnimatedCornerBasedShapeState animatedCornerBasedShapeState, CornerBasedShape cornerBasedShape, Continuation continuation) {
                super(2, continuation);
                this.this$0 = animatedCornerBasedShapeState;
                this.$shape = cornerBasedShape;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, this.$shape, continuation);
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
                    Animatable animatable = this.this$0.bottomStart;
                    if (animatable != null) {
                        Float fBoxFloat = Boxing.boxFloat(this.$shape.getBottomStart().mo633toPxTmRCtEA(this.this$0.m1915getSizeNHjbRc(), this.this$0.getDensity()));
                        FiniteAnimationSpec spec = this.this$0.getSpec();
                        this.label = 1;
                        obj = Animatable.animateTo$default(animatable, fBoxFloat, spec, null, null, this, 12);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.internal.AnimatedCornerBasedShapeState$animateToShape$2$4, reason: invalid class name */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ CornerBasedShape $shape;
            int label;
            final /* synthetic */ AnimatedCornerBasedShapeState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(AnimatedCornerBasedShapeState animatedCornerBasedShapeState, CornerBasedShape cornerBasedShape, Continuation continuation) {
                super(2, continuation);
                this.this$0 = animatedCornerBasedShapeState;
                this.$shape = cornerBasedShape;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, this.$shape, continuation);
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
                    Animatable animatable = this.this$0.bottomEnd;
                    if (animatable != null) {
                        Float fBoxFloat = Boxing.boxFloat(this.$shape.getBottomEnd().mo633toPxTmRCtEA(this.this$0.m1915getSizeNHjbRc(), this.this$0.getDensity()));
                        FiniteAnimationSpec spec = this.this$0.getSpec();
                        this.label = 1;
                        obj = Animatable.animateTo$default(animatable, fBoxFloat, spec, null, null, this, 12);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CornerBasedShape cornerBasedShape, Continuation continuation) {
            super(2, continuation);
            this.$shape = cornerBasedShape;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AnimatedCornerBasedShapeState.this.new AnonymousClass2(this.$shape, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(AnimatedCornerBasedShapeState.this, this.$shape, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C00332(AnimatedCornerBasedShapeState.this, this.$shape, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(AnimatedCornerBasedShapeState.this, this.$shape, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(AnimatedCornerBasedShapeState.this, this.$shape, null), 3);
        }
    }

    public AnimatedCornerBasedShapeState(CornerBasedShape cornerBasedShape, FiniteAnimationSpec finiteAnimationSpec) {
        this.shape = cornerBasedShape;
        this.spec = finiteAnimationSpec;
    }

    public final Object animateToShape(CornerBasedShape cornerBasedShape, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(cornerBasedShape, null), continuation);
    }

    /* renamed from: bottomEnd-TmRCtEA, reason: not valid java name */
    public final float m1913bottomEndTmRCtEA(long j, Density density) {
        Animatable Animatable = this.bottomEnd;
        if (Animatable == null) {
            Animatable = AnimatableKt.Animatable(this.shape.getBottomEnd().mo633toPxTmRCtEA(j, density), 0.01f);
            this.bottomEnd = Animatable;
        }
        return ((Number) Animatable.getValue()).floatValue();
    }

    /* renamed from: bottomStart-TmRCtEA, reason: not valid java name */
    public final float m1914bottomStartTmRCtEA(long j, Density density) {
        Animatable Animatable = this.bottomStart;
        if (Animatable == null) {
            Animatable = AnimatableKt.Animatable(this.shape.getBottomStart().mo633toPxTmRCtEA(j, density), 0.01f);
            this.bottomStart = Animatable;
        }
        return ((Number) Animatable.getValue()).floatValue();
    }

    public final Density getDensity() {
        return this.density;
    }

    public final CornerBasedShape getShape() {
        return this.shape;
    }

    /* renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m1915getSizeNHjbRc() {
        return this.size;
    }

    public final FiniteAnimationSpec getSpec() {
        return this.spec;
    }

    public final void setDensity(Density density) {
        this.density = density;
    }

    /* renamed from: setSize-uvyYCjk, reason: not valid java name */
    public final void m1916setSizeuvyYCjk(long j) {
        this.size = j;
    }

    /* renamed from: topEnd-TmRCtEA, reason: not valid java name */
    public final float m1917topEndTmRCtEA(long j, Density density) {
        Animatable Animatable = this.topEnd;
        if (Animatable == null) {
            Animatable = AnimatableKt.Animatable(this.shape.getTopEnd().mo633toPxTmRCtEA(j, density), 0.01f);
            this.topEnd = Animatable;
        }
        return ((Number) Animatable.getValue()).floatValue();
    }

    /* renamed from: topStart-TmRCtEA, reason: not valid java name */
    public final float m1918topStartTmRCtEA(long j, Density density) {
        Animatable Animatable = this.topStart;
        if (Animatable == null) {
            Animatable = AnimatableKt.Animatable(this.shape.getTopStart().mo633toPxTmRCtEA(j, density), 0.01f);
            this.topStart = Animatable;
        }
        return ((Number) Animatable.getValue()).floatValue();
    }
}
