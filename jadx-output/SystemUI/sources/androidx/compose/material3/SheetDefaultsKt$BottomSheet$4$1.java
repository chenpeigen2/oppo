package androidx.compose.material3;

import androidx.activity.BackEventCompat;
import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.internal.BackHandlerKt;
import androidx.compose.material3.internal.PredictiveBack;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SheetDefaultsKt$BottomSheet$4$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $predictiveBackProgress;
    final /* synthetic */ Function0 $settleToDismiss;
    /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SheetDefaultsKt$BottomSheet$4$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ Animatable $predictiveBackProgress;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Animatable animatable = this.$predictiveBackProgress;
            PredictiveBack predictiveBack = PredictiveBack.INSTANCE;
            float progress = ((BackEventCompat) obj).getProgress();
            predictiveBack.getClass();
            Object objSnapTo = animatable.snapTo(Boxing.boxFloat(BackHandlerKt.PredictiveBackEasing.transform(progress)), continuation);
            return objSnapTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetDefaultsKt$BottomSheet$4$1(Function0 function0, Animatable animatable, Continuation continuation) {
        super(2, continuation);
        this.$settleToDismiss = function0;
        this.$predictiveBackProgress = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SheetDefaultsKt$BottomSheet$4$1 sheetDefaultsKt$BottomSheet$4$1 = new SheetDefaultsKt$BottomSheet$4$1(this.$settleToDismiss, this.$predictiveBackProgress, continuation);
        sheetDefaultsKt$BottomSheet$4$1.L$0 = obj;
        return sheetDefaultsKt$BottomSheet$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SheetDefaultsKt$BottomSheet$4$1) create((Flow) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, null, null, null, r10, 14) != r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r11)
            goto L55
        L12:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L19:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.util.concurrent.CancellationException -> L3f
            goto L39
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.flow.Flow r11 = (kotlinx.coroutines.flow.Flow) r11
            androidx.compose.material3.SheetDefaultsKt$BottomSheet$4$1$1 r1 = new androidx.compose.material3.SheetDefaultsKt$BottomSheet$4$1$1     // Catch: java.util.concurrent.CancellationException -> L3f
            androidx.compose.animation.core.Animatable r4 = r10.$predictiveBackProgress     // Catch: java.util.concurrent.CancellationException -> L3f
            r1.<init>()     // Catch: java.util.concurrent.CancellationException -> L3f
            r1.$predictiveBackProgress = r4     // Catch: java.util.concurrent.CancellationException -> L3f
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.util.concurrent.CancellationException -> L3f
            r10.label = r3     // Catch: java.util.concurrent.CancellationException -> L3f
            java.lang.Object r11 = r11.collect(r1, r10)     // Catch: java.util.concurrent.CancellationException -> L3f
            if (r11 != r0) goto L39
            goto L54
        L39:
            kotlin.jvm.functions.Function0 r11 = r10.$settleToDismiss     // Catch: java.util.concurrent.CancellationException -> L3f
            r11.invoke()     // Catch: java.util.concurrent.CancellationException -> L3f
            goto L55
        L3f:
            androidx.compose.animation.core.Animatable r3 = r10.$predictiveBackProgress
            r11 = 0
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            r10.label = r2
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 14
            r8 = r10
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L55
        L54:
            return r0
        L55:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SheetDefaultsKt$BottomSheet$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
