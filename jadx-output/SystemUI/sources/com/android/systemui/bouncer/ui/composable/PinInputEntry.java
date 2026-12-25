package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.bouncer.ui.viewmodel.EntryToken;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PinInputEntry {
    private final EntryToken.Digit digit;
    private final Animatable entryWidth;
    private final LoadableAnimation shape;
    private final ShapeAnimations shapeAnimations;
    private final Animatable shapeSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.PinInputEntry$animateAppearance$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PinInputEntry.this.new AnonymousClass2(continuation);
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
                Animatable animatable = PinInputEntry.this.entryWidth;
                Dp dpM4512boximpl = Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f));
                this.label = 1;
                if (animatable.snapTo(dpM4512boximpl, this) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Animatable animatable2 = PinInputEntry.this.entryWidth;
            Dp dpM4512boximpl2 = Dp.m4512boximpl(PinInputEntry.this.getShapeAnimations().m5510getShapeSizeD9Ej5fM());
            TweenSpec inputShiftAnimationSpec = PinInputEntry.this.getShapeAnimations().getInputShiftAnimationSpec();
            this.label = 2;
            Object objAnimateTo$default = Animatable.animateTo$default(animatable2, dpM4512boximpl2, inputShiftAnimationSpec, null, null, this, 12);
            return objAnimateTo$default == coroutine_suspended ? coroutine_suspended : objAnimateTo$default;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.PinInputEntry$animateClearAllCollapse$2, reason: invalid class name and case insensitive filesystem */
    final class C12512 extends SuspendLambda implements Function2 {
        int label;

        public C12512(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PinInputEntry.this.new C12512(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12512) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Animatable animatable = PinInputEntry.this.shapeSize;
            Dp dpM4512boximpl = Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f));
            TweenSpec clearAllShapeSizeAnimationSpec = PinInputEntry.this.getShapeAnimations().getClearAllShapeSizeAnimationSpec();
            this.label = 1;
            Object objAnimateTo$default = Animatable.animateTo$default(animatable, dpM4512boximpl, clearAllShapeSizeAnimationSpec, null, null, this, 12);
            return objAnimateTo$default == coroutine_suspended ? coroutine_suspended : objAnimateTo$default;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.ui.composable.PinInputEntry$animateRemoval$2, reason: invalid class name and case insensitive filesystem */
    final class C12522 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.composable.PinInputEntry$animateRemoval$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinInputEntry this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PinInputEntry pinInputEntry, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinInputEntry;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Animatable animatable = this.this$0.entryWidth;
                Dp dpM4512boximpl = Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f));
                TweenSpec inputShiftAnimationSpec = this.this$0.getShapeAnimations().getInputShiftAnimationSpec();
                this.label = 1;
                Object objAnimateTo$default = Animatable.animateTo$default(animatable, dpM4512boximpl, inputShiftAnimationSpec, null, null, this, 12);
                return objAnimateTo$default == coroutine_suspended ? coroutine_suspended : objAnimateTo$default;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.ui.composable.PinInputEntry$animateRemoval$2$2, reason: invalid class name and collision with other inner class name */
        final class C01482 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ PinInputEntry this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01482(PinInputEntry pinInputEntry, Continuation continuation) {
                super(2, continuation);
                this.this$0 = pinInputEntry;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01482(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01482) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Animatable animatable = this.this$0.shapeSize;
                Dp dpM4512boximpl = Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f));
                TweenSpec deleteShapeSizeAnimationSpec = this.this$0.getShapeAnimations().getDeleteShapeSizeAnimationSpec();
                this.label = 1;
                Object objAnimateTo$default = Animatable.animateTo$default(animatable, dpM4512boximpl, deleteShapeSizeAnimationSpec, null, null, this, 12);
                return objAnimateTo$default == coroutine_suspended ? coroutine_suspended : objAnimateTo$default;
            }
        }

        public C12522(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12522 c12522 = PinInputEntry.this.new C12522(continuation);
            c12522.L$0 = obj;
            return c12522;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12522) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Deferred[] deferredArr = {BuildersKt.async$default(coroutineScope, null, 3, new AnonymousClass1(PinInputEntry.this, null)), BuildersKt.async$default(coroutineScope, null, 3, new C01482(PinInputEntry.this, null))};
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            Object objAwaitAll = AwaitKt.awaitAll(deferredArr, this);
            return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
        }
    }

    public PinInputEntry(EntryToken.Digit digit, ShapeAnimations shapeAnimations) {
        this.digit = digit;
        this.shapeAnimations = shapeAnimations;
        this.shape = shapeAnimations.getShapeToDot(digit.getSequenceNumber());
        Dp dpM4512boximpl = Dp.m4512boximpl(shapeAnimations.m5510getShapeSizeD9Ej5fM());
        Dp.Companion companion = Dp.Companion;
        this.entryWidth = new Animatable(dpM4512boximpl, VectorConvertersKt.getVectorConverter(companion), null, "Width of pin (" + digit + ")", 4);
        this.shapeSize = new Animatable(Dp.m4512boximpl(shapeAnimations.m5510getShapeSizeD9Ej5fM()), VectorConvertersKt.getVectorConverter(companion), null, "Size of pin (" + digit + ")", 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Content(androidx.compose.runtime.Composer r12, int r13) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinInputEntry.Content(androidx.compose.runtime.Composer, int):void");
    }

    public final Object animateAppearance(Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
    }

    public final Object animateClearAllCollapse(Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new C12512(null), continuation);
    }

    public final Object animateRemoval(Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new C12522(null), continuation);
    }

    public final EntryToken.Digit getDigit() {
        return this.digit;
    }

    public final ShapeAnimations getShapeAnimations() {
        return this.shapeAnimations;
    }

    public final boolean isUnused() {
        return Dp.m4515equalsimpl0(((Dp) this.entryWidth.getTargetValue()).value, Dp.m4514constructorimpl(0.0f)) && !this.entryWidth.isRunning();
    }
}
