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
final class SelectionKt$animateAngle$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ Decoration $target;
    final /* synthetic */ Transition $this_animateAngle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionKt$animateAngle$1$1(Decoration decoration, Transition transition, Animatable animatable, Continuation continuation) {
        super(2, continuation);
        this.$target = decoration;
        this.$this_animateAngle = transition;
        this.$animatable = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SelectionKt$animateAngle$1$1(this.$target, this.$this_animateAngle, this.$animatable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionKt$animateAngle$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r11.snapTo(r1, r10) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, null, null, null, r10, 14) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        return r0;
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
            if (r1 == 0) goto L1a
            if (r1 == r3) goto L16
            if (r1 != r2) goto Lf
            goto L16
        Lf:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
        L14:
            r10 = 0
            return r10
        L16:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6b
        L1a:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = r10.$target
            boolean r11 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration
            if (r11 == 0) goto L6b
            androidx.compose.animation.core.Transition r11 = r10.$this_animateAngle
            java.lang.Object r11 = r11.getCurrentState()
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = (com.android.systemui.qs.panels.ui.compose.selection.Decoration) r11
            boolean r1 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.NoDecoration
            if (r1 == 0) goto L46
            androidx.compose.animation.core.Animatable r11 = r10.$animatable
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r1 = r10.$target
            com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration r1 = (com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration) r1
            float r1 = r1.getAngle()
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r10.label = r3
            java.lang.Object r10 = r11.snapTo(r1, r10)
            if (r10 != r0) goto L6b
            goto L66
        L46:
            boolean r11 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration
            if (r11 == 0) goto L67
            androidx.compose.animation.core.Animatable r3 = r10.$animatable
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = r10.$target
            com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration r11 = (com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration) r11
            float r11 = r11.getAngle()
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r11)
            r10.label = r2
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 14
            r8 = r10
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L6b
        L66:
            return r0
        L67:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            goto L14
        L6b:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.SelectionKt$animateAngle$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
