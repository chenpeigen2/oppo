package com.android.compose.animation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BounceableImpl implements Bounceable {
    private static final Companion Companion = new Companion();
    private final AnimationSpec animationSpec;
    private final Animatable bounceAnimatable;
    public final float bounceSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.BounceableImpl$animateToRest$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BounceableImpl.this.animateToRest(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.BounceableImpl$waitUntil$1, reason: invalid class name and case insensitive filesystem */
    final class C11471 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11471(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BounceableImpl.this.waitUntil(null, this);
        }
    }

    public static boolean $r8$lambda$tHTzzhbiPMitAL_UrNODv3lttY4(BounceableImpl bounceableImpl) {
        return Dp.m4513compareTo0680j_4(((Dp) bounceableImpl.bounceAnimatable.getValue()).value, Dp.m4514constructorimpl(bounceableImpl.bounceSize * 0.75f)) > 0;
    }

    public BounceableImpl(float f) {
        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7);
        this.bounceSize = f;
        this.animationSpec = springSpecSpring$default;
        this.bounceAnimatable = new Animatable(Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f)), VectorConvertersKt.getVectorConverter(Dp.Companion), null, null, 12);
    }

    @Override // com.android.compose.animation.Bounceable
    public Object animateExpansion(Continuation continuation) {
        Object objAnimateTo$default = Animatable.animateTo$default(this.bounceAnimatable, Dp.m4512boximpl(this.bounceSize), this.animationSpec, null, null, continuation, 12);
        return objAnimateTo$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r1, r9, r3, null, null, r6, 12) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.android.compose.animation.Bounceable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object animateToRest(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.compose.animation.BounceableImpl.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            com.android.compose.animation.BounceableImpl$animateToRest$1 r0 = (com.android.compose.animation.BounceableImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.android.compose.animation.BounceableImpl$animateToRest$1 r0 = new com.android.compose.animation.BounceableImpl$animateToRest$1
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6a
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4f
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.compose.animation.BounceableImpl$$ExternalSyntheticLambda0 r9 = new com.android.compose.animation.BounceableImpl$$ExternalSyntheticLambda0
            r9.<init>()
            r9.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.label = r3
            java.lang.Object r9 = r8.waitUntil(r9, r6)
            if (r9 != r0) goto L4f
            goto L69
        L4f:
            androidx.compose.animation.core.Animatable r1 = r8.bounceAnimatable
            r9 = 0
            float r9 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r9)
            androidx.compose.ui.unit.Dp r9 = androidx.compose.ui.unit.Dp.m4512boximpl(r9)
            androidx.compose.animation.core.AnimationSpec r3 = r8.animationSpec
            r6.label = r2
            r4 = 0
            r5 = 0
            r7 = 12
            r2 = r9
            java.lang.Object r8 = androidx.compose.animation.core.Animatable.animateTo$default(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L6a
        L69:
            return r0
        L6a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.BounceableImpl.animateToRest(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.compose.animation.Bounceable
    /* renamed from: getBounce-D9Ej5fM */
    public float mo4845getBounceD9Ej5fM() {
        return ((Dp) this.bounceAnimatable.getValue()).value;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (r9 == r11) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (r9 == r11) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        return r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v5, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r10v7, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0075 -> B:25:0x0078). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitUntil(com.android.compose.animation.BounceableImpl$$ExternalSyntheticLambda0 r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.android.compose.animation.BounceableImpl.C11471
            if (r0 == 0) goto L13
            r0 = r11
            com.android.compose.animation.BounceableImpl$waitUntil$1 r0 = (com.android.compose.animation.BounceableImpl.C11471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.compose.animation.BounceableImpl$waitUntil$1 r0 = new com.android.compose.animation.BounceableImpl$waitUntil$1
            r0.<init>(r11)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            if (r1 == r3) goto L39
            if (r1 != r2) goto L32
            long r3 = r0.J$0
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            kotlin.ResultKt.throwOnFailure(r9)
            goto L78
        L32:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L39:
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            kotlin.ResultKt.throwOnFailure(r9)
            goto L54
        L41:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.compose.animation.BounceableImpl$$ExternalSyntheticLambda1 r9 = new com.android.compose.animation.BounceableImpl$$ExternalSyntheticLambda1
            r9.<init>()
            r0.L$0 = r10
            r0.label = r3
            java.lang.Object r9 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameMillis(r9, r0)
            if (r9 != r11) goto L54
            goto L77
        L54:
            java.lang.Number r9 = (java.lang.Number) r9
            long r3 = r9.longValue()
        L5a:
            java.lang.Object r9 = r10.invoke()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L88
            com.android.compose.animation.BounceableImpl$$ExternalSyntheticLambda1 r9 = new com.android.compose.animation.BounceableImpl$$ExternalSyntheticLambda1
            r9.<init>()
            r0.L$0 = r10
            r0.J$0 = r3
            r0.label = r2
            java.lang.Object r9 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameMillis(r9, r0)
            if (r9 != r11) goto L78
        L77:
            return r11
        L78:
            java.lang.Number r9 = (java.lang.Number) r9
            long r5 = r9.longValue()
            long r5 = r5 - r3
            r7 = 1000(0x3e8, double:4.94E-321)
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 <= 0) goto L5a
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L88:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.BounceableImpl.waitUntil(com.android.compose.animation.BounceableImpl$$ExternalSyntheticLambda0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
