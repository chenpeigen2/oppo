package com.android.systemui.util.ui;

import com.android.systemui.util.ui.AnimatedValue;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AnimatedValueKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.ui.AnimatedValueKt$map$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AnimatedValue animatedValue = (AnimatedValue) this.receiver;
            if (animatedValue instanceof AnimatedValue.Animating) {
                ((AnimatedValue.Animating) animatedValue).getOnStopAnimating().invoke();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.ui.AnimatedValueKt$toAnimatedValueFlow$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C17601 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C17601 c17601 = new C17601(3, (Continuation) obj3);
            c17601.L$0 = (FlowCollector) obj;
            c17601.L$1 = (AnimatableEvent) obj2;
            return c17601.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00b0, code lost:
        
            if (r0.emit(r5, r11) == r2) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = r11.L$1
                com.android.systemui.util.ui.AnimatableEvent r1 = (com.android.systemui.util.ui.AnimatableEvent) r1
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r11.label
                r4 = 3
                r5 = 2
                r6 = 0
                r7 = 1
                if (r3 == 0) goto L3e
                if (r3 == r7) goto L31
                if (r3 == r5) goto L25
                if (r3 != r4) goto L1f
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lb3
            L1f:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                return r6
            L25:
                boolean r3 = r11.Z$0
                java.lang.Object r5 = r11.L$3
                kotlinx.coroutines.CompletableDeferred r5 = (kotlinx.coroutines.CompletableDeferred) r5
                java.lang.Object r5 = r11.L$2
                kotlin.ResultKt.throwOnFailure(r12)
                goto L8e
            L31:
                boolean r3 = r11.Z$0
                java.lang.Object r7 = r11.L$3
                kotlinx.coroutines.CompletableDeferred r7 = (kotlinx.coroutines.CompletableDeferred) r7
                java.lang.Object r8 = r11.L$2
                kotlin.ResultKt.throwOnFailure(r12)
                r12 = r8
                goto L72
            L3e:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r1.value
                boolean r3 = r1.startAnimating
                if (r3 == 0) goto L8f
                kotlinx.coroutines.CompletableDeferred r8 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(r6)
                com.android.systemui.util.ui.AnimatedValue$Animating r9 = new com.android.systemui.util.ui.AnimatedValue$Animating
                com.android.systemui.util.ui.AnimatedValueKt$toAnimatedValueFlow$1$$ExternalSyntheticLambda0 r10 = new com.android.systemui.util.ui.AnimatedValueKt$toAnimatedValueFlow$1$$ExternalSyntheticLambda0
                r10.<init>()
                r10.f$0 = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                r9.<init>(r12, r10)
                r11.L$0 = r0
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r11.L$1 = r10
                r11.L$2 = r12
                r11.L$3 = r8
                r11.Z$0 = r3
                r11.label = r7
                java.lang.Object r7 = r0.emit(r9, r11)
                if (r7 != r2) goto L71
                goto Lb2
            L71:
                r7 = r8
            L72:
                r11.L$0 = r0
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r11.L$1 = r8
                r11.L$2 = r12
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r11.L$3 = r8
                r11.Z$0 = r3
                r11.label = r5
                java.lang.Object r5 = r7.await(r11)
                if (r5 != r2) goto L8d
                goto Lb2
            L8d:
                r5 = r12
            L8e:
                r12 = r5
            L8f:
                com.android.systemui.util.ui.AnimatedValue$NotAnimating r5 = new com.android.systemui.util.ui.AnimatedValue$NotAnimating
                r5.<init>(r12)
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r11.L$0 = r7
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r11.L$1 = r1
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r11.L$2 = r12
                r11.L$3 = r6
                r11.Z$0 = r3
                r11.label = r4
                java.lang.Object r11 = r0.emit(r5, r11)
                if (r11 != r2) goto Lb3
            Lb2:
                return r2
            Lb3:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.ui.AnimatedValueKt.C17601.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.ui.AnimatedValueKt$zip$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class C17611 implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ AnimatedValue $valueA;
        public final /* synthetic */ AnimatedValue $valueB;

        public /* synthetic */ C17611(AnimatedValue animatedValue, AnimatedValue animatedValue2, int i) {
            this.$r8$classId = i;
            this.$valueA = animatedValue;
            this.$valueB = animatedValue2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = this.$r8$classId;
            AnimatedValue animatedValue = this.$valueB;
            AnimatedValue animatedValue2 = this.$valueA;
            switch (i) {
                case 0:
                    ((AnimatedValue.Animating) animatedValue2).getOnStopAnimating().invoke();
                    ((AnimatedValue.Animating) animatedValue).getOnStopAnimating().invoke();
                    break;
                default:
                    ((AnimatedValue.Animating) animatedValue2).getOnStopAnimating().invoke();
                    ((AnimatedValue.Animating) animatedValue).getOnStopAnimating().invoke();
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    public static final <A, B> AnimatedValue flatMap(AnimatedValue animatedValue, Function1 function1) {
        if (animatedValue instanceof AnimatedValue.NotAnimating) {
            return (AnimatedValue) function1.invoke(((AnimatedValue.NotAnimating) animatedValue).getValue());
        }
        if (!(animatedValue instanceof AnimatedValue.Animating)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        AnimatedValue.Animating animating = (AnimatedValue.Animating) animatedValue;
        AnimatedValue animatedValue2 = (AnimatedValue) function1.invoke(animating.getValue());
        if (animatedValue2 instanceof AnimatedValue.Animating) {
            AnimatedValue.Animating animating2 = (AnimatedValue.Animating) animatedValue2;
            return new AnimatedValue.Animating(animating2.getValue(), new C17611(animating, animating2, 1));
        }
        if (animatedValue2 instanceof AnimatedValue.NotAnimating) {
            return new AnimatedValue.Animating(((AnimatedValue.NotAnimating) animatedValue2).getValue(), animating.getOnStopAnimating());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <T> AnimatedValue flatten(AnimatedValue animatedValue) {
        if (animatedValue instanceof AnimatedValue.NotAnimating) {
            return (AnimatedValue) ((AnimatedValue.NotAnimating) animatedValue).getValue();
        }
        if (!(animatedValue instanceof AnimatedValue.Animating)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        AnimatedValue.Animating animating = (AnimatedValue.Animating) animatedValue;
        AnimatedValue animatedValue2 = (AnimatedValue) animating.getValue();
        if (animatedValue2 instanceof AnimatedValue.Animating) {
            AnimatedValue.Animating animating2 = (AnimatedValue.Animating) animatedValue2;
            return new AnimatedValue.Animating(animating2.getValue(), new C17611(animating, animating2, 1));
        }
        if (animatedValue2 instanceof AnimatedValue.NotAnimating) {
            return new AnimatedValue.Animating(((AnimatedValue.NotAnimating) animatedValue2).getValue(), animating.getOnStopAnimating());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <T> T getValue(AnimatedValue animatedValue) {
        if (animatedValue instanceof AnimatedValue.Animating) {
            return (T) ((AnimatedValue.Animating) animatedValue).getValue();
        }
        if (animatedValue instanceof AnimatedValue.NotAnimating) {
            return (T) ((AnimatedValue.NotAnimating) animatedValue).getValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <T> boolean isAnimating(AnimatedValue animatedValue) {
        return animatedValue instanceof AnimatedValue.Animating;
    }

    public static final <A, B> AnimatedValue map(AnimatedValue animatedValue, Function1 function1) {
        if (animatedValue instanceof AnimatedValue.Animating) {
            return new AnimatedValue.Animating(function1.invoke(((AnimatedValue.Animating) animatedValue).getValue()), new AnonymousClass1(0, animatedValue, AnimatedValueKt.class, "stopAnimating", "stopAnimating(Lcom/android/systemui/util/ui/AnimatedValue;)V", 1));
        }
        if (animatedValue instanceof AnimatedValue.NotAnimating) {
            return new AnimatedValue.NotAnimating(function1.invoke(((AnimatedValue.NotAnimating) animatedValue).getValue()));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final void stopAnimating(AnimatedValue animatedValue) {
        if (animatedValue instanceof AnimatedValue.Animating) {
            ((AnimatedValue.Animating) animatedValue).getOnStopAnimating().invoke();
        }
    }

    public static final <T> Flow toAnimatedValueFlow(Flow flow) {
        return FlowKt.transformLatest(flow, new C17601(3, null));
    }

    public static final <A, B, Z> AnimatedValue zip(AnimatedValue animatedValue, AnimatedValue animatedValue2, Function2 function2) {
        Object value;
        Object value2;
        boolean z = animatedValue instanceof AnimatedValue.Animating;
        if (z) {
            value = ((AnimatedValue.Animating) animatedValue).getValue();
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
        }
        boolean z2 = animatedValue2 instanceof AnimatedValue.Animating;
        if (z2) {
            value2 = ((AnimatedValue.Animating) animatedValue2).getValue();
        } else {
            if (!(animatedValue2 instanceof AnimatedValue.NotAnimating)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            value2 = ((AnimatedValue.NotAnimating) animatedValue2).getValue();
        }
        Object objInvoke = function2.invoke(value, value2);
        if (z) {
            if (z2) {
                return new AnimatedValue.Animating(objInvoke, new C17611(animatedValue, animatedValue2, 0));
            }
            if (animatedValue2 instanceof AnimatedValue.NotAnimating) {
                return new AnimatedValue.Animating(objInvoke, ((AnimatedValue.Animating) animatedValue).getOnStopAnimating());
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (z2) {
            return new AnimatedValue.Animating(objInvoke, ((AnimatedValue.Animating) animatedValue2).getOnStopAnimating());
        }
        if (animatedValue2 instanceof AnimatedValue.NotAnimating) {
            return new AnimatedValue.NotAnimating(objInvoke);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
