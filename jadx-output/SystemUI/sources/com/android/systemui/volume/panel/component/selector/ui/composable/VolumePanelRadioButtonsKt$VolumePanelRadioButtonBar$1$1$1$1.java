package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumePanelRadioButtonsKt$VolumePanelRadioButtonBar$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $it;
    final /* synthetic */ Animatable $offsetAnimatable;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumePanelRadioButtonsKt$VolumePanelRadioButtonBar$1$1$1$1(Animatable animatable, int i, Continuation continuation) {
        super(2, continuation);
        this.$offsetAnimatable = animatable;
        this.$it = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VolumePanelRadioButtonsKt$VolumePanelRadioButtonBar$1$1$1$1(this.$offsetAnimatable, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumePanelRadioButtonsKt$VolumePanelRadioButtonBar$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if (r4.snapTo(r12, r11) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, null, null, null, r11, 14) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto Le
            if (r1 != r2) goto L12
        Le:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L4f
        L12:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L19:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.animation.core.Animatable r12 = r11.$offsetAnimatable
            java.lang.Object r12 = r12.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            androidx.compose.animation.core.Animatable r4 = r11.$offsetAnimatable
            int r1 = r11.$it
            r5 = -1
            if (r12 != r5) goto L3c
            java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r11.label = r3
            java.lang.Object r11 = r4.snapTo(r12, r11)
            if (r11 != r0) goto L4f
            goto L4e
        L3c:
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r11.label = r2
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 14
            r9 = r11
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonsKt$VolumePanelRadioButtonBar$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
