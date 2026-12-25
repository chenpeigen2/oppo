package com.oplusos.systemui.common.blurability.screenshot;

import android.graphics.Bitmap;
import android.util.Pair;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class StaticBlurManager$rotateBlurBitmap$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $degree;
    final /* synthetic */ Bitmap $lastBlurBitmap;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StaticBlurManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$rotateBlurBitmap$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ int $degree;
        public /* synthetic */ Bitmap $newBitmap;
        public /* synthetic */ StaticBlurManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            LogUtil.i$default(LogUtil.TAG_COMMON, "StaticBlurManager", "[rotateDisplay] result: " + this.$newBitmap + ", degree=" + this.$degree, null, 8);
            this.this$0.scalePair = new Pair(this.this$0.getScalePair().second, this.this$0.getScalePair().first);
            this.this$0.setTempDegree(null);
            this.this$0.setScreenBlurredBitmap(this.$newBitmap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticBlurManager$rotateBlurBitmap$1$1(StaticBlurManager staticBlurManager, int i, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.this$0 = staticBlurManager;
        this.$degree = i;
        this.$lastBlurBitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StaticBlurManager$rotateBlurBitmap$1$1 staticBlurManager$rotateBlurBitmap$1$1 = new StaticBlurManager$rotateBlurBitmap$1$1(this.this$0, this.$degree, this.$lastBlurBitmap, continuation);
        staticBlurManager$rotateBlurBitmap$1$1.L$0 = obj;
        return staticBlurManager$rotateBlurBitmap$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StaticBlurManager$rotateBlurBitmap$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0093, code lost:
    
        if (com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.runOnMainImmediately(r3, r13) == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c0, code lost:
    
        if (com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.runOnMainImmediately(r3, r13) == r2) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.L$0
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L2b
            if (r0 == r5) goto L23
            if (r0 != r4) goto L1d
            java.lang.Object r13 = r13.L$1
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lc3
        L1d:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
            return r3
        L23:
            java.lang.Object r13 = r13.L$1
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L96
        L2b:
            kotlin.ResultKt.throwOnFailure(r14)
            int r14 = r13.$degree
            android.graphics.Bitmap r6 = r13.$lastBlurBitmap
            android.graphics.Matrix r11 = new android.graphics.Matrix     // Catch: java.lang.Throwable -> L4f
            r11.<init>()     // Catch: java.lang.Throwable -> L4f
            float r14 = (float) r14     // Catch: java.lang.Throwable -> L4f
            r11.setRotate(r14)     // Catch: java.lang.Throwable -> L4f
            int r9 = r6.getWidth()     // Catch: java.lang.Throwable -> L4f
            int r10 = r6.getHeight()     // Catch: java.lang.Throwable -> L4f
            r12 = 1
            r7 = 0
            r8 = 0
            android.graphics.Bitmap r14 = android.graphics.Bitmap.createBitmap(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r14 = kotlin.Result.m10817constructorimpl(r14)     // Catch: java.lang.Throwable -> L4f
            goto L59
        L4f:
            r0 = move-exception
            r14 = r0
            java.lang.Object r14 = kotlin.ResultKt.createFailure(r14)
            java.lang.Object r14 = kotlin.Result.m10817constructorimpl(r14)
        L59:
            boolean r0 = r14 instanceof kotlin.Result.Failure
            if (r0 == 0) goto L5e
            r14 = r3
        L5e:
            android.graphics.Bitmap r14 = (android.graphics.Bitmap) r14
            com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager r0 = r13.this$0
            if (r14 != 0) goto L99
            java.lang.String r4 = "[rotateDisplay] exception null"
            r6 = 8
            java.lang.String r7 = "Common"
            java.lang.String r8 = "StaticBlurManager"
            com.oplusos.systemui.common.util.LogUtil.e$default(r7, r8, r4, r3, r6)
            com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$blurAndSetBackground$2 r3 = new com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$blurAndSetBackground$2
            r3.<init>(r5)
            r3.this$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r13.L$0 = r1
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r13.L$1 = r14
            r14 = 0
            r13.I$0 = r14
            r13.label = r5
            com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$Companion r14 = com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.Companion
            r0.getClass()
            java.lang.Object r13 = com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.runOnMainImmediately(r3, r13)
            if (r13 != r2) goto L96
            goto Lc2
        L96:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L99:
            com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$rotateBlurBitmap$1$1$2 r3 = new com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$rotateBlurBitmap$1$1$2
            int r5 = r13.$degree
            r3.<init>()
            r3.$newBitmap = r14
            r3.$degree = r5
            r3.this$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r13.L$0 = r1
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r13.L$1 = r14
            r13.label = r4
            com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$Companion r14 = com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.Companion
            r0.getClass()
            java.lang.Object r13 = com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.runOnMainImmediately(r3, r13)
            if (r13 != r2) goto Lc3
        Lc2:
            return r2
        Lc3:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager$rotateBlurBitmap$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
