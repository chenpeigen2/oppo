package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SearchBarKt$SearchBar$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animationProgress;
    final /* synthetic */ MutableState $currentBackEvent;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ MutableFloatState $finalBackProgress;
    final /* synthetic */ MutableState $firstBackEvent;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBarKt$SearchBar$3$1(Animatable animatable, boolean z, MutableFloatState mutableFloatState, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$animationProgress = animatable;
        this.$expanded = z;
        this.$finalBackProgress = mutableFloatState;
        this.$firstBackEvent = mutableState;
        this.$currentBackEvent = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SearchBarKt$SearchBar$3$1(this.$animationProgress, this.$expanded, this.$finalBackProgress, this.$firstBackEvent, this.$currentBackEvent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchBarKt$SearchBar$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r12)
            goto L65
        Lf:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L16:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.animation.core.Animatable r12 = r11.$animationProgress
            java.lang.Object r12 = r12.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            r1 = 0
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r12 <= 0) goto L42
            androidx.compose.animation.core.Animatable r12 = r11.$animationProgress
            java.lang.Object r12 = r12.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            int r12 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r12 >= 0) goto L42
            androidx.compose.animation.core.FiniteAnimationSpec r12 = androidx.compose.material3.SearchBarKt.access$getAnimationPredictiveBackExitFloatSpec$p()
        L40:
            r6 = r12
            goto L50
        L42:
            boolean r12 = r11.$expanded
            if (r12 == 0) goto L4b
            androidx.compose.animation.core.FiniteAnimationSpec r12 = androidx.compose.material3.SearchBarKt.access$getAnimationEnterFloatSpec$p()
            goto L40
        L4b:
            androidx.compose.animation.core.FiniteAnimationSpec r12 = androidx.compose.material3.SearchBarKt.access$getAnimationExitFloatSpec$p()
            goto L40
        L50:
            boolean r12 = r11.$expanded
            if (r12 == 0) goto L55
            r1 = r3
        L55:
            androidx.compose.animation.core.Animatable r12 = r11.$animationProgress
            java.lang.Object r12 = r12.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 != 0) goto L67
        L65:
            r9 = r11
            goto L7b
        L67:
            androidx.compose.animation.core.Animatable r4 = r11.$animationProgress
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r11.label = r2
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L7b
            return r0
        L7b:
            boolean r11 = r9.$expanded
            if (r11 != 0) goto L93
            androidx.compose.runtime.MutableFloatState r11 = r9.$finalBackProgress
            r12 = 2143289344(0x7fc00000, float:NaN)
            androidx.compose.runtime.SnapshotMutableFloatStateImpl r11 = (androidx.compose.runtime.SnapshotMutableFloatStateImpl) r11
            r11.setFloatValue(r12)
            androidx.compose.runtime.MutableState r11 = r9.$firstBackEvent
            r12 = 0
            r11.setValue(r12)
            androidx.compose.runtime.MutableState r11 = r9.$currentBackEvent
            r11.setValue(r12)
        L93:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt$SearchBar$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
