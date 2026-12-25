package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.Transition;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SelectionKt$animateColor$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ Decoration $target;
    final /* synthetic */ Transition $this_animateColor;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionKt$animateColor$1$1(Decoration decoration, Transition transition, Animatable animatable, Continuation continuation) {
        super(2, continuation);
        this.$target = decoration;
        this.$this_animateColor = transition;
        this.$animatable = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SelectionKt$animateColor$1$1(this.$target, this.$this_animateColor, this.$animatable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionKt$animateColor$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r12.snapTo(r1, r11) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, null, null, null, r11, 14) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        return r0;
     */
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1a
            if (r1 == r4) goto L16
            if (r1 != r3) goto L10
            goto L16
        L10:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r2
        L16:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6b
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r12 = r11.$target
            boolean r12 = r12 instanceof com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration
            if (r12 == 0) goto L6b
            androidx.compose.animation.core.Transition r12 = r11.$this_animateColor
            java.lang.Object r12 = r12.getCurrentState()
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r12 = (com.android.systemui.qs.panels.ui.compose.selection.Decoration) r12
            boolean r1 = r12 instanceof com.android.systemui.qs.panels.ui.compose.selection.NoDecoration
            if (r1 == 0) goto L46
            androidx.compose.animation.core.Animatable r12 = r11.$animatable
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r1 = r11.$target
            com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration r1 = (com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration) r1
            long r1 = r1.m6482getColor0d7_KjU()
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m2994boximpl(r1)
            r11.label = r4
            java.lang.Object r11 = r12.snapTo(r1, r11)
            if (r11 != r0) goto L6b
            goto L66
        L46:
            boolean r12 = r12 instanceof com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration
            if (r12 == 0) goto L67
            androidx.compose.animation.core.Animatable r4 = r11.$animatable
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r12 = r11.$target
            com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration r12 = (com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration) r12
            long r1 = r12.m6482getColor0d7_KjU()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m2994boximpl(r1)
            r11.label = r3
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 14
            r9 = r11
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L6b
        L66:
            return r0
        L67:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r2
        L6b:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.SelectionKt$animateColor$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
