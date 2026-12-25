package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.Interaction;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class CardElevation$animateElevation$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Interaction $interaction;
    final /* synthetic */ float $target;
    int label;
    final /* synthetic */ CardElevation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardElevation$animateElevation$2$1(Animatable animatable, float f, boolean z, CardElevation cardElevation, Interaction interaction, Continuation continuation) {
        super(2, continuation);
        this.$animatable = animatable;
        this.$target = f;
        this.$enabled = z;
        this.this$0 = cardElevation;
        this.$interaction = interaction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CardElevation$animateElevation$2$1(this.$animatable, this.$target, this.$enabled, this.this$0, this.$interaction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CardElevation$animateElevation$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        if (r1.snapTo(r7, r6) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (androidx.compose.material3.internal.ElevationKt.m1933animateElevationrAjV9yQ(r7, r1, r2, r4, r6) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 == r4) goto L16
            if (r1 != r3) goto L10
            goto L16
        L10:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r2
        L16:
            kotlin.ResultKt.throwOnFailure(r7)
            goto La1
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.animation.core.Animatable r7 = r6.$animatable
            java.lang.Object r7 = r7.getTargetValue()
            androidx.compose.ui.unit.Dp r7 = (androidx.compose.ui.unit.Dp) r7
            float r7 = r7.value
            float r1 = r6.$target
            boolean r7 = androidx.compose.ui.unit.Dp.m4515equalsimpl0(r7, r1)
            if (r7 != 0) goto La1
            boolean r7 = r6.$enabled
            androidx.compose.animation.core.Animatable r1 = r6.$animatable
            if (r7 != 0) goto L45
            float r7 = r6.$target
            androidx.compose.ui.unit.Dp r7 = androidx.compose.ui.unit.Dp.m4512boximpl(r7)
            r6.label = r4
            java.lang.Object r6 = r1.snapTo(r7, r6)
            if (r6 != r0) goto La1
            goto La0
        L45:
            java.lang.Object r7 = r1.getTargetValue()
            androidx.compose.ui.unit.Dp r7 = (androidx.compose.ui.unit.Dp) r7
            float r7 = r7.value
            androidx.compose.material3.CardElevation r1 = r6.this$0
            float r1 = r1.pressedElevation
            boolean r1 = androidx.compose.ui.unit.Dp.m4515equalsimpl0(r7, r1)
            if (r1 == 0) goto L63
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = new androidx.compose.foundation.interaction.PressInteraction$Press
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r7.m2843getZeroF1C5BW0()
            r2.<init>(r4)
            goto L92
        L63:
            androidx.compose.material3.CardElevation r1 = r6.this$0
            float r1 = r1.hoveredElevation
            boolean r1 = androidx.compose.ui.unit.Dp.m4515equalsimpl0(r7, r1)
            if (r1 == 0) goto L73
            androidx.compose.foundation.interaction.HoverInteraction$Enter r2 = new androidx.compose.foundation.interaction.HoverInteraction$Enter
            r2.<init>()
            goto L92
        L73:
            androidx.compose.material3.CardElevation r1 = r6.this$0
            float r1 = r1.focusedElevation
            boolean r1 = androidx.compose.ui.unit.Dp.m4515equalsimpl0(r7, r1)
            if (r1 == 0) goto L83
            androidx.compose.foundation.interaction.FocusInteraction$Focus r2 = new androidx.compose.foundation.interaction.FocusInteraction$Focus
            r2.<init>()
            goto L92
        L83:
            androidx.compose.material3.CardElevation r1 = r6.this$0
            float r1 = r1.draggedElevation
            boolean r7 = androidx.compose.ui.unit.Dp.m4515equalsimpl0(r7, r1)
            if (r7 == 0) goto L92
            androidx.compose.foundation.interaction.DragInteraction$Start r2 = new androidx.compose.foundation.interaction.DragInteraction$Start
            r2.<init>()
        L92:
            androidx.compose.animation.core.Animatable r7 = r6.$animatable
            float r1 = r6.$target
            androidx.compose.foundation.interaction.Interaction r4 = r6.$interaction
            r6.label = r3
            java.lang.Object r6 = androidx.compose.material3.internal.ElevationKt.m1933animateElevationrAjV9yQ(r7, r1, r2, r4, r6)
            if (r6 != r0) goto La1
        La0:
            return r0
        La1:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.CardElevation$animateElevation$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
